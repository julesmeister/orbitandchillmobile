package com.julesmeister.orbitandchill.ui.components.chart

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.layer.GraphicsLayer
import kotlinx.coroutines.delay

/**
 * PDF Capture Helper - Handles bitmap capture and processing for PDF export
 * Captures all chart components with white backgrounds and memory optimization
 */
object ChartPdfCaptureHelper {

    /**
     * Process bitmap: Add white background and scale down if needed
     */
    fun processBitmap(bitmap: Bitmap, name: String): Bitmap {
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

    /**
     * Capture all chart components for PDF export
     * Handles auto-toggle to capture both natal chart and Matrix chart
     */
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
            headerBitmap: Bitmap,
            chartBitmap: Bitmap,
            qualitiesBitmap: Bitmap,
            housesBitmap: Bitmap,
            aspectsBitmaps: List<Bitmap>,
            matrixBitmap: Bitmap?
        ) -> Unit
    ) {
        // Remember original Matrix view state
        val wasMatrixViewActive = showMatrixView

        // Step 1: Capture natal chart first (if Matrix was active, switch to natal temporarily)
        if (wasMatrixViewActive) {
            onMatrixViewChange(false)
            delay(200)  // Let natal chart render
        }

        // Give UI time to render all tabs
        delay(100)

        // Capture natal chart components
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
        delay(1000)  // Give Matrix canvas extra time to render (it's a complex Canvas drawing)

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

        onCaptureComplete(headerBitmap, chartBitmap, qualitiesBitmap, housesBitmap, aspectsBitmaps, matrixBitmap)
    }
}
