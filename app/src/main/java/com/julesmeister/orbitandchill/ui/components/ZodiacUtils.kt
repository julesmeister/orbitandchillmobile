package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

/**
 * Shared composable for displaying a zodiac glyph + degree text.
 * Used across QualityRow, HouseQualityRow, and AnglePointRow.
 *
 * @param zodiacGlyph The glyph character for the zodiac sign
 * @param degreeText The formatted degree string (e.g., "15° 23'")
 * @param isTablet Whether the device is in tablet mode
 * @param zodiacTextColor The text color for glyph and degree
 * @param showSignName Whether to show the sign name label
 * @param signName The sign name to display when showSignName is true
 */
@Composable
fun ZodiacGlyphWithDegree(
    zodiacGlyph: String,
    degreeText: String,
    isTablet: Boolean,
    zodiacTextColor: Color,
    showSignName: Boolean = false,
    signName: String = ""
) {
    if (isTablet) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showSignName) {
                Text(
                    text = signName,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Medium,
                    color = zodiacTextColor,
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = zodiacGlyph,
                    fontFamily = zodiacFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 20.sp,
                    color = zodiacTextColor
                )
                Text(
                    text = degreeText,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Medium,
                    color = zodiacTextColor
                )
            }
        }
    } else {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showSignName) {
                Text(
                    text = signName,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Medium,
                    color = zodiacTextColor
                )
            }
            Text(
                text = zodiacGlyph,
                fontFamily = zodiacFontFamily,
                fontSize = 15.sp,
                color = zodiacTextColor
            )
            Text(
                text = degreeText,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                color = zodiacTextColor,
                fontSize = 10.sp
            )
        }
    }
}
