package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.Transit
import com.julesmeister.orbitandchill.service.*

/**
 * Transit Planet Drawing - Planet markers, ticks, and labels for transit/outer ring
 * Handles rendering of transit planets in the outer ring at r=575
 */

/**
 * Draw transit planet markers in the outer ring (matching natal planet style)
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawTransitPlanets(
    ascendant: Double,
    transits: List<Transit>,
    textMeasurer: TextMeasurer,
    clickableRegions: MutableList<ClickableRegion>
) {
    val transitRadius = 575.0  // Position transit planets at r=575
    val circleRadius = 20f  // Same as natal planets
    val pointerStartRadius = 525.0  // Start from inner edge of transit ring
    val pointerEndRadius = 555.0  // End before planet (20px gap)

    val pointerColor = Color(0xFF475569)
    val retrogradeColor = Color(0xFFDC2626)

    transits.forEach { transit ->
        // Calculate full ecliptic longitude from sign and degree
        val signIndex = SIGN_NAMES.indexOfFirst { it.equals(transit.sign, ignoreCase = true) }
        if (signIndex == -1) return@forEach
        val longitude = (signIndex * 30.0) + transit.degree
        val pos = getCanvasCoordinates(longitude, ascendant, transitRadius)
        val pointerStart = getCanvasCoordinates(longitude, ascendant, pointerStartRadius)
        val pointerEnd = getCanvasCoordinates(longitude, ascendant, pointerEndRadius)

        // Normalize planet name for lookup (handle "North Node" -> "northNode", etc.)
        val normalizedName = transit.planetName.replace(" ", "").replaceFirstChar { it.lowercase() }
        val color = parseHexColor(PLANET_COLORS[normalizedName] ?: "#6B7280")
        val symbol = PLANET_SYMBOLS[normalizedName] ?: transit.planetName.first().toString().uppercase()

        // Pointer line (like natal planets)
        drawLine(
            color = pointerColor.copy(alpha = 0.8f),
            start = Offset(pointerStart.first.toFloat(), pointerStart.second.toFloat()),
            end = Offset(pointerEnd.first.toFloat(), pointerEnd.second.toFloat()),
            strokeWidth = 1.5f
        )

        // Dashed circle around planet (matching natal style)
        drawCircle(
            color = color.copy(alpha = 0.8f),
            radius = circleRadius,
            center = Offset(pos.first.toFloat(), pos.second.toFloat()),
            style = Stroke(
                width = 2f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(4f, 2f), 0f)
            )
        )

        // Planet symbol (matching natal font size)
        val fontSize = if (transit.planetName.lowercase() == "vertex") 8.sp else 11.sp
        val planetText = textMeasurer.measure(
            text = AnnotatedString(symbol),
            style = TextStyle(fontSize = fontSize, color = color)
        )
        drawText(
            textLayoutResult = planetText,
            topLeft = Offset(
                pos.first.toFloat() - planetText.size.width / 2,
                pos.second.toFloat() - planetText.size.height / 2
            )
        )

        // Retrograde indicator (positioned to the left of planet, matching natal style)
        if (transit.retrograde) {
            val retrogradePos = getCanvasCoordinates(longitude - 3.0, ascendant, transitRadius)
            val retrogradeText = textMeasurer.measure(
                text = AnnotatedString("℞"),
                style = TextStyle(fontSize = 7.sp, color = retrogradeColor, fontWeight = FontWeight.Bold)
            )
            drawText(
                textLayoutResult = retrogradeText,
                topLeft = Offset(
                    retrogradePos.first.toFloat() - retrogradeText.size.width / 2,
                    retrogradePos.second.toFloat() - retrogradeText.size.height / 2
                )
            )
        }

        // Add clickable region for transit planet
        clickableRegions.add(
            ClickableRegion.TransitPlanet(
                planetName = transit.planetName,
                center = pos,
                radius = 25.0  // Matching natal clickable radius
            )
        )
    }
}

/**
 * Draw transit planet ticks on both outer circle (r=610) and inner zodiac edge (r=420)
 */
internal fun DrawScope.drawTransitPlanetTicks(
    ascendant: Double,
    transits: List<Transit>
) {
    transits.forEach { transit ->
        // Calculate full ecliptic longitude from sign and degree (case-insensitive)
        val signIndex = SIGN_NAMES.indexOfFirst { it.equals(transit.sign, ignoreCase = true) }
        if (signIndex == -1) return@forEach
        val longitude = (signIndex * 30.0) + transit.degree
        val color = parseHexColor(PLANET_COLORS[transit.planetName.lowercase()] ?: "#6B7280")

        // Outer tick on transit ring (r=610)
        val outerRadius = 610.0
        val outerInnerRadius = 610.0 - 8.0
        val outerPos = getCanvasCoordinates(longitude, ascendant, outerRadius)
        val outerInnerPos = getCanvasCoordinates(longitude, ascendant, outerInnerRadius)

        drawLine(
            color = color,
            start = Offset(outerPos.first.toFloat(), outerPos.second.toFloat()),
            end = Offset(outerInnerPos.first.toFloat(), outerInnerPos.second.toFloat()),
            strokeWidth = 2.5f
        )

        // Inner tick on innermost house ring edge (r=210) - matching natal planet style
        val houseRingRadius = 210.0
        val tickInnerRadius = 200.0
        val houseRingPos = getCanvasCoordinates(longitude, ascendant, houseRingRadius)
        val tickInnerPos = getCanvasCoordinates(longitude, ascendant, tickInnerRadius)

        drawLine(
            color = color.copy(alpha = 0.9f),
            start = Offset(houseRingPos.first.toFloat(), houseRingPos.second.toFloat()),
            end = Offset(tickInnerPos.first.toFloat(), tickInnerPos.second.toFloat()),
            strokeWidth = 2.5f
        )

        // Add small circle at tick endpoint (matching natal style)
        drawCircle(
            color = color.copy(alpha = 0.9f),
            radius = 2.5f,
            center = Offset(tickInnerPos.first.toFloat(), tickInnerPos.second.toFloat())
        )
    }
}

/**
 * Draw transit planet degree labels outside the chart (at r=650+)
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawTransitPlanetLabels(
    ascendant: Double,
    transits: List<Transit>,
    textMeasurer: TextMeasurer
) {
    val labelRadius = 640.0  // Position labels closer to outer ring

    transits.forEach { transit ->
        // Calculate full ecliptic longitude from sign and degree (case-insensitive)
        val signIndex = SIGN_NAMES.indexOfFirst { it.equals(transit.sign, ignoreCase = true) }
        if (signIndex == -1) return@forEach
        val longitude = (signIndex * 30.0) + transit.degree
        val coords = getCanvasCoordinates(longitude, ascendant, labelRadius)

        // Format: Only degrees (e.g., "12°")
        val degree = transit.degree.toInt()
        val labelText = "${degree}°"

        val textLayoutResult = textMeasurer.measure(
            text = AnnotatedString(labelText),
            style = TextStyle(
                fontSize = 9.sp,
                color = Color(0xFF374151)
            )
        )

        drawText(
            textLayoutResult = textLayoutResult,
            topLeft = Offset(
                coords.first.toFloat() - textLayoutResult.size.width / 2,
                coords.second.toFloat() - textLayoutResult.size.height / 2
            )
        )
    }
}
