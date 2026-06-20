package com.julesmeister.orbitandchill.ui.components.profections

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

@Composable
internal fun InfoColumn(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

internal fun ordinalSuffix(n: Int): String = when {
    n % 100 in 11..13 -> "th"
    n % 10 == 1 -> "st"
    n % 10 == 2 -> "nd"
    n % 10 == 3 -> "rd"
    else -> "th"
}

// Alias for consistency with naming used in some contexts
internal fun getOrdinalSuffix(n: Int): String = ordinalSuffix(n)

internal fun getSignColor(sign: String): Color {
    val capitalized = sign.replaceFirstChar { it.uppercase() }
    return when (capitalized) {
        "Aries" -> Color(0xFFEF5350)
        "Taurus" -> Color(0xFF66BB6A)
        "Gemini" -> Color(0xFFFDD835)
        "Cancer" -> Color(0xFF90CAF9)
        "Leo" -> Color(0xFFFF9800)
        "Virgo" -> Color(0xFF8D6E63)
        "Libra" -> Color(0xFFEC407A)
        "Scorpio" -> Color(0xFF7E57C2)
        "Sagittarius" -> Color(0xFFAB47BC)
        "Capricorn" -> Color(0xFF546E7A)
        "Aquarius" -> Color(0xFF29B6F6)
        "Pisces" -> Color(0xFF26A69A)
        else -> Color(0xFF90A4AE)
    }
}

internal fun getPlanetColor(planet: String): Color = when (planet) {
    "Sun" -> Color(0xFFFDD835)
    "Moon" -> Color(0xFFBDBDBD)
    "Mercury" -> Color(0xFF4FC3F7)
    "Venus" -> Color(0xFFFF80AB)
    "Mars" -> Color(0xFFEF5350)
    "Jupiter" -> Color(0xFFBA68C8)
    "Saturn" -> Color(0xFF90A4AE)
    "Uranus" -> Color(0xFF4DD0E1)
    "Neptune" -> Color(0xFF7E57C2)
    "Pluto" -> Color(0xFFAB47BC)
    else -> Color(0xFF90A4AE)
}
