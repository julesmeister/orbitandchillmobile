package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.DasaPeriod
import com.julesmeister.orbitandchill.data.VedicEventNature
import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

private val AXIS_HEIGHT = 26.dp
private val LANE_HEIGHT = 40.dp
private val LANE_GAP = 6.dp
private val DAY_STRIP_HEIGHT = 16.dp
private val LABEL_WIDTH = 62.dp

/**
 * Horizontal life timeline. One lane per period layer (major → micro), plus a thin
 * day-quality strip. Bars are tinted by their ruling planet with a colored strip along
 * the bottom for favorable / mixed / challenging. The indigo line marks the focused date.
 */
@Composable
fun VedicTimeline(
    lanes: List<List<DasaPeriod>>,
    dayQuality: List<Triple<LocalDateTime, LocalDateTime, VedicEventNature>>,
    birthTime: LocalDateTime,
    visibleStart: Double,
    visibleSpan: Double,
    focusedDate: LocalDateTime,
    onPan: (Double) -> Unit,
    onZoom: (Float) -> Unit,
    onFocusYears: (Double) -> Unit
) {
    val measurer = rememberTextMeasurer()
    // Gesture detectors live across recompositions; read the latest values through these.
    val start = androidx.compose.runtime.rememberUpdatedState(visibleStart)
    val span = androidx.compose.runtime.rememberUpdatedState(visibleSpan)
    val onFocus = androidx.compose.runtime.rememberUpdatedState(onFocusYears)
    val onPanState = androidx.compose.runtime.rememberUpdatedState(onPan)
    val onZoomState = androidx.compose.runtime.rememberUpdatedState(onZoom)
    val labelColor = MaterialTheme.colorScheme.onSurfaceVariant

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .padding(vertical = 4.dp)
    ) {
        // Lane names, aligned with the canvas lanes.
        Column(Modifier.width(LABEL_WIDTH)) {
            Spacer(Modifier.height(AXIS_HEIGHT))
            lanes.indices.forEach { i ->
                val level = VedicStyle.level(i + 1)
                Column(Modifier.height(LANE_HEIGHT + LANE_GAP), verticalArrangement = Arrangement.Center) {
                    Text(level.plain.substringBefore("-").substringBefore(" "),style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                    Text(level.term, style = MaterialTheme.typography.labelSmall, color = labelColor)
                }
            }
            Box(Modifier.height(DAY_STRIP_HEIGHT + 4.dp), contentAlignment = Alignment.CenterStart) {
                Text("Days", style = MaterialTheme.typography.labelSmall, color = labelColor)
            }
        }

        val canvasHeight = AXIS_HEIGHT + (LANE_HEIGHT + LANE_GAP) * lanes.size + DAY_STRIP_HEIGHT + 4.dp
        Canvas(
            modifier = Modifier
                .weight(1f)
                .height(canvasHeight)
                .clip(RoundedCornerShape(12.dp))
                .semantics { contentDescription = "Life timeline. Drag to move through time, pinch to zoom, tap to focus a date." }
                .pointerInput(Unit) {
                    detectTapGestures { offset ->
                        onFocus.value(start.value + offset.x / size.width * span.value)
                    }
                }
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        onPanState.value(pan.x.toDouble() * span.value / size.width)
                        if (zoom != 1f) onZoomState.value(zoom)
                    }
                }
        ) {
            fun yearsOf(t: LocalDateTime) = ChronoUnit.DAYS.between(birthTime, t) / 365.25
            fun xOf(t: LocalDateTime) = ((yearsOf(t) - visibleStart) / visibleSpan * size.width).toFloat()

            drawRect(Color(0xFFF8FAFC))
            drawAxis(measurer, birthTime, visibleStart, visibleSpan, ::xOf, labelColor)

            var top = AXIS_HEIGHT.toPx()
            lanes.forEach { periods ->
                drawLane(measurer, periods, top, LANE_HEIGHT.toPx(), focusedDate, ::xOf)
                top += (LANE_HEIGHT + LANE_GAP).toPx()
            }

            // Day-quality strip: taller bars on better days.
            val stripTop = top + 2.dp.toPx()
            val stripH = DAY_STRIP_HEIGHT.toPx()
            dayQuality.forEach { (start, end, nature) ->
                val x1 = xOf(start); val x2 = xOf(end)
                if (x2 < 0f || x1 > size.width) return@forEach
                val h = stripH * when (nature) { VedicEventNature.Good -> 1f; VedicEventNature.Bad -> 0.55f; else -> 0.75f }
                drawRect(
                    VedicStyle.natureColor(nature).copy(alpha = 0.7f),
                    topLeft = Offset(x1, stripTop + stripH - h),
                    size = Size((x2 - x1 - 0.5f).coerceAtLeast(1f), h)
                )
            }

            // Today marker (dashed) and focus line (solid indigo).
            val todayX = xOf(LocalDateTime.now())
            if (todayX in 0f..size.width) {
                drawLine(
                    VedicStyle.Today, Offset(todayX, AXIS_HEIGHT.toPx() - 4.dp.toPx()), Offset(todayX, size.height),
                    strokeWidth = 1.5.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f))
                )
            }
            val fx = xOf(focusedDate)
            drawLine(VedicStyle.Focus, Offset(fx, AXIS_HEIGHT.toPx() - 6.dp.toPx()), Offset(fx, size.height), strokeWidth = 2.5.dp.toPx())
            drawCircle(VedicStyle.Focus, 5.dp.toPx(), Offset(fx, AXIS_HEIGHT.toPx() - 6.dp.toPx()))
        }
    }
}

private fun DrawScope.drawLane(
    measurer: TextMeasurer,
    periods: List<DasaPeriod>,
    top: Float,
    height: Float,
    focusedDate: LocalDateTime,
    xOf: (LocalDateTime) -> Float
) {
    val gap = 1.5.dp.toPx()
    val radius = CornerRadius(8.dp.toPx())
    val strip = 4.dp.toPx()
    periods.forEach { p ->
        val x1 = xOf(p.startTime).coerceAtLeast(-height)
        val x2 = xOf(p.endTime).coerceAtMost(size.width + height)
        if (x2 <= 0f || x1 >= size.width || x2 - x1 < 0.5f) return@forEach
        val left = x1 + gap / 2
        val w = (x2 - x1 - gap).coerceAtLeast(1f)
        val planet = VedicStyle.planetColor(p.lord)
        val nature = VedicStyle.natureColor(p.nature)

        drawRoundRect(planet.copy(alpha = 0.16f).compositeOver(OrbitWhite), Offset(left, top), Size(w, height), radius)
        drawRoundRect(nature, Offset(left, top + height - strip), Size(w, strip), CornerRadius(2.dp.toPx()))
        val focused = !focusedDate.isBefore(p.startTime) && focusedDate.isBefore(p.endTime)
        if (focused) drawRoundRect(planet, Offset(left, top), Size(w, height), radius, style = Stroke(2.dp.toPx()))

        // Planet label: full name, short name, or nothing, depending on room.
        val visibleLeft = left.coerceAtLeast(0f)
        val visibleW = (left + w).coerceAtMost(size.width) - visibleLeft
        val style = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = planet)
        val full = measurer.measure(p.lord.name, style)
        val text = when {
            full.size.width + 8.dp.toPx() <= visibleW -> full
            visibleW >= 22.dp.toPx() -> measurer.measure(VedicStyle.planetShort(p.lord), style)
            else -> null
        }
        text?.let {
            drawText(it, topLeft = Offset(visibleLeft + (visibleW - it.size.width) / 2f, top + (height - strip - it.size.height) / 2f))
        }
    }
}

private fun DrawScope.drawAxis(
    measurer: TextMeasurer,
    birthTime: LocalDateTime,
    visibleStart: Double,
    visibleSpan: Double,
    xOf: (LocalDateTime) -> Float,
    labelColor: Color
) {
    // Step in months, aligned to calendar boundaries so labels are round dates.
    val stepMonths = when {
        visibleSpan < 1.5 -> 1L
        visibleSpan < 4.0 -> 3L
        visibleSpan < 12.0 -> 12L
        visibleSpan < 35.0 -> 60L
        else -> 120L
    }
    val pattern = if (stepMonths < 12) "MMM ''yy" else "yyyy"
    val fmt = DateTimeFormatter.ofPattern(pattern)
    val start = birthTime.plusDays((visibleStart * 365.25).toLong())
    var tick = if (stepMonths >= 12) {
        val stepYears = (stepMonths / 12).toInt()
        LocalDateTime.of(start.year - start.year % stepYears, 1, 1, 0, 0)
    } else {
        LocalDateTime.of(start.year, ((start.monthValue - 1) / stepMonths.toInt()) * stepMonths.toInt() + 1, 1, 0, 0)
    }
    val style = TextStyle(fontSize = 10.sp, color = labelColor)
    val axisBottom = AXIS_HEIGHT.toPx()
    var guard = 0
    while (guard++ < 60) {
        val x = xOf(tick)
        if (x > size.width) break
        if (x >= 0f) {
            drawLine(labelColor.copy(alpha = 0.25f), Offset(x, axisBottom - 4.dp.toPx()), Offset(x, size.height), strokeWidth = 1f)
            val label = measurer.measure(tick.format(fmt), style)
            if (x + label.size.width < size.width) drawText(label, topLeft = Offset(x + 3.dp.toPx(), 2.dp.toPx()))
        }
        tick = tick.plusMonths(stepMonths)
    }
}
