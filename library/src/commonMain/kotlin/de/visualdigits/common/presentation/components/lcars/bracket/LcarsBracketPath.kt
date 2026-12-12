package de.visualdigits.common.presentation.components.lcars.bracket

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Path

fun lcarsBracketPath(
    radius1Y: Float,
    radius1X: Float,
    width: Float,
    arcOffsetY: Float,
    arcOffsetX: Float,
    radius2X: Float,
    radius2Y: Float,
    height: Float
): Path {
    val path = Path().apply {
        moveTo(0f, radius1Y)
        arcTo(
            rect = Rect(0f, 0f, 2 * radius1X, 2 * radius1Y),
            startAngleDegrees = 180f,
            sweepAngleDegrees = 90f,
            forceMoveTo = false
        )
        lineTo(width, 0f)
        lineTo(width, arcOffsetY)
        lineTo(arcOffsetX + radius2X, arcOffsetY)
        arcTo(
            rect = Rect(arcOffsetX, arcOffsetY, arcOffsetX + 2 * radius2X, arcOffsetY + 2 * radius2Y),
            startAngleDegrees = 270f,
            sweepAngleDegrees = -90f,
            forceMoveTo = false
        )
        lineTo(arcOffsetX, height - arcOffsetY - 2 * radius2Y)
        arcTo(
            rect = Rect(arcOffsetX, height - arcOffsetY - radius2Y, arcOffsetX + 2 * radius2X, height - arcOffsetY),
            startAngleDegrees = 180f,
            sweepAngleDegrees = -90f,
            forceMoveTo = false
        )
        lineTo(width, height - arcOffsetY)
        lineTo(width, height)
        lineTo(radius1X, height)
        arcTo(
            rect = Rect(0f, height - 2 * radius1Y, 2 * radius1X, height),
            startAngleDegrees = 90f,
            sweepAngleDegrees = 90f,
            forceMoveTo = false
        )
        lineTo(0f, radius1Y)

        close()
    }

    return path
}

