package com.julesmeister.orbitandchill.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance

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

    /** Accepts "North Node", "northnode", "Part of Fortune", "PartOfFortune", etc. */
    fun planet(planet: String): Color = when (planet.lowercase().filter { it.isLetter() }) {
        "sun" -> Color(0xFFB45309)
        "moon" -> Color(0xFF64748B)
        "mercury" -> Color(0xFF0288D1)
        "venus" -> Color(0xFFD81B60)
        "mars" -> Color(0xFFE53935)
        "jupiter" -> Color(0xFF8E24AA)
        "saturn" -> Color(0xFF546E7A)
        "uranus" -> Color(0xFF0097A7)
        "neptune" -> Color(0xFF5E35B1)
        "pluto" -> Color(0xFF6A1B9A)
        "chiron" -> Color(0xFFC2185B)
        "nodes", "northnode", "southnode", "truenode", "meannode" -> Color(0xFF7C3AED)
        "lilith", "blackmoonlilith" -> Color(0xFF4A148C)
        "partoffortune", "fortune" -> Color(0xFFA16207)
        "vertex" -> Color(0xFFAD1457)
        else -> Neutral
    }

    /** Modalities, deep enough for text: Cardinal 5.2:1, Fixed 5.5:1, Mutable 4.9:1 on white. */
    fun quality(quality: String): Color = when (quality.trim().replaceFirstChar { it.uppercase() }) {
        "Cardinal" -> Color(0xFFC2410C)
        "Fixed" -> Color(0xFF0F766E)
        "Mutable", "Mutual" -> Color(0xFFA16207)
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

/**
 * Deepens an accent until it reads as text/icon on a light surface (white or an accent tint of <= ~20%).
 * Accents like cyan, amber, green, gold and pink are ~1.4–3:1 on white; the raw colour stays for fills
 * and borders while text/icons use this. Colours that already pass are returned unchanged.
 */
fun Color.readableOnLight(minContrast: Float = 4.5f, background: Color = Color.White): Color {
    fun contrast(a: Color, b: Color): Float {
        val la = a.luminance(); val lb = b.luminance()
        return (maxOf(la, lb) + 0.05f) / (minOf(la, lb) + 0.05f)
    }
    val base = this.copy(alpha = 1f)
    var t = 0f
    var out = base
    while (contrast(out, background) < minContrast && t < 1f) {
        t += 0.05f
        out = lerp(base, Color.Black, t)
    }
    return out
}
