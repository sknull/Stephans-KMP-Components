package de.visualdigits.common.presentation.components.lcars.clock

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Path
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

fun segmentPath(
    radius: Float,
    offset: Float,
    angle1: Float,
    angle2: Float
): Path {
    val ar1 = ((angle1 - 90.0) * PI / 180.0).toFloat()
    val x1 = offset + radius * cos(ar1)
    val y1 = offset + radius * sin(ar1)

    val ar2 = ((angle2 - 90.0) * PI / 180.0).toFloat()
    val x2 = offset + radius * cos(ar2)
    val y2 = offset + radius * sin(ar2)

    return Path().apply {
        moveTo(offset, offset)
        lineTo(x1, y1)
        lineTo(x2, y2)
        lineTo(offset, offset)

        close()
    }
}

fun ringPath(
    sizeOuter: Float,
    cornerRadiusOuter: Float,
    sizeInner: Float,
    cornerRadiusInner: Float
): Path {
    return Path().apply {
        addRoundRect(
            RoundRect(
                rect = Rect(
                    topLeft = Offset(0f, 0f),
                    bottomRight = Offset(sizeOuter, sizeOuter)
                ),
                cornerRadius = CornerRadius(cornerRadiusOuter)
            ),
            direction = Path.Direction.Clockwise
        )
        addRoundRect(
            RoundRect(
                rect = Rect(
                    topLeft = Offset(sizeOuter / 2f - sizeInner / 2f, sizeOuter / 2f - sizeInner / 2f),
                    bottomRight = Offset(sizeOuter / 2f + sizeInner / 2f, sizeOuter / 2f + sizeInner / 2f)
                ),
                cornerRadius = CornerRadius(cornerRadiusInner)
            ),
            direction = Path.Direction.CounterClockwise
        )
    }
}
