package com.julesmeister.orbitandchill.ui.components.pdfexport

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlin.math.sin

/**
 * Draw wavy gradient background (static version for drawBehind)
 */
internal fun DrawScope.drawWavyBackground() {
    // Background gradient
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(
                Color(0xFF1A1A2E),
                Color(0xFF16213E),
                Color(0xFF0F3460)
            )
        )
    )

    // Wavy layers (static)
    drawWavyLayer(
        color = Color(0xFF533483).copy(alpha = 0.3f),
        amplitude = 40f,
        frequency = 2f,
        phase = 0f,
        yOffset = size.height * 0.3f
    )

    drawWavyLayer(
        color = Color(0xFF7B2CBF).copy(alpha = 0.2f),
        amplitude = 30f,
        frequency = 3f,
        phase = 60f,
        yOffset = size.height * 0.5f
    )

    drawWavyLayer(
        color = Color(0xFF9D4EDD).copy(alpha = 0.15f),
        amplitude = 25f,
        frequency = 4f,
        phase = 120f,
        yOffset = size.height * 0.7f
    )
}

/**
 * Draw a single wavy layer
 */
private fun DrawScope.drawWavyLayer(
    color: Color,
    amplitude: Float,
    frequency: Float,
    phase: Float,
    yOffset: Float
) {
    val path = Path().apply {
        moveTo(0f, yOffset)

        val width = size.width
        val step = 5f
        var x = 0f

        while (x <= width) {
            val y = yOffset + amplitude * sin((x / width * frequency + phase / 60f) * Math.PI * 2).toFloat()
            lineTo(x, y)
            x += step
        }

        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }

    drawPath(path, color)
}
