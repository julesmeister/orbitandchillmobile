@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.lifestory

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.lifestory.*
import com.julesmeister.orbitandchill.ui.components.WavyDivider

/**
 * Unique Placements Card
 * Displays distinctive markers in the chart that make the person unique
 * Shows rarity score and special configurations
 */

@Composable
internal fun UniquePlacementsCard(uniquePlacements: UniquePlacementsAnalysis) {
    if (!uniquePlacements.hasDistinctiveMarkers) return

    val uniqueColor = Color(0xFFD946EF) // Fuchsia

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = uniqueColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = uniqueColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Fingerprint,
                            contentDescription = null,
                            tint = uniqueColor,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Column {
                    Text(
                        text = "What Makes You Unique",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Distinctive markers in your chart",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // Rarity score badge
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = when {
                        uniquePlacements.rarityScore >= 75 -> Color(0xFF10B981).copy(alpha = 0.15f)
                        uniquePlacements.rarityScore >= 50 -> Color(0xFFF59E0B).copy(alpha = 0.15f)
                        else -> uniqueColor.copy(alpha = 0.12f)
                    }
                ) {
                    Text(
                        text = "${uniquePlacements.rarityScore}%",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = when {
                            uniquePlacements.rarityScore >= 75 -> Color(0xFF10B981)
                            uniquePlacements.rarityScore >= 50 -> Color(0xFFF59E0B)
                            else -> uniqueColor
                        },
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }

            WavyDivider(
                color = uniqueColor.copy(alpha = 0.15f),
                amplitude = 2.dp,
                wavelength = 15.dp
            )

            // Summary
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                Text(
                    text = uniquePlacements.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                )
            }

            // Unique markers
            uniquePlacements.uniqueMarkers.forEach { marker ->
                UniqueMarkerItem(marker, uniqueColor)
            }
        }
    }
}

@Composable
private fun UniqueMarkerItem(marker: UniqueMarker, color: Color) {
    val icon = when (marker.type) {
        "EclipseBirth" -> Icons.Default.BrightnessHigh
        "SurrogacySignature" -> Icons.Default.Favorite
        "SurgeryIndicator" -> Icons.Default.FitnessCenter
        "GrandStellium" -> Icons.Default.Star
        "SaturnNeptuneContact" -> Icons.Default.Waves
        else -> Icons.Default.AutoAwesome
    }

    val displayTitle = when (marker.type) {
        "EclipseBirth" -> if (marker.description.contains("solar")) "Solar Eclipse Birth" else "Lunar Eclipse Birth"
        "SurrogacySignature" -> "Creative-Career Nurturing"
        "SurgeryIndicator" -> "Physical Drive Pattern"
        "GrandStellium" -> "Energy Concentration"
        "SaturnNeptuneContact" -> "Structure vs Dreams"
        else -> "Unique Marker"
    }

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = color.copy(alpha = 0.15f),
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = color,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Text(
                    text = displayTitle,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Text(
                text = marker.description,
                style = MaterialTheme.typography.bodySmall,
                color = color,
                fontWeight = FontWeight.Medium
            )

            Text(
                text = marker.interpretation,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
