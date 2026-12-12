package de.visualdigits.common.presentation.components.lcars.titlebar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition
import de.visualdigits.common.presentation.components.lcars.endcap.LcarsEndCap

@Composable
fun LcarsTitleBar(
    capColor: Color,
    label: String,
    labelColor: Color,
    labelPosition: HorizontalPosition
) {
    Row(
        modifier = Modifier
            .height(30.dp),
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        LcarsEndCap(
            modifier = Modifier
                .width(30.dp)
                .fillMaxHeight(),
            color = capColor,
            capSize = 30.dp,
            position = HorizontalPosition.LEFT
        )

        when (labelPosition) {
            HorizontalPosition.LEFT -> {
                Text(
                    modifier = Modifier.fillMaxHeight().offset(y = (-8).dp),
                    text = label,
                    color = labelColor,
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 33.sp),
                    overflow = TextOverflow.Visible,
                    maxLines = 1,
                    softWrap = false
                )

                Box(Modifier.weight(1f).fillMaxHeight().background(capColor))
            }

            HorizontalPosition.RIGHT -> {
                Box(Modifier.weight(1f).fillMaxHeight().background(capColor))

                Text(
                    modifier = Modifier.fillMaxHeight().offset(y = (-8).dp),
                    text = label,
                    color = labelColor,
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 33.sp),
                    overflow = TextOverflow.Visible,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }

        LcarsEndCap(
            modifier = Modifier
                .width(30.dp)
                .fillMaxHeight(),
            color = capColor,
            capSize = 30.dp,
            position = HorizontalPosition.RIGHT
        )
    }
}
