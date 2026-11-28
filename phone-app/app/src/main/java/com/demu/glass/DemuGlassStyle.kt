package com.demu.glass

import android.app.WallpaperManager
import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Matrix
import android.graphics.Shader
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * DemuGlass —— 自研玻璃材质库（Apache-2.0，可给其他项目直接用）。
 *
 * 只做一件事：给任意形状控件铺一层「有厚度」的玻璃。
 * 不依赖任何第三方玻璃库；参数是本项目按系统材质反推出来的，代码与着色器全部自写。
 */
@Immutable
data class DemuGlassStyle(
    /** 倒角带宽度：越大，边缘那圈“厚玻璃”越宽。按钮 4dp、大卡 7dp。 */
    val edge: Dp = 5.dp,
    /** 折射位移：边缘内容被挤压的程度。按钮 5dp、大卡 10dp。 */
    val depth: Dp = 8.dp,
    /** 混入的底色，通常是白色。 */
    val tint: Color = Color.White,
    /** 混入比例：越大越奶、越不透。 */
    val tintAlpha: Float = 0.10f,
    /** 底部压暗比例。 */
    val darken: Float = 0.14f,
    /** 边缘高光强度。 */
    val rim: Float = 1.2f,
    /** 光源方向（xz-y 分量），默认左上打光，和 HyperOS 一致。 */
    val light: Offset = Offset(-0.4f, 0.6f),
    /** 折射源壁纸缩到多宽（越小越糊、越省）。 */
    val sourceWidth: Float = 110f,
)

/** 玻璃控件的轮廓。Capsule / Circle 都归一到圆角矩形，shader 只认圆角半径。 */
sealed interface DemuGlassShape {
    data class Rounded(val radius: Dp) : DemuGlassShape
    data object Capsule : DemuGlassShape
    data object Circle : DemuGlassShape
}

/** 壁纸折射源。读不到壁纸时各控件自动退回纯色仿玻璃，不会白屏。 */
@Immutable
class DemuGlassBackdrop internal constructor(
    internal val shader: BitmapShader,
    internal val screenW: Float,
    internal val screenH: Float,
)

/**
 * 读取系统壁纸并做一次降采样。
 * 降采样后的位图被双线性放大，本身就有玻璃需要的模糊，不用再跑高斯。
 */
@Composable
fun rememberDemuGlassBackdrop(sourceWidth: Float = 110f): DemuGlassBackdrop? {
    val context = LocalContext.current
    return remember(context, sourceWidth) {
        runCatching {
            val wm = WallpaperManager.getInstance(context)
            val drawable = wm.drawable ?: return@runCatching null
            val dm = context.resources.displayMetrics
            val sw = dm.widthPixels.toFloat()
            val sh = dm.heightPixels.toFloat()
            if (sw <= 0f || sh <= 0f) return@runCatching null

            val w = sourceWidth.coerceAtLeast(24f)
            val h = (w * sh / sw).coerceAtLeast(1f)
            val bmp = Bitmap.createBitmap(w.toInt(), h.toInt(), Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bmp)
            canvas.drawColor(0xFF141821.toInt())
            drawable.setBounds(0, 0, bmp.width, bmp.height)
            drawable.draw(canvas)

            val shader = BitmapShader(bmp, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
            shader.setLocalMatrix(Matrix().apply { setScale(bmp.width / sw, bmp.height / sh) })
            DemuGlassBackdrop(shader, sw, sh)
        }.getOrNull()
    }
}
