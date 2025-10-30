package com.julesmeister.orbitandchill.service.pdf

import android.content.Context
import android.graphics.Bitmap
import android.os.Environment
import com.itextpdf.io.image.ImageDataFactory
import com.itextpdf.kernel.geom.PageSize
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.AreaBreak
import com.itextpdf.layout.element.Image
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream

/**
 * Screenshot-based PDF export service
 * Uses actual app UI screenshots for perfect visual consistency
 */
object PdfExportService {

    fun exportChartToPdf(
        context: Context,
        person: Person,
        chartData: NatalChartData,
        headerBitmap: Bitmap,
        chartBitmap: Bitmap,
        qualitiesBitmap: Bitmap,
        aspectsBitmap: Bitmap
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

                    // Page 1: Header + Chart
                    addImage(headerBitmap, 500f)
                    addImage(chartBitmap, 400f)

                    // Page 2: Qualities
                    add(AreaBreak(PageSize.A4))
                    addImage(qualitiesBitmap, 500f)

                    // Page 3: Aspects
                    add(AreaBreak(PageSize.A4))
                    addImage(aspectsBitmap, 500f)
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
