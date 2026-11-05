package com.julesmeister.orbitandchill.ui.components.humandesign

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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.service.humandesign.GateActivation
import com.julesmeister.orbitandchill.ui.components.OrbitAccent

/**
 * Planet tables flanking the bodygraph — Design (red) on left, Personality on right.
 */

private val PLANET_ORDER = listOf(
    "sun", "earth", "northnode", "southnode", "moon", "mercury",
    "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto"
)

private val PLANET_SYMBOLS = mapOf(
    "sun" to "\u2609", "earth" to "\u2295", "northnode" to "\u260A",
    "southnode" to "\u260B", "moon" to "\u263D", "mercury" to "\u263F",
    "venus" to "\u2640", "mars" to "\u2642", "jupiter" to "\u2643",
    "saturn" to "\u2644", "uranus" to "\u2645", "neptune" to "\u2646",
    "pluto" to "\u2647"
)

@Composable
fun BodygraphWithPlanetTables(
    designGates: List<GateActivation>,
    personalityGates: List<GateActivation>,
    showDesign: Boolean,
    showPersonality: Boolean,
    bodygraphContent: @Composable () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        // Left: Design planet table (red)
        if (showDesign) {
            PlanetColumn(
                title = "Design",
                gates = designGates,
                accentColor = MaterialTheme.colorScheme.error,
                modifier = Modifier.weight(0.18f)
            )
        }

        // Center: Bodygraph
        Box(modifier = Modifier.weight(if (showDesign || showPersonality) 0.64f else 1f)) {
            bodygraphContent()
        }

        // Right: Personality planet table
        if (showPersonality) {
            PlanetColumn(
                title = "Personality",
                gates = personalityGates,
                accentColor = OrbitAccent.Teal,
                modifier = Modifier.weight(0.18f)
            )
        }
    }
}

@Composable
private fun PlanetColumn(
    title: String,
    gates: List<GateActivation>,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Title
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall,
            color = accentColor,
            fontWeight = FontWeight.Bold,
            fontSize = 9.sp
        )
        // Accent line
        Box(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(1.5.dp)
                .padding(vertical = 0.5.dp)
                .background(accentColor)
        )
        Spacer(modifier = Modifier.height(2.dp))

        // Planet rows
        val gatesByPlanet = gates.associateBy { it.planet }
        PLANET_ORDER.forEach { planet ->
            val activation = gatesByPlanet[planet]
            PlanetRow(planet, activation, accentColor)
        }
    }
}

@Composable
private fun PlanetRow(
    planet: String,
    activation: GateActivation?,
    accentColor: Color
) {
    val symbol = PLANET_SYMBOLS[planet] ?: "?"
    val gateText = if (activation != null) "${activation.gate}.${activation.line}" else "—"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 1.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(
                if (activation != null) Color(0xFF3A3A48) else Color(0xFF2E2E3A)
            )
            .padding(horizontal = 8.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = symbol,
            fontSize = 10.sp,
            color = Color.White
        )
        Text(
            text = gateText,
            fontSize = 9.sp,
            fontWeight = if (activation != null) FontWeight.Bold else FontWeight.Normal,
            color = if (activation != null) Color.White else Color(0xFF707080),
            textAlign = TextAlign.End
        )
    }
}
