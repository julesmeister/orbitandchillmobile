package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas

/**
 * Custom zodiac symbol rendering using SVG-style paths
 * Separated from ChartCanvasView for better organization
 */

/**
 * Draw custom zodiac symbol using SVG-style paths (matching WebView rendering)
 */
fun DrawScope.drawZodiacSymbolPath(
    index: Int,
    center: Offset,
    size: Float,
    color: Color
) {
    val scale = size / 20.0f  // Original SVG uses 20x20 viewBox
    val strokeWidth = 1.5f * scale

    drawIntoCanvas { canvas ->
        canvas.save()
        canvas.translate(center.x, center.y)
        canvas.scale(scale, scale)
        canvas.translate(-10f, -10f)  // Center the 20x20 viewBox

        val paint = Paint().apply {
            this.color = color
            this.style = PaintingStyle.Stroke
            this.strokeWidth = strokeWidth / scale
            this.strokeCap = StrokeCap.Round
            this.strokeJoin = StrokeJoin.Round
        }

        when (index) {
            0 -> drawAriesPath(canvas, paint)  // Aries
            1 -> drawTaurusPath(canvas, paint)  // Taurus
            2 -> drawGeminiPath(canvas, paint)  // Gemini
            3 -> drawCancerPath(canvas, paint)  // Cancer
            4 -> drawLeoPath(canvas, paint)  // Leo
            5 -> drawVirgoPath(canvas, paint)  // Virgo
            6 -> drawLibraPath(canvas, paint)  // Libra
            7 -> drawScorpioPath(canvas, paint)  // Scorpio
            8 -> drawSagittariusPath(canvas, paint)  // Sagittarius
            9 -> drawCapricornPath(canvas, paint)  // Capricorn
            10 -> drawAquariusPath(canvas, paint)  // Aquarius
            11 -> drawPiscesPath(canvas, paint)  // Pisces
        }

        canvas.restore()
    }
}

// Aries path
private fun drawAriesPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        // Left horn
        moveTo(2.8867f, 9.53f)
        cubicTo(2.4023f, 9.0455f, 2.0448f, 8.4489f, 1.846f, 7.7933f)
        cubicTo(1.6472f, 7.1376f, 1.6131f, 6.4431f, 1.7468f, 5.7711f)
        cubicTo(1.8805f, 5.0991f, 2.1779f, 4.4705f, 2.6125f, 3.9409f)
        cubicTo(3.0471f, 3.4113f, 3.6056f, 2.997f, 4.2387f, 2.7348f)
        cubicTo(4.8716f, 2.4726f, 5.5596f, 2.3705f, 6.2414f, 2.4376f)
        cubicTo(6.9232f, 2.5047f, 7.5781f, 2.7389f, 8.1478f, 3.1195f)
        cubicTo(8.7175f, 3.5001f, 9.1846f, 4.0153f, 9.5077f, 4.6195f)
        cubicTo(9.8308f, 5.2237f, 9.9999f, 5.8983f, 10.0005f, 6.5834f)

        // Vertical line down
        lineTo(10.0005f, 19.0834f)

        // Right horn (mirror of left)
        moveTo(10.0005f, 6.5834f)
        cubicTo(10.0016f, 5.8982f, 10.1707f, 5.2237f, 10.4938f, 4.6195f)
        cubicTo(10.817f, 4.0153f, 11.2839f, 3.5001f, 11.8537f, 3.1195f)
        cubicTo(12.4234f, 2.7389f, 13.0782f, 2.5047f, 13.76f, 2.4376f)
        cubicTo(14.4419f, 2.3705f, 15.1298f, 2.4726f, 15.7628f, 2.7348f)
        cubicTo(16.3958f, 2.997f, 16.9543f, 3.4113f, 17.389f, 3.9409f)
        cubicTo(17.8237f, 4.4705f, 18.121f, 5.0991f, 18.2547f, 5.7711f)
        cubicTo(18.3884f, 6.4431f, 18.3544f, 7.1376f, 18.1555f, 7.7933f)
        cubicTo(17.9567f, 8.4489f, 17.5992f, 9.0455f, 17.1148f, 9.53f)
        lineTo(17.1148f, 19.0834f)
    }
    canvas.drawPath(path, paint)
}

// Taurus path
private fun drawTaurusPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        // Top arc (horns)
        moveTo(15.555f, 1.9167f)
        cubicTo(15.555f, 3.39f, 14.9698f, 4.8029f, 13.928f, 5.8447f)
        cubicTo(12.8862f, 6.8865f, 11.4741f, 7.4726f, 10.0008f, 7.4726f)
        cubicTo(8.5276f, 7.4726f, 7.1138f, 6.8865f, 6.072f, 5.8447f)
        cubicTo(5.0302f, 4.8029f, 4.445f, 3.39f, 4.445f, 1.9167f)
    }
    canvas.drawPath(path, paint)

    // Bottom circle (face)
    val path2 = Path().apply {
        addOval(androidx.compose.ui.geometry.Rect(
            left = 10.001f - 5.5562f,
            top = 18.585f - 5.5562f,
            right = 10.001f + 5.5562f,
            bottom = 18.585f + 5.5562f
        ))
    }
    canvas.drawPath(path2, paint)
}

// Gemini path
private fun drawGeminiPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        // Left vertical line
        moveTo(5.8333f, 3.87f)
        lineTo(5.8333f, 17.13f)

        // Right vertical line
        moveTo(14.1667f, 3.87f)
        lineTo(14.1667f, 17.13f)

        // Top horizontal line
        moveTo(18.3333f, 1.907f)
        cubicTo(15.8f, 3.3706f, 12.9258f, 4.1412f, 10f, 4.1412f)
        cubicTo(7.0742f, 4.1412f, 4.2f, 3.3706f, 1.6667f, 1.907f)

        // Bottom horizontal line
        moveTo(18.3333f, 18.574f)
        cubicTo(15.7996f, 17.1114f, 12.9256f, 16.3414f, 10f, 16.3414f)
        cubicTo(7.0744f, 16.3414f, 4.2004f, 17.1114f, 1.6667f, 18.574f)
    }
    canvas.drawPath(path, paint)
}

// Cancer path
private fun drawCancerPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        // Right circle
        moveTo(18.333f, 10.5f)
        cubicTo(18.333f, 10.135f, 18.2612f, 9.7739f, 18.1217f, 9.4368f)
        cubicTo(17.9821f, 9.0997f, 17.7775f, 8.7934f, 17.5195f, 8.5354f)
        cubicTo(17.2615f, 8.2774f, 16.9552f, 8.0728f, 16.6181f, 7.9332f)
        cubicTo(16.281f, 7.7937f, 15.9198f, 7.7218f, 15.5549f, 7.7218f)
        cubicTo(15.1899f, 7.7218f, 14.8288f, 7.7937f, 14.4917f, 7.9332f)
        cubicTo(14.1546f, 8.0728f, 13.8483f, 8.2774f, 13.5903f, 8.5354f)
        cubicTo(13.3323f, 8.7934f, 13.1277f, 9.0997f, 12.9881f, 9.4368f)
        cubicTo(12.8484f, 9.7739f, 12.7766f, 10.135f, 12.7766f, 10.5f)

        // Left circle (mirrored)
        moveTo(7.2233f, 10.5f)
        cubicTo(7.223f, 10.865f, 7.1512f, 11.2261f, 7.0115f, 11.5632f)
        cubicTo(6.8719f, 11.9003f, 6.6673f, 12.2066f, 6.4093f, 12.4646f)
        cubicTo(6.1513f, 12.7226f, 5.845f, 12.9272f, 5.5079f, 13.0668f)
        cubicTo(5.1708f, 13.2065f, 4.8096f, 13.2783f, 4.4447f, 13.2783f)
    }
    canvas.drawPath(path, paint)
}

// Leo path
private fun drawLeoPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        moveTo(7.9167f, 12.583f)
        cubicTo(7.9167f, 10.4997f, 5.8334f, 8.4164f, 5.8334f, 6.333f)
        cubicTo(5.8334f, 5.2279f, 6.2724f, 4.1681f, 7.0538f, 3.3867f)
        cubicTo(7.8352f, 2.6053f, 8.895f, 2.1663f, 10f, 2.1663f)
        lineTo(10f, 18.583f)
    }
    canvas.drawPath(path, paint)
}

// Virgo path
private fun drawVirgoPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        moveTo(1.5f, 7.094f)
        lineTo(1.5f, 17.632f)
        moveTo(6.5f, 4.5f)
        lineTo(6.5f, 17.632f)
        moveTo(11.5f, 7.134f)
        lineTo(11.5f, 17.632f)
        moveTo(16.5f, 9.769f)
        lineTo(16.5f, 17.632f)
    }
    canvas.drawPath(path, paint)
}

// Libra path
private fun drawLibraPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        // Top line with arc
        moveTo(1.6667f, 10.5f)
        lineTo(18.3333f, 10.5f)

        // Bottom line
        moveTo(1.6667f, 14.6667f)
        lineTo(18.3333f, 14.6667f)
    }
    canvas.drawPath(path, paint)
}

// Scorpio path
private fun drawScorpioPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        moveTo(1.5f, 14.766f)
        lineTo(1.5f, 7.424f)
        lineTo(6.5f, 7.424f)
        lineTo(6.5f, 17.146f)
        lineTo(11.5f, 17.146f)
        lineTo(11.5f, 7.628f)
        lineTo(16.5f, 7.628f)
        lineTo(16.5f, 14.766f)
        lineTo(19f, 12.386f)
    }
    canvas.drawPath(path, paint)
}

// Sagittarius path
private fun drawSagittariusPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        // Arrow
        moveTo(6.25f, 6.75f)
        lineTo(13.75f, 14.25f)

        moveTo(2.5f, 18f)
        lineTo(17.5f, 3f)

        // Arrow head
        moveTo(17.5f, 3f)
        lineTo(13.75f, 3f)
        moveTo(17.5f, 3f)
        lineTo(17.5f, 6.75f)
    }
    canvas.drawPath(path, paint)
}

// Capricorn path
private fun drawCapricornPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        moveTo(1.4167f, 7.7217f)
        lineTo(4.1950f, 7.7217f)
        lineTo(6.9717f, 18.8337f)
        lineTo(9.7500f, 7.7217f)
        lineTo(15.305f, 7.7217f)
    }
    canvas.drawPath(path, paint)
}

// Aquarius path
private fun drawAquariusPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        // Top wave
        moveTo(1.6667f, 7.583f)
        cubicTo(2.22f, 7.031f, 2.969f, 6.722f, 3.75f, 6.722f)
        cubicTo(4.531f, 6.722f, 5.28f, 7.031f, 5.833f, 7.583f)
        cubicTo(6.386f, 8.135f, 7.135f, 8.444f, 7.916f, 8.444f)
        cubicTo(8.697f, 8.444f, 9.446f, 8.135f, 9.999f, 7.583f)
        cubicTo(10.552f, 7.031f, 11.301f, 6.722f, 12.082f, 6.722f)
        cubicTo(12.863f, 6.722f, 13.612f, 7.031f, 14.165f, 7.583f)
        cubicTo(14.718f, 8.135f, 15.467f, 8.444f, 16.248f, 8.444f)
        cubicTo(17.029f, 8.444f, 17.778f, 8.135f, 18.331f, 7.583f)

        // Bottom wave
        moveTo(1.6667f, 13.417f)
        cubicTo(2.22f, 12.865f, 2.969f, 12.556f, 3.75f, 12.556f)
        cubicTo(4.531f, 12.556f, 5.28f, 12.865f, 5.833f, 13.417f)
        cubicTo(6.386f, 13.969f, 7.135f, 14.278f, 7.916f, 14.278f)
        cubicTo(8.697f, 14.278f, 9.446f, 13.969f, 9.999f, 13.417f)
        cubicTo(10.552f, 12.865f, 11.301f, 12.556f, 12.082f, 12.556f)
        cubicTo(12.863f, 12.556f, 13.612f, 12.865f, 14.165f, 13.417f)
        cubicTo(14.718f, 13.969f, 15.467f, 14.278f, 16.248f, 14.278f)
        cubicTo(17.029f, 14.278f, 17.778f, 13.969f, 18.331f, 13.417f)
    }
    canvas.drawPath(path, paint)
}

// Pisces path
private fun drawPiscesPath(canvas: Canvas, paint: Paint) {
    val path = Path().apply {
        // Left arc
        moveTo(15.208f, 3.2833f)
        cubicTo(13.9413f, 4.0147f, 12.8894f, 5.0667f, 12.1581f, 6.3335f)
        cubicTo(11.4267f, 7.6003f, 11.0417f, 9.0373f, 11.0417f, 10.5f)
        cubicTo(11.0417f, 11.9627f, 11.4267f, 13.3997f, 12.1581f, 14.6665f)
        cubicTo(12.8894f, 15.9333f, 13.9413f, 16.9852f, 15.208f, 17.7167f)

        // Right arc
        moveTo(4.7913f, 17.7167f)
        cubicTo(6.058f, 16.9852f, 7.1099f, 15.9333f, 7.8413f, 14.6665f)
        cubicTo(8.5726f, 13.3997f, 8.9577f, 11.9627f, 8.9577f, 10.5f)
        cubicTo(8.9577f, 9.0373f, 8.5726f, 7.6003f, 7.8413f, 6.3335f)
        cubicTo(7.1099f, 5.0667f, 6.058f, 4.0147f, 4.7913f, 3.2833f)

        // Horizontal line
        moveTo(1.666f, 10.5f)
        lineTo(18.338f, 10.5f)
    }
    canvas.drawPath(path, paint)
}
