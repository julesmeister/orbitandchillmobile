package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignChart

// ═════════════════════════════════════════════════════════════════════════════
// HUMAN DESIGN BODYGRAPH CARD
// Flat bodygraph panel with borderless view tabs (Full / Design / Personality)
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun HumanDesignBodygraphCard(chart: HumanDesignChart) {
    var view by rememberSaveable { mutableStateOf(BodygraphView.FULL) }
    val state = remember(chart, view) { buildBodygraphState(chart, view) }
    val bodygraphColor = Color(0xFF64748B)

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        CardHeader(
            icon = {
                Icon(
                    imageVector = Icons.Default.Visibility,
                    contentDescription = null,
                    tint = bodygraphColor,
                    modifier = Modifier.size(22.dp)
                )
            },
            title = "Your Bodygraph",
            subtitle = "Rave Mandala visualization of your design",
            importance = null,
            accentColor = bodygraphColor
        )

        BodygraphViewTabs(selected = view, onSelect = { view = it })

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(BODYGRAPH_PANEL_BRUSH)
                .padding(vertical = 12.dp, horizontal = 6.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BodygraphWithPlanetTables(
                designGates = chart.designGates,
                personalityGates = chart.personalityGates,
                showDesign = view != BodygraphView.PERSONALITY,
                showPersonality = view != BodygraphView.DESIGN,
                showTables = view != BodygraphView.LARGE
            ) {
                Crossfade(targetState = view, label = "bodygraphView") { v ->
                    BodygraphCanvas(chart = chart, view = v)
                }
            }

            BodygraphStats(state)
        }

        BodygraphLegend()
    }
}

@Composable
private fun BodygraphStats(state: BodygraphState) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        StatTile("${state.definedCenters.size}/9", "Centers", Modifier.weight(1f))
        StatTile("${state.definedChannels.size}", "Channels", Modifier.weight(1f))
        StatTile("${state.gateKinds.size}", "Gates", Modifier.weight(1f))
    }
}

@Composable
private fun StatTile(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = PERSONALITY_GATE_COLOR
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BodygraphLegend() {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        LegendItem(SolidColor(DESIGN_GATE_COLOR), "Design (Unconscious)")
        LegendItem(SolidColor(PERSONALITY_GATE_COLOR), "Personality (Conscious)")
        LegendItem(
            Brush.horizontalGradient(
                0.5f to DESIGN_GATE_COLOR, 0.5f to PERSONALITY_GATE_COLOR
            ),
            "Both"
        )
    }
}

@Composable
private fun LegendItem(brush: Brush, label: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(brush)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
