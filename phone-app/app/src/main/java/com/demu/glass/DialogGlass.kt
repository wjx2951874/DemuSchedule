package com.demu.glass

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.graphics.Bitmap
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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlin.coroutines.resume
import kotlin.math.roundToInt

/**
 * 弹窗（Dialog 独立窗口）看得见的那层背景。
 *
 * [image] 是下层 Activity 画面的整屏缩略图（约 1/7 分辨率），
 * [windowSize] 是抓图时窗口的像素尺寸 —— 用它把画面坐标换算成图片坐标。
 */
class DialogBackdrop(val image: ImageBitmap, val windowSize: IntSize)

fun Context.findActivityOrNull(): Activity? {
    var ctx: Context? = this
    while (ctx is ContextWrapper) {
        if (ctx is Activity) return ctx
        ctx = ctx.baseContext
    }
    return null
}

/**
 * 抓一张“弹窗底下那层页面”的整屏缩略图。
 *
 * 注意：这里抓到的是**整屏**，不是面板那一小块 —— 面板位置要等布局完成才知道，
 * 抓图时拿不到。真正的裁剪在 [demuGlassDialogSurface] 里按面板坐标做。
 *
 * Dialog 是另一个 Window，读不到主窗口的 LayerBackdrop，只能走 PixelCopy。
 */
@Composable
fun rememberDialogBackdropSnapshot(): DialogBackdrop? {
    val context = LocalContext.current
    var snapshot by remember { mutableStateOf<DialogBackdrop?>(null) }
    LaunchedEffect(Unit) {
        snapshot = withContext(Dispatchers.Main) { captureBehind(context) }
    }
    return snapshot
}

private suspend fun captureBehind(context: Context): DialogBackdrop? =
    suspendCancellableCoroutine { cont ->
        val activity = context.findActivityOrNull()
        val window = activity?.window
        if (window == null) {
            cont.resume(null)
            return@suspendCancellableCoroutine
        }
        val view = window.decorView
        val w = view.width
        val h = view.height
        if (w <= 0 || h <= 0) {
            cont.resume(null)
            return@suspendCancellableCoroutine
        }
        // 1/7 分辨率：缩放回去的这一大步插值本身就是很强的模糊，比再跑一遍高斯便宜得多
        val scale = 0.14f
        val bw = (w * scale).roundToInt().coerceAtLeast(1)
        val bh = (h * scale).roundToInt().coerceAtLeast(1)
        val bitmap = Bitmap.createBitmap(bw, bh, Bitmap.Config.ARGB_8888)
        PixelCopy.request(
            window,
            bitmap,
            { result ->
                cont.resume(
                    if (result == PixelCopy.SUCCESS) DialogBackdrop(bitmap.asImageBitmap(), IntSize(w, h))
                    else null
                )
            },
            Handler(Looper.getMainLooper()),
        )
    }

/**
 * 弹窗面板的玻璃材质：**面板正下方的画面**（模糊）+ 染色 + 顶部反光 + 1dp 高光边。
 *
 * 关键点：从整屏缩略图里按面板在窗口中的真实位置裁一块出来画，而不是把整屏缩进去。
 * 早先的写法是把整屏图直接铺满面板，等于把整页内容压进一张卡片里 —— 课表的暖棕格子
 * 糊成一片棕底，看着像"把整个页面背景抠下来了"。
 *
 * [backdrop] 为 null（没权限/抓图失败）时退化成半透明纯色，不黑屏。
 */
@Composable
fun Modifier.demuGlassDialogSurface(
    shape: Shape,
    backdrop: DialogBackdrop?,
    isLight: Boolean,
): Modifier {
    // 面板在窗口中的真实位置与尺寸，用来决定从整屏图里裁哪一块
    var panelOrigin by remember { mutableStateOf(Offset.Zero) }
    var panelSizePx by remember { mutableStateOf(IntSize.Zero) }

    // 面板底色：只做淡淡一层"雾"，主要靠下面的模糊画面撑质感。
    // 早先透明度压到 0.72~0.80 是为了盖住"整页缩进卡片"的脏底，坐标修好后不需要那么厚了。
    val scrim = if (isLight) Color(0xFFF6F6F7).copy(alpha = 0.58f)
    else Color(0xFF16171A).copy(alpha = 0.60f)
    val imageAlpha = if (isLight) 0.92f else 0.88f
    val border = if (isLight) Color.White.copy(alpha = 0.85f) else Color.White.copy(alpha = 0.16f)
    val highlight = Brush.verticalGradient(
        0f to Color.White.copy(alpha = if (isLight) 0.18f else 0.10f),
        0.42f to Color.Transparent,
    )

    return this
        .onGloballyPositioned { coords ->
            val origin = coords.positionInWindow()
            if (origin != panelOrigin) panelOrigin = origin
            if (coords.size != panelSizePx) panelSizePx = coords.size
        }
        .clip(shape)
        .drawBehind {
            val dstW = size.width.roundToInt()
            val dstH = size.height.roundToInt()
            val bd = backdrop
            if (bd != null && bd.windowSize.width > 0 && bd.windowSize.height > 0 && dstW > 0 && dstH > 0) {
                // 屏幕像素 → 缩略图像素 的换算比例
                val sx = bd.image.width.toFloat() / bd.windowSize.width
                val sy = bd.image.height.toFloat() / bd.windowSize.height

                val wPx = if (panelSizePx.width > 0) panelSizePx.width else dstW
                val hPx = if (panelSizePx.height > 0) panelSizePx.height else dstH

                val srcX = (panelOrigin.x * sx).roundToInt().coerceIn(0, (bd.image.width - 1).coerceAtLeast(0))
                val srcY = (panelOrigin.y * sy).roundToInt().coerceIn(0, (bd.image.height - 1).coerceAtLeast(0))
                val srcW = (wPx * sx).roundToInt().coerceIn(1, (bd.image.width - srcX).coerceAtLeast(1))
                val srcH = (hPx * sy).roundToInt().coerceIn(1, (bd.image.height - srcY).coerceAtLeast(1))

                drawImage(
                    image = bd.image,
                    srcOffset = IntOffset(srcX, srcY),
                    srcSize = IntSize(srcW, srcH),
                    dstOffset = IntOffset.Zero,
                    dstSize = IntSize(dstW, dstH),
                    filterQuality = FilterQuality.Low,
                    alpha = imageAlpha,
                )
            }
            drawRect(scrim)
        }
        .background(highlight, shape)
        .border(1.dp, border, shape)
}