package de.visualdigits.common.domain.model.form

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import org.jetbrains.compose.resources.DrawableResource

data class FormFieldResources(
    val fieldHeight: Dp = Dp.Unspecified,
    val textStyle: TextStyle,
    val iconTint: Color,
    val iconTintHovered: Color = iconTint,
    val shape: Shape,
    val focusedBorderColor: Color,
    val unfocusedBorderColor: Color,
    val focusedContainerColor: Color,
    val unfocusedContainerColor: Color,
    val focusedGroupBoxColor: Color,
    val unfocusedGroupBoxColor: Color,
    val dropDownBackgroundColor: Color,
    val colorPaletteNoColorIcon: DrawableResource? = null,
    val visibilityIcon: Painter? = null,
)

val LocalFormFieldResources = staticCompositionLocalOf<FormFieldResources> {
    error("No FormFieldResources provided")
}
