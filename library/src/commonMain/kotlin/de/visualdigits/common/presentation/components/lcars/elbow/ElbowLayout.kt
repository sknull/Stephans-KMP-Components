package de.visualdigits.common.presentation.components.lcars.elbow

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import de.visualdigits.common.domain.model.lcars.elbow.ElbowDirection
import de.visualdigits.common.domain.model.lcars.elbow.ElbowLabelPosition


@Composable
fun ElbowLayout(
    modifier: Modifier,
    direction: ElbowDirection,
    arcOffsetX: Dp,
    arcOffsetY: Dp,
    outerCap: Boolean = false,
    labelPosition: ElbowLabelPosition,
    label: (@Composable (Color, Boolean) -> Unit)? = null,
    labelPadding: Dp,
    labelColor: Color,
    onAction: (() -> Unit)? = null,
    interactionSource: MutableInteractionSource,
    isHovered: Boolean,
    contentHoverable: Boolean = false,
    content: (@Composable () -> Unit)?
) {
    val flipX = direction.isRight
    val flipY = direction.isBottom
    val showHorizontal = labelPosition.isHorizontal
    val showVertical = labelPosition.isVertical

    Column(Modifier.fillMaxWidth()) {
        if (flipY) { 
            BodyRow(
                modifier = modifier,
                isHovered = isHovered,
                arcOffsetX = arcOffsetX,
                labelPosition = labelPosition,
                label = label,
                labelPadding = labelPadding,
                labelColor = labelColor,
                flipX = flipX,
                flipY = true,
                showVertical = showVertical,
                onAction = onAction,
                interactionSource = interactionSource,
                contentHoverable = contentHoverable,
                content = content
            )
            BarRow(
                isHovered = isHovered,
                arcOffsetX = arcOffsetX,
                arcOffsetY = arcOffsetY,
                labelPosition = labelPosition,
                outerCap = outerCap,
                label = label,
                labelPadding = labelPadding,
                labelColor = labelColor,
                flipX = flipX,
                showHorizontal = showHorizontal
            ) 
        }
        else { 
            BarRow(
                isHovered = isHovered,
                arcOffsetX = arcOffsetX,
                arcOffsetY = arcOffsetY,
                labelPosition = labelPosition,
                outerCap = outerCap,
                label = label,
                labelPadding = labelPadding,
                labelColor = labelColor,
                flipX = flipX,
                showHorizontal = showHorizontal
            )
            BodyRow(
                modifier = modifier,
                isHovered = isHovered,
                arcOffsetX = arcOffsetX,
                labelPosition = labelPosition,
                label = label,
                labelPadding = labelPadding,
                labelColor = labelColor,
                flipX = flipX,
                flipY = false,
                showVertical = showVertical,
                onAction = onAction,
                interactionSource = interactionSource,
                contentHoverable = contentHoverable,
                content = content
            )
        }
    }
}
