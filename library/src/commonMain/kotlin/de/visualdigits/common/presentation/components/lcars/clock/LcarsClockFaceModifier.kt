package de.visualdigits.common.presentation.components.lcars.clock

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import de.visualdigits.common.domain.model.common.KmpOffsetDateTime
import de.visualdigits.common.presentation.components.lcars.LCARS_FIRE_RED
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_DARK
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_LIGHT
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_MEDIUM
import kotlin.math.sqrt

fun Modifier.lcarsClockFaceModifier(
    currentDateTime: KmpOffsetDateTime,
    textMeasurer: TextMeasurer,
    showSeconds: Boolean = true,
    showDate: Boolean = true,
    showYear: Boolean = true,
    fontFamily: FontFamily
): Modifier {
    val patternWithSeconds = "HH:mm:ss"
    val patternWithoutSeconds = "HH:mm"
    val patternDate = "dd.MM."
    val patternDateWithYear = "dd.MM.yyyy"

    val currentTimeString = if (showSeconds) {
        currentDateTime.format(patternWithSeconds)
    } else {
        currentDateTime.format(patternWithoutSeconds)
    }
    val currentDateString = if (showYear) {
        currentDateTime.format(patternDateWithYear)
    } else {
        currentDateTime.format(patternDate)
    }

    // probe dpi
    val testFontSizeTime = 100f
    val testResultTime = textMeasurer.measure(
        text = if (showSeconds) "88:88:88" else "88:88",
        style = TextStyle(
            fontSize = testFontSizeTime.sp,
            fontFamily = fontFamily
        )
    )

    val testFontSizeDate = 100f
    val testResultDate = textMeasurer.measure(
        text = if (showYear) "88.88.8888" else "88:88",
        style = TextStyle(
            fontSize = testFontSizeTime.sp,
            fontFamily = fontFamily
        )
    )

    return drawWithCache {
        val availableWidth = size.width * 0.40f
        val scaleFactorTime = availableWidth / testResultTime.size.width
        val finalFontSizeTime = (testFontSizeTime * scaleFactorTime * 0.9f).sp
        val layoutResultTime = textMeasurer.measure(
            text = currentTimeString,
            maxLines = 1,
            style = TextStyle(
                fontFamily = fontFamily,
                fontSize = finalFontSizeTime
            )
        )
        val heightTime = layoutResultTime.size.height

        val scaleFactorDate = availableWidth / testResultDate.size.width
        val finalFontSizeDate = (testFontSizeDate * scaleFactorDate * 0.9f).sp
        val layoutResultDate = textMeasurer.measure(
            text = currentDateString,
            maxLines = 1,
            style = TextStyle(
                fontFamily = fontFamily,
                fontSize = finalFontSizeDate
            )
        )
        val heightDate = layoutResultDate.size.height

        onDrawWithContent {
            drawSegments(
                n = 12,
                active = currentDateTime.hour % 12,
                sizeOuter = size.width,
                sizeInner = size.width * 0.75f,
                cornerRadius = 12f,
                color = LCARS_GREY_LIGHT,
                colorActive = LCARS_FIRE_RED,
                offset = 0f
            )
            drawSegments(
                n = 60,
                active = currentDateTime.minute,
                sizeOuter = size.width * 0.72f,
                sizeInner = size.width * 0.6f,
                cornerRadius = 8f,
                color = LCARS_GREY_MEDIUM,
                colorActive = LCARS_FIRE_RED,
                offset = size.width * 0.14f
            )
            if (showSeconds) {
                drawSegments(
                    n = 60,
                    active = currentDateTime.second,
                    sizeOuter = size.width * 0.57f,
                    sizeInner = size.width * 0.45f,
                    cornerRadius = 4f,
                    color = LCARS_GREY_DARK,
                    colorActive = LCARS_FIRE_RED,
                    offset = size.width * 0.215f
                )
            }

            drawText(
                textLayoutResult = layoutResultTime,
                topLeft = Offset(
                    x = (size.width / 2f - layoutResultTime.size.width / 2.0).toFloat(),
                    y = size.width / 2f - (if (showDate) heightTime.toFloat() else heightTime / 2f)
                ),
                color = LCARS_GREY_LIGHT
            )

            if (showDate) {
                drawText(
                    textLayoutResult = layoutResultDate,
                    topLeft = Offset(
                        x = (size.width / 2f - layoutResultDate.size.width / 2.0).toFloat(),
                        y = size.width / 2f
                    ),
                    color = LCARS_GREY_MEDIUM
                )
            }
        }
    }
}

private fun DrawScope.drawSegments(
    n: Int,
    active: Int,
    sizeOuter: Float,
    sizeInner: Float,
    cornerRadius: Float,
    color: Color,
    colorActive: Color,
    offset: Float,
) {
    val step = 360f / n
    var angle = 0f
    val radius = sqrt(2f * sizeOuter * sizeOuter) / 2f
    withTransform({
        translate(offset, offset)
    }) {
        clipPath(ringPath(
            sizeOuter = sizeOuter,
            cornerRadiusOuter = cornerRadius,
            sizeInner = sizeInner,
            cornerRadiusInner = cornerRadius
        )) {
            (0 until n).forEach { i ->
                drawPath(
                    path = segmentPath(
                        radius = radius,
                        offset = sizeOuter / 2f,
                        angle1 = angle - step / 2f + 0.5f,
                        angle2 = angle + step / 2f - 0.5f
                    ),
//                    color = if (i == 0) Color.White else color
                    color = if (i == active) colorActive else color
                )
                angle += step
            }
        }
    }
}
