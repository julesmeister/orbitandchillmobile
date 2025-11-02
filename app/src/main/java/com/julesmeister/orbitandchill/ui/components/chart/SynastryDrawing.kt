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

/**
 * Draw synastry planets (person 2) in outer ring - reuses transit planet rendering
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawSynastryPlanets(
    ascendant: Double,
    synastryChartData: NatalChartData,
    textMeasurer: TextMeasurer,
    clickableRegions: MutableList<ClickableRegion>
) {
    // Convert NatalChartData planets to Transit format for rendering
    val synastryAsTransits = synastryChartData.planets.map { planet ->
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
    synastryChartData: NatalChartData
) {
    val synastryAsTransits = synastryChartData.planets.map { planet ->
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
    textMeasurer: TextMeasurer
) {
    val synastryAsTransits = synastryChartData.planets.map { planet ->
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
