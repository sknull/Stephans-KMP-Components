package de.visualdigits.common.presentation.components.lcars.button

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition
import de.visualdigits.common.domain.model.lcars.common.LocalLcarsResources
import de.visualdigits.common.presentation.components.lcars.LCARS_FIRE_RED
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_DARK
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_LIGHT
import de.visualdigits.common.presentation.components.lcars.endcap.LcarsEndCap
import de.visualdigits.common.presentation.components.util.isBottom
import de.visualdigits.common.presentation.components.util.isLeft
import de.visualdigits.common.presentation.components.util.isRight
import de.visualdigits.common.presentation.components.util.isTop

@Composable
fun LcarsButton(
    modifier: Modifier = Modifier,
    width: Dp = Dp.Unspecified,
    height: Dp = 30.dp,
    color: Color = LCARS_GREY_LIGHT,
    colorHover: Color = LCARS_FIRE_RED,
    label: String,
    labelAlignment: Alignment = Alignment.BottomStart,
    labelColor: Color = LCARS_GREY_DARK,
    labelColorHover: Color = Color.White,
    leftCap: Boolean = true,
    rightCap: Boolean = true,
    isHoveredParent: Boolean = false,
    onAction: () -> Unit,
) {
    val lcarsResources = LocalLcarsResources.current

    LcarsButton(
        modifier = modifier,
        width = width,
        height = height,
        color = color,
        colorHover = colorHover,
        label = { finalLabelColor, _ ->
            Text(
                text = label.uppercase(),
                color = finalLabelColor,
                style = lcarsResources.buttonLabelStyle,
                maxLines = 1,
                softWrap = false
            )
        },
        labelAlignment = labelAlignment,
        labelColor = labelColor,
        labelColorHover = labelColorHover,
        leftCap = leftCap,
        rightCap = rightCap,
        isHoveredParent = isHoveredParent,
        onAction = onAction,
    )
}

@Composable
fun LcarsButton(
    modifier: Modifier = Modifier,
    width: Dp = Dp.Unspecified,
    height: Dp = 30.dp,
    color: Color = LCARS_GREY_LIGHT,
    colorHover: Color = LCARS_FIRE_RED,
    label: @Composable (Color, Boolean) -> Unit,
    labelAlignment: Alignment = Alignment.BottomStart,
    labelColor: Color = LCARS_GREY_DARK,
    labelColorHover: Color = Color.White,
    leftCap: Boolean = true,
    rightCap: Boolean = true,
    isHoveredParent: Boolean = false,
    onAction: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    val finalColor = if (isHovered || isHoveredParent) colorHover else color
    val finalLabelColor = if (isHovered || isHoveredParent) labelColorHover else labelColor

    Row(
        modifier = modifier
            .width(width)
            .height(height)
            .hoverable(interactionSource = interactionSource)
            .pointerHoverIcon(PointerIcon.Hand)
            .clickable(
                enabled = true,
                interactionSource = interactionSource,
                indication = null,
                onClick = onAction
            )
    ) {
        if (leftCap) {
            LcarsEndCap(
                modifier = Modifier
                    .width(height / 2f)
                    .height(height),
                color = finalColor,
                capSize = height,
                position = HorizontalPosition.LEFT
            )
        } else Spacer(Modifier.width(height / 2f).fillMaxHeight())

        Box(
            modifier = Modifier
                .weight(1f)
                .height(height)
                .background(finalColor)
                .padding(
                    top = if (labelAlignment.isTop()) 5.dp else 0.dp,
                    bottom = if (labelAlignment.isBottom()) 5.dp else 0.dp,
                    start = if (labelAlignment.isLeft() && !leftCap) 5.dp else 0.dp,
                    end = if (labelAlignment.isRight() && !rightCap) 5.dp else 0.dp
                ),
            contentAlignment = labelAlignment
        ) {
            label(finalLabelColor, isHovered)
        }

        if (rightCap) {
            LcarsEndCap(
                modifier = Modifier
                    .width(height / 2f)
                    .height(height),
                color = finalColor,
                capSize = height,
                position = HorizontalPosition.RIGHT
            )
        } else Spacer(Modifier.width(height / 2f).fillMaxHeight())
    }
}
