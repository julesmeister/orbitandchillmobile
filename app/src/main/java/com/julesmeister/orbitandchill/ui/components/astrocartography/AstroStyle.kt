package com.julesmeister.orbitandchill.ui.components.astrocartography

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.AstroLineType
import com.julesmeister.orbitandchill.data.InfluenceLevel
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.OrbitPalette
import com.julesmeister.orbitandchill.ui.components.qualities.getPlanetGlyph

/**
 * Shared visual vocabulary for the astrocartography screens: planet colors, line-type accents,
 * dash patterns (used both on the MapLibre globe and in Compose swatches) and influence colors.
 */
object AstroStyle {
    val planets = listOf(
        "Sun", "Moon", "Mercury", "Venus", "Mars",
        "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto"
    )
    val defaultPlanets = setOf("Sun", "Moon", "Venus", "Mars", "Jupiter", "Saturn")
    val lineTypes = listOf(AstroLineType.MC, AstroLineType.IC, AstroLineType.AC, AstroLineType.DC)

    val ParanColor = Color(0xFF9A6A16)
    const val ParanHex = "#9A6A16"

    fun planetColor(planet: String): Color = OrbitPalette.planet(planet)

    fun planetHex(planet: String): String = toHex(planetColor(planet))

    fun glyph(planet: String): String = getPlanetGlyph(planet)

    fun lineAccent(type: AstroLineType): Color = when (type) {
        AstroLineType.MC -> OrbitAccent.Indigo
        AstroLineType.IC -> OrbitAccent.Emerald
        AstroLineType.AC -> OrbitAccent.Orange
        AstroLineType.DC -> OrbitAccent.Pink
    }

    fun lineTheme(type: AstroLineType): String = when (type) {
        AstroLineType.MC -> "Career"
        AstroLineType.IC -> "Home"
        AstroLineType.AC -> "Self"
        AstroLineType.DC -> "Love"
    }

    fun lineName(type: AstroLineType): String = when (type) {
        AstroLineType.MC -> "Midheaven"
        AstroLineType.IC -> "Imum Coeli"
        AstroLineType.AC -> "Ascendant"
        AstroLineType.DC -> "Descendant"
    }

    fun lineBlurb(type: AstroLineType): String = when (type) {
        AstroLineType.MC -> "Reputation, ambition and public life"
        AstroLineType.IC -> "Roots, family and inner security"
        AstroLineType.AC -> "Identity, vitality and first impressions"
        AstroLineType.DC -> "Partners, allies and close bonds"
    }

    /** Dash pattern in multiples of line width; null = solid. Mirrors MapLibre `line-dasharray`. */
    fun dashPattern(type: AstroLineType): FloatArray? = when (type) {
        AstroLineType.MC -> null
        AstroLineType.IC -> floatArrayOf(3f, 2f)
        AstroLineType.AC -> null
        AstroLineType.DC -> floatArrayOf(1f, 1.5f)
    }

    fun lineWidth(type: AstroLineType): Float = when (type) {
        AstroLineType.MC -> 3f
        else -> 2.5f
    }

    fun influenceColor(level: InfluenceLevel): Color = when (level) {
        InfluenceLevel.DIRECT -> Color(0xFF2E7D32)
        InfluenceLevel.STRONG -> Color(0xFF558B2F)
        InfluenceLevel.MODERATE -> Color(0xFFB45309)
        InfluenceLevel.WEAK -> Color(0xFFEA580C)
        InfluenceLevel.DISTANT -> OrbitPalette.Neutral
    }

    fun influenceLabel(level: InfluenceLevel): String = when (level) {
        InfluenceLevel.DIRECT -> "On the line"
        InfluenceLevel.STRONG -> "Strong"
        InfluenceLevel.MODERATE -> "Moderate"
        InfluenceLevel.WEAK -> "Faint"
        InfluenceLevel.DISTANT -> "Distant"
    }

    fun formatDistance(km: Double): String = when {
        km < 10 -> "on it"
        km < 1000 -> "${km.toInt()} km"
        else -> "%.1fK km".format(km / 1000)
    }

    fun formatCoordinates(lat: Double, lng: Double): String =
        "%.2f°%s, %.2f°%s".format(
            kotlin.math.abs(lat), if (lat >= 0) "N" else "S",
            kotlin.math.abs(lng), if (lng >= 0) "E" else "W"
        )

    private fun toHex(color: Color): String = "#%06X".format(color.toArgb() and 0xFFFFFF)
}

/** Small preview of how a line type is drawn on the globe (solid / dashed / dotted). */
@Composable
fun LinePatternSwatch(
    type: AstroLineType,
    color: Color,
    modifier: Modifier = Modifier.size(width = 24.dp, height = 8.dp)
) {
    Canvas(modifier = modifier) {
        val stroke = 2.5.dp.toPx()
        val effect = AstroStyle.dashPattern(type)?.let { pattern ->
            PathEffect.dashPathEffect(floatArrayOf(pattern[0] * stroke, pattern[1] * stroke))
        }
        drawLine(
            color = color,
            start = Offset(0f, size.height / 2),
            end = Offset(size.width, size.height / 2),
            strokeWidth = stroke,
            cap = if (effect == null) StrokeCap.Round else StrokeCap.Butt,
            pathEffect = effect
        )
    }
}
