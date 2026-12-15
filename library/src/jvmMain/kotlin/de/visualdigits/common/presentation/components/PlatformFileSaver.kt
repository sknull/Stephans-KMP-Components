package de.visualdigits.common.presentation.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import co.touchlab.kermit.Logger
import de.visualdigits.common.domain.model.ui.FileMode
import de.visualdigits.common.presentation.components.button.SimpleButton
import kotlinx.io.Sink
import kotlinx.io.asSink
import kotlinx.io.buffered
import kotlinx.io.files.Path
import java.io.File
import javax.swing.JFileChooser
import javax.swing.filechooser.FileNameExtensionFilter

@Composable
actual fun PlatformFileSaver(
    label: String?,
    labelColor: Color,
    labelColorHovered: Color,
    labelSaveButton: String?,
    buttonTextStyle: TextStyle,
    buttonTextAlign: TextAlign,
    title: String,
    fileMode: FileMode,
    options: List<String>,
    suggestedFileName: String,
    buttonShape: Shape,
    buttonColor: Color,
    buttonColorHovered: Color,
    buttonWidth: Dp,
    buttonHeight: Dp,
    leadingIcon: Painter?,
    leadingIconTint: Color,
    leadingIconTintHovered: Color,
    startDirectory: Path,
    onCancel: (() -> Unit)?,
    onOk: (String, Sink) -> Unit
) {
    val saveDirectory = File(startDirectory.toString())
    if (!saveDirectory.exists()) {
        if (!saveDirectory.mkdirs()) {
            Logger.e("Failed to create directory ${saveDirectory.absolutePath}")
        }
    }
    val mode = fileMode.jFileChooserMode
    val chooser = JFileChooser().apply {
        if (fileMode == FileMode.FILES_ONLY && options.isNotEmpty()) {
            val filter =
                FileNameExtensionFilter(
                    options
                        .joinToString(", ") { o -> "*.$o" },
                    *options.toTypedArray()
                )
            this.fileFilter = filter
            this.isAcceptAllFileFilterUsed = false
        } else {
            this.isAcceptAllFileFilterUsed = true
        }
        selectedFile = File(saveDirectory, suggestedFileName)
        fileSelectionMode = mode
        dialogTitle = title
        approveButtonText = labelSaveButton
    }

    SimpleButton(
        modifier = Modifier
            .clip(buttonShape)
            .width(buttonWidth)
            .height(buttonHeight),
        color = buttonColor,
        colorHovered = buttonColorHovered,
        label = label,
        labelStyle = buttonTextStyle,
        labelAlign = buttonTextAlign,
        labelColor = labelColor,
        labelColorHovered = labelColorHovered,
        leadingIcon = leadingIcon,
        leadingIconTint = leadingIconTint,
        leadingIconTintHovered = leadingIconTintHovered,
    ) {
        val result = chooser.showOpenDialog(null)
        if (result == JFileChooser.APPROVE_OPTION) {
            val kmpSink = chooser.selectedFile.outputStream().asSink().buffered()
            onOk(chooser.selectedFile.name, kmpSink)
        } else if (result == JFileChooser.CANCEL_OPTION) {
            onCancel?.also { oc -> oc() }
        }
    }
}
