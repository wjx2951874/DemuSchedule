package com.demu.glass

import android.graphics.Paint
import android.graphics.RuntimeShader
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * 玻璃着色器（自写）。
 *
 * 圆角矩形距离场 → 倒角剖面 → 边缘法线 → 沿法线外推采样点（折射）
 * → 法线 · 光向加边缘高光 → 混白 + 底部压暗 → 输出带抗锯齿的 alpha。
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

private class PaintCache {
    private val shaders = HashMap<String, RuntimeShader>()
    private val paints = HashMap<String, Paint>()

    fun paint(
        backdrop: DemuGlassBackdrop,
        widthPx: Float,
        heightPx: Float,
        radiusPx: Float,
        style: DemuGlassStyle,
        origin: Offset,
        edgePx: Float,
        depthPx: Float,
    ): Paint {
        val key = "${widthPx.toInt()}x${heightPx.toInt()}r${radiusPx.toInt()}"
        val shader = shaders.getOrPut(key) {
            RuntimeShader(GLASS_AGSL).apply {
                setInputShader("uContent", backdrop.shader)
                setFloatUniform("uSize", widthPx, heightPx)
                setFloatUniform("uRadius", radiusPx)
                setFloatUniform("uEdge", edgePx)
                setFloatUniform("uDepth", depthPx)
                setFloatUniform(
                    "uTint",
                    style.tint.red, style.tint.green, style.tint.blue, style.tintAlpha,
                )
                setFloatUniform("uDarken", style.darken)
                setFloatUniform("uRim", style.rim)
                setFloatUniform("uLightDir", style.light.x, style.light.y, -0.8f)
            }
        }
        shader.setFloatUniform("uOrigin", origin.x, origin.y)
        return paints.getOrPut(key) {
            Paint().apply {
                isAntiAlias = false
                this.shader = shader
            }
        }
    }
}

/**
 * 给任意控件铺玻璃。尺寸 / 圆角变化会自动换缓存，不会每帧建 shader。
 * 没有壁纸或机型不支持时退回「半透明白 + 1px 白描边」，外观降级但不会空白。
 */
@Composable
fun Modifier.demuGlass(
    style: DemuGlassStyle = DemuGlassStyle(),
    shape: DemuGlassShape = DemuGlassShape.Rounded(24.dp),
    backdrop: DemuGlassBackdrop? = rememberDemuGlassBackdrop(style.sourceWidth),
): Modifier {
    val density = LocalDensity.current
    val cache = remember { PaintCache() }
    val origin = remember { FloatArray(2) }

    if (backdrop == null) return this.fallbackGlass(style, shape)

    val edgePx = with(density) { style.edge.toPx() }
    val depthPx = with(density) { style.depth.toPx() }

    return this
        .onGloballyPositioned {
            val pos = it.positionInRoot()
            origin[0] = pos.x
            origin[1] = pos.y
        }
        .drawBehind {
            val radiusPx = when (shape) {
                is DemuGlassShape.Rounded -> shape.radius.toPx()
                else -> minOf(size.width, size.height) * 0.5f
            }
            val paint = cache.paint(
                backdrop = backdrop,
                widthPx = size.width,
                heightPx = size.height,
                radiusPx = radiusPx,
                style = style,
                origin = Offset(origin[0], origin[1]),
                edgePx = edgePx,
                depthPx = depthPx,
            )
            drawIntoCanvas { canvas ->
                canvas.nativeCanvas.drawRect(0f, 0f, size.width, size.height, paint)
            }
        }
}

private fun Modifier.fallbackGlass(style: DemuGlassStyle, shape: DemuGlassShape): Modifier =
    this.drawBehind {
        val radius: Float = when (shape) {
            is DemuGlassShape.Rounded -> shape.radius.toPx()
            else -> minOf(size.width, size.height) * 0.5f
        }
        drawRoundRect(
            color = style.tint.copy(alpha = style.tintAlpha.coerceIn(0.05f, 0.22f)),
            size = Size(size.width, size.height),
            cornerRadius = CornerRadius(radius),
        )
        drawRoundRect(
            color = Color.White.copy(alpha = 0.14f),
            size = Size(size.width, size.height),
            cornerRadius = CornerRadius(radius),
            style = Stroke(width = 1f),
        )
    }

/** 便于在圆角 Dp 与形状之间切换。 */
fun glassRounded(dp: Dp): DemuGlassShape = DemuGlassShape.Rounded(dp)
