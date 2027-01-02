package com.schedule.demu

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demu.glass.DemuGlassBackdrop
import com.demu.glass.DemuGlassShape
import com.demu.glass.demuGlassLive
import com.haooz.nexioui.basiccomponent.BasicComponent
import com.haooz.nexioui.dropdown.DropdownArrowEndAction
import com.haooz.nexioui.theme.NexioTheme
import com.haooz.softglass.shape.ContinuousRoundedRectangle
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.PopupPositionProvider
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.Ok
import top.yukonga.miuix.kmp.overlay.OverlayListPopup
import top.yukonga.miuix.kmp.theme.MiuixTheme

/** 弹层贴住触发行右端；下方放不下就翻到上方 */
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
        val x = (anchorBounds.right - popupContentSize.width)
            .coerceIn(0, (windowSize.width - popupContentSize.width).coerceAtLeast(0))
        val below = anchorBounds.bottom + gap
        val y = if (below + popupContentSize.height <= windowSize.height) below
        else (anchorBounds.top - gap - popupContentSize.height).coerceAtLeast(0)
        return IntOffset(x, y)
    }

    override fun getMargins(): androidx.compose.foundation.layout.PaddingValues =
        androidx.compose.foundation.layout.PaddingValues(0.dp)
}

/**
 * 下拉选择行：
 * 行由 NexioUI（Apache-2.0）的 BasicComponent + DropdownArrowEndAction 渲染（与参考项目同源）；
 * 弹层用课程表「更多」菜单那套 SoftGlass 玻璃面板。
 * 不用 NexioUI 的 OverlayDropdownPopup，是因为它要挂在它自己的 root scaffold 宿主上，
 * 我们这个页面没有那个宿主，点了会没反应。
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
    val isDark = MiuixTheme.colorScheme.surface.luminance() < 0.5f
    val isLight = !isDark
    val currentLabel = options.getOrNull(selectedIndex) ?: ""
    val panelShape = remember { ContinuousRoundedRectangle(25.dp) }
    val rowShape = remember { ContinuousRoundedRectangle(17.dp) }

    Box {
        NexioTheme(isDark = isDark) {
            BasicComponent(
                title = title,
                summary = summary,
                onClick = { show = true },
                endActions = {
                    Text(
                        currentLabel,
                        fontSize = 14.2.sp,
                        maxLines = 1,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                        modifier = Modifier.padding(end = 8.dp),
                    )
                    DropdownArrowEndAction(
                        actionColor = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                    )
                },
            )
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
                    .border(1.dp, Color.White.copy(alpha = if (isLight) 0.75f else 0.22f), panelShape)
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
                                indication = null,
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
                                imageVector = rememberMiuixIcon(MiuixIcons.Symbol.Regular).Ok,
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
