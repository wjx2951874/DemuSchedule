package com.schedule.demu

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demu.glass.DemuGlassBackdrop
import com.haooz.nexioui.basiccomponent.BasicComponent
import com.haooz.nexioui.dropdown.DropdownArrowEndAction
import com.haooz.nexioui.dropdown.DropdownDefaults
import com.haooz.nexioui.dropdown.DropdownEntry
import com.haooz.nexioui.dropdown.DropdownItem
import com.haooz.nexioui.dropdown.OverlayDropdownPopup
import com.haooz.nexioui.theme.NexioTheme
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 下拉选择行：直接复用参考项目的控件库（NexioUI，Apache-2.0）。
 * 行是 NexioUI 的 BasicComponent（Miuix BasicComponent 的同源实现），
 * 右侧是「选中文字 + 上下箭头（DropdownArrowEndAction）」，
 * 弹层是 NexioUI 的 OverlayDropdownPopup，把页面采样层 liquidGlassBackdrop 交进去，
 * 所以面板是真采样玻璃，且带收起态尺寸形变 + 跟手滑选。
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
    var triggerSize by remember { mutableStateOf(IntSize.Zero) }
    val isDark = MiuixTheme.colorScheme.surface.luminance() < 0.5f
    val currentLabel = options.getOrNull(selectedIndex) ?: ""

    val entry = DropdownEntry(
        items = options.mapIndexed { i, label ->
            DropdownItem(
                text = label,
                selected = i == selectedIndex,
                onClick = {
                    onSelectedIndexChange(i)
                    show = false
                },
            )
        }
    )

    NexioTheme(isDark = isDark) {
        BasicComponent(
            title = title,
            summary = summary,
            onClick = { show = !show },
            endActions = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.onSizeChanged { triggerSize = it },
                ) {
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
                }
                OverlayDropdownPopup(
                    entries = listOf(entry),
                    show = show,
                    onDismiss = { show = false },
                    onDismissFinished = {},
                    maxHeight = null,
                    dropdownColors = DropdownDefaults.dropdownColors(
                        containerColor = Color.Transparent,
                        selectedContainerColor = Color.Transparent,
                    ),
                    renderInRootScaffold = false,
                    collapseOnSelection = true,
                    liquidGlassBackdrop = DemuGlassBackdrop.current,
                    collapseSize = triggerSize,
                    collapseExtra = DpSize(14.dp, 10.dp),
                )
            },
        )
    }
}
