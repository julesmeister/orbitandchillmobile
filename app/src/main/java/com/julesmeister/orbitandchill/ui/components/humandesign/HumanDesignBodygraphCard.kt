package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Accessibility
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.GateActivation
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignChart

// ═════════════════════════════════════════════════════════════════════════════
// HUMAN DESIGN BODYGRAPH CARD
// Card wrapper for the bodygraph visualization with toggle controls
// ═════════════════════════════════════════════════════════════════════════════

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun HumanDesignBodygraphCard(
    chart: HumanDesignChart,
    showDesignDefault: Boolean = true,
    showPersonalityDefault: Boolean = true,
    showBodygraphDefault: Boolean = true,
    onToggleDesign: (Boolean) -> Unit = {},
    onTogglePersonality: (Boolean) -> Unit = {},
    onToggleBodygraph: (Boolean) -> Unit = {}
) {
    var showDesign by remember { mutableStateOf(showDesignDefault) }
    var showPersonality by remember { mutableStateOf(showPersonalityDefault) }
    var showBodygraph by remember { mutableStateOf(showBodygraphDefault) }

    val bodygraphColor = Color(0xFF64748B)

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
            // Header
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

            // Toggle chips
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = showDesign,
                    onClick = {
                        showDesign = !showDesign
                        onToggleDesign(showDesign)
                    },
                    label = { Text("Design", fontSize = MaterialTheme.typography.labelSmall.fontSize) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(FilterChipDefaults.IconSize)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.errorContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onErrorContainer
                    )
                )
                FilterChip(
                    selected = showBodygraph,
                    onClick = {
                        showBodygraph = !showBodygraph
                        onToggleBodygraph(showBodygraph)
                    },
                    label = { Text("Bodygraph", fontSize = MaterialTheme.typography.labelSmall.fontSize) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Accessibility,
                            contentDescription = null,
                            modifier = Modifier.size(FilterChipDefaults.IconSize)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
                FilterChip(
                    selected = showPersonality,
                    onClick = {
                        showPersonality = !showPersonality
                        onTogglePersonality(showPersonality)
                    },
                    label = { Text("Personality", fontSize = MaterialTheme.typography.labelSmall.fontSize) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Face,
                            contentDescription = null,
                            modifier = Modifier.size(FilterChipDefaults.IconSize)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                )
            }

            // Bodygraph visualization
            if (showBodygraph || showDesign || showPersonality) {
                BodygraphWithPlanetTables(
                    designGates = chart.designGates,
                    personalityGates = chart.personalityGates,
                    showDesign = showDesign,
                    showPersonality = showPersonality
                ) {
                    if (showBodygraph) {
                        BodygraphCanvas(chart = chart)
                    }
                }
            }

            // Quick legend
            BodygraphLegend()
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
        LegendItem(
            color = MaterialTheme.colorScheme.error,
            label = "Design (Unconscious)"
        )
        LegendItem(
            color = MaterialTheme.colorScheme.secondary,
            label = "Personality (Conscious)"
        )
        LegendItem(
            color = MaterialTheme.colorScheme.primary,
            label = "Defined Channel"
        )
    }
}

@Composable
private fun LegendItem(color: Color, label: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = CircleShape,
            color = color,
            modifier = Modifier.size(10.dp)
        ) {}
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
