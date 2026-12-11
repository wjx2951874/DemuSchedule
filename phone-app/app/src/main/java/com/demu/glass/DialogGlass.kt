package com.demu.glass

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.graphics.Bitmap
import android.graphics.Rect
import android.os.Handler
import android.os.Looper
import android.view.PixelCopy
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.math.roundToInt

/**
 * 弹窗（Dialog 独立窗口）里的毛玻璃底。
 *
 * 参考来源项目（Kyant0/AndroidLiquidGlass）的做法：玻璃不是"贴一张背景图"，而是直接采样
 * 自己背后那一层已经画好的画面。它用 `rememberLayerBackdrop` 拿到图层，坐标天然精确，
 * 不需要任何换算。
 *
 * Dialog 是另一个 Window，读不到主窗口的图层，只能退回 PixelCopy。但截图的正确姿势是
 * **只截面板自己那块矩形**——面板量到自己的位置和尺寸后再截，画的时候 1:1 铺满即可。
 *
 * 走过的弯路（勿重试）：
 *  1. 截整屏 → 拉伸铺满面板：等于把整页内容压进一张卡，课表暖棕格子糊成一片棕底。
 *  2. 截整屏 → 按面板坐标从缩略图里裁：多一层像素换算，任何一环算错就整块错位，
 *     而且缩略图再裁剪会把细节吃光，边框附近出现"糊不匀"的硬边。
 */
fun Context.findActivityOrNull(): Activity? {
    var ctx: Context? = this
    while (ctx is ContextWrapper) {
        if (ctx is Activity) return ctx
        ctx = ctx.baseContext
    }
    return null
}

/** 面板的毛玻璃画面：截取面板矩形 → 1/6 降采样（回放时的放大插值即模糊） */
@Composable
private fun rememberPanelSnapshot(origin: Offset, sizePx: IntSize): ImageBitmap? {
    val context = LocalContext.current
    var snapshot by remember { mutableStateOf<ImageBitmap?>(null) }
    LaunchedEffect(origin, sizePx) {
        if (origin == Offset.Unspecified || sizePx.width <= 0 || sizePx.height <= 0) return@LaunchedEffect
        // 等一帧布局与键盘动画落定再截，否则会截到面板还没到位时的画面
        delay(80)
        snapshot = captureRect(context, origin, sizePx)
    }
    return snapshot
}

private suspend fun captureRect(context: Context, origin: Offset, sizePx: IntSize): ImageBitmap? =
    suspendCancellableCoroutine { cont ->
        val window = context.findActivityOrNull()?.window
        if (window == null) {
            cont.resume(null)
            return@suspendCancellableCoroutine
        }
        val view = window.decorView
        val vw = view.width
        val vh = view.height
        if (vw <= 0 || vh <= 0) {
            cont.resume(null)
            return@suspendCancellableCoroutine
        }
        val x = origin.x.roundToInt().coerceIn(0, (vw - 1).coerceAtLeast(0))
        val y = origin.y.roundToInt().coerceIn(0, (vh - 1).coerceAtLeast(0))
        val w = sizePx.width.coerceIn(1, (vw - x).coerceAtLeast(1))
        val h = sizePx.height.coerceIn(1, (vh - y).coerceAtLeast(1))

        val full = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        PixelCopy.request(
            window,
            Rect(x, y, x + w, y + h),
            full,
            { result ->
                if (result == PixelCopy.SUCCESS) {
                    // 1/6 降采样：省内存，回放大时的双线性插值本身就是一次模糊
                    val small = Bitmap.createScaledBitmap(
                        full,
                        (w / 6f).roundToInt().coerceAtLeast(1),
                        (h / 6f).roundToInt().coerceAtLeast(1),
                        true,
                    )
                    if (small !== full) full.recycle()
                    cont.resume(small.asImageBitmap())
                } else {
                    full.recycle()
                    cont.resume(null)
                }
            },
            Handler(Looper.getMainLooper()),
        )
    }

/**
 * 弹窗面板的玻璃材质：面板正后方的画面（糊）+ 一层薄雾 + 顶部反光 + 1dp 高光边。
 *
 * 面板自己负责量位置，调用点只管把它放进布局，不需要提前截图、也不需要传图。
 * 截不到图（窗口未就绪等）时退化成接近不透明的纯色——**绝不能**让页面文字原样透出来，
 * 那种状态看着就是"弹窗没做完"。
 */
@Composable
fun Modifier.demuGlassDialogSurface(
    shape: Shape,
    isLight: Boolean,
): Modifier {
    var panelOrigin by remember { mutableStateOf(Offset.Unspecified) }
    var panelSizePx by remember { mutableStateOf(IntSize.Zero) }
    val snapshot = rememberPanelSnapshot(panelOrigin, panelSizePx)

    val veil = if (isLight) Color(0xFFF7F7F8) else Color(0xFF1A1B1E)
    // 有画面：雾很薄，靠背后的模糊撑质感；没画面：几乎不透明，避免露出清晰文字
    val veilAlpha = if (snapshot != null) (if (isLight) 0.42f else 0.48f) else 0.94f
    val border = if (isLight) Color.White.copy(alpha = 0.85f) else Color.White.copy(alpha = 0.16f)
    val highlight = Brush.verticalGradient(
        0f to Color.White.copy(alpha = if (isLight) 0.20f else 0.10f),
        0.40f to Color.Transparent,
    )

    return this
        .onGloballyPositioned { coords ->
            val origin = coords.positionInWindow()
            if (origin != panelOrigin) panelOrigin = origin
            if (coords.size != panelSizePx) panelSizePx = coords.size
        }
        .clip(shape)
        .drawBehind {
            val img = snapshot
            if (img != null) {
                drawImage(
                    image = img,
                    srcOffset = IntOffset.Zero,
                    srcSize = IntSize(img.width, img.height),
                    dstOffset = IntOffset.Zero,
                    dstSize = IntSize(size.width.roundToInt(), size.height.roundToInt()),
                    filterQuality = FilterQuality.Low,
                )
            }
            drawRect(veil.copy(alpha = veilAlpha))
        }
        .background(highlight, shape)
        .border(1.dp, border, shape)
}