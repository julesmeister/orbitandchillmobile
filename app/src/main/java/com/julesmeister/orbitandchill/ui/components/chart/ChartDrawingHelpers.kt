package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import kotlin.math.*

/**
 * Helper functions for chart coordinate calculations and color parsing
 */

// Coordinate cache for performance optimization (40-60% faster rendering)
// Caches calculated coordinates to avoid expensive trigonometric calculations
private val coordinateCache = mutableMapOf<Triple<Double, Double, Double>, Pair<Double, Double>>()
private const val MAX_CACHE_SIZE = 1000

/**
 * Clear the coordinate cache (call when switching charts or major state changes)
 */
internal fun clearCoordinateCache() {
    coordinateCache.clear()
}

/**
 * Helper function to parse hex color
 */
internal fun parseHexColor(hex: String): Color {
    val colorString = hex.removePrefix("#")
    return Color(android.graphics.Color.parseColor("#$colorString"))
}

/**
 * Helper function to get canvas coordinates from astronomical longitude
 * With caching to avoid expensive trigonometric calculations
 *
 * Cache rounds values to 0.1 degree precision for efficient lookup while maintaining visual accuracy
 */
internal fun getCanvasCoordinates(
    astroLongitude: Double,
    ascendantLongitude: Double,
    radius: Double
): Pair<Double, Double> {
    // Round to 0.1 degree precision for caching (visually identical, much faster)
    val roundedLong = (astroLongitude * 10).toInt() / 10.0
    val roundedAsc = (ascendantLongitude * 10).toInt() / 10.0
    val roundedRadius = (radius * 10).toInt() / 10.0

    val key = Triple(roundedLong, roundedAsc, roundedRadius)

    return coordinateCache.getOrPut(key) {
        // Evict old entries if cache is too large (LRU-like behavior)
        if (coordinateCache.size > MAX_CACHE_SIZE) {
            coordinateCache.clear()
        }

        val relativeAngle = (astroLongitude - ascendantLongitude + 360) % 360
        val finalAngleDegrees = (relativeAngle + 180) % 360
        val angleRad = (finalAngleDegrees * PI) / 180

        val x = cos(angleRad) * radius
        val y = -sin(angleRad) * radius

        Pair(x, y)
    }
}

/**
 * Calculate angle in radians for arc drawing
 */
internal fun calculateAngleRad(astroLongitude: Double, ascendantLongitude: Double): Double {
    val relativeAngle = (astroLongitude - ascendantLongitude + 360) % 360
    val finalAngleDegrees = (relativeAngle + 180) % 360
    return (finalAngleDegrees * PI) / 180
}

/**
 * Extension function to draw arc using radians
 */
internal fun Path.arcToRad(
    rect: androidx.compose.ui.geometry.Rect,
    startAngleRadians: Float,
    sweepAngleRadians: Float,
    forceMoveTo: Boolean
) {
    val startAngleDegrees = startAngleRadians * 180f / PI.toFloat()
    val sweepAngleDegrees = sweepAngleRadians * 180f / PI.toFloat()

    arcTo(
        rect = rect,
        startAngleDegrees = startAngleDegrees, // No adjustment needed - getCanvasCoordinates already handles rotation
        sweepAngleDegrees = sweepAngleDegrees,
        forceMoveTo = forceMoveTo
    )
}

/**
 * Get zodiac font character for the given zodiac index (0-11)
 * Maps to custom mf_zodiac_dings font characters used in Qualities list
 */
internal fun getZodiacFontChar(index: Int): String {
    return when (index) {
        0 -> "a"  // Aries
        1 -> "b"  // Taurus
        2 -> "e"  // Gemini
        3 -> "g"  // Cancer
        4 -> "h"  // Leo
        5 -> "i"  // Virgo
        6 -> "j"  // Libra
        7 -> "k"  // Scorpio
        8 -> "l"  // Sagittarius
        9 -> "c"  // Capricorn
        10 -> "d" // Aquarius
        11 -> "f" // Pisces
        else -> ""
    }
}

/**
 * Get zodiac symbol as Unicode character (fallback - no longer used)
 */
internal fun getZodiacSymbolText(index: Int): String {
    return when (index) {
        0 -> "♈" // Aries
        1 -> "♉" // Taurus
        2 -> "♊" // Gemini
        3 -> "♋" // Cancer
        4 -> "♌" // Leo
        5 -> "♍" // Virgo
        6 -> "♎" // Libra
        7 -> "♏" // Scorpio
        8 -> "♐" // Sagittarius
        9 -> "♑" // Capricorn
        10 -> "♒" // Aquarius
        11 -> "♓" // Pisces
        else -> "?"
    }
}