package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.*

/**
 * Aspect rendering functions for chart canvas
 */

/**
 * Draw aspect lines connecting planets
 */
internal fun DrawScope.drawAspectLines(
    ascendant: Double,
    chartData: NatalChartData,
    selectedAspects: Set<String>,
    showCelestialAspects: Boolean,
    clickableRegions: MutableList<ClickableRegion>
) {
    // Main planets only (exclude celestial points)
    val mainPlanets = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto")

    // Filter aspects
    val filteredAspects = chartData.aspects.filter { aspect ->
        val aspectTypeMatches = selectedAspects.contains(aspect.aspect.lowercase())

        if (showCelestialAspects) {
            aspectTypeMatches
        } else {
            mainPlanets.contains(aspect.planet1) &&
            mainPlanets.contains(aspect.planet2) &&
            aspectTypeMatches
        }
    }

    val aspectRadius = 200.0

    filteredAspects.forEach { aspect ->
        val planet1 = chartData.planets.find { it.name.equals(aspect.planet1, ignoreCase = true) }
        val planet2 = chartData.planets.find { it.name.equals(aspect.planet2, ignoreCase = true) }

        if (planet1 != null && planet2 != null) {
            val pos1 = getCanvasCoordinates(planet1.longitude, ascendant, aspectRadius)
            val pos2 = getCanvasCoordinates(planet2.longitude, ascendant, aspectRadius)

            // Stroke width varies based on applying/separating
            val strokeWidth = if (aspect.applying) 2.5f else 1.5f
            val opacity = if (aspect.applying) 0.8f else 0.6f

            // Get dash pattern based on aspect type
            val pathEffect = when (aspect.aspect.lowercase()) {
                "conjunction", "opposition" -> null
                "trine", "sextile" -> PathEffect.dashPathEffect(floatArrayOf(4f, 2f), 0f)
                "square" -> PathEffect.dashPathEffect(floatArrayOf(8f, 4f), 0f)
                else -> PathEffect.dashPathEffect(floatArrayOf(2f, 2f), 0f)
            }

            // Draw aspect line
            val color = parseHexColor(aspect.color)
            drawLine(
                color = color.copy(alpha = opacity),
                start = Offset(pos1.first.toFloat(), pos1.second.toFloat()),
                end = Offset(pos2.first.toFloat(), pos2.second.toFloat()),
                strokeWidth = strokeWidth,
                pathEffect = pathEffect
            )

            // Draw aspect shape at midpoint
            val midX = (pos1.first + pos2.first) / 2f
            val midY = (pos1.second + pos2.second) / 2f
            drawAspectShape(
                center = Offset(midX.toFloat(), midY.toFloat()),
                aspectType = aspect.aspect,
                color = color.copy(alpha = opacity),
                size = 8f
            )

            // Add clickable region
            clickableRegions.add(
                ClickableRegion.Aspect(
                    aspect = aspect,
                    start = pos1,
                    end = pos2,
                    hitRadius = 10.0
                )
            )
        }
    }
}

/**
 * Draw aspect shape symbol at midpoint
 */
internal fun DrawScope.drawAspectShape(
    center: Offset,
    aspectType: String,
    color: Color,
    size: Float
) {
    when (aspectType.lowercase()) {
        "square" -> {
            // Square shape
            val half = size / 2
            drawRect(
                color = color,
                topLeft = Offset(center.x - half, center.y - half),
                size = Size(size, size)
            )
        }
        "trine" -> {
            // Triangle shape
            val path = Path().apply {
                moveTo(center.x, center.y - size * 0.577f)
                lineTo(center.x - size * 0.5f, center.y + size * 0.289f)
                lineTo(center.x + size * 0.5f, center.y + size * 0.289f)
                close()
            }
            drawPath(path = path, color = color)
        }
        "sextile" -> {
            // Hexagon shape
            val path = Path().apply {
                for (i in 0 until 6) {
                    val angle = (i * 60.0 - 90.0) * PI / 180.0
                    val x = center.x + size * cos(angle).toFloat() * 0.8f
                    val y = center.y + size * sin(angle).toFloat() * 0.8f
                    if (i == 0) moveTo(x, y) else lineTo(x, y)
                }
                close()
            }
            drawPath(path = path, color = color)
        }
        "conjunction", "opposition" -> {
            // Circle
            drawCircle(
                color = color,
                radius = size * 0.67f,
                center = center
            )
        }
        else -> {
            // Diamond for minor aspects
            val path = Path().apply {
                moveTo(center.x, center.y - size * 0.5f)
                lineTo(center.x + size * 0.5f, center.y)
                lineTo(center.x, center.y + size * 0.5f)
                lineTo(center.x - size * 0.5f, center.y)
                close()
            }
            drawPath(path = path, color = color)
        }
    }
}

/**
 * Draw synastry (cross-chart) aspect lines connecting Person 1 and Person 2 planets
 */
internal fun DrawScope.drawSynastryAspectLines(
    ascendant: Double,
    chart1: NatalChartData,
    chart2: NatalChartData,
    selectedAspects: Set<String>,
    clickableRegions: MutableList<ClickableRegion>,
    showCelestialAspects: Boolean = false,
    selectedPlanets: Set<String> = emptySet()
) {
    // Calculate synastry aspects (with or without celestial points)
    val synastryAspects = com.julesmeister.orbitandchill.ui.screens.synastry.calculateSynastryAspects(
        chart1,
        chart2,
        includeCelestialPoints = showCelestialAspects
    )

    // Normalize selected planets for case-insensitive matching
    val selectedPlanetsLower = selectedPlanets.map { it.lowercase() }.toSet()
    val celestialNames = setOf("lilith", "northnode", "southnode", "partoffortune", "vertex", "chiron")

    // Filter by selected aspect types AND selected planets (with celestial toggle awareness)
    val filteredAspects = synastryAspects.filter { aspect ->
        val aspectTypeMatches = selectedAspects.contains(aspect.aspect.lowercase())
        val p1 = aspect.person1Planet.lowercase()
        val p2 = aspect.person2Planet.lowercase()
        val p1Selected = selectedPlanetsLower.isEmpty() || p1 in selectedPlanetsLower
        val p2Selected = selectedPlanetsLower.isEmpty() || p2 in selectedPlanetsLower
        val p1Celestial = p1 in celestialNames
        val p2Celestial = p2 in celestialNames
        // Non-celestials must be selected; celestials must be visible (toggle on or selected)
        val p1Visible = (p1Celestial && (showCelestialAspects || p1 in selectedPlanetsLower)) ||
            (!p1Celestial && p1Selected)
        val p2Visible = (p2Celestial && (showCelestialAspects || p2 in selectedPlanetsLower)) ||
            (!p2Celestial && p2Selected)
        aspectTypeMatches && p1Visible && p2Visible
    }

    // Radii for aspect lines
    val aspectRadius = 200.0  // Both planets draw aspect lines at same radius

    filteredAspects.forEach { aspect ->
        val planet1 = chart1.planets.find { it.name.equals(aspect.person1Planet, ignoreCase = true) }
        val planet2 = chart2.planets.find { it.name.equals(aspect.person2Planet, ignoreCase = true) }

        if (planet1 != null && planet2 != null) {
            val pos1 = getCanvasCoordinates(planet1.longitude, ascendant, aspectRadius)
            val pos2 = getCanvasCoordinates(planet2.longitude, ascendant, aspectRadius)

            // Stroke width varies based on applying/separating
            val strokeWidth = if (aspect.applying) 2.5f else 1.5f
            val opacity = if (aspect.applying) 0.8f else 0.6f

            // Get dash pattern based on aspect type
            val pathEffect = when (aspect.aspect.lowercase()) {
                "conjunction", "opposition" -> null
                "trine", "sextile" -> PathEffect.dashPathEffect(floatArrayOf(4f, 2f), 0f)
                "square" -> PathEffect.dashPathEffect(floatArrayOf(8f, 4f), 0f)
                else -> PathEffect.dashPathEffect(floatArrayOf(2f, 2f), 0f)
            }

            // Draw aspect line
            val color = parseHexColor(aspect.color)
            drawLine(
                color = color.copy(alpha = opacity),
                start = Offset(pos1.first.toFloat(), pos1.second.toFloat()),
                end = Offset(pos2.first.toFloat(), pos2.second.toFloat()),
                strokeWidth = strokeWidth,
                pathEffect = pathEffect
            )

            // Draw aspect shape at midpoint
            val midX = (pos1.first + pos2.first) / 2f
            val midY = (pos1.second + pos2.second) / 2f
            drawAspectShape(
                center = Offset(midX.toFloat(), midY.toFloat()),
                aspectType = aspect.aspect,
                color = color.copy(alpha = opacity),
                size = 8f
            )
        }
    }
}
