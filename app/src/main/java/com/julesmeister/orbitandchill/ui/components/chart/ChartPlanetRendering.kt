package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.PLANET_COLORS
import com.julesmeister.orbitandchill.service.PLANET_SYMBOLS

/**
 * Planet rendering functions for chart canvas
 */

/**
 * Helper function to determine if a planet is a celestial point
 */
private fun isCelestialPoint(planetName: String): Boolean {
    val normalized = planetName.lowercase().replace(" ", "")
    return normalized in listOf("lilith", "northnode", "southnode", "partoffortune", "vertex", "chiron")
}

/**
 * Draw planet info stacks (degrees, zodiac symbols, minutes, retrograde indicators)
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawPlanetInfoStacks(
    ascendant: Double,
    chartData: NatalChartData,
    textMeasurer: TextMeasurer,
    selectedPlanets: Set<String> = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto"),
    showCelestialPoints: Boolean = false
) {
    val degreesColor = Color(0xFF374151)
    val minutesColor = Color(0xFF64748B)
    val retrogradeColor = Color(0xFFDC2626)

    val selectedPlanetsLower = selectedPlanets.map { it.lowercase() }.toSet()

    // Filter planets based on:
    // 1. Apply planet filter (selected planets)
    // 2. Filter celestial points based on showCelestialPoints flag
    chartData.planets.filter { planet ->
        val normalized = planet.name.lowercase()
        val isCelestial = isCelestialPoint(planet.name)

        // Include only if in selected planets
        if (normalized !in selectedPlanetsLower && !isCelestial) return@filter false

        // Filter celestial points based on toggle (but always show if explicitly selected)
        if (isCelestial && !showCelestialPoints && normalized !in selectedPlanetsLower) return@filter false

        true
    }.forEach { planet ->
        val longitude = planet.longitude

        // Calculate degree and minute within sign
        val degreeInSign = (longitude % 30).toInt()
        val minuteInSign = (((longitude % 30) - degreeInSign) * 60).toInt()

        // Get zodiac sign index
        val signIndex = (longitude / 30).toInt() % 12

        // Position info at different radii - more generous spacing for readability
        // Planets are at r=380, so info stack goes INWARD (smaller radius = away from planets)
        val degreesPos = getCanvasCoordinates(longitude, ascendant, 340.0)  // First layer inward from planets
        val signPos = getCanvasCoordinates(longitude, ascendant, 315.0)     // Under degrees with more space (25 units)
        val minutesPos = getCanvasCoordinates(longitude, ascendant, 292.0)  // Under zodiac with space (23 units)
        // Retrograde at smaller radius (closer to center = below in radial layout)
        val retrogradePos = getCanvasCoordinates(longitude, ascendant, 274.0) // Below minutes (18 units)

        // Degrees text
        val degreesText = textMeasurer.measure(
            text = AnnotatedString("${degreeInSign}°"),
            style = TextStyle(fontSize = 7.sp, color = degreesColor, fontWeight = FontWeight.SemiBold)
        )
        drawText(
            textLayoutResult = degreesText,
            topLeft = Offset(
                degreesPos.first.toFloat() - degreesText.size.width / 2,
                degreesPos.second.toFloat() - degreesText.size.height / 2
            )
        )

        // Zodiac sign symbol using custom font
        val signSymbol = getZodiacFontChar(signIndex)
        val signText = textMeasurer.measure(
            text = AnnotatedString(signSymbol),
            style = TextStyle(
                fontSize = 9.sp,
                color = degreesColor,
                fontFamily = com.julesmeister.orbitandchill.ui.components.zodiacFontFamily
            )
        )
        drawText(
            textLayoutResult = signText,
            topLeft = Offset(
                signPos.first.toFloat() - signText.size.width / 2,
                signPos.second.toFloat() - signText.size.height / 2
            )
        )

        // Minutes text
        val minutesText = textMeasurer.measure(
            text = AnnotatedString("${minuteInSign}'"),
            style = TextStyle(fontSize = 6.sp, color = minutesColor)
        )
        drawText(
            textLayoutResult = minutesText,
            topLeft = Offset(
                minutesPos.first.toFloat() - minutesText.size.width / 2,
                minutesPos.second.toFloat() - minutesText.size.height / 2
            )
        )

        // Retrograde indicator - positioned at smaller radius (radially inward = "below" minutes)
        if (planet.retrograde) {
            val retrogradeText = textMeasurer.measure(
                text = AnnotatedString("℞"),
                style = TextStyle(fontSize = 5.sp, color = retrogradeColor, fontWeight = FontWeight.Bold)
            )
            drawText(
                textLayoutResult = retrogradeText,
                topLeft = Offset(
                    retrogradePos.first.toFloat() - retrogradeText.size.width / 2,
                    retrogradePos.second.toFloat() - retrogradeText.size.height / 2
                )
            )
        }
    }
}

/**
 * Draw planet markers with dashed circles and symbols
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawPlanetMarkers(
    ascendant: Double,
    chartData: NatalChartData,
    textMeasurer: TextMeasurer,
    clickableRegions: MutableList<ClickableRegion>,
    selectedPlanets: Set<String> = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto"),
    showCelestialPoints: Boolean = false
) {
    val planetRadius = 380.0
    val circleRadius = 20f
    val pointerStartRadius = 420.0
    val pointerEndRadius = 405.0

    val retrogradeColor = Color(0xFFFF0000)
    val pointerColor = Color(0xFF475569)

    val selectedPlanetsLower = selectedPlanets.map { it.lowercase() }.toSet()

    // Filter planets based on:
    // 1. Apply planet filter (selected planets)
    // 2. Filter celestial points based on showCelestialPoints flag
    chartData.planets.filter { planet ->
        val normalized = planet.name.lowercase()
        val isCelestial = isCelestialPoint(planet.name)

        // Include only if in selected planets
        if (normalized !in selectedPlanetsLower && !isCelestial) return@filter false

        // Filter celestial points based on toggle (but always show if explicitly selected)
        if (isCelestial && !showCelestialPoints && normalized !in selectedPlanetsLower) return@filter false

        true
    }.forEach { planet ->
        val pos = getCanvasCoordinates(planet.longitude, ascendant, planetRadius)
        val pointerStart = getCanvasCoordinates(planet.longitude, ascendant, pointerStartRadius)
        val pointerEnd = getCanvasCoordinates(planet.longitude, ascendant, pointerEndRadius)

        // Normalize planet name for lookup (handle "North Node" -> "northNode", etc.)
        val normalizedName = planet.name.replace(" ", "").replaceFirstChar { it.lowercase() }
        val color = parseHexColor(PLANET_COLORS[normalizedName] ?: "#333333")
        val symbol = PLANET_SYMBOLS[normalizedName] ?: planet.name.first().toString().uppercase()

        // Pointer line
        drawLine(
            color = pointerColor.copy(alpha = 0.8f),
            start = Offset(pointerStart.first.toFloat(), pointerStart.second.toFloat()),
            end = Offset(pointerEnd.first.toFloat(), pointerEnd.second.toFloat()),
            strokeWidth = 1.5f
        )

        // Dashed circle around planet
        drawCircle(
            color = color.copy(alpha = 0.8f),
            radius = circleRadius,
            center = Offset(pos.first.toFloat(), pos.second.toFloat()),
            style = Stroke(
                width = 2f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(4f, 2f), 0f)
            )
        )

        // Planet symbol
        val fontSize = if (planet.name == "vertex") 8.sp else 11.sp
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

        // Add clickable region
        clickableRegions.add(
            ClickableRegion.Planet(
                planetName = planet.name,
                center = pos,
                radius = 25.0
            )
        )
    }
}

/**
 * Draw planet ticks on inner circle edge
 */
internal fun DrawScope.drawPlanetTicks(
    ascendant: Double,
    chartData: NatalChartData,
    selectedPlanets: Set<String> = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto"),
    showCelestialPoints: Boolean = false
) {
    val innerCircleRadius = 210.0
    val tickInnerRadius = 200.0

    val selectedPlanetsLower = selectedPlanets.map { it.lowercase() }.toSet()

    // Filter planets based on:
    // 1. Apply planet filter (selected planets)
    // 2. Filter celestial points based on showCelestialPoints flag
    chartData.planets.filter { planet ->
        val normalized = planet.name.lowercase()
        val isCelestial = isCelestialPoint(planet.name)

        // Include only if in selected planets
        if (normalized !in selectedPlanetsLower && !isCelestial) return@filter false

        // Filter celestial points based on toggle (but always show if explicitly selected)
        if (isCelestial && !showCelestialPoints && normalized !in selectedPlanetsLower) return@filter false

        true
    }.forEach { planet ->
        val longitude = planet.longitude
        val color = parseHexColor(PLANET_COLORS[planet.name] ?: "#333333")

        // Calculate tick position
        val tickOuter = getCanvasCoordinates(longitude, ascendant, innerCircleRadius)
        val tickInner = getCanvasCoordinates(longitude, ascendant, tickInnerRadius)

        // Draw tick line
        drawLine(
            color = color.copy(alpha = 0.9f),
            start = Offset(tickOuter.first.toFloat(), tickOuter.second.toFloat()),
            end = Offset(tickInner.first.toFloat(), tickInner.second.toFloat()),
            strokeWidth = 2.5f
        )

        // Add small circle at tick endpoint
        drawCircle(
            color = color.copy(alpha = 0.9f),
            radius = 2.5f,
            center = Offset(tickInner.first.toFloat(), tickInner.second.toFloat())
        )
    }
}
