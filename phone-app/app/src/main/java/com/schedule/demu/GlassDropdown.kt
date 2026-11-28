package com.schedule.demu

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demu.glass.DemuGlassShape
import com.demu.glass.demuGlassLive
import com.haooz.softglass.backdrop.GlassBackdrop
import com.haooz.softglass.shape.ContinuousRoundedRectangle
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.MiuixScrollBehavior
import top.yukonga.miuix.kmp.basic.PopupPositionProvider
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.ExpandLess
import top.yukonga.miuix.kmp.icon.extended.ExpandMore
import top.yukonga.miuix.kmp.icon.extended.Ok
import top.yukonga.miuix.kmp.overlay.OverlayListPopup
import top.yukonga.miuix.kmp.theme.MiuixTheme
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize

/**
 * 当前页面的 SoftGlass 采样层：供页面内的下拉面板取「页面真实内容」做折射。
 * 由 MainActivity 在创建 backdrop 后写入。
 */
object DemuGlassBackdrop {
    var current: GlassBackdrop? = null
}

/** 下拉面板的定位：贴住触发行的右下角，下方放不下就翻到上方 */
private object DropdownBelowRight : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntRect,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize,
        popupBounds: IntRect,
        align: PopupPositionProvider.Align,
    ): IntOffset {
        val gap = 8
        val x = (anchorBounds.right - popupContentSize.width).coerceIn(0, (windowSize.width - popupContentSize.width).coerceAtLeast(0))
        val below = anchorBounds.bottom + gap
        val y = if (below + popupContentSize.height <= windowSize.height) {
            below
        } else {
            (anchorBounds.top - gap - popupContentSize.height).coerceAtLeast(0)
        }
        return IntOffset(x, y)
    }

    override fun getMargins(): androidx.compose.foundation.layout.PaddingValues =
        androidx.compose.foundation.layout.PaddingValues(0.dp)
}

/**
 * 玻璃版下拉选择行（替代 Miuix 原生 OverlaySpinnerPreference 的纯白弹窗）。
 * 面板材质走 SoftGlass：采样页面内容 → 模糊 24dp → 叠 30% 白，观感与参考实现的液体玻璃下拉一致。
 */
@Composable
fun GlassSpinnerPreference(
    title: String,
    summary: String? = null,
    options: List<String>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
) {
    var show by remember { mutableStateOf(false) }
    val isLight = MiuixTheme.colorScheme.surface.luminance() > 0.5f
    val panelShape = remember { ContinuousRoundedRectangle(25.dp) }
    val rowShape = remember { ContinuousRoundedRectangle(17.dp) }
    val currentLabel = options.getOrNull(selectedIndex) ?: ""

    Box {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { show = true }
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(title, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                if (summary != null) {
                    Spacer(Modifier.height(2.dp))
                    Text(
                        summary,
                        fontSize = 12.sp,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                    )
                }
            }
            Spacer(Modifier.width(12.dp))
            // 右侧与原生 OverlaySpinnerPreference 同构：当前值 + 上下两枚小箭头竖排
            Text(
                currentLabel,
                fontSize = 15.sp,
                maxLines = 1,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
            )
            Spacer(Modifier.width(4.dp))
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = MiuixIcons.Regular.ExpandLess,
                    contentDescription = null,
                    tint = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                    modifier = Modifier.size(12.dp),
                )
                Icon(
                    imageVector = MiuixIcons.Regular.ExpandMore,
                    contentDescription = null,
                    tint = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                    modifier = Modifier.size(12.dp),
                )
            }
        }

        OverlayListPopup(
            show = show,
            alignment = PopupPositionProvider.Align.End,
            onDismissRequest = { show = false },
            enableWindowDim = false,
            popupPositionProvider = DropdownBelowRight,
        ) {
            Column(
                Modifier
                    .width(200.dp)
                    .shadow(
                        18.dp, panelShape, clip = false,
                        ambientColor = Color.Black.copy(alpha = 0.10f),
                        spotColor = Color.Black.copy(alpha = 0.16f),
                    )
                    .background(
                        if (isLight) Color(0xFFFAFAFA).copy(alpha = 0.26f)
                        else Color(0xFF242424).copy(alpha = 0.30f),
                        panelShape,
                    )
                    .demuGlassLive(
                        backdrop = DemuGlassBackdrop.current,
                        shape = DemuGlassShape.Rounded(25.dp),
                        blurRadius = 26.dp,
                        tint = if (isLight) Color.White else Color.Black,
                        tintAlpha = if (isLight) 0.10f else 0.16f,
                    )
                    .border(
                        1.dp,
                        Color.White.copy(alpha = if (isLight) 0.75f else 0.22f),
                        panelShape,
                    )
                    .background(
                        Brush.verticalGradient(
                            0f to Color.White.copy(alpha = if (isLight) 0.12f else 0.06f),
                            0.45f to Color.Transparent,
                        ),
                        panelShape,
                    )
                    .clip(panelShape)
                    .padding(vertical = 8.dp),
            ) {
                options.forEachIndexed { i, label ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)
                            .clip(rowShape)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                onSelectedIndexChange(i)
                                show = false
                            }
                            .padding(horizontal = 14.dp, vertical = 10.5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            label,
                            fontSize = 15.6.sp,
                            fontWeight = if (i == selectedIndex) FontWeight.Medium else FontWeight.Normal,
                            color = if (i == selectedIndex) MiuixTheme.colorScheme.primary
                            else if (isLight) Color(0xFF1A1A1A) else Color(0xFFE8E4DE),
                            modifier = Modifier.weight(1f),
                        )
                        if (i == selectedIndex) {
                            Icon(
                                imageVector = MiuixIcons.Regular.Ok,
                                contentDescription = null,
                                tint = MiuixTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}
