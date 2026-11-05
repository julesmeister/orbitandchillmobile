package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.Variables
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

// ═════════════════════════════════════════════════════════════════════════════
// VARIABLES CARD (The 4 Arrows)
// Shows Digestion, Environment, Perspective, Awareness
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun VariablesCard(variables: Variables) {
    val screenWidthDp = LocalConfiguration.current.screenWidthDp
    val isTablet = screenWidthDp >= 600

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFEC4899).copy(alpha = 0.08f)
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
                        text = "Variables",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "The 4 Arrows",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Arrows symbol
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFEC4899).copy(alpha = 0.2f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "↗",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color(0xFFEC4899)
                        )
                    }
                }
            }

            HorizontalDivider(color = Color(0xFFEC4899).copy(alpha = 0.15f))

            if (isTablet) {
                // 2x2 Grid for tablet
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        VariableSection(
                            title = "Digestion",
                            subtitle = "How you consume information",
                            value = variables.digestion.displayName,
                            description = variables.digestion.description,
                            color = Color(0xFFF59E0B)
                        )
                        VariableSection(
                            title = "Environment",
                            subtitle = "Where you thrive",
                            value = variables.environment.displayName,
                            description = variables.environment.description,
                            color = Color(0xFF10B981)
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        VariableSection(
                            title = "Perspective",
                            subtitle = "How you see the world",
                            value = variables.perspective.displayName,
                            description = variables.perspective.description,
                            color = Color(0xFF6366F1)
                        )
                        VariableSection(
                            title = "Awareness",
                            subtitle = "How you learn",
                            value = variables.awareness.displayName,
                            description = variables.awareness.description,
                            color = Color(0xFF8B5CF6)
                        )
                    }
                }
            } else {
                // Vertical list for phone
                VariableSection(
                    title = "Digestion",
                    subtitle = "How you consume information",
                    value = variables.digestion.displayName,
                    description = variables.digestion.description,
                    color = Color(0xFFF59E0B)
                )

                VariableSection(
                    title = "Environment",
                    subtitle = "Where you thrive",
                    value = variables.environment.displayName,
                    description = variables.environment.description,
                    color = Color(0xFF10B981)
                )

                VariableSection(
                    title = "Perspective",
                    subtitle = "How you see the world",
                    value = variables.perspective.displayName,
                    description = variables.perspective.description,
                    color = Color(0xFF6366F1)
                )

                VariableSection(
                    title = "Awareness",
                    subtitle = "How you learn",
                    value = variables.awareness.displayName,
                    description = variables.awareness.description,
                    color = Color(0xFF8B5CF6)
                )
            }
        }
    }
}

@Composable
private fun VariableSection(
    title: String,
    subtitle: String,
    value: String,
    description: String,
    color: Color
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = OrbitCardBg
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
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
                            text = "•",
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
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
