package com.julesmeister.orbitandchill.ui.components

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.platform.LocalContext
import com.julesmeister.orbitandchill.service.pdf.CareerPdfExportService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Chart PDF Capture - Graphics layer setup and capture orchestration
 * Handles capturing all chart components as bitmaps for PDF export
 */

/**
 * Helper object for PDF capture coordination
 */
object ChartPdfCaptureHelper {
    /**
     * Process bitmap: Add white background and scale down if needed
     */
    private fun processBitmap(bitmap: Bitmap, name: String): Bitmap {
        // Validate dimensions before processing
        if (bitmap.width <= 0 || bitmap.height <= 0) {
            throw IllegalStateException(
                "$name: Cannot process bitmap with invalid dimensions (${bitmap.width}x${bitmap.height}). " +
                "Content may not have fully rendered yet."
            )
        }

        // Convert hardware bitmap to software bitmap if needed
        val softwareBitmap = if (bitmap.config == Bitmap.Config.HARDWARE) {
            bitmap.copy(Bitmap.Config.ARGB_8888, false) ?: bitmap
        } else {
            bitmap
        }

        // Create new bitmap with white background
        val bitmapWithBg = Bitmap.createBitmap(
            softwareBitmap.width, softwareBitmap.height, Bitmap.Config.ARGB_8888
        )
        val canvas = Canvas(bitmapWithBg)
        canvas.drawColor(Color.WHITE)
        canvas.drawBitmap(softwareBitmap, 0f, 0f, null)

        // Clean up
        if (softwareBitmap !== bitmap) {
            softwareBitmap.recycle()
        }
        bitmap.recycle()

        // Scale down if too large
        val maxDimension = 3000
        return if (bitmapWithBg.width > maxDimension || bitmapWithBg.height > maxDimension) {
            val scale = maxDimension.toFloat() / maxOf(bitmapWithBg.width, bitmapWithBg.height)
            val scaledBitmap = Bitmap.createScaledBitmap(
                bitmapWithBg,
                (bitmapWithBg.width * scale).toInt(),
                (bitmapWithBg.height * scale).toInt(),
                true
            )
            bitmapWithBg.recycle()
            println("📐 $name scaled: ${scaledBitmap.width}x${scaledBitmap.height}")
            scaledBitmap
        } else {
            println("✅ $name captured: ${bitmapWithBg.width}x${bitmapWithBg.height}")
            bitmapWithBg
        }
    }

    suspend fun captureAllChartComponents(
        headerGraphicsLayer: GraphicsLayer,
        chartGraphicsLayer: GraphicsLayer,
        qualitiesGraphicsLayer: GraphicsLayer,
        housesGraphicsLayer: GraphicsLayer,
        aspectsGraphicsLayers: List<GraphicsLayer>,
        matrixGraphicsLayer: GraphicsLayer,
        showMatrixView: Boolean,
        onMatrixViewChange: (Boolean) -> Unit,
        onCaptureComplete: (
            headerBitmap: android.graphics.Bitmap,
            chartBitmap: android.graphics.Bitmap,
            qualitiesBitmap: android.graphics.Bitmap,
            housesBitmap: android.graphics.Bitmap,
            aspectsBitmaps: List<android.graphics.Bitmap>,
            matrixBitmap: android.graphics.Bitmap?
        ) -> Unit
    ) {
        // Remember original Matrix view state
        val wasMatrixViewActive = showMatrixView

        // Step 1: Capture natal chart first (if Matrix was active, switch to natal temporarily)
        if (wasMatrixViewActive) {
            onMatrixViewChange(false)
            kotlinx.coroutines.delay(200)  // Let natal chart render
        }

        // Give UI time to render all tabs
        kotlinx.coroutines.delay(100)

        // Capture natal chart components with white backgrounds
        val headerBitmap = processBitmap(
            headerGraphicsLayer.toImageBitmap().asAndroidBitmap(), "Header"
        )
        val chartBitmap = processBitmap(
            chartGraphicsLayer.toImageBitmap().asAndroidBitmap(), "Chart"
        )
        val qualitiesBitmap = processBitmap(
            qualitiesGraphicsLayer.toImageBitmap().asAndroidBitmap(), "Qualities"
        )
        val housesBitmap = processBitmap(
            housesGraphicsLayer.toImageBitmap().asAndroidBitmap(), "Houses"
        )

        // Capture all aspect pages
        val aspectsBitmaps = aspectsGraphicsLayers.mapIndexed { index, layer ->
            processBitmap(
                layer.toImageBitmap().asAndroidBitmap(), "Aspects-$index"
            )
        }

        // Step 2: Toggle Matrix view ON to capture it
        onMatrixViewChange(true)
        kotlinx.coroutines.delay(1000)  // Give Matrix canvas extra time to render

        // Capture Matrix chart
        val matrixBitmap = try {
            processBitmap(
                matrixGraphicsLayer.toImageBitmap().asAndroidBitmap(), "Matrix"
            )
        } catch (e: Exception) {
            println("❌ Matrix capture failed: ${e.message}")
            null
        }

        // Step 3: Restore original view state
        onMatrixViewChange(wasMatrixViewActive)

        onCaptureComplete(
            headerBitmap,
            chartBitmap,
            qualitiesBitmap,
            housesBitmap,
            aspectsBitmaps,
            matrixBitmap
        )
    }
}

/**
 * Composable that sets up graphics layers for PDF capture
 */
@Composable
fun setupPdfCaptureGraphicsLayers(aspectPages: Int): PdfCaptureGraphicsLayers {
    val headerGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val chartGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val qualitiesGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val housesGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val matrixGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()

    val aspectsGraphicsLayer0 = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val aspectsGraphicsLayer1 = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val aspectsGraphicsLayer2 = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val aspectsGraphicsLayer3 = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val aspectsGraphicsLayer4 = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val careerGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()

    val aspectsGraphicsLayers = androidx.compose.runtime.remember(aspectPages) {
        listOf(
            aspectsGraphicsLayer0,
            aspectsGraphicsLayer1,
            aspectsGraphicsLayer2,
            aspectsGraphicsLayer3,
            aspectsGraphicsLayer4
        ).take(aspectPages)
    }

    return PdfCaptureGraphicsLayers(
        headerGraphicsLayer = headerGraphicsLayer,
        chartGraphicsLayer = chartGraphicsLayer,
        qualitiesGraphicsLayer = qualitiesGraphicsLayer,
        housesGraphicsLayer = housesGraphicsLayer,
        aspectsGraphicsLayers = aspectsGraphicsLayers,
        matrixGraphicsLayer = matrixGraphicsLayer,
        careerGraphicsLayer = careerGraphicsLayer
    )
}

/**
 * Data class holding all graphics layers for PDF capture
 */
data class PdfCaptureGraphicsLayers(
    val headerGraphicsLayer: GraphicsLayer,
    val chartGraphicsLayer: GraphicsLayer,
    val qualitiesGraphicsLayer: GraphicsLayer,
    val housesGraphicsLayer: GraphicsLayer,
    val aspectsGraphicsLayers: List<GraphicsLayer>,
    val matrixGraphicsLayer: GraphicsLayer,
    val careerGraphicsLayer: GraphicsLayer
)

/**
 * Handles PDF capture lifecycle
 */
@Composable
fun ChartPdfCaptureEffect(
    captureChartForPdf: Boolean,
    graphicsLayers: PdfCaptureGraphicsLayers,
    showMatrixView: Boolean,
    onMatrixViewChange: (Boolean) -> Unit,
    onCaptureComplete: (
        headerBitmap: android.graphics.Bitmap,
        chartBitmap: android.graphics.Bitmap,
        qualitiesBitmap: android.graphics.Bitmap,
        housesBitmap: android.graphics.Bitmap,
        aspectsBitmaps: List<android.graphics.Bitmap>,
        matrixBitmap: android.graphics.Bitmap?
    ) -> Unit
) {
    LaunchedEffect(captureChartForPdf) {
        if (captureChartForPdf) {
            ChartPdfCaptureHelper.captureAllChartComponents(
                headerGraphicsLayer = graphicsLayers.headerGraphicsLayer,
                chartGraphicsLayer = graphicsLayers.chartGraphicsLayer,
                qualitiesGraphicsLayer = graphicsLayers.qualitiesGraphicsLayer,
                housesGraphicsLayer = graphicsLayers.housesGraphicsLayer,
                aspectsGraphicsLayers = graphicsLayers.aspectsGraphicsLayers,
                matrixGraphicsLayer = graphicsLayers.matrixGraphicsLayer,
                showMatrixView = showMatrixView,
                onMatrixViewChange = onMatrixViewChange,
                onCaptureComplete = onCaptureComplete
            )
        }
    }
}

/**
 * Handles Career PDF capture lifecycle
 * Captures career content from the visible screen using View screenshot API
 */
@Composable
fun CareerPdfCaptureEffect(
    captureCareerForPdf: Boolean,
    selectedTabIndex: Int,
    onTabChange: (Int) -> Unit,
    onCaptureComplete: (careerBitmap: android.graphics.Bitmap) -> Unit
) {
    val context = LocalContext.current
    val previousTabIndex = remember { mutableStateOf(0) }
    val capturePhase = remember { mutableStateOf(0) }

    LaunchedEffect(captureCareerForPdf) {
        if (captureCareerForPdf && capturePhase.value == 0) {
            // Phase 1: Save current tab and switch to career tab (index 6)
            previousTabIndex.value = selectedTabIndex
            capturePhase.value = 1
            onTabChange(6)
        }
    }

    // Phase 2: Wait for career tab to render, then capture
    LaunchedEffect(capturePhase.value) {
        if (capturePhase.value == 1) {
            kotlinx.coroutines.delay(800) // Wait for career tab to fully render
            capturePhase.value = 2
        }

        if (capturePhase.value == 2) {
            kotlinx.coroutines.delay(500) // Extra delay

            // Capture using the Window API
            val window = (context as? android.app.Activity)?.window
            if (window != null) {
                CareerPdfExportService.captureCareerContent(window) { bitmap ->
                    if (bitmap != null) {
                        // Process bitmap
                        val processed = processCareerBitmap(bitmap)
                        onCaptureComplete(processed)
                    }

                    // Restore previous tab
                    capturePhase.value = 0
                    onTabChange(previousTabIndex.value)
                }
            } else {
                capturePhase.value = 0
                onTabChange(previousTabIndex.value)
            }
        }
    }
}

/**
 * Process captured career bitmap - add white background
 */
private fun processCareerBitmap(bitmap: android.graphics.Bitmap): android.graphics.Bitmap {
    val bitmapWithBg = android.graphics.Bitmap.createBitmap(
        bitmap.width, bitmap.height, android.graphics.Bitmap.Config.ARGB_8888
    )
    val canvas = android.graphics.Canvas(bitmapWithBg)
    canvas.drawColor(android.graphics.Color.WHITE)
    canvas.drawBitmap(bitmap, 0f, 0f, null)
    bitmap.recycle()
    return bitmapWithBg
}

/**
 * Handles Career Image export lifecycle
 * Switches to career tab, captures full scrollable content as PNG image
 */
@Composable
fun CareerImageCaptureEffect(
    captureCareerForImage: Boolean,
    person: com.julesmeister.orbitandchill.data.Person,
    chartData: com.julesmeister.orbitandchill.data.NatalChartData,
    window: android.view.Window,
    selectedTabIndex: Int,
    onTabChange: (Int) -> Unit,
    onCaptureComplete: (imagePath: String) -> Unit
) {
    val context = LocalContext.current
    val previousTabIndex = remember { mutableStateOf(0) }
    val capturePhase = remember { mutableStateOf(0) }
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(captureCareerForImage) {
        if (captureCareerForImage && capturePhase.value == 0) {
            previousTabIndex.value = selectedTabIndex
            capturePhase.value = 1
            onTabChange(6) // Switch to career tab
        }
    }

    LaunchedEffect(capturePhase.value) {
        if (capturePhase.value == 1) {
            kotlinx.coroutines.delay(1000) // Wait for career tab to fully render
            capturePhase.value = 2
        }

        if (capturePhase.value == 2) {
            kotlinx.coroutines.delay(500) // Extra delay for scrollable content

            // Capture as image using CareerPdfExportService
            coroutineScope.launch(Dispatchers.IO) {
                try {
                    val path = CareerPdfExportService.exportCareerToImage(
                        context = context,
                        person = person,
                        window = window
                    )

                    withContext(Dispatchers.Main) {
                        onCaptureComplete(path)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    withContext(Dispatchers.Main) {
                        onCaptureComplete("")
                    }
                }

                // Restore previous tab
                capturePhase.value = 0
                onTabChange(previousTabIndex.value)
            }
        }
    }
}
