package com.julesmeister.orbitandchill.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

/**
 * Helper function to determine if a color is dark
 */
fun isColorDark(color: Color): Boolean {
    val red = color.red
    val green = color.green
    val blue = color.blue
    val luminance = (0.2126 * red + 0.7152 * green + 0.0722 * blue)
    return luminance < 0.5
}

/**
 * Get a darker, more saturated version of vibrant color for better text contrast
 * Especially important for bright colors like yellow
 */
fun getDarkerTextColor(color: Color): Color {
    val luminance = (0.2126 * color.red + 0.7152 * color.green + 0.0722 * color.blue)

    // For very bright colors (like yellow), darken significantly
    return if (luminance > 0.7f) {
        Color(
            red = (color.red * 0.4f).coerceIn(0f, 1f),
            green = (color.green * 0.4f).coerceIn(0f, 1f),
            blue = (color.blue * 0.4f).coerceIn(0f, 1f),
            alpha = 1f
        )
    } else if (luminance > 0.5f) {
        // For moderately bright colors, darken moderately
        Color(
            red = (color.red * 0.6f).coerceIn(0f, 1f),
            green = (color.green * 0.6f).coerceIn(0f, 1f),
            blue = (color.blue * 0.6f).coerceIn(0f, 1f),
            alpha = 1f
        )
    } else {
        // For already dark colors, keep as is
        color
    }
}

/**
 * Get vibrant, saturated color for each arcana number
 * Maps to colors similar to synastry compatibility cards for better contrast
 */
fun getVibrantColorForArcana(arcanaNumber: Int): Color {
    return when (arcanaNumber) {
        1 -> Color(0xFFFFA000)  // Vibrant amber/gold
        2 -> Color(0xFF2196F3)  // Bright blue
        3 -> Color(0xFF4CAF50)  // Vibrant green
        4 -> Color(0xFF9C27B0)  // Deep purple
        5 -> Color(0xFFFF9800)  // Orange
        6 -> Color(0xFFE91E63)  // Pink (romance)
        7 -> Color(0xFF673AB7)  // Purple
        8 -> Color(0xFFFF5722)  // Deep orange
        9 -> Color(0xFF607D8B)  // Blue grey
        10 -> Color(0xFF00BCD4)  // Cyan
        11 -> Color(0xFFFFB300)  // Amber
        12 -> Color(0xFF03A9F4)  // Light blue
        13 -> Color(0xFF424242)  // Dark grey
        14 -> Color(0xFF3F51B5)  // Indigo
        15 -> Color(0xFF8B4513)  // Saddle brown
        16 -> Color(0xFFF44336)  // Red
        17 -> Color(0xFF00ACC1)  // Teal
        18 -> Color(0xFF5E35B1)  // Deep purple
        19 -> Color(0xFFFFD600)  // Gold/yellow
        20 -> Color(0xFFFF6F00)  // Orange
        21 -> Color(0xFF009688)  // Teal
        22 -> Color(0xFFFFAB00)  // Amber
        else -> Color(0xFF9C27B0)  // Default purple
    }
}

/**
 * Very light card background tint derived from the arcana's vibrant color.
 * Dark arcana colors are lifted first so their tint stays as pale as the bright ones.
 */
fun getCardTintForArcana(arcanaNumber: Int): Color {
    val vibrant = getVibrantColorForArcana(arcanaNumber)
    val luminance = (0.2126 * vibrant.red + 0.7152 * vibrant.green + 0.0722 * vibrant.blue)
    val strength = if (luminance < 0.35f) 0.06f else 0.10f
    return lerp(Color.White, vibrant, strength)
}
