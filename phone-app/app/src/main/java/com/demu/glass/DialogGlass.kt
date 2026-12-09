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
 * 弹窗（Dialog 独立窗口）里的玻璃底：
 *
 * Dialog 是另一个 Window，拿不到主窗口的 LayerBackdrop，所以用 PixelCopy 把**下层 Activity 画面**
 * 抓成一张极小的位图（宽约 1/7），再拉伸铺满整个面板 —— 缩放插值本身就是一次高频模糊，
 * 叠一层染色和白色高光边，观感就和 Popup 里那套 SoftGlass 一致了。
 */
private fun Context.findActivityOrNull(): Activity? {
    var ctx: Context? = this
    while (ctx is ContextWrapper) {
        if (ctx is Activity) return ctx
        ctx = ctx.baseContext
    }
    return null
}

@Composable
fun rememberDialogBackdropSnapshot(): ImageBitmap? {
    val context = LocalContext.current
    var snapshot by remember { mutableStateOf<ImageBitmap?>(null) }
    LaunchedEffect(Unit) {
        snapshot = withContext(Dispatchers.Main) { captureBehind(context) }
    }
    return snapshot
}

private suspend fun captureBehind(context: Context): ImageBitmap? =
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
        val scale = 0.14f
        val bw = (w * scale).roundToInt().coerceAtLeast(1)
        val bh = (h * scale).roundToInt().coerceAtLeast(1)
        val bitmap = Bitmap.createBitmap(bw, bh, Bitmap.Config.ARGB_8888)
        PixelCopy.request(
            window,
            bitmap,
            { result ->
                cont.resume(if (result == PixelCopy.SUCCESS) bitmap.asImageBitmap() else null)
            },
            Handler(Looper.getMainLooper()),
        )
    }

/**
 * 弹窗面板的玻璃材质：下层画面（已模糊）+ 染色 + 顶部反光 + 1dp 白高光边。
 * [snapshot] 传 null 时退化成半透明纯色，保证不崩、不黑屏。
 */
fun Modifier.demuGlassDialogSurface(
    shape: Shape,
    snapshot: ImageBitmap?,
    isLight: Boolean,
): Modifier {
    // 快照是下层课表的降采样，暖桃/奶油色课程格会把整面板带成棕褐色；
    // 这里把快照压到低透明度，再用中性深色罩层压住，避免偏暖发闷。
    val scrim = if (isLight) Color(0xFFF5F5F5).copy(alpha = 0.72f) else Color(0xFF17181B).copy(alpha = 0.80f)
    val snapshotAlpha = if (isLight) 0.5f else 0.32f
    val border = if (isLight) Color.White.copy(alpha = 0.88f) else Color.White.copy(alpha = 0.18f)
    val highlight = Brush.verticalGradient(
        0f to Color.White.copy(alpha = if (isLight) 0.16f else 0.09f),
        0.45f to Color.Transparent,
    )
    return this
        .clip(shape)
        .drawBehind {
            val img = snapshot
            if (img != null) {
                drawImage(
                    image = img,
                    dstOffset = IntOffset.Zero,
                    dstSize = IntSize(size.width.roundToInt(), size.height.roundToInt()),
                    filterQuality = FilterQuality.Low,
                    alpha = snapshotAlpha,
                )
            }
            drawRect(scrim)
        }
        .background(highlight, shape)
        .border(1.dp, border, shape)
}
