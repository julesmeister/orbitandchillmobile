package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextMeasurer
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Transit

/**
 * Synastry Drawing - Synastry-specific rendering functions
 * Reuses transit rendering functions for Person 2's chart in outer ring
 */

private val CELESTIAL_POINT_NAMES = setOf("lilith", "northnode", "southnode", "partoffortune", "vertex", "chiron")

private fun isSynastryCelestialPoint(planetName: String): Boolean {
    val normalized = planetName.lowercase().replace(" ", "")
    return normalized in CELESTIAL_POINT_NAMES
}

/**
 * Draw synastry planets (person 2) in outer ring - reuses transit planet rendering
 * Filters out planets not in selectedPlanets (case-insensitive)
 * Also filters out celestial points when showCelestialAspects is false
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawSynastryPlanets(
    ascendant: Double,
    synastryChartData: NatalChartData,
    textMeasurer: TextMeasurer,
    clickableRegions: MutableList<ClickableRegion>,
    selectedPlanets: Set<String> = emptySet(),
    showCelestialAspects: Boolean = false
) {
    val selectedPlanetsLower = selectedPlanets.map { it.lowercase() }.toSet()
    // Convert NatalChartData planets to Transit format for rendering
    val synastryAsTransits = synastryChartData.planets
        .filter { planet ->
            val normalized = planet.name.lowercase()
            val isCelestial = isSynastryCelestialPoint(planet.name)
            val matchesSelected = selectedPlanetsLower.isEmpty() || normalized in selectedPlanetsLower
            // Hide celestials unless the toggle is on or they're explicitly selected
            val celestialVisible = showCelestialAspects || normalized in selectedPlanetsLower
            // Non-celestials must be selected; celestials must be visible (toggle on or selected)
            (!isCelestial && matchesSelected) || (isCelestial && celestialVisible)
        }
        .map { planet ->
            // Calculate degree within sign from full longitude
            val degreeInSign = planet.longitude % 30.0

            Transit(
                planetName = planet.name,
                sign = planet.sign,
                degree = degreeInSign,
                retrograde = planet.retrograde,
                transitDateTime = java.time.LocalDateTime.now()  // Dummy value, not used for rendering
            )
        }
    drawTransitPlanets(ascendant, synastryAsTransits, textMeasurer, clickableRegions)
}

/**
 * Draw synastry planet ticks - reuses transit tick rendering
 */
internal fun DrawScope.drawSynastryPlanetTicks(
    ascendant: Double,
    synastryChartData: NatalChartData,
    selectedPlanets: Set<String> = emptySet(),
    showCelestialAspects: Boolean = false
) {
    val selectedPlanetsLower = selectedPlanets.map { it.lowercase() }.toSet()
    val synastryAsTransits = synastryChartData.planets
        .filter { planet ->
            val normalized = planet.name.lowercase()
            val isCelestial = isSynastryCelestialPoint(planet.name)
            val matchesSelected = selectedPlanetsLower.isEmpty() || normalized in selectedPlanetsLower
            val celestialVisible = showCelestialAspects || normalized in selectedPlanetsLower
            (!isCelestial && matchesSelected) || (isCelestial && celestialVisible)
        }
        .map { planet ->
            val degreeInSign = planet.longitude % 30.0

            Transit(
                planetName = planet.name,
                sign = planet.sign,
                degree = degreeInSign,
                retrograde = planet.retrograde,
                transitDateTime = java.time.LocalDateTime.now()
            )
        }
    drawTransitPlanetTicks(ascendant, synastryAsTransits)
}

/**
 * Draw synastry planet labels - reuses transit label rendering
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawSynastryPlanetLabels(
    ascendant: Double,
    synastryChartData: NatalChartData,
    textMeasurer: TextMeasurer,
    selectedPlanets: Set<String> = emptySet(),
    showCelestialAspects: Boolean = false
) {
    val selectedPlanetsLower = selectedPlanets.map { it.lowercase() }.toSet()
    val synastryAsTransits = synastryChartData.planets
        .filter { planet ->
            val normalized = planet.name.lowercase()
            val isCelestial = isSynastryCelestialPoint(planet.name)
            val matchesSelected = selectedPlanetsLower.isEmpty() || normalized in selectedPlanetsLower
            val celestialVisible = showCelestialAspects || normalized in selectedPlanetsLower
            (!isCelestial && matchesSelected) || (isCelestial && celestialVisible)
        }
        .map { planet ->
            val degreeInSign = planet.longitude % 30.0

            Transit(
                planetName = planet.name,
                sign = planet.sign,
                degree = degreeInSign,
                retrograde = planet.retrograde,
                transitDateTime = java.time.LocalDateTime.now()
            )
        }
    drawTransitPlanetLabels(ascendant, synastryAsTransits, textMeasurer)
}
