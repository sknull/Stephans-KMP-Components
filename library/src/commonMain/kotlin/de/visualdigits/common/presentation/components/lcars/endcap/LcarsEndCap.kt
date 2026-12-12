package de.visualdigits.common.presentation.components.lcars.endcap

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_LIGHT


@Composable
fun LcarsEndCap(
    modifier: Modifier,
    capSize: Dp,
    color: Color = LCARS_GREY_LIGHT,
    position: HorizontalPosition
) {
    val shape = remember(position, capSize) {
        LcarsEndCapShape(position, capSize)
    }

    Box(
        modifier = modifier
            .clip(shape)
            .background(color)
    )
}
