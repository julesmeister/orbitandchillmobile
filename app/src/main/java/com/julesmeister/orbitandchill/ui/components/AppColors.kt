package com.julesmeister.orbitandchill.ui.components

import androidx.compose.ui.graphics.Color

/**
 * App Color Schemes - Shared color constants
 * Provides consistent color palettes for gradients and bubbles across the app
 */
object AppColors {
    // Person selector gradients
    val Person1Gradient = listOf(
        Color(0xFFE3F2FD), // Light blue
        Color(0xFFF3E5F5)  // Light purple
    )

    val Person2Gradient = listOf(
        Color(0xFFFCE4EC), // Light pink
        Color(0xFFFFF3E0)  // Light orange
    )

    // Info bubble colors
    val BlueBubble = Color(0xFF1976D2)
    val PurpleBubble = Color(0xFF7B1FA2)
    val RedBubble = Color(0xFFD32F2F)
    val GreenBubble = Color(0xFF388E3C)
    val OrangeBubble = Color(0xFFFF9800)
    val TealBubble = Color(0xFF00897B)

    // Zodiac text color (used on colored zodiac backgrounds)
    val ZodiacText = Color(0xFF1a1a1a)

    // Score colors (positive/negative indicators)
    val PositiveScore = Color(0xFF15803D)
    val NegativeScore = Color(0xFF991B1B)

    // Force light mode constant
    const val FORCE_LIGHT_MODE = false
}
