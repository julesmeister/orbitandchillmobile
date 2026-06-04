package com.julesmeister.orbitandchill.ui.screens.synastry

import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * Data class to represent a synastry aspect (cross-chart aspect between two people)
 */
data class SynastryAspect(
    val person1Planet: String,
    val person2Planet: String,
    val aspect: String,
    val angle: Double,
    val orb: Double,
    val color: String,
    val applying: Boolean
)

/**
 * Calculate synastry aspects between two charts
 * Cross-chart aspects: Person A's planets aspecting Person B's planets
 */
fun calculateSynastryAspects(
    chart1: NatalChartData,
    chart2: NatalChartData,
    includeCelestialPoints: Boolean = false
): List<SynastryAspect> {
    val synastryAspects = mutableListOf<SynastryAspect>()

    // Planets to include based on celestial toggle
    val majorPlanets = listOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")
    val celestialPoints = listOf("Lilith", "Chiron", "NorthNode", "SouthNode", "PartOfFortune", "Vertex")
    val includedPlanets = if (includeCelestialPoints) {
        (majorPlanets + celestialPoints)
    } else {
        majorPlanets
    }

    val chart1Planets = chart1.planets.filter { planet ->
        includedPlanets.any { it.equals(planet.name, ignoreCase = true) }
    }
    val chart2Planets = chart2.planets.filter { planet ->
        includedPlanets.any { it.equals(planet.name, ignoreCase = true) }
    }

    // Aspect definitions with orbs
    val aspects = mapOf(
        "conjunction" to Pair(0.0, 8.0),
        "opposition" to Pair(180.0, 8.0),
        "trine" to Pair(120.0, 8.0),
        "square" to Pair(90.0, 7.0),
        "sextile" to Pair(60.0, 6.0)
    )

    // Colors for aspects
    val aspectColors = mapOf(
        "conjunction" to "#FFD700",
        "opposition" to "#FF6B6B",
        "trine" to "#4ECDC4",
        "square" to "#FF8C00",
        "sextile" to "#9B59B6"
    )

    // Check all combinations of Person A's planets with Person B's planets
    for (p1 in chart1Planets) {
        for (p2 in chart2Planets) {
            for ((aspectName, aspectData) in aspects) {
                val (exactAngle, maxOrb) = aspectData
                val angle = Math.abs(p1.longitude - p2.longitude)
                val normalizedAngle = if (angle > 180) 360 - angle else angle
                val diff = Math.abs(normalizedAngle - exactAngle)

                if (diff <= maxOrb) {
                    // Determine if aspect is applying or separating
                    val isApplying = p1.longitude < p2.longitude

                    synastryAspects.add(
                        SynastryAspect(
                            person1Planet = p1.name,
                            person2Planet = p2.name,
                            aspect = aspectName,
                            angle = normalizedAngle,
                            orb = diff,
                            color = aspectColors[aspectName] ?: "#666666",
                            applying = isApplying
                        )
                    )
                }
            }
        }
    }

    // Sort by orb (tightest orbs first)
    return synastryAspects.sortedBy { it.orb }
}
