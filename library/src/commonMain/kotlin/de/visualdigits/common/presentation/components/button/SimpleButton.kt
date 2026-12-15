package de.visualdigits.common.presentation.components.button

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign

@Composable
fun SimpleButton(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.surface,
    colorHovered: Color = color,
    label: String? = null,
    labelColor: Color = MaterialTheme.colorScheme.onSurface,
    labelStyle: TextStyle = MaterialTheme.typography.labelSmall,
    labelAlign: TextAlign = TextAlign.Center,
    labelColorHovered: Color = labelColor,
    leadingIcon: Painter? = null,
    leadingIconTint: Color = MaterialTheme.colorScheme.surface,
    leadingIconTintHovered: Color = leadingIconTint,
    onAction: (() -> Unit),
) {
    SimpleButton(
        modifier = modifier,
        color = color,
        colorHovered = colorHovered,
        label = { isHovered ->
            Row(
                modifier = Modifier,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (leadingIcon != null) {
                    Icon(
                        painter = leadingIcon,
                        contentDescription = null,
                        tint = if (isHovered) leadingIconTintHovered else leadingIconTint,
                    )
                }
                if (label != null) {
                    Text(
                        text = label,
                        style = labelStyle,
                        textAlign = labelAlign,
                        color = if (isHovered) labelColorHovered else labelColor
                    )
                }
            }
        },
        onAction = onAction
    )
}

@Composable
fun SimpleButton(
    modifier: Modifier = Modifier,
    label: @Composable (Boolean) -> Unit,
    color: Color = MaterialTheme.colorScheme.surface,
    colorHovered: Color = color,
    onAction: (() -> Unit),
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    Box(
        modifier = modifier
            .background(if (isHovered) colorHovered else color)
            .hoverable(interactionSource = interactionSource)
            .pointerHoverIcon(PointerIcon.Hand)
            .clickable(
                enabled = true,
                interactionSource = interactionSource,
                indication = null,
                onClick = onAction
            ),
        contentAlignment = Alignment.Center
    ) {
        label(isHovered)
    }
}
