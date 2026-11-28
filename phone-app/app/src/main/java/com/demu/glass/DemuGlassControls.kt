package com.demu.glass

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** 圆形玻璃按钮：返回键、更多按钮、悬浮操作都用它。 */
@Composable
fun DemuGlassIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 42.dp,
    style: DemuGlassStyle = DemuGlassStyle(edge = 4.dp, depth = 5.dp, tintAlpha = 0.12f, rim = 1.1f),
    backdrop: DemuGlassBackdrop? = rememberDemuGlassBackdrop(style.sourceWidth),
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
    backdrop: DemuGlassBackdrop? = rememberDemuGlassBackdrop(style.sourceWidth),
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
