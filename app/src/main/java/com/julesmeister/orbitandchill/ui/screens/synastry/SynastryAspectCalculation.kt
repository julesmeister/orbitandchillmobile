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
fun calculateSynastryAspects(chart1: NatalChartData, chart2: NatalChartData): List<SynastryAspect> {
    val synastryAspects = mutableListOf<SynastryAspect>()

    // Debug: Print all planets in both charts
    println("=== SYNASTRY ASPECT CALCULATION DEBUG ===")
    println("Chart 1 planets: ${chart1.planets.map { it.name }}")
    println("Chart 2 planets: ${chart2.planets.map { it.name }}")

    // Major planets for synastry (excluding angles and minor asteroids)
    val majorPlanets = listOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")

    val chart1Planets = chart1.planets.filter { planet ->
        majorPlanets.any { it.equals(planet.name, ignoreCase = true) }
    }
    val chart2Planets = chart2.planets.filter { planet ->
        majorPlanets.any { it.equals(planet.name, ignoreCase = true) }
    }

    println("Filtered Chart 1 planets: ${chart1Planets.map { it.name }}")
    println("Filtered Chart 2 planets: ${chart2Planets.map { it.name }}")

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
    println("Starting aspect calculations between ${chart1Planets.size} x ${chart2Planets.size} planets...")
    for (p1 in chart1Planets) {
        for (p2 in chart2Planets) {
            for ((aspectName, aspectData) in aspects) {
                val (exactAngle, maxOrb) = aspectData
                val angle = Math.abs(p1.longitude - p2.longitude)
                val normalizedAngle = if (angle > 180) 360 - angle else angle
                val diff = Math.abs(normalizedAngle - exactAngle)

                println("  Testing ${p1.name}(${p1.longitude}°) vs ${p2.name}(${p2.longitude}°): $aspectName (exact=$exactAngle°, orb=$maxOrb°) -> diff=$diff°")

                if (diff <= maxOrb) {
                    println("    ✓ FOUND ASPECT!")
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

    println("Total synastry aspects found: ${synastryAspects.size}")

    // Sort by orb (tightest orbs first)
    return synastryAspects.sortedBy { it.orb }
}
