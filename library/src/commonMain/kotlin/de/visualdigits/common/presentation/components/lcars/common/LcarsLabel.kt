package de.visualdigits.common.presentation.components.lcars.common

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition
import de.visualdigits.common.domain.model.lcars.common.VerticalPosition

@Composable
fun LcarsLabel(
    modifier: Modifier,
    isHovered: Boolean,
    label: (@Composable (Color, Boolean) -> Unit),
    labelPadding: Dp,
    labelColor: Color,
    horizontalPosition: HorizontalPosition,
    verticalPosition: VerticalPosition
) {
    val hBias = when (horizontalPosition) {
        HorizontalPosition.LEFT -> -1f
        HorizontalPosition.RIGHT -> 1f
    }
    val vBias = when (verticalPosition) {
        VerticalPosition.TOP -> -1f
        VerticalPosition.BOTTOM -> 1f
    }

    Box(
        modifier = modifier
            .padding(labelPadding),
        contentAlignment = BiasAlignment(hBias, vBias
        )
    ) {
        label(labelColor, isHovered)
    }
}

@Composable
fun LcarsLabel(
    modifier: Modifier,
    label: String,
    labelPadding: Dp,
    labelColor: Color,
    labelStyle: TextStyle,
    horizontalPosition: HorizontalPosition,
    verticalPosition: VerticalPosition
) {
    val hBias = when (horizontalPosition) {
        HorizontalPosition.LEFT -> -1f
        HorizontalPosition.RIGHT -> 1f
    }
    val vBias = when (verticalPosition) {
        VerticalPosition.TOP -> -1f
        VerticalPosition.BOTTOM -> 1f
    }

    Box(modifier = modifier, contentAlignment = BiasAlignment(hBias, vBias)) {
        Text(label.uppercase(), Modifier.padding(labelPadding), labelColor, style = labelStyle)
    }
}
