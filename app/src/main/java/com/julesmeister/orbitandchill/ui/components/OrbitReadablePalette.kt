package com.julesmeister.orbitandchill.ui.components

import androidx.compose.ui.graphics.Color

/**
 * Readable data colors (signs, planets, elements) shared by every chart tab.
 *
 * Contrast standard (established on the Profections tab):
 * 1. Data colors double as TEXT/ICON colors, so they are deep ~600–800 shades that read on white.
 *    Never use pastel shades (e.g. 0xFFFDD835 yellow, 0xFFBDBDBD grey, 0xFF90CAF9 light blue) for text.
 *    Use `color.copy(alpha = 0.06f–0.20f)` only for fills, never for text.
 * 2. Tinted card (`accent.copy(alpha = 0.06f–0.08f)`) → inner sub-panels are `OrbitWhite`.
 *    Plain/neutral card → `OrbitWhite`; its inner panels use an accent tint or `colorScheme.surfaceContainer`.
 *    Don't use translucent `OrbitCardBg` for cards or panels — it turns muddy when stacked on tints/slate.
 * 3. Don't fade accent text (`accent.copy(alpha = 0.7f)`); use full accent or `onSurfaceVariant`.
 * 4. Avoid off-theme M3 slots (`secondary*`, `tertiary*`, `primaryContainer`); use an [OrbitAccent] tint
 *    as the fill and the full accent as the text color.
 */
object OrbitPalette {

    fun sign(sign: String): Color = when (sign.trim().replaceFirstChar { it.uppercase() }) {
        "Aries" -> Color(0xFFE53935)
        "Taurus" -> Color(0xFF2E7D32)
        "Gemini" -> Color(0xFFB45309)
        "Cancer" -> Color(0xFF1E88E5)
        "Leo" -> Color(0xFFEA580C)
        "Virgo" -> Color(0xFF795548)
        "Libra" -> Color(0xFFD81B60)
        "Scorpio" -> Color(0xFF5E35B1)
        "Sagittarius" -> Color(0xFF8E24AA)
        "Capricorn" -> Color(0xFF455A64)
        "Aquarius" -> Color(0xFF0288D1)
        "Pisces" -> Color(0xFF00897B)
        else -> Neutral
    }

    fun planet(planet: String): Color = when (planet.trim().replaceFirstChar { it.uppercase() }) {
        "Sun" -> Color(0xFFB45309)
        "Moon" -> Color(0xFF64748B)
        "Mercury" -> Color(0xFF0288D1)
        "Venus" -> Color(0xFFD81B60)
        "Mars" -> Color(0xFFE53935)
        "Jupiter" -> Color(0xFF8E24AA)
        "Saturn" -> Color(0xFF546E7A)
        "Uranus" -> Color(0xFF0097A7)
        "Neptune" -> Color(0xFF5E35B1)
        "Pluto" -> Color(0xFF6A1B9A)
        "Chiron" -> Color(0xFFC2185B)
        "Nodes", "North Node", "South Node", "True Node" -> Color(0xFF7C3AED)
        "Lilith" -> Color(0xFF4A148C)
        else -> Neutral
    }

    fun element(element: String): Color = when (element.trim().replaceFirstChar { it.uppercase() }) {
        "Fire" -> Color(0xFFE53935)
        "Earth" -> Color(0xFF2E7D32)
        "Air" -> Color(0xFF0288D1)
        "Water" -> Color(0xFF3949AB)
        else -> Neutral
    }

    val Neutral = Color(0xFF607D8B)
}
