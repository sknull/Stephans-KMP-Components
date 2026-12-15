package de.visualdigits.common.presentation.components.lcars.elbow

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import de.visualdigits.common.domain.model.lcars.elbow.ElbowDirection
import de.visualdigits.common.domain.model.lcars.elbow.ElbowLabelPosition
import de.visualdigits.common.presentation.components.lcars.LCARS_FIRE_RED
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_DARK
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_LIGHT
import de.visualdigits.common.presentation.components.util.conditional


@Composable
fun LcarsElbow(
    modifier: Modifier,

    // outer arc
    radius1X: Dp,
    radius1Y: Dp,

    // inner arc
    radius2X: Dp,
    radius2Y: Dp,

    // offset between outer and inner arc
    arcOffsetX: Dp,
    arcOffsetY: Dp,

    elbowDirection: ElbowDirection = ElbowDirection.TOP_LEFT,
    outerCap: Boolean = false,

    // color
    elbowColor: Color = LCARS_GREY_LIGHT,
    elbowColorHover: Color = LCARS_FIRE_RED,

    label: (@Composable (Color, Boolean) -> Unit)? = null,
    labelPosition: ElbowLabelPosition = ElbowLabelPosition.HORIZONTAL_BOTTOM,
    labelPadding: Dp = 5.dp,
    labelColor: Color = LCARS_GREY_DARK,
    labelColorHover: Color = Color.White,

    isHoveredParent: Boolean = false,

    onAction: (() -> Unit)? = null,
    contentModifier: Modifier = Modifier,
    contentHoverable: Boolean = false,
    content: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    val finalElbowColor = if (isHoveredParent || isHovered) elbowColorHover else elbowColor
    val finalLabelColor = if (isHoveredParent || isHovered) labelColorHover else labelColor

    val shape = remember(radius1X, radius1Y, radius2X, radius2Y, arcOffsetX, arcOffsetY, elbowDirection) {
        LcarsElbowShape(
            radius1X = radius1X,
            radius1Y = radius1Y,
            radius2X = radius2X,
            radius2Y = radius2Y,
            arcOffsetX = arcOffsetX,
            arcOffsetY = arcOffsetY,
            direction = elbowDirection,
            outerCap = outerCap
        )
    }

    Box(
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(
                    shape
                )
                .background(finalElbowColor)
                .conditional(onAction != null) {
                    hoverable(interactionSource = interactionSource)
                        .pointerHoverIcon(PointerIcon.Hand)
                        .clickable(
                            enabled = true,
                            interactionSource = interactionSource,
                            indication = null,
                            onClick = onAction!!
                        )
                }
        )

        ElbowLayout(
            modifier = contentModifier,
            direction = elbowDirection,
            arcOffsetX = arcOffsetX,
            arcOffsetY = arcOffsetY,
            outerCap = outerCap,
            labelPosition = labelPosition,
            label = label,
            labelPadding = labelPadding,
            labelColor = finalLabelColor,
            onAction = onAction,
            interactionSource = interactionSource,
            isHovered = isHovered,
            contentHoverable = contentHoverable,
            content = content
        )
    }
}
