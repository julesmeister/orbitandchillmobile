package com.julesmeister.orbitandchill.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.julesmeister.orbitandchill.R

/**
 * Shared utilities for zodiac sign display and styling
 */

// Load custom zodiac font
val zodiacFontFamily = FontFamily(
    Font(R.font.mf_zodiac_dings)
)

/**
 * Get zodiac sign glyph (using custom font characters)
 */
fun getZodiacGlyph(sign: String): String {
    return when (sign.lowercase()) {
        "aries" -> "a"
        "taurus" -> "b"
        "gemini" -> "e"
        "cancer" -> "g"
        "leo" -> "h"
        "virgo" -> "i"
        "libra" -> "j"
        "scorpio" -> "k"
        "sagittarius" -> "l"
        "capricorn" -> "c"
        "aquarius" -> "d"
        "pisces" -> "f"
        else -> ""
    }
}

/**
 * Get zodiac sign pastel color (based on ZODIAC_COLORS from ChartConstants)
 * In dark mode, colors are darkened by 30% for better readability
 */
fun getZodiacPastelColor(sign: String, isDarkMode: Boolean): Color {
    val signIndex = when (sign.lowercase()) {
        "aries" -> 0
        "taurus" -> 1
        "gemini" -> 2
        "cancer" -> 3
        "leo" -> 4
        "virgo" -> 5
        "libra" -> 6
        "scorpio" -> 7
        "sagittarius" -> 8
        "capricorn" -> 9
        "aquarius" -> 10
        "pisces" -> 11
        else -> 0
    }

    // Pastel versions of ZODIAC_COLORS
    val pastelColors = listOf(
        Color(0xFFFFB3B3), // Aries - pastel red
        Color(0xFFB3F5EE), // Taurus - pastel teal
        Color(0xFFFFF4B3), // Gemini - pastel yellow
        Color(0xFFD4F4E7), // Cancer - pastel green
        Color(0xFFFFCEA1), // Leo - pastel orange/pink
        Color(0xFFE3E7F5), // Virgo - pastel blue/purple
        Color(0xFFFFECA3), // Libra - pastel gold
        Color(0xFFB5ACF0), // Scorpio - pastel purple
        Color(0xFFFFBCD4), // Sagittarius - pastel pink
        Color(0xFFB3F3E4), // Capricorn - pastel sea green
        Color(0xFFB3D9F7), // Aquarius - pastel sky blue
        Color(0xFFFFCDB3)  // Pisces - pastel coral
    )

    // In dark mode, slightly darken the pastels for better readability
    val color = pastelColors[signIndex]
    return if (isDarkMode) {
        Color(
            red = color.red * 0.7f,
            green = color.green * 0.7f,
            blue = color.blue * 0.7f,
            alpha = 1f
        )
    } else {
        color
    }
}
