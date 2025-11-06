package com.julesmeister.orbitandchill.ui.components

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.layer.GraphicsLayer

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
        matrixGraphicsLayer = matrixGraphicsLayer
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
    val matrixGraphicsLayer: GraphicsLayer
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
