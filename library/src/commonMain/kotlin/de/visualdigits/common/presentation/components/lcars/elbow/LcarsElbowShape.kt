package de.visualdigits.common.presentation.components.lcars.elbow

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import de.visualdigits.common.domain.model.lcars.elbow.ElbowDirection

data class LcarsElbowShape(
    val radius1X: Dp,
    val radius1Y: Dp,
    val radius2X: Dp,
    val radius2Y: Dp,
    val arcOffsetX: Dp,
    val arcOffsetY: Dp,
    val direction: ElbowDirection,
    val outerCap: Boolean
) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val path = with(density) {
            lcarsElbowPath(
                radius1X = radius1X.toPx(),
                radius1Y = radius1Y.toPx(),
                radius2X = radius2X.toPx(),
                radius2Y = radius2Y.toPx(),
                arcOffsetX = arcOffsetX.toPx(),
                arcOffsetY = arcOffsetY.toPx(),
                width = size.width,
                height = size.height,
                outerCap = outerCap
            )
        }
        val flipX = direction == ElbowDirection.TOP_RIGHT || direction == ElbowDirection.BOTTOM_RIGHT
        val flipY = direction == ElbowDirection.BOTTOM_LEFT || direction == ElbowDirection.BOTTOM_RIGHT
        path.transform(Matrix().apply {
            translate(if (flipX) size.width else 0f, if (flipY) size.height else 0f)
            scale(if (flipX) -1f else 1f, if (flipY) -1f else 1f)
        })

        return Outline.Generic(path)
    }
}
