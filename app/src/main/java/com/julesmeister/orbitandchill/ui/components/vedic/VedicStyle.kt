package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.PlanetName
import com.julesmeister.orbitandchill.data.VedicEventNature
import com.julesmeister.orbitandchill.ui.components.OrbitPalette
import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import com.julesmeister.orbitandchill.ui.components.TintedChip

/** Shared colors, labels and small pieces for the Vedic life predictor. */
object VedicStyle {
    // Deep shades: readable as text on white (all 4.5:1+) and strong as bar fills.
    val Favorable = Color(0xFF15803D)
    val Mixed = Color(0xFFB45309)
    val Challenging = Color(0xFFB91C1C)
    val Focus = Color(0xFF4F46E5)
    val Today = Color(0xFF334155)

    fun natureColor(nature: VedicEventNature): Color = when (nature) {
        VedicEventNature.Good -> Favorable
        VedicEventNature.Bad -> Challenging
        else -> Mixed
    }

    fun natureLabel(nature: VedicEventNature): String = when (nature) {
        VedicEventNature.Good -> "Favorable"
        VedicEventNature.Bad -> "Challenging"
        else -> "Mixed"
    }

    fun planetColor(planet: PlanetName): Color = when (planet.name) {
        "Rahu" -> Color(0xFF4338CA)
        "Ketu" -> Color(0xFF9A3412)
        else -> OrbitPalette.planet(planet.name)
    }

    fun planetShort(planet: PlanetName): String = when (planet.name) {
        "Mercury" -> "Me"; "Mars" -> "Ma"; "Moon" -> "Mo"; "Saturn" -> "Sa"; "Sun" -> "Su"
        else -> planet.name.take(2)
    }

    /** Plain names for the four period layers, with the traditional term alongside. */
    data class Level(val number: Int, val plain: String, val term: String)

    val LEVELS = listOf(
        Level(1, "Major period", "Dasa"),
        Level(2, "Sub-period", "Bhukti"),
        Level(3, "Mini-period", "Antaram"),
        Level(4, "Micro-period", "Sukshma")
    )

    fun level(number: Int): Level = LEVELS.getOrElse(number - 1) { LEVELS.first() }
}

@Composable
fun NaturePill(nature: VedicEventNature, modifier: Modifier = Modifier) {
    TintedChip(text = VedicStyle.natureLabel(nature), tint = VedicStyle.natureColor(nature), modifier = modifier)
}

/** Pill selector: solid accent when selected, white with an accent outline otherwise. */
@Composable
fun VedicPill(label: String, selected: Boolean, accent: Color, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.selectable(selected = selected, role = Role.Tab, onClick = onClick),
        shape = RoundedCornerShape(50),
        color = if (selected) accent else OrbitWhite,
        border = if (selected) null else BorderStroke(1.dp, accent.copy(alpha = 0.35f))
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) Color.White else accent,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )
    }
}
