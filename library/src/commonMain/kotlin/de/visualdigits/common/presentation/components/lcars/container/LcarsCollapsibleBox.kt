package de.visualdigits.common.presentation.components.lcars.container

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import de.visualdigits.common.domain.model.lcars.elbow.ElbowDirection
import de.visualdigits.common.domain.model.lcars.elbow.ElbowLabelPosition
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_LIGHT
import de.visualdigits.common.presentation.components.lcars.button.LcarsButton
import de.visualdigits.common.presentation.components.lcars.elbow.LcarsElbow

@Composable
fun LcarsCollapsibleBox(
    modifier: Modifier = Modifier,
    modifierCollapsed: Modifier = modifier,
    color: Color = LCARS_GREY_LIGHT,

    label: @Composable (Color, Boolean, Boolean) -> Unit,
    labelColor: Color,

    isExpanded: Boolean,
    onStateChange: (Boolean) -> Unit,

    contentModifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    if (isExpanded) {
        LcarsElbow(
            modifier = modifier
                .fillMaxWidth(),
            radius1X = 15.dp,
            radius1Y = 15.dp,
            radius2X = 10.dp,
            radius2Y = 10.dp,
            arcOffsetX = 10.dp,
            arcOffsetY = 30.dp,
            elbowDirection = ElbowDirection.TOP_LEFT,
            outerCap = true,
            label = { labelColor, isHovered -> label(labelColor, isHovered, isExpanded) },
            labelPosition = ElbowLabelPosition.HORIZONTAL_BOTTOM,
            isHoveredParent = isHovered,
            onAction = { onStateChange(false) },
            contentModifier = contentModifier,
            content = content
        )
    } else {
        LcarsButton(
            modifier = modifierCollapsed
                .fillMaxWidth(),
            color = color,
            label = { labelColor, isHovered -> label(labelColor, isHovered, isExpanded) },
            labelAlignment = Alignment.BottomEnd,
            labelColor = labelColor,
            isHoveredParent = isHovered,
            onAction = { onStateChange(true) }
        )
    }
}
