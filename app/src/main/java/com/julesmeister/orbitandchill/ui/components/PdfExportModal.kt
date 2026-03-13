package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState
import com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportActions
import com.julesmeister.orbitandchill.ui.components.pdfexport.ExportingContent
import com.julesmeister.orbitandchill.ui.components.pdfexport.SuccessContent
import com.julesmeister.orbitandchill.ui.components.pdfexport.ErrorContent
import com.julesmeister.orbitandchill.ui.components.pdfexport.drawWavyBackground

/**
 * Custom wavy modal for PDF export with adaptive tablet/phone layouts
 */
@Composable
fun PdfExportModal(
    state: PdfExportState,
    onDismiss: () -> Unit,
    onOpenPdf: ((String) -> Unit)? = null
) {
    if (state !is PdfExportState.Hidden) {
        Dialog(
            onDismissRequest = {
                // Only allow dismiss on success or error
                if (state is PdfExportState.Success || state is PdfExportState.Error) {
                    onDismiss()
                }
            },
            properties = DialogProperties(
                dismissOnBackPress = state !is PdfExportState.Exporting,
                dismissOnClickOutside = false
            )
        ) {
            val windowAdaptiveInfo = currentWindowAdaptiveInfo()
            val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

            Surface(
                modifier = Modifier
                    .fillMaxWidth(if (isTablet) 0.5f else 0.9f)
                    .wrapContentHeight(),
                shape = RoundedCornerShape(24.dp),
                color = Color.Transparent
            ) {
                // Content with background
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .drawBehind {
                            // Wavy gradient background drawn behind content
                            drawWavyBackground()
                        }
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    when (state) {
                        is PdfExportState.Exporting -> ExportingContent()
                        is PdfExportState.Success -> SuccessContent(state.filePath, onDismiss, onOpenPdf)
                        is PdfExportState.Error -> ErrorContent(state.message, onDismiss)
                        else -> Unit
                    }
                }
            }
        }
    }
}
