package com.schedule.demu

import android.app.WallpaperManager
import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.RuntimeShader
import android.graphics.Shader
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * 自研柔光玻璃（重写版，不引用任何第三方玻璃库）。
 *
 * 思路跟 HyperOS 4 的系统材质一致，但代码与着色器都是本项目自己写的：
 *   1. 取一张低分辨率壁纸当「折射源」（缩小后天然自带模糊，省掉一遍高斯）；
 *   2. 用圆角矩形的距离场算倒角剖面，得到边缘法线；
 *   3. 按法线把壁纸采样点往外推 → 边缘内容被“挤压”，这是玻璃折射的错觉来源；
 *   4. 边缘按法线 · 光源方向加一圈高光，底部压暗，整体混一点白。
 */

private const val GLASS_AGSL = """
uniform shader uContent;
uniform float2 uSize;
uniform float  uRadius;
uniform float  uEdge;
uniform float  uDepth;
uniform float2 uOrigin;
uniform float4 uTint;
uniform float  uDarken;
uniform float  uRim;
uniform float3 uLightDir;

float2 edgeNormal(float2 q, float2 d) {
    if (d.x > 0.0 && d.y > 0.0) { return normalize(q); }
    if (d.y > 0.0) { return float2(0.0, sign(q.y)); }
    if (d.x > 0.0) { return float2(sign(q.x), 0.0); }
    return float2(0.0, 0.0);
}

half4 main(float2 c) {
    float2 halfSize = uSize * 0.5;
    float2 q = c - halfSize;
    float2 d = abs(q) - (halfSize - float2(uRadius));
    float sdf = length(max(d, 0.0)) + min(max(d.x, d.y), 0.0) - uRadius;
    float alpha = clamp(0.5 - sdf, 0.0, 1.0);
    if (alpha <= 0.0) { return half4(0.0); }

    float x = clamp(-sdf / max(uEdge, 1.0), 0.0, 1.0);
    float profile = sqrt(clamp(1.0 - (1.0 - x) * (1.0 - x), 0.0, 1.0));
    float2 dir = edgeNormal(q, d);

    float2 uv = c + uOrigin + dir * ((1.0 - profile) * uDepth);
    float3 col = uContent.eval(uv).rgb;

    float rimMask = smoothstep(0.70, 1.0, 1.0 - x);
    float3 n3 = normalize(float3(dir.x, dir.y, 1.0));
    float lit = max(dot(n3, normalize(uLightDir)), 0.0);
    col = col + col * (uRim * lit * rimMask);

    col = mix(col, uTint.rgb, uTint.a);

    float v = c.y / max(uSize.y, 1.0);
    col = col * (1.0 - uDarken * v);

    col = clamp(col, 0.0, 1.0);
    return half4(col * alpha, alpha);
}
"""

private const val GLASS_SOURCE_WIDTH = 110f

/** 一份可复用的玻璃采样源：低分辨率壁纸 + 屏幕坐标到纹理坐标的映射。 */
class GlassBackdrop internal constructor(
    internal val shader: BitmapShader,
    internal val screenW: Float,
    internal val screenH: Float,
)

/**
 * 读取系统壁纸作为折射源。读不到（部分 ROM 限制）时返回 null，控件自动退回纯色表面。
 */
@Composable
fun rememberGlassBackdrop(): GlassBackdrop? {
    val context = LocalContext.current
    return remember(context) {
        runCatching {
            val wm = WallpaperManager.getInstance(context)
            val drawable = wm.drawable ?: return@runCatching null
            val dm = context.resources.displayMetrics
            val sw = dm.widthPixels.toFloat()
            val sh = dm.heightPixels.toFloat()
            if (sw <= 0f || sh <= 0f) return@runCatching null

            val w = GLASS_SOURCE_WIDTH
            val h = (w * sh / sw).coerceAtLeast(1f)
            val bmp = Bitmap.createBitmap(w.toInt(), h.toInt(), Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bmp)
            canvas.drawColor(0xFF141821.toInt())
            drawable.setBounds(0, 0, bmp.width, bmp.height)
            drawable.draw(canvas)

            val shader = BitmapShader(bmp, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
            shader.setLocalMatrix(
                Matrix().apply { setScale(bmp.width / sw, bmp.height / sh) }
            )
            GlassBackdrop(shader, sw, sh)
        }.getOrNull()
    }
}

private class GlassPaintCache {
    private val shaders = HashMap<String, RuntimeShader>()
    private val paints = HashMap<String, Paint>()

    fun paint(
        backdrop: GlassBackdrop,
        key: String,
        widthPx: Float,
        heightPx: Float,
        origin: Offset,
        radiusPx: Float,
        edgePx: Float,
        depthPx: Float,
        tint: Color,
        tintAlpha: Float,
        darken: Float,
        rim: Float,
    ): Paint {
        val k = "$key-${widthPx.toInt()}x${heightPx.toInt()}"
        paints[k]?.let { p ->
            val s = shaders[k]
            if (s != null) {
                s.setFloatUniform("uOrigin", origin.x, origin.y)
            }
            return p
        }
        val shader = RuntimeShader(GLASS_AGSL)
        shader.setInputShader("uContent", backdrop.shader)
        shader.setFloatUniform("uSize", widthPx, heightPx)
        shader.setFloatUniform("uRadius", radiusPx)
        shader.setFloatUniform("uEdge", edgePx)
        shader.setFloatUniform("uDepth", depthPx)
        shader.setFloatUniform("uOrigin", origin.x, origin.y)
        shader.setFloatUniform(
            "uTint", tint.red, tint.green, tint.blue, tintAlpha
        )
        shader.setFloatUniform("uDarken", darken)
        shader.setFloatUniform("uRim", rim)
        shader.setFloatUniform("uLightDir", -0.4f, 0.6f, -0.8f)
        val paint = Paint().apply {
            isAntiAlias = false
            this.shader = shader
        }
        shaders[k] = shader
        paints[k] = paint
        return paint
    }
}

/**
 * 玻璃卡背景。有壁纸走真折射；没有壁纸 / 低端机退回「半透明白 + 描边」的仿玻璃，
 * 两种外观差一档，但排版与文字颜色一致，不会出现看不懂的空白。
 */
@Composable
fun Modifier.glassSurface(
    backdrop: GlassBackdrop?,
    radius: Dp = 24.dp,
    edge: Dp = 5.dp,
    depth: Dp = 8.dp,
    tint: Color = Color.White,
    tintAlpha: Float = 0.07f,
    darken: Float = 0.16f,
    rim: Float = 1.1f,
): Modifier {
    val density = LocalDensity.current
    val origin = remember { mutableStateOf(Offset.Zero) }
    val cache = remember { GlassPaintCache() }
    if (backdrop == null) {
        return this.fallbackGlass(radius, tint, tintAlpha)
    }
    val radiusPx = with(density) { radius.toPx() }
    val edgePx = with(density) { edge.toPx() }
    val depthPx = with(density) { depth.toPx() }
    return this
        .onGloballyPositioned { origin.value = it.positionInRoot() }
        .drawBehind {
            val paint = cache.paint(
                backdrop = backdrop,
                key = "card",
                widthPx = size.width,
                heightPx = size.height,
                origin = origin.value,
                radiusPx = radiusPx,
                edgePx = edgePx,
                depthPx = depthPx,
                tint = tint,
                tintAlpha = tintAlpha,
                darken = darken,
                rim = rim,
            )
            drawIntoCanvas { canvas ->
                canvas.nativeCanvas.drawRect(0f, 0f, size.width, size.height, paint)
            }
        }
}

private fun Modifier.fallbackGlass(radius: Dp, tint: Color, tintAlpha: Float): Modifier =
    this.drawBehind {
        drawRoundRect(
            color = tint.copy(alpha = tintAlpha),
            size = Size(size.width, size.height),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(radius.toPx()),
        )
        drawRoundRect(
            color = Color.White.copy(alpha = 0.12f),
            size = Size(size.width, size.height),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(radius.toPx()),
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1f),
        )
    }

/** 给将来复用的空壳状态，避免调用方重复判断。 */
internal fun glassStateOf(value: GlassBackdrop?): MutableState<GlassBackdrop?> =
    mutableStateOf(value)
