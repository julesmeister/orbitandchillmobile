package com.julesmeister.orbitandchill.ui.components.chartheader

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.PlanetDominanceService
import com.julesmeister.orbitandchill.ui.components.OrbitAlphaTint
import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import com.julesmeister.orbitandchill.ui.components.OrbitWhite60
import com.julesmeister.orbitandchill.ui.components.OrbitWhite70
import com.julesmeister.orbitandchill.ui.components.zodiacFontFamily

/**
 * Display column of dominant planets (for tablet right side)
 */
@Composable
fun DominantPlanetsColumn(
    dominantPlanets: List<PlanetDominanceService.DominantPlanet>,
    isCompact: Boolean
) {
    Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        // Label
        Text(
            text = "Dominant Planets",
            style = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = Color.White.copy(alpha = 0.7f)
        )

        // Planet chips stacked vertically
        dominantPlanets.forEachIndexed { index, planet ->
            DominantPlanetChip(
                planet = planet,
                rank = index + 1,
                isCompact = isCompact
            )
        }
    }
}

/**
 * Display row of dominant planets with icons (for phone)
 */
@Composable
fun DominantPlanetsRow(
    dominantPlanets: List<PlanetDominanceService.DominantPlanet>,
    isCompact: Boolean
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Label
        Text(
            text = "Dominant Planets",
            style = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = Color.White.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(if (isCompact) 4.dp else 6.dp))

        // Planet chips in a row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(if (isCompact) 6.dp else 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            dominantPlanets.forEachIndexed { index, planet ->
                DominantPlanetChip(
                    planet = planet,
                    rank = index + 1,
                    isCompact = isCompact
                )
            }
        }
    }
}

/**
 * Individual planet chip with glyph and name
 */
@Composable
fun DominantPlanetChip(
    planet: PlanetDominanceService.DominantPlanet,
    rank: Int,
    isCompact: Boolean
) {
    // Planet colors (use astrology colors)
    val planetColor = when (planet.planetName) {
        "sun" -> Color(0xFFFFD700)      // Gold
        "moon" -> Color(0xFFC0C0C0)     // Silver
        "mercury" -> Color(0xFF87CEEB)  // Sky Blue
        "venus" -> Color(0xFFFF69B4)    // Hot Pink
        "mars" -> Color(0xFFFF4500)     // Red-Orange
        "jupiter" -> Color(0xFF9370DB)  // Purple
        "saturn" -> Color(0xFF4B0082)   // Indigo
        "uranus" -> Color(0xFF00CED1)   // Turquoise
        "neptune" -> Color(0xFF1E90FF)  // Dodger Blue
        "pluto" -> Color(0xFF8B0000)    // Dark Red
        else -> Color(0xFFFFFFFF)       // White fallback
    }

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(if (isCompact) 12.dp else 16.dp))
            .background(OrbitWhite.copy(alpha = OrbitAlphaTint))
            .padding(
                horizontal = if (isCompact) 8.dp else 12.dp,
                vertical = if (isCompact) 4.dp else 6.dp
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(if (isCompact) 4.dp else 6.dp)
        ) {
            // Rank badge (1, 2, 3)
            Text(
                text = "$rank.",
                style = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = OrbitWhite60
            )

            // Planet glyph
            Text(
                text = getPlanetGlyph(planet.planetName),
                style = if (isCompact) MaterialTheme.typography.bodySmall else MaterialTheme.typography.bodyMedium,
                fontFamily = zodiacFontFamily,
                color = planetColor
            )

            // Planet name
            Text(
                text = planet.displayName,
                style = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Medium,
                color = Color.White
            )
        }
    }
}

/**
 * Get planet glyph character from zodiac font
 */
private fun getPlanetGlyph(planetName: String): String {
    return when (planetName.lowercase()) {
        "sun" -> "Q"        // Sun glyph
        "moon" -> "R"       // Moon glyph
        "mercury" -> "S"    // Mercury glyph
        "venus" -> "T"      // Venus glyph
        "mars" -> "U"       // Mars glyph
        "jupiter" -> "V"    // Jupiter glyph
        "saturn" -> "W"     // Saturn glyph
        "uranus" -> "X"     // Uranus glyph
        "neptune" -> "Y"    // Neptune glyph
        "pluto" -> "Z"      // Pluto glyph
        else -> "?"
    }
}