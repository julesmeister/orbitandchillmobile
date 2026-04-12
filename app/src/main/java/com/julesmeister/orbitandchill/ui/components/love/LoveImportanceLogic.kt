package com.julesmeister.orbitandchill.ui.components.love

import androidx.compose.ui.graphics.Color
import com.julesmeister.orbitandchill.service.love.LoveResult
import com.julesmeister.orbitandchill.ui.components.common.ImportanceLevel

// Re-use ImportanceLevel from common components

/**
 * Factor category for grouping in UI
 */
internal enum class FactorCategory {
    CORE,           // Venus, Mars, Moon
    PARTNERSHIP,    // House 7, Descendant
    ROMANCE,        // House 5, Eros
    DEPTH,          // House 8, Juno
    TIMING,         // Returns and transits
    COMPATIBILITY   // Matches and style
}

/**
 * Represents a single love factor with importance
 */
internal data class LoveFactor(
    val name: String,
    val importance: ImportanceLevel,
    val category: FactorCategory,
    val score: Float,
    val description: String
)

/**
 * Calculates importance of various love factors for dynamic display ordering
 */
internal fun calculateLoveFactorImportance(loveResult: LoveResult): List<LoveFactor> {
    val factors = mutableListOf<LoveFactor>()

    // CORE PLANETS - Always important
    factors.add(LoveFactor(
        name = "Venus in ${loveResult.venusAnalysis.venusSign}",
        importance = ImportanceLevel.CRITICAL,
        category = FactorCategory.CORE,
        score = 100f,
        description = "How you love and what you value"
    ))

    factors.add(LoveFactor(
        name = "Mars in ${loveResult.marsAnalysis.marsSign}",
        importance = ImportanceLevel.MAJOR,
        category = FactorCategory.CORE,
        score = 90f,
        description = "How you pursue and express desire"
    ))

    factors.add(LoveFactor(
        name = "Moon in ${loveResult.moonAnalysis.moonSign}",
        importance = ImportanceLevel.MAJOR,
        category = FactorCategory.CORE,
        score = 85f,
        description = "Your emotional needs in relationships"
    ))

    // PARTNERSHIP - House 7 importance
    val house7Planets = loveResult.house7Analysis.planetsInHouse.size
    val house7Importance = if (house7Planets > 0) ImportanceLevel.MAJOR else ImportanceLevel.SUPPORTING
    val house7Score = if (house7Planets > 0) 85f else 70f

    factors.add(LoveFactor(
        name = "7th House Partnership",
        importance = house7Importance,
        category = FactorCategory.PARTNERSHIP,
        score = house7Score,
        description = "Your approach to committed relationships"
    ))

    factors.add(LoveFactor(
        name = "Descendant in ${loveResult.descendantAnalysis.sign}",
        importance = ImportanceLevel.SUPPORTING,
        category = FactorCategory.PARTNERSHIP,
        score = 65f,
        description = "Qualities you seek in partners"
    ))

    // ROMANCE - House 5
    val house5Planets = loveResult.house5Analysis.planetsInHouse.size
    val house5Importance = if (house5Planets > 0) ImportanceLevel.MAJOR else ImportanceLevel.SUPPORTING
    val house5Score = if (house5Planets > 0) 80f else 60f

    factors.add(LoveFactor(
        name = "5th House Romance",
        importance = house5Importance,
        category = FactorCategory.ROMANCE,
        score = house5Score,
        description = "Your dating and romance style"
    ))

    // DEPTH - House 8
    val house8Planets = loveResult.house8Analysis.planetsInHouse.size
    val house8Score = if (house8Planets > 0) 75f else 55f

    factors.add(LoveFactor(
        name = "8th House Intimacy",
        importance = ImportanceLevel.SUPPORTING,
        category = FactorCategory.DEPTH,
        score = house8Score,
        description = "How you handle deep intimacy"
    ))

    factors.add(LoveFactor(
        name = "Juno Commitment Style",
        importance = ImportanceLevel.SUPPORTING,
        category = FactorCategory.DEPTH,
        score = 60f,
        description = "Your commitment and soul mate patterns"
    ))

    factors.add(LoveFactor(
        name = "Eros Passion Nature",
        importance = ImportanceLevel.CONTEXTUAL,
        category = FactorCategory.DEPTH,
        score = 50f,
        description = "Your erotic and passionate expression"
    ))

    // TIMING
    val venusReturnSoon = loveResult.venusReturnStatus.yearsUntilNext < 1
    val venusImportance = if (venusReturnSoon) ImportanceLevel.SUPPORTING else ImportanceLevel.CONTEXTUAL
    val venusScore = if (venusReturnSoon) 70f else 45f

    factors.add(LoveFactor(
        name = "Venus Return Timing",
        importance = venusImportance,
        category = FactorCategory.TIMING,
        score = venusScore,
        description = "Major love life themes shifting"
    ))

    factors.add(LoveFactor(
        name = "Mars Return Cycles",
        importance = ImportanceLevel.CONTEXTUAL,
        category = FactorCategory.TIMING,
        score = 40f,
        description = "Passion and initiative cycles"
    ))

    // COMPATIBILITY
    factors.add(LoveFactor(
        name = "Love Style Profile",
        importance = ImportanceLevel.SUPPORTING,
        category = FactorCategory.COMPATIBILITY,
        score = 65f,
        description = "Your overall approach to love: ${loveResult.loveStyleProfile.primaryStyle}"
    ))

    factors.add(LoveFactor(
        name = "Best Matches",
        importance = ImportanceLevel.CONTEXTUAL,
        category = FactorCategory.COMPATIBILITY,
        score = 50f,
        description = "Signs most compatible with your Venus"
    ))

    // Sort by importance score descending
    return factors.sortedByDescending { it.score }
}

/**
 * Gets a color for love-related elements
 */
internal fun getLoveColor(): Color {
    return Color(0xFFE91E63) // Pink/Rose color for love
}

/**
 * Gets element color for love analysis
 */
internal fun getLoveElementColor(element: String): Color {
    return when (element) {
        "Fire" -> Color(0xFFFF6B6B) // Passionate red
        "Earth" -> Color(0xFF8D6E63) // Stable brown
        "Air" -> Color(0xFF81D4FA) // Light blue
        "Water" -> Color(0xFF4FC3F7) // Deep blue
        else -> Color(0xFFE91E63) // Default pink
    }
}

/**
 * Gets planet color for love analysis
 */
internal fun getLovePlanetColor(planet: String): Color {
    return when (planet) {
        "Venus" -> Color(0xFFFF80AB) // Pink
        "Mars" -> Color(0xFFFF5252) // Red
        "Moon" -> Color(0xFFFFB300) // Dark Amber
        "Sun" -> Color(0xFFFFB74D) // Orange
        "Mercury" -> Color(0xFF80CBC4) // Teal
        "Jupiter" -> Color(0xFF9575CD) // Purple
        "Saturn" -> Color(0xFF90A4AE) // Blue grey
        else -> Color(0xFFB0BEC5) // Grey
    }
}

/**
 * Gets sign color for love analysis
 */
internal fun getLoveSignColor(sign: String): Color {
    return when (sign) {
        "Aries" -> Color(0xFFFF5252)
        "Taurus" -> Color(0xFF8D6E63)
        "Gemini" -> Color(0xFFFFEB3B)
        "Cancer" -> Color(0xFF4FC3F7)
        "Leo" -> Color(0xFFFFB74D)
        "Virgo" -> Color(0xFF8BC34A)
        "Libra" -> Color(0xFFF48FB1)
        "Scorpio" -> Color(0xFF7B1FA2)
        "Sagittarius" -> Color(0xFFFF9800)
        "Capricorn" -> Color(0xFF5D4037)
        "Aquarius" -> Color(0xFF00BCD4)
        "Pisces" -> Color(0xFF7986CB)
        else -> Color(0xFFE91E63)
    }
}
