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

                    // Title and birth info
                    addTitle(person)

                    // Chart image
                    addChartImage(chartBitmap)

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

    private fun Document.addTitle(person: Person) {
        add(Paragraph("Natal Chart: ${person.name}")
            .setFontSize(20f)
            .setBold()
            .setTextAlignment(TextAlignment.CENTER))

        val birthFormatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy 'at' hh:mm a")
        add(Paragraph(
            "Born ${person.birthDateTime.format(birthFormatter)}\n" +
            "${person.birthPlace} (${formatCoordinate(person.latitude, "N", "S")}, " +
            "${formatCoordinate(person.longitude, "E", "W")})"
        )
            .setFontSize(10f)
            .setTextAlignment(TextAlignment.CENTER)
            .setMarginBottom(10f))
    }

    private fun Document.addChartImage(chartBitmap: Bitmap) {
        val stream = ByteArrayOutputStream()
        chartBitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
        val imageData = ImageDataFactory.create(stream.toByteArray())
        add(Image(imageData)
            .setWidth(400f)
            .setHorizontalAlignment(com.itextpdf.layout.properties.HorizontalAlignment.CENTER))
    }

    private fun formatCoordinate(value: Double, positive: String, negative: String): String {
        val direction = if (value >= 0) positive else negative
        return String.format("%.2f°%s", kotlin.math.abs(value), direction)
    }
}
