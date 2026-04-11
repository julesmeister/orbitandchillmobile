package com.julesmeister.orbitandchill.ui.screens.chart

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.widget.Toast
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

                // Determine MIME type based on file extension
                val mimeType = when {
                    filePath.endsWith(".png", ignoreCase = true) -> "image/png"
                    filePath.endsWith(".jpg", ignoreCase = true) || filePath.endsWith(".jpeg", ignoreCase = true) -> "image/jpeg"
                    else -> "application/pdf"
                }

                val intent = Intent(Intent.ACTION_VIEW).apply {
                    setDataAndType(uri, mimeType)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
                }

                // Check if there's an app that can handle this intent
                val pm = context.packageManager
                val activities = pm.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)

                if (activities.isNotEmpty()) {
                    context.startActivity(Intent.createChooser(intent, "Open with"))
                } else {
                    Toast.makeText(context, "No app found to open this file type", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(context, "Error opening file: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    )
}
