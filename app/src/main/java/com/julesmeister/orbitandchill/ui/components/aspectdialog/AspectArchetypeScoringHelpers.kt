package com.julesmeister.orbitandchill.ui.components.aspectdialog

import com.julesmeister.orbitandchill.service.ArchetypeCategory

/**
 * Aspect Archetype Scoring Helpers
 *
 * Helper functions for calculating and displaying archetype strength scoring factors
 * These functions mirror the scoring logic in AspectArchetypeService for UI display
 */

/**
 * Get dignity multiplier display value for a planet in a sign
 * Returns the multiplier as a formatted string (e.g., "1.3x")
 */
fun getDignityMultiplierDisplay(planet: String, sign: String?): String {
    if (sign == null) return "1.0x"
    val signLower = sign.lowercase()
    val planetLower = planet.lowercase()

    val multiplier = when (planetLower) {
        "sun" -> when (signLower) {
            "leo" -> 1.3
            "aries" -> 1.15
            "libra" -> 0.85
            "aquarius" -> 0.7
            else -> 1.0
        }
        "moon" -> when (signLower) {
            "cancer" -> 1.3
            "taurus" -> 1.15
            "capricorn" -> 0.85
            "scorpio" -> 0.7
            else -> 1.0
        }
        "mercury" -> when (signLower) {
            "gemini", "virgo" -> 1.3
            "virgo" -> 1.15
            "sagittarius", "pisces" -> 0.85
            "pisces" -> 0.7
            else -> 1.0
        }
        "venus" -> when (signLower) {
            "taurus", "libra" -> 1.3
            "pisces" -> 1.15
            "aries", "scorpio" -> 0.85
            "virgo" -> 0.7
            else -> 1.0
        }
        "mars" -> when (signLower) {
            "aries", "scorpio" -> 1.3
            "capricorn" -> 1.15
            "libra", "taurus" -> 0.85
            "cancer" -> 0.7
            else -> 1.0
        }
        "jupiter" -> when (signLower) {
            "sagittarius", "pisces" -> 1.3
            "cancer" -> 1.15
            "gemini", "virgo" -> 0.85
            "capricorn" -> 0.7
            else -> 1.0
        }
        "saturn" -> when (signLower) {
            "capricorn", "aquarius" -> 1.3
            "libra" -> 1.15
            "cancer", "leo" -> 0.85
            "aries" -> 0.7
            else -> 1.0
        }
        "pluto" -> when (signLower) {
            "scorpio" -> 1.3
            "aries" -> 0.85
            else -> 1.0
        }
        "uranus" -> when (signLower) {
            "aquarius" -> 1.3
            "leo" -> 0.85
            else -> 1.0
        }
        "neptune" -> when (signLower) {
            "pisces" -> 1.3
            "virgo" -> 0.85
            else -> 1.0
        }
        else -> 1.0
    }
    
    return "${multiplier}x"
}

/**
 * Get house multiplier display value for a planet in a house
 * Returns the multiplier as a formatted string (e.g., "1.2x")
 */
fun getHouseMultiplierDisplay(planet: String, house: Int?): String {
    if (house == null) return "1.0x"
    val planetLower = planet.lowercase()

    val multiplier = when (planetLower) {
        "sun" -> when (house) {
            1, 5, 10 -> 1.2
            7, 8, 12 -> 0.9
            else -> 1.0
        }
        "moon" -> when (house) {
            1, 4, 7 -> 1.2
            8, 10, 12 -> 0.9
            else -> 1.0
        }
        "mercury" -> when (house) {
            1, 3, 6 -> 1.2
            12 -> 0.85
            else -> 1.0
        }
        "venus" -> when (house) {
            2, 5, 7 -> 1.2
            6, 8, 12 -> 0.9
            else -> 1.0
        }
        "mars" -> when (house) {
            1, 6, 10 -> 1.2
            4, 7, 12 -> 0.9
            else -> 1.0
        }
        "jupiter" -> when (house) {
            1, 5, 9, 11 -> 1.2
            12 -> 0.85
            else -> 1.0
        }
        "saturn" -> when (house) {
            4, 7, 10 -> 1.2
            1, 5 -> 0.85
            else -> 1.0
        }
        "pluto" -> when (house) {
            8, 12 -> 1.2
            else -> 1.0
        }
        "uranus" -> when (house) {
            11 -> 1.2
            4, 7 -> 0.85
            else -> 1.0
        }
        "neptune" -> when (house) {
            12 -> 1.2
            6, 10 -> 0.85
            else -> 1.0
        }
        else -> 1.0
    }
    
    return "${multiplier}x"
}

/**
 * Get orb multiplier display value based on orb tightness
 * Returns the multiplier as a formatted string (e.g., "2.0x")
 */
fun getOrbMultiplierDisplay(orb: Double): String {
    return when {
        orb <= 1.0 -> "2.0x"
        orb <= 3.0 -> "1.5x"
        orb <= 5.0 -> "1.2x"
        orb <= 7.0 -> "1.0x"
        else -> "0.8x"
    }
}

/**
 * Get applying bonus display value
 * Returns the multiplier as a formatted string (e.g., "1.2x")
 */
fun getApplyingBonusDisplay(applying: Boolean): String {
    return if (applying) "1.2x" else "1.0x"
}

/**
 * Get aspect type multiplier display value
 * Returns the multiplier as a formatted string (e.g., "1.5x")
 */
fun getAspectTypeMultiplierDisplay(aspectType: String): String {
    return when (aspectType.lowercase()) {
        "conjunction" -> "1.5x"
        "square", "opposition" -> "1.3x"
        "trine", "sextile" -> "1.0x"
        else -> "0.8x"
    }
}
