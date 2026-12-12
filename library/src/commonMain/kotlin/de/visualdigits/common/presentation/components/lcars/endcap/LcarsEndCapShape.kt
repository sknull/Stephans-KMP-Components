package de.visualdigits.common.presentation.components.lcars.endcap

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition

data class LcarsEndCapShape(
    val position: HorizontalPosition,
    val capSize: Dp
) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val path = with(density) {
            lcarsEndCapPath(
                capSize = capSize.toPx(),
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
