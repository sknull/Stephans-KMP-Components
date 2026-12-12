package de.visualdigits.common.presentation.components.lcars.clock

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.rememberTextMeasurer
import de.visualdigits.common.domain.model.common.KmpOffsetDateTime
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Instant

@Composable
fun LcarsClockFace(
    modifier: Modifier = Modifier,
    fontFamily: FontFamily,
    showSeconds: Boolean = true,
    showDate: Boolean = true,
    showYear: Boolean = true
) {
    var currentTime by remember { mutableLongStateOf(System.currentTimeMillis()) }

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = System.currentTimeMillis()
            val millisUntilNextChange = 1000L - System.currentTimeMillis() % 1000L
            delay(millisUntilNextChange.milliseconds)
        }
    }

    val currentDateTime = KmpOffsetDateTime(
        Instant.fromEpochMilliseconds(currentTime), KmpOffsetDateTime.OFFSET_SYSTEM_DEFAULT
    )

    val textMeasurer = rememberTextMeasurer()

    Box(
        modifier = modifier
            .lcarsClockFaceModifier(
                currentDateTime = currentDateTime,
                textMeasurer = textMeasurer,
                showSeconds = showSeconds,
                showDate = showDate,
                showYear = showYear,
                fontFamily = fontFamily
            )
    )
}
