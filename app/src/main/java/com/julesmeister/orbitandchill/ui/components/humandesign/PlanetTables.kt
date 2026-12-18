package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.service.humandesign.GateActivation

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
    showTables: Boolean = true,
    bodygraphContent: @Composable () -> Unit
) {
    if (!showTables) {
        // Chart-only: give the bodygraph the full width.
        Box(modifier = Modifier.fillMaxWidth()) { bodygraphContent() }
        return
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Both tables always render so the layout doesn't jump between tabs;
        // the inactive side simply fades back.
        PlanetColumn(
            title = "Design",
            gates = designGates,
            accentColor = DESIGN_GATE_COLOR,
            modifier = Modifier
                .weight(0.19f)
                .alpha(if (showDesign) 1f else 0.3f)
        )

        Box(modifier = Modifier.weight(0.62f)) {
            bodygraphContent()
        }

        PlanetColumn(
            title = "Personality",
            gates = personalityGates,
            accentColor = PERSONALITY_GATE_COLOR,
            modifier = Modifier
                .weight(0.19f)
                .alpha(if (showPersonality) 1f else 0.3f)
        )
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
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Text(
            text = title,
            color = accentColor,
            fontWeight = FontWeight.Bold,
            fontSize = 9.sp,
            maxLines = 1
        )
        Spacer(modifier = Modifier.height(1.dp))

        val gatesByPlanet = gates.associateBy { it.planet }
        PLANET_ORDER.forEach { planet ->
            PlanetRow(planet, gatesByPlanet[planet], accentColor)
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
    val active = activation != null

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(if (active) accentColor.copy(alpha = 0.10f) else Color.White)
            .padding(horizontal = 6.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = symbol,
            fontSize = 10.sp,
            color = if (active) accentColor else GATE_INACTIVE_TEXT
        )
        Text(
            text = gateText,
            fontSize = 9.sp,
            fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
            color = if (active) accentColor else GATE_INACTIVE_TEXT,
            textAlign = TextAlign.End,
            maxLines = 1
        )
    }
}
