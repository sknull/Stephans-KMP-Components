package de.visualdigits.common.presentation.components.lcars.elbow

import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.unit.Dp
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition
import de.visualdigits.common.domain.model.lcars.common.VerticalPosition
import de.visualdigits.common.domain.model.lcars.elbow.ElbowLabelPosition
import de.visualdigits.common.presentation.components.lcars.common.LcarsLabel
import de.visualdigits.common.presentation.components.util.conditional

@Composable
fun ColumnScope.BodyRow(
    modifier: Modifier,
    isHovered: Boolean,
    arcOffsetX: Dp,
    labelPosition: ElbowLabelPosition,
    label: (@Composable (Color, Boolean) -> Unit)? = null,
    labelPadding: Dp,
    labelColor: Color,
    flipX: Boolean,
    flipY: Boolean,
    showVertical: Boolean,
    onAction: (() -> Unit)? = null,
    interactionSource: MutableInteractionSource,
    contentHoverable: Boolean = false,
    content: (@Composable () -> Unit)?
) {
    val expandLabel = label != null && (labelPosition.isVertical || flipY)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .conditional(expandLabel) { weight(1f) }
    ) {
        val verticalBar = @Composable {
            val labelModifier = Modifier
                .width(arcOffsetX)
                .conditional(expandLabel) { fillMaxHeight() }
            if (showVertical && label != null) {
                val inner = labelPosition == ElbowLabelPosition.VERTICAL_INNER
                val horizontalPosition = if (inner != flipX) HorizontalPosition.RIGHT else HorizontalPosition.LEFT
                val verticalPosition = if (flipY) VerticalPosition.TOP else VerticalPosition.BOTTOM
                LcarsLabel(labelModifier, isHovered, label, labelPadding, labelColor, horizontalPosition, verticalPosition)
            } else Spacer(labelModifier)
        }
        val contentBox = @Composable {
            Box(
                modifier = Modifier
                    .conditional(flipX || flipY) { weight(1f) }
                    .conditional(onAction != null && contentHoverable) {
                        hoverable(interactionSource = interactionSource)
                            .pointerHoverIcon(PointerIcon.Hand)
                            .clickable(
                                enabled = true,
                                interactionSource = interactionSource,
                                indication = null,
                                onClick = onAction!!
                            )
                    }

            ) { content?.invoke() }
        }
        if (flipX) {
            contentBox()
            verticalBar()
        } else {
            verticalBar()
            contentBox()
        }
    }
}
