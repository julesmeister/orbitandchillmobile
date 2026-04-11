package com.julesmeister.orbitandchill.ui.components.career

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.layer.GraphicsLayer
import kotlinx.coroutines.delay

/**
 * Career PDF Capture Helper - Handles bitmap capture for career analysis export
 * Captures career content sections for multi-page PDF export
 */
object CareerPdfCaptureHelper {

    /**
     * Process bitmap: Add white background and scale down if needed
     */
    fun processBitmap(bitmap: Bitmap, name: String): Bitmap {
        // Validate dimensions before processing
        if (bitmap.width <= 0 || bitmap.height <= 0) {
            throw IllegalStateException(
                "$name: Cannot process bitmap with invalid dimensions (${bitmap.width}x${bitmap.height}). " +
                "Content may not have fully rendered yet."
            )
        }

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
     * Capture career content sections for PDF export
     * Splits content into logical pages for the PDF
     */
    suspend fun captureCareerContent(
        overviewGraphicsLayer: GraphicsLayer,
        earthTriangleGraphicsLayer: GraphicsLayer,
        careerRulerGraphicsLayer: GraphicsLayer,
        elementalBalanceGraphicsLayer: GraphicsLayer,
        workStyleGraphicsLayer: GraphicsLayer,
        workEnvironmentGraphicsLayer: GraphicsLayer,
        careerPathsGraphicsLayer: GraphicsLayer,
        strengthsChallengesGraphicsLayer: GraphicsLayer,
        actionStepsGraphicsLayer: GraphicsLayer,
        stelliumGraphicsLayers: List<GraphicsLayer>,
        onCaptureComplete: (
            overviewBitmap: Bitmap,
            earthTriangleBitmap: Bitmap,
            careerRulerBitmap: Bitmap,
            elementalBalanceBitmap: Bitmap,
            workStyleBitmap: Bitmap,
            workEnvironmentBitmap: Bitmap,
            careerPathsBitmap: Bitmap,
            strengthsChallengesBitmap: Bitmap,
            actionStepsBitmap: Bitmap,
            stelliumBitmaps: List<Bitmap>
        ) -> Unit
    ) {
        // Give UI time to render
        delay(200)

        // Capture each section
        val overviewBitmap = processBitmap(
            overviewGraphicsLayer.toImageBitmap().asAndroidBitmap(), "CareerOverview"
        )
        val earthTriangleBitmap = processBitmap(
            earthTriangleGraphicsLayer.toImageBitmap().asAndroidBitmap(), "EarthTriangle"
        )
        val careerRulerBitmap = processBitmap(
            careerRulerGraphicsLayer.toImageBitmap().asAndroidBitmap(), "CareerRuler"
        )
        val elementalBalanceBitmap = processBitmap(
            elementalBalanceGraphicsLayer.toImageBitmap().asAndroidBitmap(), "ElementalBalance"
        )
        val workStyleBitmap = processBitmap(
            workStyleGraphicsLayer.toImageBitmap().asAndroidBitmap(), "WorkStyle"
        )
        val workEnvironmentBitmap = processBitmap(
            workEnvironmentGraphicsLayer.toImageBitmap().asAndroidBitmap(), "WorkEnvironment"
        )
        val careerPathsBitmap = processBitmap(
            careerPathsGraphicsLayer.toImageBitmap().asAndroidBitmap(), "CareerPaths"
        )
        val strengthsChallengesBitmap = processBitmap(
            strengthsChallengesGraphicsLayer.toImageBitmap().asAndroidBitmap(), "StrengthsChallenges"
        )
        val actionStepsBitmap = processBitmap(
            actionStepsGraphicsLayer.toImageBitmap().asAndroidBitmap(), "ActionSteps"
        )

        // Capture stellium cards if any
        val stelliumBitmaps = stelliumGraphicsLayers.mapIndexed { index, layer ->
            processBitmap(
                layer.toImageBitmap().asAndroidBitmap(), "Stellium-$index"
            )
        }

        onCaptureComplete(
            overviewBitmap,
            earthTriangleBitmap,
            careerRulerBitmap,
            elementalBalanceBitmap,
            workStyleBitmap,
            workEnvironmentBitmap,
            careerPathsBitmap,
            strengthsChallengesBitmap,
            actionStepsBitmap,
            stelliumBitmaps
        )
    }

    /**
     * Combine smaller sections into full-page bitmaps for PDF
     * This helps optimize the number of pages while keeping related content together
     */
    fun combineSectionsForPdf(
        overviewBitmap: Bitmap,
        earthTriangleBitmap: Bitmap,
        careerRulerBitmap: Bitmap,
        elementalBalanceBitmap: Bitmap,
        workStyleBitmap: Bitmap,
        workEnvironmentBitmap: Bitmap,
        careerPathsBitmap: Bitmap,
        strengthsChallengesBitmap: Bitmap,
        actionStepsBitmap: Bitmap,
        stelliumBitmaps: List<Bitmap>
    ): List<Bitmap> {
        val pages = mutableListOf<Bitmap>()

        // Page 1: Overview + Earth Triangle (if they fit well together)
        pages.add(combineTwoBitmapsVertically(overviewBitmap, earthTriangleBitmap, "Page1"))

        // Page 2: Career Ruler + Elemental Balance
        pages.add(combineTwoBitmapsVertically(careerRulerBitmap, elementalBalanceBitmap, "Page2"))

        // Page 3: Work Style + Work Environment
        pages.add(combineTwoBitmapsVertically(workStyleBitmap, workEnvironmentBitmap, "Page3"))

        // Page 4: Career Paths (usually larger)
        pages.add(careerPathsBitmap)

        // Page 5: Strengths & Challenges + Action Steps
        pages.add(combineTwoBitmapsVertically(strengthsChallengesBitmap, actionStepsBitmap, "Page5"))

        // Additional pages for stelliums (if any)
        stelliumBitmaps.forEach { pages.add(it) }

        return pages
    }

    /**
     * Combine two bitmaps vertically into one
     */
    private fun combineTwoBitmapsVertically(top: Bitmap, bottom: Bitmap, name: String): Bitmap {
        // Validate input bitmaps
        if (top.width <= 0 || top.height <= 0) {
            throw IllegalStateException("$name: Top bitmap has invalid dimensions (${top.width}x${top.height})")
        }
        if (bottom.width <= 0 || bottom.height <= 0) {
            throw IllegalStateException("$name: Bottom bitmap has invalid dimensions (${bottom.width}x${bottom.height})")
        }

        val maxWidth = maxOf(top.width, bottom.width)
        val totalHeight = top.height + bottom.height + 20 // 20px padding

        val combined = Bitmap.createBitmap(maxWidth, totalHeight, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(combined)
        canvas.drawColor(Color.WHITE)

        // Draw top bitmap centered
        val topLeft = (maxWidth - top.width) / 2f
        canvas.drawBitmap(top, topLeft, 0f, null)

        // Draw bottom bitmap centered with padding
        val bottomLeft = (maxWidth - bottom.width) / 2f
        canvas.drawBitmap(bottom, bottomLeft, (top.height + 20).toFloat(), null)

        println("✅ Combined $name: ${combined.width}x${combined.height}")

        // Clean up originals
        top.recycle()
        bottom.recycle()

        return combined
    }
}
