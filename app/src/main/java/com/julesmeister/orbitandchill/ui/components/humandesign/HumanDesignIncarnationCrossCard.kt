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
import com.julesmeister.orbitandchill.service.humandesign.GateInterpretations
import com.julesmeister.orbitandchill.service.humandesign.IncarnationCross
import com.julesmeister.orbitandchill.ui.components.OrbitWhite

// ═════════════════════════════════════════════════════════════════════════════
// INCARNATION CROSS CARD
// Shows the 4 key gates that define your life theme
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun IncarnationCrossCard(cross: IncarnationCross) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF8B5CF6).copy(alpha = 0.08f)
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
                        text = "Life Theme Gates",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "The 4 gates that define your purpose",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Cross symbol
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF8B5CF6).copy(alpha = 0.2f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "✚",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color(0xFF8B5CF6)
                        )
                    }
                }
            }

            HorizontalDivider(color = Color(0xFF8B5CF6).copy(alpha = 0.15f))

            // Explanation
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = OrbitWhite
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "What this means:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "These 4 gates add up to the big theme of your life, the kind of role you tend to grow into. The two Personality gates are parts of that theme you'll recognize in yourself. The two Design gates are parts others often notice in you before you do.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Personality gates
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Personality (Conscious)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFEC4899)
                )
                GateMeaningRow(
                    label = "Sun",
                    gate = cross.personalitySunGate,
                    line = cross.personalitySunLine,
                    isConscious = true
                )
                GateMeaningRow(
                    label = "Earth",
                    gate = cross.personalityEarthGate,
                    line = cross.personalityEarthLine,
                    isConscious = true
                )
            }

            // Design gates
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Design (Unconscious)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF059669)
                )
                GateMeaningRow(
                    label = "Sun",
                    gate = cross.designSunGate,
                    line = cross.designSunLine,
                    isConscious = false
                )
                GateMeaningRow(
                    label = "Earth",
                    gate = cross.designEarthGate,
                    line = cross.designEarthLine,
                    isConscious = false
                )
            }
        }
    }
}

@Composable
private fun GateMeaningRow(
    label: String,
    gate: Int,
    line: Int,
    isConscious: Boolean
) {
    val gateInfo = GateInterpretations.getGateInfo(gate)
    val color = if (isConscious) Color(0xFFEC4899) else Color(0xFF059669)

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = OrbitWhite
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = color.copy(alpha = 0.2f),
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "$gate",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = color
                            )
                        }
                    }
                    Column {
                        Text(
                            text = "$label Gate $gate.$line",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = gateInfo.name,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Text(
                text = gateInfo.theme,
                style = MaterialTheme.typography.labelSmall,
                color = color,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = gateInfo.advice,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
