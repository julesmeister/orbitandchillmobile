package com.julesmeister.orbitandchill.viewmodel

import android.content.Context
import android.graphics.Bitmap
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.pdf.PdfExportService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * PDF Export helper functions for ChartViewModel
 * Extracted to reduce file size and improve maintainability
 */

/**
 * Export natal chart to PDF with all screenshots
 * All bitmaps are captured from actual rendered UI components
 * Supports multiple aspect pages for charts with many aspects
 */
suspend fun exportChartToPdfInternal(
    context: Context,
    person: Person,
    chartData: NatalChartData,
    headerBitmap: Bitmap?,
    chartBitmap: Bitmap?,
    qualitiesBitmap: Bitmap?,
    housesBitmap: Bitmap?,
    aspectsBitmaps: List<Bitmap>,
    matrixBitmap: Bitmap?
): Result<String> = withContext(Dispatchers.IO) {
    try {
        if (headerBitmap == null || chartBitmap == null ||
            qualitiesBitmap == null || housesBitmap == null || aspectsBitmaps.isEmpty()) {
            return@withContext Result.failure(IllegalArgumentException("Failed to capture chart images"))
        }

        // Generate PDF with all screenshots (including Matrix if available)
        val pdfPath = PdfExportService.exportChartToPdf(
            context = context,
            person = person,
            chartData = chartData,
            headerBitmap = headerBitmap,
            chartBitmap = chartBitmap,
            qualitiesBitmap = qualitiesBitmap,
            housesBitmap = housesBitmap,
            aspectsBitmaps = aspectsBitmaps,
            matrixBitmap = matrixBitmap
        )

        Result.success(pdfPath)
    } catch (e: Exception) {
        Result.failure(e)
    }
}
