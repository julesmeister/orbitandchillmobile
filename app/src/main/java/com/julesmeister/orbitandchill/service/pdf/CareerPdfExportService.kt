package com.julesmeister.orbitandchill.service.pdf

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.os.Environment
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.Window
import com.itextpdf.io.image.ImageDataFactory
import com.itextpdf.kernel.geom.PageSize
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.AreaBreak
import com.itextpdf.layout.element.Image
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.career.CareerService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import kotlin.coroutines.resume

/**
 * Career PDF Export Service - Captures career content as bitmap and exports to PDF
 * Uses direct view capture for reliable results
 */
object CareerPdfExportService {

    /**
     * Export career analysis to PDF by capturing the provided view
     */
    suspend fun exportCareerToPdf(
        context: Context,
        person: Person,
        chartData: NatalChartData,
        contentView: View
    ): String = withContext(Dispatchers.IO) {

        // Capture the view as bitmap on main thread
        val bitmap = captureViewOnMainThread(contentView)
            ?: throw IllegalStateException("Failed to capture career content")

        // Process bitmap - add white background
        val processedBitmap = processBitmap(bitmap)

        // Create PDF
        val documentsDir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS),
            "OrbitAndChill"
        ).apply { if (!exists()) mkdirs() }

        val personNamePattern = person.name.replace(" ", "_")
        val filename = "${personNamePattern}_CareerAnalysis_${System.currentTimeMillis()}.pdf"
        val file = File(documentsDir, filename)

        PdfWriter(FileOutputStream(file)).use { writer ->
            PdfDocument(writer).use { pdfDoc ->
                Document(pdfDoc, PageSize.A4).apply {
                    setMargins(10f, 20f, 20f, 20f)
                    val availableWidth = 555f

                    // Calculate height to fit on page(s)
                    val aspectRatio = processedBitmap.height.toFloat() / processedBitmap.width.toFloat()
                    val scaledHeight = availableWidth * aspectRatio

                    // If content is too tall, split across multiple pages
                    val pageHeight = 842f - 30f // A4 height minus margins
                    val totalPages = (scaledHeight / pageHeight).toInt() + 1

                    if (totalPages > 1) {
                        // Split bitmap across pages
                        val bitmaps = splitBitmapIntoPages(processedBitmap, totalPages)
                        bitmaps.forEachIndexed { index, pageBitmap ->
                            if (index > 0) add(AreaBreak(PageSize.A4))
                            addImageToDocument(pageBitmap, availableWidth)
                            pageBitmap.recycle()
                        }
                    } else {
                        addImageToDocument(processedBitmap, availableWidth)
                    }
                }.close()
            }
        }

        processedBitmap.recycle()

        file.absolutePath
    }

    /**
     * Capture view on main thread and return bitmap
     */
    private suspend fun captureViewOnMainThread(view: View): Bitmap? =
        suspendCancellableCoroutine { continuation ->
            Handler(Looper.getMainLooper()).post {
                try {
                    // Ensure view is laid out
                    if (view.width == 0 || view.height == 0) {
                        val widthSpec = View.MeasureSpec.makeMeasureSpec(1080, View.MeasureSpec.EXACTLY)
                        val heightSpec = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
                        view.measure(widthSpec, heightSpec)
                        view.layout(0, 0, view.measuredWidth, view.measuredHeight)
                    }

                    val width = view.width
                    val height = view.height

                    // Validate dimensions before creating bitmap
                    if (width <= 0 || height <= 0) {
                        throw IllegalStateException(
                            "View has invalid dimensions after measurement: ${width}x${height}"
                        )
                    }

                    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
                    val canvas = Canvas(bitmap)
                    view.draw(canvas)

                    continuation.resume(bitmap)
                } catch (e: Exception) {
                    e.printStackTrace()
                    continuation.resume(null)
                }
            }
        }

    /**
     * Process bitmap - add white background
     */
    private fun processBitmap(bitmap: Bitmap): Bitmap {
        // Validate dimensions before processing
        if (bitmap.width <= 0 || bitmap.height <= 0) {
            throw IllegalStateException(
                "Cannot process bitmap with invalid dimensions: ${bitmap.width}x${bitmap.height}. " +
                "Content may not have fully rendered yet."
            )
        }

        val bitmapWithBg = Bitmap.createBitmap(bitmap.width, bitmap.height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmapWithBg)
        canvas.drawColor(Color.WHITE)
        canvas.drawBitmap(bitmap, 0f, 0f, null)
        bitmap.recycle()
        return bitmapWithBg
    }

    /**
     * Split tall bitmap into multiple page-sized bitmaps
     */
    private fun splitBitmapIntoPages(bitmap: Bitmap, pages: Int): List<Bitmap> {
        val result = mutableListOf<Bitmap>()
        val pageHeight = bitmap.height / pages

        for (i in 0 until pages) {
            val startY = i * pageHeight
            val endY = if (i == pages - 1) bitmap.height else (i + 1) * pageHeight
            val height = endY - startY

            val pageBitmap = Bitmap.createBitmap(bitmap.width, height, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(pageBitmap)

            // Draw white background
            canvas.drawColor(Color.WHITE)

            // Draw portion of original bitmap
            val srcRect = android.graphics.Rect(0, startY, bitmap.width, endY)
            val dstRect = android.graphics.Rect(0, 0, bitmap.width, height)
            canvas.drawBitmap(bitmap, srcRect, dstRect, null)

            result.add(pageBitmap)
        }

        return result
    }

    /**
     * Add image to PDF document
     */
    private fun Document.addImageToDocument(bitmap: Bitmap, width: Float) {
        val stream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 85, stream)
        val imageData = ImageDataFactory.create(stream.toByteArray())
        add(Image(imageData)
            .setWidth(width)
            .setHorizontalAlignment(com.itextpdf.layout.properties.HorizontalAlignment.CENTER))
        stream.close()
        System.gc()
    }

    /**
     * Get career content as a long scrollable bitmap for export
     * This can be called from a Composable
     */
    fun captureCareerContent(
        window: Window,
        onCaptured: (Bitmap?) -> Unit
    ) {
        Handler(Looper.getMainLooper()).postDelayed({
            try {
                val decorView = window.decorView
                val rootView = decorView.rootView

                // Find the career content view - look for specific tags or IDs
                val careerView = findCareerContentView(rootView)

                if (careerView != null) {
                    // Measure and capture
                    if (careerView.width == 0 || careerView.height == 0) {
                        val widthSpec = View.MeasureSpec.makeMeasureSpec(1080, View.MeasureSpec.EXACTLY)
                        val heightSpec = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
                        careerView.measure(widthSpec, heightSpec)
                        careerView.layout(0, 0, careerView.measuredWidth, careerView.measuredHeight)
                    }

                    // Validate dimensions before creating bitmap
                    if (careerView.width <= 0 || careerView.height <= 0) {
                        throw IllegalStateException(
                            "Career view has invalid dimensions: ${careerView.width}x${careerView.height}"
                        )
                    }

                    val bitmap = Bitmap.createBitmap(careerView.width, careerView.height, Bitmap.Config.ARGB_8888)
                    val canvas = Canvas(bitmap)
                    careerView.draw(canvas)

                    onCaptured(bitmap)
                } else {
                    // Fallback: capture the whole window and crop
                    if (rootView.width <= 0 || rootView.height <= 0) {
                        throw IllegalStateException(
                            "Root view has invalid dimensions: ${rootView.width}x${rootView.height}"
                        )
                    }
                    val bitmap = Bitmap.createBitmap(rootView.width, rootView.height, Bitmap.Config.ARGB_8888)
                    val canvas = Canvas(bitmap)
                    rootView.draw(canvas)
                    onCaptured(bitmap)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                onCaptured(null)
            }
        }, 500) // Wait for rendering
    }

    /**
     * Find the career content view in the view hierarchy
     */
    private fun findCareerContentView(root: View): View? {
        // Look for a view with career content tag or specific characteristics
        // We look for Compose views that contain career content
        return findViewByPredicate(root) { view ->
            view.javaClass.name.contains("AndroidComposeView", ignoreCase = true) &&
            view.parent?.parent?.javaClass?.name?.contains("career", ignoreCase = true) == true
        }
    }

    /**
     * Export career analysis to a single tall PNG image
     * Captures the full scrollable content
     */
    suspend fun exportCareerToImage(
        context: Context,
        person: Person,
        window: Window
    ): String = withContext(Dispatchers.IO) {

        // Capture the full window content
        val bitmap = suspendCancellableCoroutine<Bitmap?> { continuation ->
            Handler(Looper.getMainLooper()).post {
                try {
                    val decorView = window.decorView
                    val rootView = decorView.rootView

                    // Find the scrollable content - usually a ScrollView or Compose scrollable column
                    val scrollableView = findScrollableContentView(rootView)

                    val bitmap = if (scrollableView != null) {
                        // Capture the full height of scrollable content
                        captureFullScrollableView(scrollableView)
                    } else {
                        // Fallback: capture entire window
                        captureFullWindow(rootView)
                    }

                    continuation.resume(bitmap)
                } catch (e: Exception) {
                    e.printStackTrace()
                    continuation.resume(null)
                }
            }
        } ?: throw IllegalStateException("Failed to capture career content")

        // Process bitmap - add white background
        val processedBitmap = processBitmap(bitmap)

        // Save to file
        val picturesDir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES),
            "OrbitAndChill"
        ).apply { if (!exists()) mkdirs() }

        val personNamePattern = person.name.replace(" ", "_")
        val filename = "${personNamePattern}_CareerAnalysis_${System.currentTimeMillis()}.png"
        val file = File(picturesDir, filename)

        FileOutputStream(file).use { out ->
            processedBitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }

        processedBitmap.recycle()

        file.absolutePath
    }

    /**
     * Find the scrollable content view (ScrollView or Compose scrollable)
     */
    private fun findScrollableContentView(root: View): View? {
        return findViewByPredicate(root) { view ->
            // Look for ScrollView or NestedScrollView
            view is android.widget.ScrollView ||
            view is androidx.core.widget.NestedScrollView ||
            // Or a tall Compose view with scroll
            (view.javaClass.name.contains("AndroidComposeView", ignoreCase = true) &&
             view.height > view.rootView.height * 1.5f) // Tall content indicator
        }
    }

    /**
     * Capture full scrollable view content
     */
    private fun captureFullScrollableView(scrollableView: View): Bitmap {
        // For ScrollView, we need to measure full content height
        if (scrollableView is android.widget.ScrollView) {
            val contentView = scrollableView.getChildAt(0)
            return captureViewFullHeight(contentView)
        }

        // For other views, capture as-is if already measured
        return captureViewFullHeight(scrollableView)
    }

    /**
     * Capture a view with its full height (not just visible portion)
     */
    private fun captureViewFullHeight(view: View): Bitmap {
        // Save original dimensions
        val originalWidth = view.width
        val originalHeight = view.height
        val measuredWidth = view.measuredWidth
        val measuredHeight = view.measuredHeight

        // Use measured height if available, otherwise measure
        val captureWidth = if (measuredWidth > 0) measuredWidth else 1080
        val captureHeight = if (measuredHeight > 0) measuredHeight else view.height

        // If view isn't fully measured, force a measure/layout pass
        if (view.width == 0 || view.height == 0) {
            val widthSpec = View.MeasureSpec.makeMeasureSpec(1080, View.MeasureSpec.EXACTLY)
            val heightSpec = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
            view.measure(widthSpec, heightSpec)
            view.layout(0, 0, view.measuredWidth, view.measuredHeight)
        }

        // Create bitmap with full dimensions
        val width = if (view.measuredWidth > 0) view.measuredWidth else view.width
        val height = if (view.measuredHeight > 0) view.measuredHeight else view.height

        val bitmap = Bitmap.createBitmap(width.coerceAtLeast(1), height.coerceAtLeast(1), Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        view.draw(canvas)

        println("✅ Captured scrollable view: ${bitmap.width}x${bitmap.height}")
        return bitmap
    }

    /**
     * Capture full window (fallback)
     */
    private fun captureFullWindow(rootView: View): Bitmap {
        val bitmap = Bitmap.createBitmap(rootView.width, rootView.height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        rootView.draw(canvas)
        return bitmap
    }

    /**
     * Recursively find view matching predicate
     */
    private fun findViewByPredicate(root: View, predicate: (View) -> Boolean): View? {
        if (predicate(root)) return root

        if (root is android.view.ViewGroup) {
            for (i in 0 until root.childCount) {
                val found = findViewByPredicate(root.getChildAt(i), predicate)
                if (found != null) return found
            }
        }

        return null
    }
}
