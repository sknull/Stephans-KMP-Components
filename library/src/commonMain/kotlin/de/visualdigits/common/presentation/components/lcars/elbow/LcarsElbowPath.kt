package de.visualdigits.common.presentation.components.lcars.elbow

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Path

fun lcarsElbowPath(
    radius1Y: Float,
    radius1X: Float,
    width: Float,
    arcOffsetY: Float,
    arcOffsetX: Float,
    radius2X: Float,
    radius2Y: Float,
    height: Float,
    outerCap: Boolean
): Path {
    return Path().apply {
        moveTo(0f, radius1Y)
        arcTo(
            rect = Rect(0f, 0f, 2 * radius1X, 2 * radius1Y),
            startAngleDegrees = 180f,
            sweepAngleDegrees = 90f,
            forceMoveTo = false
        )
        if (outerCap) {
            lineTo(width - arcOffsetY, 0f)
        } else {
            lineTo(width, 0f)
        }
        if (outerCap) {
            arcTo(
                rect = Rect(width - arcOffsetY, 0f, width, arcOffsetY),
                startAngleDegrees = -90f,
                sweepAngleDegrees = 180f,
                forceMoveTo = false
            )
        } else {
            lineTo(width, arcOffsetY)
        }
        lineTo(arcOffsetX + radius2X, arcOffsetY)
        arcTo(
            rect = Rect(arcOffsetX, arcOffsetY, arcOffsetX + 2 * radius2X, arcOffsetY + 2 * radius2Y),
            startAngleDegrees = 270f,
            sweepAngleDegrees = -90f,
            forceMoveTo = false
        )
        lineTo(arcOffsetX, height)
        lineTo(0f, height)

        close()
    }
}

