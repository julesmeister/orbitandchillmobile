package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.CircuitryAnalysis
import com.julesmeister.orbitandchill.ui.components.OrbitWhite

// ═════════════════════════════════════════════════════════════════════════════
// CIRCUITRY CARD
// Shows Individual, Tribal, and Collective circuit analysis
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun CircuitryCard(circuitry: CircuitryAnalysis) {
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
                        text = "Circuitry",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "What your built-in traits are mostly about",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                // Circuit symbol
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF0891B2).copy(alpha = 0.2f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "◯",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color(0xFF0891B2)
                        )
                    }
                }
            }
            
            HorizontalDivider(color = Color(0xFF0891B2).copy(alpha = 0.15f))
            
            // Individual Circuit
            CircuitSection(
                title = "Individual Circuit",
                theme = circuitry.individualCircuit.theme,
                description = circuitry.individualCircuit.description,
                channels = circuitry.individualCircuit.channels,
                color = Color(0xFF4F46E5),
                hasChannels = circuitry.individualCircuit.channels.isNotEmpty()
            )
            
            // Tribal Circuit
            CircuitSection(
                title = "Tribal Circuit",
                theme = circuitry.tribalCircuit.theme,
                description = circuitry.tribalCircuit.description,
                channels = circuitry.tribalCircuit.channels,
                color = Color(0xFFB45309),
                hasChannels = circuitry.tribalCircuit.channels.isNotEmpty()
            )
            
            // Collective Circuit
            CircuitSection(
                title = "Collective Circuit",
                theme = circuitry.collectiveCircuit.theme,
                description = circuitry.collectiveCircuit.description,
                channels = circuitry.collectiveCircuit.channels,
                color = Color(0xFF059669),
                hasChannels = circuitry.collectiveCircuit.channels.isNotEmpty()
            )
        }
    }
}

@Composable
private fun CircuitSection(
    title: String,
    theme: String,
    description: String,
    channels: List<String>,
    color: Color,
    hasChannels: Boolean
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = OrbitWhite
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = color.copy(alpha = 0.2f),
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "⚡",
                            style = MaterialTheme.typography.titleLarge,
                            color = color
                        )
                    }
                }
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = theme,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = color
                    )
                }
            }
            
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            if (hasChannels) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Channels:",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    channels.forEach { channel ->
                        Text(
                            text = "• $channel",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}
