package com.julesmeister.orbitandchill.ui.components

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
        // Wait for all layers to be fully rendered
        kotlinx.coroutines.delay(300)

        // Capture header
        val headerBitmap = headerGraphicsLayer.toImageBitmap().asAndroidBitmap()

        // Capture chart
        val chartBitmap = chartGraphicsLayer.toImageBitmap().asAndroidBitmap()

        // Capture qualities
        val qualitiesBitmap = qualitiesGraphicsLayer.toImageBitmap().asAndroidBitmap()

        // Capture houses
        val housesBitmap = housesGraphicsLayer.toImageBitmap().asAndroidBitmap()

        // Capture all aspect pages
        val aspectsBitmaps = aspectsGraphicsLayers.map { layer ->
            layer.toImageBitmap().asAndroidBitmap()
        }

        // Capture matrix if currently shown
        var matrixBitmap: android.graphics.Bitmap? = null
        if (showMatrixView) {
            matrixBitmap = matrixGraphicsLayer.toImageBitmap().asAndroidBitmap()
        } else {
            // Temporarily enable matrix view to capture it
            onMatrixViewChange(true)
            kotlinx.coroutines.delay(500) // Wait for matrix to render
            matrixBitmap = matrixGraphicsLayer.toImageBitmap().asAndroidBitmap()
            onMatrixViewChange(false) // Restore original view
        }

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
