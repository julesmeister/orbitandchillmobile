@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.DasaPeriod
import com.julesmeister.orbitandchill.data.VedicEventNature
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit
import kotlin.math.*

@Composable
fun VedicWheelCanvas(
    visibleL1: List<DasaPeriod>,
    visibleL2: List<DasaPeriod>,
    visibleL3: List<DasaPeriod>,
    visibleL4: List<DasaPeriod>,
    selectedLevel: Int,
    visibleSpan: Double,
    visibleStart: Double,
    totalSpanYears: Double,
    timeOffsetYears: Double,
    zoomScale: Float,
    muhurthaRange: List<Triple<LocalDateTime, LocalDateTime, VedicEventNature>>,
    birthTime: LocalDateTime,
    surfaceColor: Color,
    onSurfaceColor: Color,
    primaryColor: Color,
    goodColor: Color,
    neutralColor: Color,
    badColor: Color,
    onTapToCenter: (Double) -> Unit,
    onDrag: (Double) -> Unit,
    onZoom: (Float) -> Unit
) {
    fun timeToFraction(lt: LocalDateTime): Float {
        val d = ChronoUnit.DAYS.between(birthTime, lt).toDouble() / 365.25
        return ((d - visibleStart) / visibleSpan).coerceIn(0.0, 1.0).toFloat()
    }

    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Canvas(
            modifier = Modifier.size(340.dp)
                .pointerInput(Unit) {
                    detectTapGestures { offset ->
                        val cx = size.width / 2f; val cy = size.height / 2f
                        val angle = atan2((offset.y - cy).toDouble(), (offset.x - cx).toDouble()) * 180.0 / PI
                        val tapFraction = (((angle + 90.0 + 360.0) % 360.0) / 360.0).coerceIn(0.0, 1.0)
                        val tapTimeYears = visibleStart + tapFraction * visibleSpan
                        onTapToCenter(tapTimeYears - visibleSpan / 2)
                    }
                }
                .pointerInput(zoomScale) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        onDrag(pan.x.toDouble() * visibleSpan / size.width.toDouble())
                        if (zoom != 1f) onZoom(zoom)
                    }
                }
        ) {
            val cx = size.width / 2; val cy = size.height / 2
            val maxR = min(cx, cy) * 0.92f
            val numDasaRings = selectedLevel.coerceIn(1, 4)
            val numRings = numDasaRings + 1  // +1 for muhurtha outer ring
            val ringWidth = maxR / numRings
            val centerR = maxR - ringWidth * numRings

            fun drawRing(periods: List<DasaPeriod>, innerR: Float, outerR: Float) {
                if (periods.isEmpty()) return
                periods.forEach { p ->
                    val s = timeToFraction(p.startTime)
                    val e = timeToFraction(p.endTime)
                    if (e <= s) return@forEach
                    val startAngle = s * 360f - 90f
                    val sweep = ((e - s) * 360f).coerceAtLeast(0.5f)
                    val c = when (p.nature) { VedicEventNature.Good -> goodColor; VedicEventNature.Bad -> badColor; else -> neutralColor }
                    drawArc(c.copy(alpha = 0.82f), startAngle, sweep, true,
                        Offset(cx - outerR, cy - outerR), Size(outerR * 2, outerR * 2))
                }
                drawArc(onSurfaceColor.copy(alpha = 0.12f), 0f, 360f, false,
                    Offset(cx - outerR, cy - outerR), Size(outerR * 2, outerR * 2), style = Stroke(1f))
                drawArc(onSurfaceColor.copy(alpha = 0.08f), 0f, 360f, false,
                    Offset(cx - innerR, cy - innerR), Size(innerR * 2, innerR * 2), style = Stroke(1f))
            }

            // Dasa rings drawn from inside out (sunburst hierarchy)
            // Ring 0 (innermost): Dasa (level 1)
            // Ring 1: Bhukti (level 2) — if selectedLevel >= 2
            // Ring 2: Antaram (level 3) — if selectedLevel >= 3
            // Ring 3: Sukshma (level 4) — if selectedLevel >= 4
            // Ring N (outermost): Muhurtha — always visible
            drawRing(visibleL1, centerR, centerR + ringWidth)
            if (numDasaRings >= 2) drawRing(visibleL2, centerR + ringWidth, centerR + ringWidth * 2)
            if (numDasaRings >= 3) drawRing(visibleL3, centerR + ringWidth * 2, centerR + ringWidth * 3)
            if (numDasaRings >= 4) drawRing(visibleL4, centerR + ringWidth * 3, centerR + ringWidth * 4)

            // Muhurtha ring (outermost, always visible)
            val muhurthaInnerR = centerR + ringWidth * numDasaRings
            val muhurthaOuterR = maxR
            muhurthaRange.forEach { (start, end, nature) ->
                val s = timeToFraction(start)
                val e = timeToFraction(end)
                if (e <= s || s < 0f || e > 1f) return@forEach
                val startAngle = s * 360f - 90f
                val sweep = ((e - s) * 360f).coerceAtLeast(0.5f)
                val c = when (nature) { VedicEventNature.Good -> goodColor.copy(alpha = 0.55f); VedicEventNature.Bad -> badColor.copy(alpha = 0.55f); else -> neutralColor.copy(alpha = 0.55f) }
                drawArc(c, startAngle, sweep, true,
                    Offset(cx - muhurthaOuterR, cy - muhurthaOuterR), Size(muhurthaOuterR * 2, muhurthaOuterR * 2))
            }
            drawArc(onSurfaceColor.copy(alpha = 0.12f), 0f, 360f, false,
                Offset(cx - muhurthaOuterR, cy - muhurthaOuterR), Size(muhurthaOuterR * 2, muhurthaOuterR * 2), style = Stroke(1f))
            drawArc(onSurfaceColor.copy(alpha = 0.08f), 0f, 360f, false,
                Offset(cx - muhurthaInnerR, cy - muhurthaInnerR), Size(muhurthaInnerR * 2, muhurthaInnerR * 2), style = Stroke(1f))

            // Center
            if (centerR > 8f) {
                drawCircle(surfaceColor, centerR - 2f, Offset(cx, cy))
                drawCircle(onSurfaceColor.copy(alpha = 0.15f), centerR - 1.5f, Offset(cx, cy), style = Stroke(1.5f))
            }
            val levelName = when (numDasaRings) { 1 -> "Dasa"; 2 -> "Bhukti"; 3 -> "Antaram"; 4 -> "Sukshma"; else -> "" }
            drawContext.canvas.nativeCanvas.drawText(levelName, cx, cy + 5f,
                android.graphics.Paint().apply {
                    color = toArgb(onSurfaceColor.copy(alpha = 0.7f))
                    textSize = 24f; textAlign = android.graphics.Paint.Align.CENTER; isFakeBoldText = true; isAntiAlias = true
                })

            // Tick marks
            val tickColor = onSurfaceColor.copy(alpha = 0.15f)
            val tickInterval = when { visibleSpan < 2.0 -> 1.0/12; visibleSpan < 6.0 -> 0.25; visibleSpan < 15.0 -> 1.0; visibleSpan < 50.0 -> 5.0; else -> 10.0 }
            val tickCount = (visibleSpan / tickInterval).toInt().coerceAtMost(100)
            for (i in 0..tickCount) {
                val frac = i.toFloat() / tickCount
                val angle = (frac * 360f - 90f) * PI.toFloat() / 180f
                val tickLen = if (i % 5 == 0) 6f else 3f
                drawLine(tickColor, Offset(cx + cos(angle) * (maxR + 2f), cy + sin(angle) * (maxR + 2f)),
                    Offset(cx + cos(angle) * (maxR + 2f + tickLen), cy + sin(angle) * (maxR + 2f + tickLen)), 1f)
            }

            // Triangle pointer
            val tipX = cx; val tipY = cy + maxR + 16f
            val triPath = Path().apply {
                moveTo(tipX, tipY); lineTo(tipX - 10f, tipY + 15f); lineTo(tipX + 10f, tipY + 15f); close()
            }
            drawPath(triPath, primaryColor)
        }
    }
}

private fun toArgb(color: Color): Int = android.graphics.Color.argb(
    (color.alpha * 255).toInt(), (color.red * 255).toInt(), (color.green * 255).toInt(), (color.blue * 255).toInt()
)
