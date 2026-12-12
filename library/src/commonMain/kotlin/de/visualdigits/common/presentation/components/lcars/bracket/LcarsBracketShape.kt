package de.visualdigits.common.presentation.components.lcars.bracket

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition
import de.visualdigits.common.domain.model.lcars.elbow.ElbowDirection
import de.visualdigits.common.presentation.components.lcars.elbow.lcarsElbowPath

data class LcarsBracketShape(
    val radius1X: Dp,
    val radius1Y: Dp,
    val radius2X: Dp,
    val radius2Y: Dp,
    val arcOffsetX: Dp,
    val arcOffsetY: Dp,
    val position: HorizontalPosition
) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val path = with(density) {
            lcarsBracketPath(
                radius1X = radius1X.toPx(),
                radius1Y = radius1Y.toPx(),
                radius2X = radius2X.toPx(),
                radius2Y = radius2Y.toPx(),
                arcOffsetX = arcOffsetX.toPx(),
                arcOffsetY = arcOffsetY.toPx(),
                width = size.width,
                height = size.height
            )
        }
        val flipX = position == HorizontalPosition.RIGHT
        path.transform(Matrix().apply {
            translate(if (flipX) size.width else 0f, 0f)
            scale(if (flipX) -1f else 1f, 1f)
        })

        return Outline.Generic(path)
    }
}
