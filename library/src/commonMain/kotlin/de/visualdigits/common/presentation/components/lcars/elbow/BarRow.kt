package de.visualdigits.common.presentation.components.lcars.elbow

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition
import de.visualdigits.common.domain.model.lcars.common.VerticalPosition
import de.visualdigits.common.domain.model.lcars.elbow.ElbowLabelPosition
import de.visualdigits.common.presentation.components.lcars.common.LcarsLabel

@Composable
fun BarRow(
    isHovered: Boolean,
    arcOffsetX: Dp,
    arcOffsetY: Dp,
    labelPosition: ElbowLabelPosition,
    outerCap: Boolean = false,
    label: (@Composable (Color, Boolean) -> Unit)? = null,
    labelPadding: Dp,
    labelColor: Color,
    flipX: Boolean,
    showHorizontal: Boolean
) {
    Row(Modifier.fillMaxWidth().height(arcOffsetY)) {
        if (!flipX) Spacer(Modifier.width(arcOffsetX))
        val labelModifier = Modifier.weight(1f).fillMaxHeight()
        if (showHorizontal && label != null) {
            val horizontalPosition = if (flipX) HorizontalPosition.LEFT else HorizontalPosition.RIGHT
            val verticalPosition = if (labelPosition == ElbowLabelPosition.HORIZONTAL_TOP) VerticalPosition.TOP else VerticalPosition.BOTTOM
            val paddingCap = if (outerCap) arcOffsetY / 2f else 0.dp
            LcarsLabel(
                modifier = labelModifier.padding(
                    start = if (flipX) paddingCap else 0.dp,
                    end = if (flipX) 0.dp else paddingCap
                ),
                isHovered = isHovered,
                label = label,
                labelPadding = labelPadding,
                labelColor = labelColor,
                horizontalPosition = horizontalPosition,
                verticalPosition = verticalPosition
            )
        } else Spacer(labelModifier)
        if (flipX) Spacer(Modifier.width(arcOffsetX))
    }
}
