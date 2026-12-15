package de.visualdigits.common.presentation.components.util

import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SwitchColors
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import de.visualdigits.common.presentation.components.lcars.LCARS_FIRE_RED
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_DARK
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_LIGHT
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_MEDIUM


@Composable
fun outlinedTextFieldColors(
    focusedBorderColor: Color,
    unfocusedBorderColor: Color,
    focusedContainerColor: Color,// = Color.Transparent,
    unfocusedContainerColor: Color// = Color.Transparent
): TextFieldColors = OutlinedTextFieldDefaults.colors(
    unfocusedBorderColor = unfocusedBorderColor,
    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
    unfocusedLabelColor = MaterialTheme.colorScheme.onSurface,

    focusedBorderColor = focusedBorderColor,
    focusedTextColor = MaterialTheme.colorScheme.onBackground,
    focusedLabelColor = focusedBorderColor,

    cursorColor = MaterialTheme.colorScheme.onSurface,
    selectionColors = TextSelectionColors(
        handleColor = MaterialTheme.colorScheme.onSurface,
        backgroundColor = MaterialTheme.colorScheme.background,
    ),
    focusedContainerColor = focusedContainerColor,
    unfocusedContainerColor = unfocusedContainerColor,
)

@Composable
fun switchBoxColors(): SwitchColors = SwitchDefaults.colors().copy(
    uncheckedTrackColor = LCARS_GREY_LIGHT,
    uncheckedThumbColor = LCARS_GREY_DARK,
    uncheckedBorderColor = LCARS_GREY_DARK,

    checkedTrackColor = LCARS_GREY_MEDIUM,
    checkedThumbColor = LCARS_FIRE_RED,
    checkedBorderColor = LCARS_FIRE_RED
)

val LocalSwitchColors = staticCompositionLocalOf<SwitchColors> {
    error("No SwitchColors provided")
}
