package de.visualdigits.common.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierInfo
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import de.visualdigits.common.demo.buttons.ButtonDemo
import de.visualdigits.common.demo.form.FormDemo
import de.visualdigits.common.demo.misc.StudioClockDemo
import de.visualdigits.common.domain.model.lcars.common.HorizontalPosition
import de.visualdigits.common.domain.model.lcars.elbow.ElbowDirection
import de.visualdigits.common.domain.model.lcars.elbow.ElbowLabelPosition
import de.visualdigits.common.domain.model.platform.PlatformType
import de.visualdigits.common.domain.model.ui.UiText
import de.visualdigits.common.presentation.components.container.ErrorCard
import de.visualdigits.common.presentation.components.lcars.LCARS_FIRE_RED
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_DARK
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_LIGHT
import de.visualdigits.common.presentation.components.lcars.LCARS_GREY_MEDIUM
import de.visualdigits.common.presentation.components.lcars.bracket.LcarsBracket
import de.visualdigits.common.presentation.components.lcars.bracket.LcarsBracketCard
import de.visualdigits.common.presentation.components.lcars.button.LcarsButton
import de.visualdigits.common.presentation.components.lcars.clock.LcarsClockFace
import de.visualdigits.common.presentation.components.lcars.clock.lcarsClockFaceModifier
import de.visualdigits.common.presentation.components.lcars.container.LcarsCollapsibleBox
import de.visualdigits.common.presentation.components.lcars.elbow.LcarsElbow
import de.visualdigits.common.presentation.components.lcars.titlebar.LcarsTitleBar
import org.jetbrains.compose.resources.Font
import stephans_kmp_components.composeapp.generated.resources.Antonio_Bold
import stephans_kmp_components.composeapp.generated.resources.Antonio_Light
import stephans_kmp_components.composeapp.generated.resources.Antonio_Regular
import stephans_kmp_components.composeapp.generated.resources.Res
import stephans_kmp_components.composeapp.generated.resources.digital_dream_skew_fat

@Composable
fun MainPage(
    platformType: PlatformType
) {

    var state by remember { mutableStateOf(DemoState()) }

    val items = linkedMapOf<String, @Composable (() -> Unit)>(
        "Studio Clock" to {
            StudioClockDemo()
        },
        "Button Demo" to {
            ButtonDemo()
        },
        "Form Demo" to {
            FormDemo(
                state = state,
                platformType = platformType
            ) { newState ->
                state = newState
            }
        },
    )

    val tabLabels = listOf(
        Pair("Studio Clock", UiText.DynamicString("Studio Clock")),
        Pair("Button Demo", UiText.DynamicString("Button Demo")),
        Pair("Form Demo", UiText.DynamicString("Form Demo"))
    )

    var selectedTabIndex by remember { mutableStateOf(0) }

    var expanded by remember { mutableStateOf(false) }

    val antonio = FontFamily(
        Font(Res.font.Antonio_Light, FontWeight.Light),
        Font(Res.font.Antonio_Regular, FontWeight.Normal),
        Font(Res.font.Antonio_Bold, FontWeight.Bold),
    )
    val textColor = Color(0xffffffff)
    val sizeFactor = 1.0f

    MaterialTheme(
        typography = Typography(
            headlineSmall = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Black,
                fontSize = 18.sp * sizeFactor,
                lineHeight = 1.5.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),
            headlineMedium = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Black,
                fontSize = 24.sp * sizeFactor,
                lineHeight = 1.5.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),
            headlineLarge = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Black,
                fontSize = 30.sp * sizeFactor,
                lineHeight = 1.5.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),

            titleSmall = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),
            titleMedium = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),
            titleLarge = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),

            bodySmall = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),
            bodyMedium = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Normal,
                fontSize = 18.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),
            bodyLarge = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Normal,
                fontSize = 24.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),

            displaySmall = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),
            displayMedium = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Normal,
                fontSize = 18.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),
            displayLarge = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Normal,
                fontSize = 24.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),

            labelSmall = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),
            labelMedium = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            ),
            labelLarge = TextStyle(
                fontFamily = antonio,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp * sizeFactor,
                lineHeight = 1.2.em,
                letterSpacing = 0.2.sp,
                color = textColor
            )
        ),
        colorScheme = darkColorScheme(
            secondary = Color(0xFF313030),
            onSecondary = Color(0xFFFFFFFF),

            background = Color(0xFF000000),
            onBackground = Color(0xFFFFFFFF),

            surface = Color.Transparent,
            onSurface = Color(0xFF439DDE), // deco color

            surfaceContainer = Color(0xFFFFFFFF),
            surfaceContainerHigh = Color.Transparent,
            surfaceContainerLow = Color.Transparent,
            surfaceContainerLowest = Color(0xFF373737),

            errorContainer = Color(0xffff002a),
            onErrorContainer = Color(0xFFFFFFFF),

            outline = Color(0xFFFFFFFF),

            primaryFixed = Color(0xAA000000),
        ),
    ) {
        AppCompositionProvider {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ErrorCard(
                    errorMessage = state.uiMessage,
                    severity = state.uiMessageSeverity,
                    shapeContainer = MaterialTheme.shapes.small
                )

                LcarsTitleBar(
                    capColor = LCARS_GREY_MEDIUM,
                    label = "LEFT",
                    labelColor = LCARS_GREY_LIGHT,
                    labelPosition = HorizontalPosition.LEFT
                )
                LcarsTitleBar(
                    capColor = LCARS_GREY_MEDIUM,
                    label = "RIGHT",
                    labelColor = LCARS_GREY_LIGHT,
                    labelPosition = HorizontalPosition.RIGHT
                )

                LcarsClockFace(
                    modifier = Modifier
                        .width(300.dp)
                        .height(300.dp),
                    fontFamily = FontFamily(Font(Res.font.Antonio_Regular)),
                    showSeconds = true,
                    showDate = true,
                    showYear = true
                )

                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    LcarsButton(
                        modifier = Modifier.width(100.dp),
                        color = LCARS_GREY_LIGHT,
                        label = "button 1",
                        labelColor = LCARS_GREY_DARK,
                        onClick = {}
                    )
                    LcarsButton(
                        modifier = Modifier.width(100.dp),
                        color = LCARS_GREY_LIGHT,
                        label = "button 2",
                        labelAlignment = Alignment.BottomEnd,
                        labelColor = LCARS_GREY_DARK,
                        onClick = {}
                    )

                    LcarsButton(
                        modifier = Modifier.width(100.dp),
                        color = LCARS_GREY_LIGHT,
                        label = "button 1",
                        labelColor = LCARS_GREY_DARK,
                        leftCap = false,
                        onClick = {}
                    )
                    LcarsButton(
                        modifier = Modifier.width(100.dp),
                        color = LCARS_GREY_LIGHT,
                        label = "button 2",
                        labelAlignment = Alignment.BottomEnd,
                        labelColor = LCARS_GREY_DARK,
                        leftCap = false,
                        onClick = {}
                    )

                    LcarsButton(
                        modifier = Modifier.width(100.dp),
                        color = LCARS_GREY_LIGHT,
                        label = "button 1",
                        labelColor = LCARS_GREY_DARK,
                        rightCap = false,
                        onClick = {}
                    )
                    LcarsButton(
                        modifier = Modifier.width(100.dp),
                        color = LCARS_GREY_LIGHT,
                        label = "button 2",
                        labelAlignment = Alignment.BottomEnd,
                        labelColor = LCARS_GREY_DARK,
                        rightCap = false,
                        onClick = {}
                    )

                    LcarsButton(
                        modifier = Modifier.width(100.dp),
                        color = LCARS_GREY_LIGHT,
                        label = "button 1",
                        labelColor = LCARS_GREY_DARK,
                        leftCap = false,
                        rightCap = false,
                        onClick = {}
                    )
                    LcarsButton(
                        modifier = Modifier.width(100.dp),
                        color = LCARS_GREY_LIGHT,
                        label = "button 2",
                        labelAlignment = Alignment.BottomEnd,
                        labelColor = LCARS_GREY_DARK,
                        leftCap = false,
                        rightCap = false,
                        onClick = {}
                    )
                }

                LcarsBracketCard(
                    modifier = Modifier
                        .width(200.dp),
                    radius1X = 20.dp,
                    radius1Y = 20.dp,
                    radius2X = 10.dp,
                    radius2Y = 10.dp,
                    arcOffsetX = 20.dp,
                    arcOffsetY = 30.dp,
                    onAction = {},
                    content = {
                        Text(
                            modifier = Modifier
                                .padding(start = 25.dp, top = 35.dp),
                            text = "content",
                            color = Color.White
                        )
                    }
                )

                LcarsCollapsibleBox(
                    modifier = Modifier.width(300.dp),
                    color = LCARS_GREY_MEDIUM,
                    label = { labelColor ->
                        Text(
                            text = "Click Me!",
                            color = labelColor,
                            style = MaterialTheme.typography.labelSmall
                        )
                    },
                    labelColor = LCARS_GREY_LIGHT,
                    isExpanded = expanded,
                    onStateChange =  { isExpanded -> expanded = isExpanded },
                    content = {
                        Text(
                            modifier = Modifier.height(200.dp),
                            text = "Content",
                            color = LCARS_FIRE_RED,
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                )

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        DemoBox(ElbowLabelPosition.HORIZONTAL_BOTTOM)
                        DemoBox(ElbowLabelPosition.HORIZONTAL_TOP)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        DemoBox(ElbowLabelPosition.VERTICAL_OUTER)
                        DemoBox(ElbowLabelPosition.VERTICAL_INNER)
                    }
                }

//                Box(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .padding(20.dp),
//                    contentAlignment = Alignment.Center
//                ) {
//                    LcarsElbow(
//                        width = 300.dp,
//                        height = 200.dp,
//                        radius1X = 100.dp,
//                        radius1Y = 75.dp,
//                        radius2X = 50.dp,
//                        radius2Y = 33.dp,
//                        arcOffsetX = 140.dp,
//                        arcOffsetY = 70.dp,
//                        elbowColor = LCARS_GREY_LIGHT,
//                        elbowDirection = ElbowDirection.TOP_LEFT,
//                        label = "Hello",
//                        labelPadding = 5.dp,
//                        labelPosition = ElbowLabelPosition.HORIZONTAL_BOTTOM,
//                        labelColor = LCARS_GREY_DARK,
//                        onClick = {}
//                    ) {
//                        LcarsElbow(
//                            width = 200.dp,
//                            height = 100.dp,
//                            radius1X = 50.dp,
//                            radius1Y = 25.dp,
//                            radius2X = 30.dp,
//                            radius2Y = 20.dp,
//                            arcOffsetX = 50.dp,
//                            arcOffsetY = 70.dp,
//                            elbowColor = LCARS_GREY_MEDIUM,
//                            elbowDirection = ElbowDirection.BOTTOM_RIGHT,
//                            label = "World!",
//                            labelPadding = 5.dp,
//                            labelPosition = ElbowLabelPosition.HORIZONTAL_BOTTOM,
//                            labelColor = LCARS_GREY_LIGHT,
//                            onClick = {}
//                        ) {
//                        }
//                    }
//                }

//                TabButtonRow(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .drawBehind {
//                            val strokeWidth = 2.dp.toPx()
//                            drawLine(
//                                color = Color(0xaa111111),
//                                start = Offset(0f, size.height - strokeWidth / 2),
//                                end = Offset(size.width, size.height - strokeWidth / 2),
//                                strokeWidth = strokeWidth
//                            )
//                        },
//                    horizontalArrangement = Arrangement.spacedBy(0.dp),
//                    selectedTab = { selectedTabIndex },
//                    items = items
//                ) { index ->
//                    IndicatorButton(
//                        flatLook = false,
//                        buttonColor = Color.Black,
//                        textColor = Color.White,
//                        text = tabLabels[index].second.asString(),
//                        indicatorPosition = Alignment.BottomCenter,
//                        indicatorColor = Color(0xFFFF1B55),
//                        shape = RoundedCornerShape(
//                            topStart = 6.dp,
//                            topEnd = 6.dp,
//                            bottomStart = 0.dp,
//                            bottomEnd = 0.dp
//                        ),
//                        selected = selectedTabIndex == index,
//                    ) {
//                        selectedTabIndex = index
//                        state = state.copy(
//                            editedConfiguration = if (index == 2) state.configuration else null,
//                            uiMessage = null,
//                            uiMessageSeverity = null
//                        )
//                    }
//                }
            }
        }
    }
}

@Composable
fun DemoBox(labelPosition: ElbowLabelPosition) {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        ElbowDirection.entries.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                row.forEach { direction ->
                    println("  Variant: labelPosition=$labelPosition, direction=$direction")
                    LcarsElbow(
                        modifier = Modifier
                            .width(300.dp)
                            .height(200.dp),
                        radius1X = 100.dp,
                        radius1Y = 75.dp,
                        radius2X = 50.dp,
                        radius2Y = 33.dp,
                        arcOffsetX = 140.dp,
                        arcOffsetY = 70.dp,
                        elbowDirection = direction,
                        outerCap = true,
                        label = { labelColor ->
                            Text(
                                text = "Hello",
                                color = labelColor,
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        labelPosition = labelPosition,
                        onAction = {},
                        content = {
                            Text("content", color = Color.White)
                        }
                    )
                }
            }
        }
    }
}
