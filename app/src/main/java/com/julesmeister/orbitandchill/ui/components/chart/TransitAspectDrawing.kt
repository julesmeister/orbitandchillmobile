package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.data.Transit
import com.julesmeister.orbitandchill.service.*

/**
 * Transit Aspect Drawing - Aspect lines for transit charts
 * Handles transit-to-natal and transit-to-transit aspect rendering
 */

/**
 * Draw transit aspect lines connecting transit planets to natal planets (transit-to-natal)
 */
internal fun DrawScope.drawTransitAspectLines(
    ascendant: Double,
    transits: List<Transit>,
    natalPlanets: List<PlanetPosition>,
    natalHouses: List<HousePosition>,
    selectedAspects: Set<String>,
    showCelestialAspects: Boolean,
    clickableRegions: MutableList<ClickableRegion>
) {
    val transitRadius = 200.0  // Draw aspect lines in inner circle (matching natal aspects)
    val natalRadius = 200.0    // Both at r=200 for inner circle only

    // Calculate transit-to-natal aspects - pass natal houses to avoid empty list crash
    val transitAspects = com.julesmeister.orbitandchill.service.TransitService.calculateTransitAspects(
        transits = transits,
        natalPlanets = natalPlanets,
        houses = natalHouses  // Pass natal houses for house determination
    )

    // Filter based on selected aspects and celestial visibility
    val celestialPlanets = setOf("lilith", "chiron", "north node", "south node", "part of fortune", "vertex")
    val filteredAspects = transitAspects.filter { aspect ->
        val aspectType = aspect.aspectType.lowercase()
        val isSelected = selectedAspects.contains(aspectType)
        val isCelestial = celestialPlanets.contains(aspect.natalPlanet.lowercase())

        isSelected && (showCelestialAspects || !isCelestial)
    }

    // Draw aspect lines
    filteredAspects.forEach { aspect ->
        // Find transit planet position
        val transitPlanet = transits.find { it.planetName.equals(aspect.transitingPlanet, ignoreCase = true) }
        val natalPlanet = natalPlanets.find { it.name.equals(aspect.natalPlanet, ignoreCase = true) }

        if (transitPlanet != null && natalPlanet != null) {
            // Calculate full ecliptic longitude from sign and degree (case-insensitive!)
            val signIndex = SIGN_NAMES.indexOfFirst { it.equals(transitPlanet.sign, ignoreCase = true) }
            if (signIndex == -1) return@forEach
            val transitLongitude = (signIndex * 30.0) + transitPlanet.degree
            val transitCoords = getCanvasCoordinates(transitLongitude, ascendant, transitRadius)
            val natalCoords = getCanvasCoordinates(natalPlanet.longitude, ascendant, natalRadius)

            // Get aspect color and style (matching natal aspects)
            val aspectColor = when (aspect.aspectType.lowercase()) {
                "conjunction" -> Color(0xFFEF4444)  // Red
                "opposition" -> Color(0xFF3B82F6)   // Blue
                "trine" -> Color(0xFF10B981)        // Green
                "square" -> Color(0xFFF59E0B)       // Orange
                "sextile" -> Color(0xFF8B5CF6)      // Purple
                else -> Color(0xFF6B7280)           // Gray
            }

            // Get dash pattern based on aspect type (matching natal aspects)
            val pathEffect = when (aspect.aspectType.lowercase()) {
                "conjunction", "opposition" -> null  // Solid lines
                "trine", "sextile" -> PathEffect.dashPathEffect(floatArrayOf(4f, 2f), 0f)
                "square" -> PathEffect.dashPathEffect(floatArrayOf(8f, 4f), 0f)
                else -> PathEffect.dashPathEffect(floatArrayOf(2f, 2f), 0f)
            }

            // Draw line with reduced opacity for transit aspects
            val opacity = 0.5f
            drawLine(
                color = aspectColor.copy(alpha = opacity),
                start = Offset(transitCoords.first.toFloat(), transitCoords.second.toFloat()),
                end = Offset(natalCoords.first.toFloat(), natalCoords.second.toFloat()),
                strokeWidth = 1.5f,
                pathEffect = pathEffect
            )

            // Draw aspect shape at midpoint (matching natal aspects)
            val midX = (transitCoords.first + natalCoords.first) / 2f
            val midY = (transitCoords.second + natalCoords.second) / 2f
            drawAspectShape(
                center = Offset(midX.toFloat(), midY.toFloat()),
                aspectType = aspect.aspectType,
                color = aspectColor.copy(alpha = opacity),
                size = 12f
            )

            // Add clickable region
            clickableRegions.add(
                ClickableRegion.TransitAspect(
                    transitPlanet = aspect.transitingPlanet,
                    natalPlanet = aspect.natalPlanet,
                    aspectType = aspect.aspectType,
                    start = transitCoords,
                    end = natalCoords,
                    hitRadius = 10.0
                )
            )
        }
    }
}

/**
 * Draw transit-to-transit aspect lines (aspects between current transit planets in the sky)
 * These are different from transit-to-natal aspects - they show current celestial aspects
 */
internal fun DrawScope.drawTransitToTransitAspectLines(
    ascendant: Double,
    transits: List<Transit>,
    selectedAspects: Set<String>,
    clickableRegions: MutableList<ClickableRegion>
) {
    val transitRadius = 200.0  // Draw aspect lines in inner circle (matching other aspects)

    // Calculate transit-to-transit aspects
    val transitToTransitAspects = com.julesmeister.orbitandchill.service.TransitService.calculateTransitToTransitAspects(transits)

    // Filter based on selected aspects
    val filteredAspects = transitToTransitAspects.filter { aspect ->
        val aspectType = aspect.aspectType.lowercase()
        selectedAspects.contains(aspectType)
    }

    // Draw aspect lines
    filteredAspects.forEach { aspect ->
        // Find both transit planets
        val transit1 = transits.find { it.planetName.equals(aspect.transitingPlanet, ignoreCase = true) }
        val transit2 = transits.find { it.planetName.equals(aspect.natalPlanet, ignoreCase = true) }  // Using natalPlanet field for second transit

        if (transit1 != null && transit2 != null) {
            // Calculate full ecliptic longitude from sign and degree (case-insensitive!)
            val signIndex1 = SIGN_NAMES.indexOfFirst { it.equals(transit1.sign, ignoreCase = true) }
            val signIndex2 = SIGN_NAMES.indexOfFirst { it.equals(transit2.sign, ignoreCase = true) }
            if (signIndex1 == -1 || signIndex2 == -1) return@forEach

            val transit1Longitude = (signIndex1 * 30.0) + transit1.degree
            val transit2Longitude = (signIndex2 * 30.0) + transit2.degree
            val transit1Coords = getCanvasCoordinates(transit1Longitude, ascendant, transitRadius)
            val transit2Coords = getCanvasCoordinates(transit2Longitude, ascendant, transitRadius)

            // Get aspect color and style (same as transit-to-natal)
            val aspectColor = when (aspect.aspectType.lowercase()) {
                "conjunction" -> Color(0xFFEF4444)  // Red
                "opposition" -> Color(0xFF3B82F6)   // Blue
                "trine" -> Color(0xFF10B981)        // Green
                "square" -> Color(0xFFF59E0B)       // Orange
                "sextile" -> Color(0xFF8B5CF6)      // Purple
                else -> Color(0xFF6B7280)           // Gray
            }

            // Get dash pattern based on aspect type (same as other aspects)
            val pathEffect = when (aspect.aspectType.lowercase()) {
                "conjunction", "opposition" -> null  // Solid lines
                "trine", "sextile" -> PathEffect.dashPathEffect(floatArrayOf(4f, 2f), 0f)
                "square" -> PathEffect.dashPathEffect(floatArrayOf(8f, 4f), 0f)
                else -> PathEffect.dashPathEffect(floatArrayOf(2f, 2f), 0f)
            }

            // Draw line with slightly higher opacity than transit-to-natal (0.6 vs 0.5)
            val opacity = 0.6f
            drawLine(
                color = aspectColor.copy(alpha = opacity),
                start = Offset(transit1Coords.first.toFloat(), transit1Coords.second.toFloat()),
                end = Offset(transit2Coords.first.toFloat(), transit2Coords.second.toFloat()),
                strokeWidth = 1.5f,
                pathEffect = pathEffect
            )

            // Draw aspect shape at midpoint
            val midX = (transit1Coords.first + transit2Coords.first) / 2f
            val midY = (transit1Coords.second + transit2Coords.second) / 2f
            drawAspectShape(
                center = Offset(midX.toFloat(), midY.toFloat()),
                aspectType = aspect.aspectType,
                color = aspectColor.copy(alpha = opacity),
                size = 12f
            )

            // Add clickable region
            clickableRegions.add(
                ClickableRegion.TransitAspect(
                    transitPlanet = aspect.transitingPlanet,
                    natalPlanet = aspect.natalPlanet,  // This is actually the second transit planet
                    aspectType = aspect.aspectType,
                    start = transit1Coords,
                    end = transit2Coords,
                    hitRadius = 10.0
                )
            )
        }
    }
}
