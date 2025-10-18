package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Planet filter buttons component
 * Displays colorful filter chips for planets with Clear All button
 */
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun PlanetFilterButtons(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    showGlyphs: Boolean = true
) {
    // Planet colors matching astrological associations
    val planetData = listOf(
        "Sun" to androidx.compose.ui.graphics.Color(0xFFFFD700),      // Gold
        "Moon" to androidx.compose.ui.graphics.Color(0xFFC0C0C0),     // Silver
        "Mercury" to androidx.compose.ui.graphics.Color(0xFF00CED1),  // Dark Turquoise
        "Venus" to androidx.compose.ui.graphics.Color(0xFFFF69B4),    // Hot Pink
        "Mars" to androidx.compose.ui.graphics.Color(0xFFDC143C),     // Crimson
        "Jupiter" to androidx.compose.ui.graphics.Color(0xFF9370DB),  // Medium Purple
        "Saturn" to androidx.compose.ui.graphics.Color(0xFF708090),   // Slate Gray
        "Uranus" to androidx.compose.ui.graphics.Color(0xFF00BFFF),   // Deep Sky Blue
        "Neptune" to androidx.compose.ui.graphics.Color(0xFF4169E1),  // Royal Blue
        "Pluto" to androidx.compose.ui.graphics.Color(0xFF8B008B)     // Dark Magenta
    )

    androidx.compose.foundation.layout.FlowRow(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Clear All button with pastel background
        FilterChip(
            selected = false,
            onClick = {
                onPlanetsChanged(emptySet())
            },
            label = {
                Text(
                    text = "Clear All",
                    style = MaterialTheme.typography.labelMedium
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Clear,
                    contentDescription = "Clear all planets",
                    modifier = Modifier.size(16.dp)
                )
            },
            colors = FilterChipDefaults.filterChipColors(
                containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f),
                labelColor = MaterialTheme.colorScheme.onErrorContainer
            ),
            border = null
        )

        planetData.forEach { (planetName, planetColor) ->
            FilterChip(
                selected = planetName in selectedPlanets,
                onClick = {
                    val newSelection = if (planetName in selectedPlanets) {
                        selectedPlanets - planetName
                    } else {
                        selectedPlanets + planetName
                    }
                    onPlanetsChanged(newSelection)
                },
                label = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        if (showGlyphs) {
                            Text(com.julesmeister.orbitandchill.service.TransitService.getPlanetGlyph(planetName))
                        }
                        Text(planetName)
                    }
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = planetColor.copy(alpha = 0.3f),
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                    containerColor = androidx.compose.ui.graphics.Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = if (planetName in selectedPlanets) {
                    FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = true
                    )
                } else {
                    null  // No border when unselected
                }
            )
        }
    }
}

/**
 * Aspect type filter buttons component
 * Displays colorful filter chips for aspect types with Clear All button
 */
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun AspectTypeFilterButtons(
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit
) {
    val aspectData = listOf(
        "conjunction" to androidx.compose.ui.graphics.Color(0xFFFFD700),  // Gold
        "opposition" to androidx.compose.ui.graphics.Color(0xFFFF6B6B),   // Red
        "trine" to androidx.compose.ui.graphics.Color(0xFF4ECDC4),        // Teal
        "square" to androidx.compose.ui.graphics.Color(0xFFFF8C00),       // Orange
        "sextile" to androidx.compose.ui.graphics.Color(0xFF9B59B6)       // Purple
    )

    androidx.compose.foundation.layout.FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Clear All button
        FilterChip(
            selected = false,
            onClick = {
                onAspectsChanged(emptySet())
            },
            label = {
                Text(
                    text = "Clear All",
                    style = MaterialTheme.typography.labelMedium
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Clear,
                    contentDescription = "Clear all aspects",
                    modifier = Modifier.size(16.dp)
                )
            },
            colors = FilterChipDefaults.filterChipColors(
                containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f),
                labelColor = MaterialTheme.colorScheme.onErrorContainer
            ),
            border = null
        )

        aspectData.forEach { (aspectName, aspectColor) ->
            FilterChip(
                selected = aspectName in selectedAspects,
                onClick = {
                    val newSelection = if (aspectName in selectedAspects) {
                        selectedAspects - aspectName
                    } else {
                        selectedAspects + aspectName
                    }
                    onAspectsChanged(newSelection)
                },
                label = {
                    Text(
                        text = aspectName.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelMedium
                    )
                },
                leadingIcon = {
                    AspectShapeIcon(aspectType = aspectName, color = aspectColor)
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = aspectColor.copy(alpha = 0.3f),
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                    containerColor = androidx.compose.ui.graphics.Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = if (aspectName in selectedAspects) {
                    FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = true
                    )
                } else {
                    null
                }
            )
        }
    }
}

/**
 * Tone filter buttons component
 * Displays filter chips for harmonious, challenging, neutral, and all aspects with counts
 */
@Composable
fun ToneFilterButtons(
    selectedTone: String,
    onToneChanged: (String) -> Unit,
    toneCounts: Map<String, Int> = emptyMap()
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val toneOptions = listOf(
            "all" to ("All" to androidx.compose.ui.graphics.Color(0xFF6B7280)),
            "harmonious" to ("Harmonious" to androidx.compose.ui.graphics.Color(0xFF10B981)),
            "challenging" to ("Challenging" to androidx.compose.ui.graphics.Color(0xFFEF4444)),
            "neutral" to ("Neutral" to androidx.compose.ui.graphics.Color(0xFF8B5CF6))
        )

        toneOptions.forEach { (toneValue, toneData) ->
            val (label, color) = toneData
            val count = toneCounts[toneValue] ?: 0

            FilterChip(
                selected = selectedTone == toneValue,
                onClick = { onToneChanged(toneValue) },
                label = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelMedium
                        )
                        if (count > 0) {
                            Text(
                                text = "($count)",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (selectedTone == toneValue)
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                else
                                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                            )
                        }
                    }
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = color.copy(alpha = 0.3f),
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                    containerColor = androidx.compose.ui.graphics.Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = if (selectedTone == toneValue) {
                    FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = true
                    )
                } else {
                    null
                }
            )
        }
    }
}

/**
 * Helper function to determine aspect tone
 */
fun getAspectTone(aspectType: String): String {
    return when (aspectType.lowercase()) {
        "trine", "sextile" -> "harmonious"
        "square", "opposition" -> "challenging"
        "conjunction" -> "neutral"
        else -> "neutral"
    }
}
