@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.VedicEventNature
import com.julesmeister.orbitandchill.service.VedicKutaService
import com.julesmeister.orbitandchill.ui.screens.synastry.CompatibilityScoreCard
import com.julesmeister.orbitandchill.ui.screens.synastry.OverallCompatibilityCard
import com.julesmeister.orbitandchill.ui.screens.synastry.parseMarkdownBold

@Composable
fun VedicKutaContent(person1: Person, person2: Person, onToggleVedic: () -> Unit = {}) {
    val result = remember(person1.id, person2.id) {
        VedicKutaService.calculateKutaMatch(
            person1.birthDateTime, person1.timezone, person1.latitude, person1.longitude,
            person2.birthDateTime, person2.timezone, person2.latitude, person2.longitude
        )
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Overall score with toggle inside
        Box(modifier = Modifier.fillMaxWidth()) {
            OverallCompatibilityCard(overallScore = result.totalScorePercent)
            FilterChip(
                selected = true,
                onClick = onToggleVedic,
                label = { Text("Vedic", style = MaterialTheme.typography.labelSmall) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFF5C6BC0).copy(alpha = 0.25f),
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    containerColor = Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                ),
                border = FilterChipDefaults.filterChipBorder(true, true),
                modifier = Modifier.align(Alignment.TopEnd).padding(12.dp)
            )
        }

        result.criteria.forEach { criterion ->
            val color = when (criterion.nature) {
                VedicEventNature.Good -> Color(0xFF4CAF50)
                VedicEventNature.Bad -> Color(0xFFE53935)
                else -> Color(0xFFFFA726)
            }

            val icon = @Composable {
                Icon(
                    imageVector = when (criterion.nature) {
                        VedicEventNature.Good -> Icons.Default.Check
                        VedicEventNature.Bad -> Icons.Default.Close
                        else -> Icons.Default.Remove
                    },
                    contentDescription = criterion.nature.label,
                    tint = color,
                    modifier = Modifier.size(28.dp)
                )
            }

            val cardDesc = criterion.description.replaceFirstChar { it.uppercase() }
            val interpretation = criterion.details.ifBlank { criterion.description }
            val details = buildString {
                if (criterion.maleInfo.isNotBlank() && criterion.femaleInfo.isNotBlank())
                    append("**Him:** ${criterion.maleInfo}  |  **Her:** ${criterion.femaleInfo}")
                if (isNotEmpty()) append("\n\n")
                append(interpretation.replaceFirstChar { it.uppercase() })
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.15f)),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(criterion.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
                            Text(cardDesc, style = MaterialTheme.typography.bodyMedium)
                        }
                        if (criterion.maxPoints > 0) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                icon()
                                Spacer(Modifier.height(2.dp))
                                Text("${criterion.earnedPoints}/${criterion.maxPoints}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = color)
                            }
                        } else {
                            icon()
                        }
                    }
                    if (details.isNotBlank()) {
                        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.08f)),
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)) {
                            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(parseMarkdownBold(details), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f))
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
