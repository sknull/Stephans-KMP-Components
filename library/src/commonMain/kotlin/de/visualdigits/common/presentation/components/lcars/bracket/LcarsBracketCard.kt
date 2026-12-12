package de.visualdigits.common.presentation.components.lcars.bracket

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_LIGHT
import de.visualdigits.common.presentation.components.util.conditional

@Composable
fun LcarsBracketCard(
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

    color: Color = LCARS_GREY_LIGHT,

    isHoveredParent: Boolean = false,

    onAction: (() -> Unit)? = null,
    contentModifier: Modifier = Modifier,
    content: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    Box(
        modifier = modifier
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
    ) {
        if (content != null) {
            Box(
                modifier = contentModifier
                    .fillMaxWidth()
            ) {
                content()
            }
        }

        Row(
            modifier = Modifier
                .matchParentSize()
        ) {
            LcarsBracket(
                modifier = Modifier
                    .width(radius1X * 2)
                    .fillMaxHeight(),
                radius1X = radius1X,
                radius1Y = radius1Y,
                radius2X = radius2X,
                radius2Y = radius2Y,
                arcOffsetX = arcOffsetX,
                arcOffsetY = arcOffsetY,
                color = color,
                position = HorizontalPosition.LEFT,
                isHoveredParent = isHovered ||isHoveredParent,
                onAction = onAction
            )

            Spacer(Modifier.weight(1f))

            LcarsBracket(
                modifier = Modifier
                    .width(radius1X * 2)
                    .fillMaxHeight(),
                radius1X = radius1X,
                radius1Y = 20.dp,
                radius2X = 10.dp,
                radius2Y = 10.dp,
                arcOffsetX = 20.dp,
                arcOffsetY = 30.dp,
                position = HorizontalPosition.RIGHT,
                isHoveredParent = isHovered ||isHoveredParent,
                onAction = onAction
            )
        }
    }
}
