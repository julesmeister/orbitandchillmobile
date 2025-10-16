package com.julesmeister.orbitandchill.constants

import io.github.cosinekitty.astronomy.Body

/**
 * Astrological constants and configuration
 */

// Zodiac signs
val SIGNS = listOf(
    "aries",
    "taurus",
    "gemini",
    "cancer",
    "leo",
    "virgo",
    "libra",
    "scorpio",
    "sagittarius",
    "capricorn",
    "aquarius",
    "pisces"
)

// Main planets
val PLANETS = listOf(
    "sun",
    "moon",
    "mercury",
    "venus",
    "mars",
    "jupiter",
    "saturn",
    "uranus",
    "neptune",
    "pluto"
)

// Additional celestial points
val CELESTIAL_POINTS = listOf(
    "lilith",        // Black Moon Lilith (Moon's apogee)
    "chiron",        // The wounded healer asteroid
    "partOfFortune", // Arabic Part (Lot of Fortune)
    "northNode",     // North Node (Rahu)
    "southNode"      // South Node (Ketu)
)

// House numbers
val HOUSES = (1..12).toList()

// Aspect definitions with orbs
data class AspectData(
    val angle: Double,
    val orb: Double,
    val type: String
)

val ASPECTS = mapOf(
    "conjunction" to AspectData(0.0, 8.0, "major"),
    "sextile" to AspectData(60.0, 6.0, "major"),
    "square" to AspectData(90.0, 8.0, "major"),
    "trine" to AspectData(120.0, 8.0, "major"),
    "opposition" to AspectData(180.0, 8.0, "major"),
    "quincunx" to AspectData(150.0, 3.0, "minor")
)

// Astronomy-engine body mapping
val ASTRONOMY_BODIES = mapOf(
    "sun" to Body.Sun,
    "moon" to Body.Moon,
    "mercury" to Body.Mercury,
    "venus" to Body.Venus,
    "mars" to Body.Mars,
    "jupiter" to Body.Jupiter,
    "saturn" to Body.Saturn,
    "uranus" to Body.Uranus,
    "neptune" to Body.Neptune,
    "pluto" to Body.Pluto
)
