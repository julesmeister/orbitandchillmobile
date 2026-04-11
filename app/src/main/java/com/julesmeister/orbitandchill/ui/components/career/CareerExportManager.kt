package com.julesmeister.orbitandchill.ui.components.career

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.media.MediaScannerConnection
import android.os.Environment
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.Window
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.platform.LocalContext
import com.itextpdf.io.image.ImageDataFactory
import com.itextpdf.kernel.geom.PageSize
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.AreaBreak
import com.itextpdf.layout.element.Image
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import kotlin.coroutines.resume

/**
 * Career Export Manager - Consolidated export logic for career analysis
 * Handles both PDF and Image export in one place
 */
class CareerExportManager {

    /**
     * Export career to PDF from GraphicsLayer
     */
    suspend fun exportToPdfFromGraphicsLayer(
        context: Context,
        person: Person,
        graphicsLayer: GraphicsLayer
    ): String = withContext(Dispatchers.IO) {
        val bitmap = graphicsLayer.toImageBitmap().asAndroidBitmap()
        validateBitmap(bitmap, "PDF export")
        val processedBitmap = addWhiteBackground(bitmap)
        createPdfFromBitmap(context, person, processedBitmap)
    }

    /**
     * Export career to PNG image from GraphicsLayer
     */
    suspend fun exportToImageFromGraphicsLayer(
        context: Context,
        person: Person,
        graphicsLayer: GraphicsLayer
    ): String = withContext(Dispatchers.IO) {
        val bitmap = graphicsLayer.toImageBitmap().asAndroidBitmap()
        validateBitmap(bitmap, "Image export")
        val processedBitmap = addWhiteBackground(bitmap)
        saveBitmapAsPng(context, person, processedBitmap)
    }

    /**
     * Validate bitmap has valid dimensions
     */
    private fun validateBitmap(bitmap: Bitmap, operation: String) {
        if (bitmap.width <= 0 || bitmap.height <= 0) {
            throw IllegalStateException(
                "$operation failed: Bitmap has invalid dimensions (${bitmap.width}x${bitmap.height}). " +
                "The career content may not have fully rendered yet. Please try again."
            )
        }
    }

    /**
     * Export career to PDF (single page or multi-page) - legacy window capture
     */
    suspend fun exportToPdf(
        context: Context,
        person: Person,
        window: Window
    ): String = withContext(Dispatchers.IO) {
        val bitmap = captureWindowContent(window)
            ?: throw IllegalStateException("Failed to capture career content")

        val processedBitmap = addWhiteBackground(bitmap)
        createPdfFromBitmap(context, person, processedBitmap)
    }

    /**
     * Export career to PNG image (full scrollable content) - legacy window capture
     */
    suspend fun exportToImage(
        context: Context,
        person: Person,
        window: Window
    ): String = withContext(Dispatchers.IO) {
        val bitmap = captureFullScrollableContent(window)
            ?: captureWindowContent(window)
            ?: throw IllegalStateException("Failed to capture career content")

        val processedBitmap = addWhiteBackground(bitmap)
        saveBitmapAsPng(context, person, processedBitmap)
    }

    /**
     * Capture window content as bitmap using PixelCopy (hardware rendering compatible)
     * Crops out status bar and navigation bar
     */
    private suspend fun captureWindowContent(window: Window): Bitmap? =
        suspendCancellableCoroutine { continuation ->
            try {
                val decorView = window.decorView
                val rootView = decorView.rootView

                val bitmap = Bitmap.createBitmap(rootView.width, rootView.height, Bitmap.Config.ARGB_8888)

                // Use PixelCopy for hardware-rendered content (works with Compose)
                android.view.PixelCopy.request(
                    window,
                    bitmap,
                    { copyResult ->
                        if (copyResult == android.view.PixelCopy.SUCCESS) {
                            // Crop out status bar and navigation bar
                            val croppedBitmap = cropSystemBars(bitmap, window)
                            continuation.resume(croppedBitmap)
                        } else {
                            continuation.resume(null)
                        }
                    },
                    Handler(Looper.getMainLooper())
                )
            } catch (e: Exception) {
                e.printStackTrace()
                continuation.resume(null)
            }
        }

    /**
     * Crop status bar, navigation bar, and app UI (tabs/buttons) from the captured bitmap
     * Leaves only the scrollable content area
     */
    private fun cropSystemBars(bitmap: Bitmap, window: Window): Bitmap {
        val decorView = window.decorView
        val rootView = decorView.rootView

        // Get the visible content frame (excludes status bar)
        val contentRect = android.graphics.Rect()
        decorView.getWindowVisibleDisplayFrame(contentRect)

        // Calculate status bar height
        val statusBarHeight = contentRect.top

        // Calculate navigation bar height (bottom of screen minus visible frame)
        val navBarHeight = rootView.height - contentRect.bottom

        // Calculate app UI heights (estimated based on Material Design specs)
        val density = window.context.resources.displayMetrics.density
        val tabBarHeight = (56 * density).toInt() // Tab bar ~56dp
        val buttonAreaHeight = (80 * density).toInt() // Bottom button area ~80dp

        // Total crop from top: status bar + tab bar
        val totalCropTop = statusBarHeight + tabBarHeight

        // Total crop from bottom: nav bar + button area
        val totalCropBottom = navBarHeight + buttonAreaHeight

        // Calculate crop bounds
        val cropTop = totalCropTop
        val cropBottom = bitmap.height - totalCropBottom
        val cropHeight = cropBottom - cropTop

        // Ensure valid dimensions
        if (cropHeight <= 0 || cropTop >= bitmap.height) {
            return bitmap
        }

        // Create cropped bitmap
        val croppedBitmap = Bitmap.createBitmap(
            bitmap,
            0,
            cropTop,
            bitmap.width,
            cropHeight
        )

        // Recycle original if we created a new bitmap
        if (croppedBitmap !== bitmap) {
            bitmap.recycle()
        }

        return croppedBitmap
    }

    /**
     * Capture full scrollable content - uses window capture since Compose doesn't expose
     * scrollable measurement easily. For full content, we'd need to scroll and stitch.
     */
    private suspend fun captureFullScrollableContent(window: Window): Bitmap? {
        // For now, return null to fall back to window capture
        // Full scrollable capture requires complex scroll-and-stitch approach
        return null
    }

    /**
     * Find scrollable view in the hierarchy
     */
    private fun findScrollableView(root: View): View? {
        return when {
            root is android.widget.ScrollView || root is androidx.core.widget.NestedScrollView -> root
            root is android.view.ViewGroup -> {
                for (i in 0 until root.childCount) {
                    val found = findScrollableView(root.getChildAt(i))
                    if (found != null) return found
                }
                null
            }
            else -> null
        }
    }

    /**
     * Add white background to bitmap
     * Handles hardware bitmaps by converting to software first
     */
    private fun addWhiteBackground(bitmap: Bitmap): Bitmap {
        // Validate dimensions before processing
        if (bitmap.width <= 0 || bitmap.height <= 0) {
            throw IllegalStateException(
                "Cannot process bitmap with invalid dimensions: ${bitmap.width}x${bitmap.height}"
            )
        }

        // Convert hardware bitmap to software bitmap if needed
        val softwareBitmap = if (bitmap.config == Bitmap.Config.HARDWARE) {
            bitmap.copy(Bitmap.Config.ARGB_8888, false) ?: bitmap
        } else {
            bitmap
        }

        val result = Bitmap.createBitmap(softwareBitmap.width, softwareBitmap.height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(result)
        canvas.drawColor(Color.WHITE)
        canvas.drawBitmap(softwareBitmap, 0f, 0f, null)

        // Clean up original if we made a copy
        if (softwareBitmap !== bitmap) {
            softwareBitmap.recycle()
        }
        bitmap.recycle()
        return result
    }

    /**
     * Create PDF from bitmap
     */
    private fun createPdfFromBitmap(context: Context, person: Person, bitmap: Bitmap): String {
        val documentsDir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS),
            "OrbitAndChill"
        ).apply { if (!exists()) mkdirs() }

        val filename = "${person.name.replace(" ", "_")}_Career_${System.currentTimeMillis()}.pdf"
        val file = File(documentsDir, filename)

        PdfWriter(FileOutputStream(file)).use { writer ->
            PdfDocument(writer).use { pdfDoc ->
                Document(pdfDoc, PageSize.A4).apply {
                    setMargins(10f, 20f, 20f, 20f)
                    val availableWidth = 555f

                    // Add image to PDF
                    val stream = ByteArrayOutputStream()
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 85, stream)
                    val imageData = ImageDataFactory.create(stream.toByteArray())
                    add(Image(imageData)
                        .setWidth(availableWidth)
                        .setHorizontalAlignment(com.itextpdf.layout.properties.HorizontalAlignment.CENTER))
                    stream.close()
                }.close()
            }
        }

        bitmap.recycle()
        return file.absolutePath
    }

    /**
     * Save bitmap as PNG image
     */
    private fun saveBitmapAsPng(context: Context, person: Person, bitmap: Bitmap): String {
        val picturesDir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES),
            "OrbitAndChill"
        ).apply { if (!exists()) mkdirs() }

        val filename = "${person.name.replace(" ", "_")}_Career_${System.currentTimeMillis()}.png"
        val file = File(picturesDir, filename)

        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }

        // Scan the file so it appears in the Photos app
        MediaScannerConnection.scanFile(context, arrayOf(file.absolutePath), arrayOf("image/png"), null)

        bitmap.recycle()
        return file.absolutePath
    }
}

/**
 * Composable effect that handles career export lifecycle
 * Switches to career tab, waits for render, performs export, restores tab
 */
@Composable
fun CareerExportEffect(
    isExportingPdf: Boolean,
    isExportingImage: Boolean,
    person: Person,
    chartData: NatalChartData,
    selectedTabIndex: Int,
    onTabChange: (Int) -> Unit,
    onExportComplete: (path: String, isImage: Boolean) -> Unit,
    onExportError: (message: String) -> Unit,
    careerGraphicsLayer: GraphicsLayer? = null
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val exportManager = remember { CareerExportManager() }

    var previousTab by remember { mutableStateOf(0) }
    var exportPhase by remember { mutableStateOf(0) } // 0: idle, 1: switching, 2: capturing, 3: exporting

    val shouldExport = isExportingPdf || isExportingImage
    val isImageExport = isExportingImage

    LaunchedEffect(shouldExport) {
        if (shouldExport && exportPhase == 0) {
            previousTab = selectedTabIndex
            exportPhase = 1
            onTabChange(6) // Career tab index
        }
    }

    LaunchedEffect(exportPhase) {
        when (exportPhase) {
            1 -> {
                delay(3000) // Wait for career tab to render (increased from 2000)
                exportPhase = 2
            }
            2 -> {
                delay(2000) // Extra delay for all scrollable content to compose
                exportPhase = 3
            }
            3 -> {
                scope.launch(Dispatchers.IO) {
                    try {
                        val path = if (careerGraphicsLayer != null) {
                            // Check if graphics layer has valid content before exporting
                            val imageBitmap = careerGraphicsLayer.toImageBitmap()
                            if (imageBitmap.width <= 0 || imageBitmap.height <= 0) {
                                throw IllegalStateException(
                                    "Career content hasn't fully rendered yet. " +
                                    "GraphicsLayer size: ${imageBitmap.width}x${imageBitmap.height}. " +
                                    "Please wait a moment and try again."
                                )
                            }
                            // Use GraphicsLayer capture (full scrollable content)
                            if (isImageExport) {
                                exportManager.exportToImageFromGraphicsLayer(context, person, careerGraphicsLayer)
                            } else {
                                exportManager.exportToPdfFromGraphicsLayer(context, person, careerGraphicsLayer)
                            }
                        } else {
                            // Fallback to window capture
                            val activity = context as? android.app.Activity
                            if (activity != null) {
                                if (isImageExport) {
                                    exportManager.exportToImage(context, person, activity.window)
                                } else {
                                    exportManager.exportToPdf(context, person, activity.window)
                                }
                            } else {
                                throw IllegalStateException("Activity not available")
                            }
                        }
                        withContext(Dispatchers.Main) {
                            onExportComplete(path, isImageExport)
                        }
                    } catch (e: Exception) {
                        withContext(Dispatchers.Main) {
                            onExportError(e.message ?: "Export failed")
                        }
                    }

                    // Restore tab
                    exportPhase = 0
                    onTabChange(previousTab)
                }
            }
        }
    }
}
