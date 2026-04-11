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
 * Generates multi-page PDF: Header+Chart, Qualities, Houses, Aspects (paginated)
 */
object PdfExportService {

    fun exportChartToPdf(
        context: Context,
        person: Person,
        chartData: NatalChartData,
        headerBitmap: Bitmap,
        chartBitmap: Bitmap,
        qualitiesBitmap: Bitmap,
        housesBitmap: Bitmap,
        aspectsBitmaps: List<Bitmap>,
        matrixBitmap: Bitmap? = null
    ): String {
        val documentsDir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS),
            "OrbitAndChill"
        ).apply { if (!exists()) mkdirs() }

        // Clean up old PDFs for this person before creating new one
        val personNamePattern = person.name.replace(" ", "_")
        documentsDir.listFiles()?.forEach { file ->
            if (file.name.startsWith(personNamePattern) && file.name.endsWith(".pdf")) {
                try {
                    file.delete()
                } catch (e: Exception) {
                    // Silently ignore deletion failures
                }
            }
        }

        val filename = "${personNamePattern}_NatalChart_${System.currentTimeMillis()}.pdf"
        val file = File(documentsDir, filename)

        PdfWriter(FileOutputStream(file)).use { writer ->
            PdfDocument(writer).use { pdfDoc ->
                Document(pdfDoc, PageSize.A4).apply {
                    // Reduced top margin (10f) for all pages
                    setMargins(10f, 20f, 20f, 20f)  // top, right, bottom, left

                    // Calculate available width: A4 width (595) - left margin (20) - right margin (20) = 555
                    val availableWidth = 555f

                    // Page 1: Header + Chart
                    addImage(headerBitmap, availableWidth)
                    addImage(chartBitmap, availableWidth)  // Much larger chart!

                    // Page 2: Planetary Qualities
                    add(AreaBreak(PageSize.A4))
                    addImage(qualitiesBitmap, availableWidth)

                    // Page 3: Houses (Angular Points + House Cusps)
                    add(AreaBreak(PageSize.A4))
                    addImage(housesBitmap, availableWidth)

                    // Pages 4+: Aspects (multiple pages if needed)
                    aspectsBitmaps.forEach { aspectsBitmap ->
                        add(AreaBreak(PageSize.A4))
                        addImage(aspectsBitmap, availableWidth)
                    }

                    // Last Page: Matrix of Destiny (if available)
                    if (matrixBitmap != null) {
                        println("✅ Adding Matrix chart to PDF (${matrixBitmap.width}x${matrixBitmap.height})")
                        add(AreaBreak(PageSize.A4))
                        addImage(matrixBitmap, availableWidth)
                    } else {
                        println("⚠️ No Matrix bitmap to add to PDF")
                    }
                }.close()
            }
        }

        return file.absolutePath
    }

    /**
     * Export career analysis to PDF
     * Creates a single-page or multi-page PDF with career insights
     */
    fun exportCareerToPdf(
        context: Context,
        person: Person,
        careerBitmaps: List<Bitmap>
    ): String {
        val documentsDir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS),
            "OrbitAndChill"
        ).apply { if (!exists()) mkdirs() }

        // Clean up old career PDFs for this person
        val personNamePattern = person.name.replace(" ", "_")
        documentsDir.listFiles()?.forEach { file ->
            if (file.name.startsWith(personNamePattern) && file.name.contains("Career") && file.name.endsWith(".pdf")) {
                try {
                    file.delete()
                } catch (e: Exception) {
                    // Silently ignore deletion failures
                }
            }
        }

        val filename = "${personNamePattern}_CareerAnalysis_${System.currentTimeMillis()}.pdf"
        val file = File(documentsDir, filename)

        PdfWriter(FileOutputStream(file)).use { writer ->
            PdfDocument(writer).use { pdfDoc ->
                Document(pdfDoc, PageSize.A4).apply {
                    setMargins(10f, 20f, 20f, 20f)
                    val availableWidth = 555f

                    // Add each career section as a new page
                    careerBitmaps.forEachIndexed { index, bitmap ->
                        if (index > 0) {
                            add(AreaBreak(PageSize.A4))
                        }
                        addImage(bitmap, availableWidth)
                    }
                }.close()
            }
        }

        return file.absolutePath
    }

    private fun Document.addImage(bitmap: Bitmap, width: Float) {
        // Compress bitmap with JPEG for much smaller file size (80% quality is visually identical)
        val stream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, stream)
        val imageData = ImageDataFactory.create(stream.toByteArray())
        add(Image(imageData)
            .setWidth(width)
            .setHorizontalAlignment(com.itextpdf.layout.properties.HorizontalAlignment.CENTER))

        // Force garbage collection after each image to free memory
        stream.close()
        System.gc()
    }
}
