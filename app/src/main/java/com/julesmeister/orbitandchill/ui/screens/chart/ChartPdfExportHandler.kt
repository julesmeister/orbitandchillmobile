package com.julesmeister.orbitandchill.ui.screens.chart

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.compose.runtime.*
import androidx.core.content.FileProvider
import com.julesmeister.orbitandchill.ui.components.PdfExportModal
import com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState
import java.io.File

/**
 * Handles PDF export modal and file opening
 */
@Composable
fun ChartPdfExportHandler(
    pdfExportState: PdfExportState,
    context: Context,
    onDismiss: () -> Unit
) {
    PdfExportModal(
        state = pdfExportState,
        onDismiss = onDismiss,
        onOpenPdf = { filePath ->
            try {
                val file = File(filePath)
                val uri = FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.fileprovider",
                    file
                )
                val intent = Intent(Intent.ACTION_VIEW).apply {
                    setDataAndType(uri, "application/pdf")
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
                }
                context.startActivity(Intent.createChooser(intent, "Open PDF with"))
            } catch (e: Exception) {
                // Error will be handled by the caller
            }
        }
    )
}
