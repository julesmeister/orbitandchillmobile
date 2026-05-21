package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.sin

// ── Wavy Divider ──────────────────────────────────────────────────────────────

/**
 * Wavy divider composable - draws a sinusoidal wave line
 * Based on LifeStory styling: amplitude=3.dp, wavelength=20.dp
 */
@Composable
fun WavyDivider(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
    amplitude: Dp = 3.dp,
    wavelength: Dp = 20.dp,
    strokeWidth: Dp = 2.dp
) {
    val amplitudePx = with(LocalDensity.current) { amplitude.toPx() }
    val wavelengthPx = with(LocalDensity.current) { wavelength.toPx() }
    val strokeWidthPx = with(LocalDensity.current) { strokeWidth.toPx() }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height((amplitude * 2) + 4.dp)
    ) {
        val width = size.width
        val height = size.height
        val centerY = height / 2

        val path = Path().apply {
            moveTo(0f, centerY)

            var x = 0f
            while (x < width) {
                val y = centerY + sin((x / wavelengthPx) * 2 * kotlin.math.PI).toFloat() * amplitudePx
                lineTo(x, y)
                x += 4f
            }
        }

        drawPath(
            path = path,
            color = color,
            style = Stroke(width = strokeWidthPx, cap = StrokeCap.Round)
        )
    }
}
