package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Aspect Archetype Scoring Calculator
 *
 * Helper functions for calculating archetype strength scores based on:
 * - Orb tightness
 * - Aspect type
 * - Planet dignity (ruling sign, exaltation, detriment, fall)
 * - House placement
 */

/**
 * Calculate multiplier based on orb tightness
 * Tighter orbs get higher multipliers
 */
fun calculateOrbMultiplier(orb: Double): Double {
    return when {
        orb <= 1.0 -> 2.0
        orb <= 3.0 -> 1.5
        orb <= 5.0 -> 1.2
        orb <= 7.0 -> 1.0
        else -> 0.8
    }
}

/**
 * Calculate multiplier based on aspect type
 * Hard aspects (conjunction, square, opposition) get higher weight
 */
fun calculateAspectTypeMultiplier(aspectType: String): Double {
    return when (aspectType.lowercase()) {
        "conjunction" -> 1.5
        "square", "opposition" -> 1.3
        "trine", "sextile" -> 1.0
        else -> 0.8
    }
}

/**
 * Check if an aspect matches a pattern
 * Compares planets and aspect type
 */
fun matchesPattern(aspect: ChartAspect, pattern: ArchetypeAspectPattern): Boolean {
    val planet1Match = aspect.planet1.equals(pattern.planet1, ignoreCase = true) ||
                       aspect.planet2.equals(pattern.planet1, ignoreCase = true)
    val planet2Match = aspect.planet1.equals(pattern.planet2, ignoreCase = true) ||
                       aspect.planet2.equals(pattern.planet2, ignoreCase = true)
    val aspectMatch = pattern.aspectTypes.any { aspect.aspect.equals(it, ignoreCase = true) }

    return planet1Match && planet2Match && aspectMatch
}

/**
 * Calculate multiplier based on house and sign placements
 * Considers planet dignity, house rulership, and element alignment
 */
fun calculateHouseSignMultiplier(
    aspect: ChartAspect,
    pattern: ArchetypeAspectPattern,
    planetPositions: Map<String, PlanetPosition>
): Double {
    var multiplier = 1.0

    val planet1Pos = planetPositions[aspect.planet1.lowercase()]
    val planet2Pos = planetPositions[aspect.planet2.lowercase()]

    // Check planet dignity for both planets
    if (planet1Pos != null) {
        multiplier *= getDignityMultiplier(aspect.planet1, planet1Pos.sign)
        multiplier *= getHouseMultiplier(aspect.planet1, planet1Pos.house)
    }
    if (planet2Pos != null) {
        multiplier *= getDignityMultiplier(aspect.planet2, planet2Pos.sign)
        multiplier *= getHouseMultiplier(aspect.planet2, planet2Pos.house)
    }

    return multiplier
}

/**
 * Get multiplier based on planet dignity (ruling sign, exaltation, detriment, fall)
 */
fun getDignityMultiplier(planet: String, sign: String): Double {
    val signLower = sign.lowercase()
    val planetLower = planet.lowercase()

    return when (planetLower) {
        "sun" -> when (signLower) {
            "leo" -> 1.3 // Ruling sign
            "aries" -> 1.15 // Exalted
            "libra" -> 0.85 // Detriment
            "aquarius" -> 0.7 // Fall
            else -> 1.0
        }
        "moon" -> when (signLower) {
            "cancer" -> 1.3 // Ruling sign
            "taurus" -> 1.15 // Exalted
            "capricorn" -> 0.85 // Detriment
            "scorpio" -> 0.7 // Fall
            else -> 1.0
        }
        "mercury" -> when (signLower) {
            "gemini", "virgo" -> 1.3 // Ruling signs
            "virgo" -> 1.15 // Exalted
            "sagittarius", "pisces" -> 0.85 // Detriment
            "pisces" -> 0.7 // Fall
            else -> 1.0
        }
        "venus" -> when (signLower) {
            "taurus", "libra" -> 1.3 // Ruling signs
            "pisces" -> 1.15 // Exalted
            "aries", "scorpio" -> 0.85 // Detriment
            "virgo" -> 0.7 // Fall
            else -> 1.0
        }
        "mars" -> when (signLower) {
            "aries", "scorpio" -> 1.3 // Ruling signs
            "capricorn" -> 1.15 // Exalted
            "libra", "taurus" -> 0.85 // Detriment
            "cancer" -> 0.7 // Fall
            else -> 1.0
        }
        "jupiter" -> when (signLower) {
            "sagittarius", "pisces" -> 1.3 // Ruling signs
            "cancer" -> 1.15 // Exalted
            "gemini", "virgo" -> 0.85 // Detriment
            "capricorn" -> 0.7 // Fall
            else -> 1.0
        }
        "saturn" -> when (signLower) {
            "capricorn", "aquarius" -> 1.3 // Ruling signs
            "libra" -> 1.15 // Exalted
            "cancer", "leo" -> 0.85 // Detriment
            "aries" -> 0.7 // Fall
            else -> 1.0
        }
        "pluto" -> when (signLower) {
            "scorpio" -> 1.3 // Ruling sign (modern)
            "aries" -> 0.85 // Detriment (modern)
            else -> 1.0
        }
        "uranus" -> when (signLower) {
            "aquarius" -> 1.3 // Ruling sign (modern)
            "leo" -> 0.85 // Detriment (modern)
            else -> 1.0
        }
        "neptune" -> when (signLower) {
            "pisces" -> 1.3 // Ruling sign (modern)
            "virgo" -> 0.85 // Detriment (modern)
            else -> 1.0
        }
        else -> 1.0
    }
}

/**
 * Get multiplier based on house placement
 * Certain houses amplify specific planetary energies
 */
fun getHouseMultiplier(planet: String, house: Int): Double {
    val planetLower = planet.lowercase()

    return when (planetLower) {
        "sun" -> when (house) {
            1, 5, 10 -> 1.2 // Identity, creativity, career - Sun shines here
            7, 8, 12 -> 0.9 // Partnerships, transformation, hidden - Sun challenged
            else -> 1.0
        }
        "moon" -> when (house) {
            1, 4, 7 -> 1.2 // Self, home, relationships - Moon comfortable
            8, 10, 12 -> 0.9 // Transformation, career, hidden - Moon challenged
            else -> 1.0
        }
        "mercury" -> when (house) {
            1, 3, 6 -> 1.2 // Self, communication, work - Mercury active
            12 -> 0.85 // Hidden - Mercury scattered
            else -> 1.0
        }
        "venus" -> when (house) {
            2, 5, 7 -> 1.2 // Values, love, partnerships - Venus happy
            6, 8, 12 -> 0.9 // Work, transformation, hidden - Venus challenged
            else -> 1.0
        }
        "mars" -> when (house) {
            1, 6, 10 -> 1.2 // Action, work, career - Mars strong
            4, 7, 12 -> 0.9 // Home, partnerships, hidden - Mars frustrated
            else -> 1.0
        }
        "jupiter" -> when (house) {
            1, 5, 9, 11 -> 1.2 // Self, creativity, philosophy, friends - Jupiter expansive
            12 -> 0.85 // Hidden - Jupiter isolated
            else -> 1.0
        }
        "saturn" -> when (house) {
            4, 7, 10 -> 1.2 // Home, partnerships, career - Saturn dignified
            1, 5 -> 0.85 // Self, creativity - Saturn challenged
            else -> 1.0
        }
        "pluto" -> when (house) {
            8, 12 -> 1.2 // Transformation, hidden - Pluto powerful
            else -> 1.0
        }
        "uranus" -> when (house) {
            11 -> 1.2 // Friends/groups - Uranus innovative
            4, 7 -> 0.85 // Home, partnerships - Uranus disruptive
            else -> 1.0
        }
        "neptune" -> when (house) {
            12 -> 1.2 // Hidden/spiritual - Neptune transcendent
            6, 10 -> 0.85 // Work, career - Neptune confused
            else -> 1.0
        }
        else -> 1.0
    }
}
