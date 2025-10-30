package com.julesmeister.orbitandchill.service.pdf

import android.content.Context
import android.graphics.Bitmap
import android.os.Environment
import com.itextpdf.io.image.ImageDataFactory
import com.itextpdf.kernel.geom.PageSize
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.Image
import com.itextpdf.layout.element.Paragraph
import com.itextpdf.layout.properties.TextAlignment
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.time.format.DateTimeFormatter

/**
 * Service for exporting natal chart data to PDF
 * Modular architecture: splits into QualitiesTablePdf and AspectsTablePdf
 */
object PdfExportService {

    fun exportChartToPdf(
        context: Context,
        person: Person,
        chartData: NatalChartData,
        headerBitmap: Bitmap,
        chartBitmap: Bitmap
    ): String {
        val documentsDir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS),
            "OrbitAndChill"
        ).apply { if (!exists()) mkdirs() }

        val filename = "${person.name.replace(" ", "_")}_NatalChart_${System.currentTimeMillis()}.pdf"
        val file = File(documentsDir, filename)

        PdfWriter(FileOutputStream(file)).use { writer ->
            PdfDocument(writer).use { pdfDoc ->
                Document(pdfDoc, PageSize.A4).apply {
                    setMargins(40f, 40f, 40f, 40f)

                    // Header image (captured from app)
                    addImage(headerBitmap, 500f)

                    // Chart image
                    addImage(chartBitmap, 400f)

                    // Page break
                    add(Paragraph("\n"))

                    // Qualities section
                    add(Paragraph("Planetary Qualities")
                        .setFontSize(16f)
                        .setBold()
                        .setMarginTop(15f)
                        .setMarginBottom(10f))

                    PdfQualitiesTable.addQualitiesTable(this, chartData)

                    // New page for aspects
                    add(com.itextpdf.layout.element.AreaBreak(PageSize.A4))

                    // Aspects section
                    add(Paragraph("Planetary Aspects")
                        .setFontSize(16f)
                        .setBold()
                        .setMarginTop(15f)
                        .setMarginBottom(10f))

                    PdfAspectsTable.addAspectsTable(this, chartData)
                }.close()
            }
        }

        return file.absolutePath
    }

    private fun Document.addImage(bitmap: Bitmap, width: Float) {
        val stream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
        val imageData = ImageDataFactory.create(stream.toByteArray())
        add(Image(imageData)
            .setWidth(width)
            .setHorizontalAlignment(com.itextpdf.layout.properties.HorizontalAlignment.CENTER))
    }
}
