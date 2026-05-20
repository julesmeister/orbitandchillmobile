package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

// ═════════════════════════════════════════════════════════════════════════════
// HUMAN DESIGN DEFINITION CARD
// Definition type and center connectivity visualization
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun HumanDesignDefinitionCard(
    definition: String,
    definedCentersCount: Int,
    undefinedCentersCount: Int,
    interpretation: String
) {
    val definitionColor = Color(0xFF0891B2) // Cyan for definition

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = definitionColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            CardHeader(
                icon = {
                    Icon(
                        imageVector = Icons.Default.Hub,
                        contentDescription = null,
                        tint = definitionColor,
                        modifier = Modifier.size(22.dp)
                    )
                },
                title = definition,
                subtitle = "$definedCentersCount of 9 centers defined",
                importance = ImportanceLevel.MAJOR,
                accentColor = definitionColor
            )

            // Centers visualization
            CentersVisualization(
                definedCount = definedCentersCount,
                undefinedCount = undefinedCentersCount,
                accentColor = definitionColor
            )

            // Main interpretation
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = definitionColor.copy(alpha = 0.12f)
            ) {
                Text(
                    text = interpretation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = MaterialTheme.typography.bodyMedium.lineHeight,
                    modifier = Modifier.padding(14.dp)
                )
            }

            // Definition-specific insight
            DefinitionInsight(definition, definitionColor)
        }
    }
}

@Composable
private fun CentersVisualization(
    definedCount: Int,
    undefinedCount: Int,
    accentColor: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Visual representation of 9 centers
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Center Connectivity",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Grid of 9 dots representing centers (3x3 grid)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                repeat(3) { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        repeat(3) { col ->
                            val index = row * 3 + col
                            val isDefined = index < definedCount
                            Surface(
                                shape = CircleShape,
                                color = if (isDefined) {
                                    accentColor
                                } else {
                                    MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                                },
                                modifier = Modifier.size(16.dp)
                            ) {}
                        }
                    }
                }
            }
        }

        // Legend
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = accentColor,
                    modifier = Modifier.size(12.dp)
                ) {}
                Text(
                    text = "$definedCount Defined",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                    modifier = Modifier.size(12.dp)
                ) {}
                Text(
                    text = "$undefinedCount Open",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun DefinitionInsight(definition: String, accentColor: Color) {
    val (title, tip) = when (definition) {
        "Single Definition" -> "Consistent Energy Flow" to "You process experiences quickly within yourself. Trust your natural flow."
        "Split Definition" -> "Bridging Connections" to "Seek people who naturally bridge your two defined areas. Relationships complete you."
        "Triple Split Definition" -> "Time to Integrate" to "You need time and multiple connections to bring all parts together. Don't rush."
        "Quadruple Split Definition" -> "Complex Processing" to "Major decisions require patience. Each area of you weighs in separately."
        "No Definition" -> "Pure Mirror" to "You are extraordinarily sensitive. Your environment and the people around you shape everything."
        else -> "Definition" to "Your defined centers shape your consistent energy patterns."
    }

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = OrbitCardBg
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = accentColor.copy(alpha = 0.2f),
                modifier = Modifier.size(36.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "★",
                        style = MaterialTheme.typography.labelMedium,
                        color = accentColor
                    )
                }
            }
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = accentColor
                )
                Text(
                    text = tip,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                )
            }
        }
    }
}
