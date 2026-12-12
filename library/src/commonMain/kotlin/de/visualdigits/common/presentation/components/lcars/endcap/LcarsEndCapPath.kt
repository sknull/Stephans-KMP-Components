package de.visualdigits.common.presentation.components.lcars.endcap

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Path
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition
import kotlin.math.min

fun lcarsEndCapPath(
    capSize: Float,
    width: Float,
    height: Float
): Path {
    val radius = capSize / 2.0f

    val path = Path().apply {
        moveTo(radius, radius)
        arcTo(
            rect = Rect(0f, 0f, 2 * radius, 2 * radius),
            startAngleDegrees = 90f,
            sweepAngleDegrees = 180f,
            forceMoveTo = false
        )
        lineTo(width, 0f)
        lineTo(width, height)
        lineTo(radius, height)

        close()
    }

    return path
}

