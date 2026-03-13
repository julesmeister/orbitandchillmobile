package com.julesmeister.orbitandchill.ui.components

import androidx.compose.runtime.*
import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * Calculate aspect counts for filter buttons.
 * Handles both natal and transit aspect counting with celestial point filtering.
 */
@Composable
internal fun calculateAspectCounts(
    chartData: NatalChartData,
    selectedTabIndex: Int,
    selectedTransitDateTime: java.time.LocalDateTime,
    showCelestialAspects: Boolean,
    showNatalAspects: Boolean
): Map<String, Int> {
    val celestialPlanets = remember {
        setOf("lilith", "chiron", "north node", "south node", "part of fortune", "vertex")
    }

    val cachedCurrentTransits = if (selectedTabIndex == 3) {
        remember(selectedTransitDateTime.withSecond(0).withNano(0)) {
            com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits(selectedTransitDateTime)
        }
    } else {
        null
    }

    return remember(chartData, selectedTabIndex, cachedCurrentTransits, showCelestialAspects, showNatalAspects) {
        val counts = mutableMapOf<String, Int>()

        if (selectedTabIndex == 3 && cachedCurrentTransits != null) {
            // Calculate transit aspects to natal planets
            val transitAspects = com.julesmeister.orbitandchill.service.TransitService.calculateTransitAspects(
                cachedCurrentTransits, chartData.planets, chartData.houses
            )

            // Filter transit aspects by celestial planets if needed
            val filteredTransitAspects = if (!showCelestialAspects) {
                transitAspects.filter { transitAspect ->
                    transitAspect.transitingPlanet.lowercase() !in celestialPlanets &&
                            transitAspect.natalPlanet.lowercase() !in celestialPlanets
                }
            } else {
                transitAspects
            }

            // Group and count transit aspects by aspect type
            filteredTransitAspects.groupBy { transitAspect -> transitAspect.aspectType.lowercase() }
                .forEach { (aspect: String, aspectsList: List<com.julesmeister.orbitandchill.data.TransitAspect>) ->
                    counts[aspect] = aspectsList.size
                }

            // Add natal aspect counts if enabled
            if (showNatalAspects) {
                val filteredNatalAspects = if (!showCelestialAspects) {
                    chartData.aspects.filter { natalAspect ->
                        natalAspect.planet1.lowercase() !in celestialPlanets &&
                                natalAspect.planet2.lowercase() !in celestialPlanets
                    }
                } else {
                    chartData.aspects
                }

                filteredNatalAspects.groupBy { natalAspect -> natalAspect.aspect.lowercase() }
                    .forEach { (aspect: String, aspectsList: List<com.julesmeister.orbitandchill.data.ChartAspect>) ->
                        counts[aspect] = counts.getOrDefault(aspect, 0) + aspectsList.size
                    }
            }
        } else {
            val filteredAspects = if (!showCelestialAspects) {
                chartData.aspects.filter {
                    it.planet1.lowercase() !in celestialPlanets &&
                            it.planet2.lowercase() !in celestialPlanets
                }
            } else {
                chartData.aspects
            }

            filteredAspects.groupBy { it.aspect.lowercase() }
                .forEach { (aspect, aspectsList) -> counts[aspect] = aspectsList.size }
        }
        counts
    }
}
