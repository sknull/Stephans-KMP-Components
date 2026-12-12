package de.visualdigits.common.presentation.components.lcars.bracket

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
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition
import de.visualdigits.common.presentation.components.lcars.LCARS_FIRE_RED
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_LIGHT
import de.visualdigits.common.presentation.components.util.conditional


@Composable
fun LcarsBracket(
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

    position: HorizontalPosition = HorizontalPosition.LEFT,

    color: Color = LCARS_GREY_LIGHT,

    isHoveredParent: Boolean = false,

    onAction: (() -> Unit)? = null,
    contentModifier: Modifier = Modifier,
    content: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    val finalElbowColor = if (isHoveredParent || isHovered) LCARS_FIRE_RED else color

    val shape = remember(radius1X, radius1Y, radius2X, radius2Y, arcOffsetX, arcOffsetY, position) {
        LcarsBracketShape(
            radius1X = radius1X,
            radius1Y = radius1Y,
            radius2X = radius2X,
            radius2Y = radius2Y,
            arcOffsetX = arcOffsetX,
            arcOffsetY = arcOffsetY,
            position = position
        )
    }

    Box(
        modifier = modifier
    ) {
        if (content != null) {
            Box(
                modifier = contentModifier
                    .matchParentSize()
            ) {
                content()
            }
        }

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

    }
}
