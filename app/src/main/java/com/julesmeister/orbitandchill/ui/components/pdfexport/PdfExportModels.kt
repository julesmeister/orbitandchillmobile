package com.julesmeister.orbitandchill.ui.components.pdfexport

/**
 * PDF Export Modal States
 */
sealed class PdfExportState {
    object Hidden : PdfExportState()
    object Exporting : PdfExportState()
    data class Success(val filePath: String, val isImage: Boolean = false) : PdfExportState()
    data class Error(val message: String) : PdfExportState()
}

/**
 * Callback for actions in the PDF export modal
 */
data class PdfExportActions(
    val onDismiss: () -> Unit,
    val onOpenPdf: ((String) -> Unit)? = null
)
