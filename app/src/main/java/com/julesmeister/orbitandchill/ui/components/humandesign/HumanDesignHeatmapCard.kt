package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.GateActivation
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

// ═════════════════════════════════════════════════════════════════════════════
// GATE ACTIVATION HEATMAP CARD
// Visual grid showing all 64 gates with activated ones highlighted
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun HumanDesignHeatmapCard(activatedGates: Set<Int>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF0891B2).copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Gate Activation Heatmap",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Visual overview of your activated gates",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Heatmap symbol
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF0891B2).copy(alpha = 0.2f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "📊",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color(0xFF0891B2)
                        )
                    }
                }
            }

            HorizontalDivider(color = Color(0xFF0891B2).copy(alpha = 0.15f))

            // Stats
            val totalGates = 64
            val activatedCount = activatedGates.size
            val percentage = (activatedCount.toFloat() / totalGates * 100).toInt()

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = OrbitCardBg
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Column {
                        Text(
                            text = "$activatedCount",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0891B2)
                        )
                        Text(
                            text = "Activated",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Column {
                        Text(
                            text = "$percentage%",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0891B2)
                        )
                        Text(
                            text = "Coverage",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Heatmap grid
            GateHeatmapGrid(activatedGates)

            // Explanation
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = OrbitCardBg
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "What this shows:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Each square represents one of the 64 Human Design gates. Darker squares are gates activated in your chart. This gives you a quick visual of where your energy is concentrated.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
private fun GateHeatmapGrid(activatedGates: Set<Int>) {
    // 64 gates in 8x8 grid
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        for (row in 0 until 8) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                for (col in 0 until 8) {
                    val gateNumber = row * 8 + col + 1
                    val isActivated = gateNumber in activatedGates

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .background(
                                color = if (isActivated) {
                                    Color(0xFF0891B2)
                                } else {
                                    MaterialTheme.colorScheme.surfaceContainerHighest
                                },
                                shape = RoundedCornerShape(4.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$gateNumber",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isActivated) {
                                Color.White
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            fontWeight = if (isActivated) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }
    }
}
