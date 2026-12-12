package de.visualdigits.common.domain.model.lcars.common

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle

data class LcarsResources(
    val labelStyle: TextStyle,
    val buttonLabelStyle: TextStyle
)

val LocalLcarsResources = staticCompositionLocalOf<LcarsResources> {
    error("No LcarsResources provided")
}
