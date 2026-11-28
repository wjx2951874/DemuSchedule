package com.demu.glass

import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Shape
import com.haooz.softglass.GlassPreset
import com.haooz.softglass.backdrop.GlassBackdrop
import com.haooz.softglass.backdrop.drawBackdrop
import com.haooz.softglass.backdrop.effects.blur
import com.haooz.softglass.shape.ContinuousCapsule
import com.haooz.softglass.shape.ContinuousRoundedRectangle
import com.haooz.softglass.glass.SoftGlassBackdrop
import com.haooz.softglass.glass.prepareSoftGlassBackdrop
import com.haooz.softglass.glass.softGlass
import com.haooz.softglass.glass.wallpaperTexMap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * DemuGlass —— 柔光玻璃材质。
 *
 * 渲染内核来自 SoftGlass（Apache-2.0，https://github.com/HaoZai000/SoftGlass）：
 * 7 级壁纸金字塔模糊 + 圆角 SDF 折射 + 方向光边缘高光 + 内阴影，
 * 本文件只做「Demu 参数 → SoftGlass 样式」的适配，不含任何自写着色器。
 */

/**
 * Demu 侧保留的样式字段（字段名沿用旧实现以免改调用点）。
 * 真正参与渲染的是 [tint] / [tintAlpha] 与形状圆角，其余量由 SoftGlass 默认档位接管。
 */
@Immutable
data class DemuGlassStyle(
    val edge: Dp = 5.dp,
    val depth: Dp = 8.dp,
    val tint: Color = Color.White,
    /** 混入的底色比例（0–0.4）。 */
    val tintAlpha: Float = 0.10f,
    val darken: Float = 0.14f,
    val rim: Float = 1.2f,
    val light: Offset = Offset(-0.4f, 0.6f),
    /** 旧版壁纸降采样宽度，SoftGlass 内核不再使用，保留字段以免调用点报错。 */
    val sourceWidth: Float = 110f,
)

/** 轮廓：映射到 SoftGlass 的圆角半径，Capsule / Circle 由内核按短边一半封顶。 */
sealed interface DemuGlassShape {
    data class Rounded(val radius: Dp) : DemuGlassShape
    data object Capsule : DemuGlassShape
    data object Circle : DemuGlassShape
}

/**
 * 读取系统壁纸并构建 SoftGlass 的 7 级模糊金字塔（后台线程做，主线程只拿结果）。
 * 读不到壁纸时返回 null，各控件自动退回纯色仿玻璃。
 */
@Composable
fun rememberDemuGlassBackdrop(sourceWidth: Float = 110f): SoftGlassBackdrop? {
    val context = LocalContext.current
    val backdrop by produceState<SoftGlassBackdrop?>(initialValue = null, context) {
        value = withContext(Dispatchers.Default) {
            runCatching {
                val dm = context.resources.displayMetrics
                val drawable = try {
                    android.app.WallpaperManager.getInstance(context).drawable
                } catch (_: Throwable) {
                    null
                } ?: return@runCatching null

                // 先画到一张「屏幕比例」的位图上：SoftGlass 的 texMap 就是按屏幕坐标映射的
                val w = dm.widthPixels.coerceAtLeast(1)
                val h = dm.heightPixels.coerceAtLeast(1)
                val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(bmp)
                canvas.drawColor(0xFF141821.toInt())
                drawable.setBounds(0, 0, w, h)
                drawable.draw(canvas)

                prepareSoftGlassBackdrop(bmp.asImageBitmap())
            }.getOrNull()
        }
    }
    return backdrop
}

/**
 * 给任意控件铺柔光玻璃。
 * 尺寸 / 圆角变化由 SoftGlass 自己换程序缓存，不会每帧重建 shader。
 */
@Composable
fun Modifier.demuGlass(
    style: DemuGlassStyle = DemuGlassStyle(),
    shape: DemuGlassShape = DemuGlassShape.Rounded(24.dp),
    backdrop: SoftGlassBackdrop? = rememberDemuGlassBackdrop(style.sourceWidth),
): Modifier {
    if (backdrop == null) return fallbackGlass(style, shape)

    val density = LocalDensity.current
    val window = LocalWindowInfo.current
    val screenW = window.containerSize.width.toFloat().coerceAtLeast(1f)
    val screenH = window.containerSize.height.toFloat().coerceAtLeast(1f)

    val radiusDp = when (shape) {
        is DemuGlassShape.Rounded -> shape.radius
        else -> 999.dp
    }
    val radiusPx = when (shape) {
        is DemuGlassShape.Rounded -> with(density) { shape.radius.toPx() }
        else -> null
    }
    val circle = shape is DemuGlassShape.Circle

    // 屏幕坐标 → 第 0 级纹理 texel；壁纸按 cover 铺满屏幕
    val texMap = remember(backdrop, screenW, screenH) {
        val level0 = backdrop.levels.first()
        wallpaperTexMap(
            textureWidth = level0.width,
            textureHeight = level0.height,
            wallpaperScale = 1f,
            wallpaperOffset = Offset.Zero,
            screenWidthPx = screenW,
            screenHeightPx = screenH,
        )
    }

    val softStyle = remember(style, radiusDp, density) {
        GlassPreset.Default.style.copy(
            cornerRadius = radiusDp,
            glassColor = style.tint,
            glassColorMix = style.tintAlpha.coerceIn(0f, 0.4f),
            bodyDensity = (0.9f - style.darken).coerceIn(0.3f, 1f),
        )
    }

    var origin by remember { mutableStateOf(Offset.Zero) }

    return this
        .onGloballyPositioned { origin = it.positionInRoot() }
        .softGlass(
            backdrop = backdrop,
            styleProvider = { softStyle },
            density = density,
            origin = { origin },
            texMapProvider = { texMap },
            circle = circle,
            radiusPx = radiusPx,
            // 在 draw 阶段读一次 origin，滚动 / 布局变化时触发重绘
            redraw = { origin.x },
        )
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

/** 圆形玻璃按钮：返回键、更多按钮、悬浮操作都用它。 */
@Composable
fun DemuGlassIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 42.dp,
    style: DemuGlassStyle = DemuGlassStyle(edge = 4.dp, depth = 5.dp, tintAlpha = 0.12f, rim = 1.1f),
    backdrop: SoftGlassBackdrop? = rememberDemuGlassBackdrop(style.sourceWidth),
    content: @Composable BoxScope.() -> Unit,
) {
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.92f else 1f, label = "glass-press")

    Box(
        modifier = modifier
            .size(size)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .demuGlass(style, DemuGlassShape.Circle, backdrop)
            .clickable(
                interactionSource = source,
                indication = null,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}

/** 胶囊玻璃条：底部工具栏、日期切换条、分组标签都用它。 */
@Composable
fun DemuGlassBar(
    modifier: Modifier = Modifier,
    style: DemuGlassStyle = DemuGlassStyle(edge = 5.dp, depth = 7.dp, tintAlpha = 0.10f),
    backdrop: SoftGlassBackdrop? = rememberDemuGlassBackdrop(style.sourceWidth),
    contentPadding: Dp = 6.dp,
    content: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .demuGlass(style, DemuGlassShape.Capsule, backdrop)
            .padding(horizontal = contentPadding, vertical = contentPadding),
        verticalAlignment = Alignment.CenterVertically,
        content = content,
    )
}

/** 便于在圆角 Dp 与形状之间切换。 */
fun glassRounded(dp: Dp): DemuGlassShape = DemuGlassShape.Rounded(dp)

/**
 * 采样「页面真实内容」的玻璃（SoftGlass 的 layerBackdrop 路径）。
 *
 * 与 [demuGlass] 的区别：那个采样系统壁纸，这个采样控件脚下页面的实际绘制结果，
 * 所以白底页面上会得到跟系统一致的白色玻璃，而不是一块壁纸色。
 * 调用方必须把控件放在录制层之外，否则会自采样。
 */
@Composable
fun Modifier.demuGlassLive(
    backdrop: GlassBackdrop?,
    shape: DemuGlassShape = DemuGlassShape.Circle,
    blurRadius: Dp = 18.dp,
    tint: Color = Color.White,
    tintAlpha: Float = 0.72f,
): Modifier {
    if (backdrop == null) {
        return fallbackGlass(DemuGlassStyle(tint = tint, tintAlpha = tintAlpha), shape)
    }
    val density = LocalDensity.current
    val glassShape: Shape = remember(shape) {
        when (shape) {
            is DemuGlassShape.Rounded -> ContinuousRoundedRectangle(shape.radius)
            else -> ContinuousCapsule()
        }
    }
    val blurPx = remember(density, blurRadius) { with(density) { blurRadius.toPx() } }
    return this
        .drawBackdrop(
            backdrop = backdrop,
            shape = { glassShape },
            effects = { blur(blurPx) },
        )
        .background(tint.copy(alpha = tintAlpha), glassShape)
}

/** 页面采样层全局引用：设置页等子 composable 拿不到局部 backdrop 时从这里取 */
object DemuGlassBackdrop {
    var current: GlassBackdrop? = null
}

/**
 * 对话框底色：原生 Dialog 底色压到半透明，让背后的页面透出来（玻璃感），
 * 亮色 0.86 / 暗色 0.88，与参考实现的大面板材质同一档。
 */
@Composable
fun demuDialogSurfaceColor(): Color {
    val base = top.yukonga.miuix.kmp.layout.DialogDefaults.backgroundColor()
    val isLight = base.luminance() > 0.5f
    return base.copy(alpha = if (isLight) 0.86f else 0.88f)
}
