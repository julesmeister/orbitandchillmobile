package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.components.chart.AspectShapeIcon
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Standard spacing values for filter chip layouts.
 * Based on the chart hero filter row spacing.
 */
object FilterSpacing {
    /** Horizontal gap between chips in a FlowRow */
    val chipHorizontalGap: Dp = 8.dp
    /** Vertical gap between wrapped rows of chips in a FlowRow */
    val chipVerticalGap: Dp = 6.dp
    /** Space between filter groups (e.g., planet filters → aspect filters) */
    val betweenGroups: Dp = 12.dp
    /** Bottom padding on filter section labels */
    val labelBottom: Dp = 8.dp
    /** Space after the last filter group before content */
    val afterFilters: Dp = 16.dp
    /** Standard chip height to keep rows compact */
    val chipHeight: Dp = 28.dp
}

/**
 * Planet filter buttons component
 * Displays colorful filter chips for planets with Clear All button
 */
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun PlanetFilterButtons(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    showGlyphs: Boolean = true,
    filtersVisible: Boolean = true,
    onFiltersVisibilityChanged: (() -> Unit)? = null
) {
    // Planet colors - pastel tones matching astrological associations
    val planetData = listOf(
        "Sun" to androidx.compose.ui.graphics.Color(0xFFFDD835),      // Bright sunny yellow
        "Moon" to androidx.compose.ui.graphics.Color(0xFFE0E0E0),     // Soft silver
        "Mercury" to androidx.compose.ui.graphics.Color(0xFF4FC3F7),  // Light sky blue
        "Venus" to androidx.compose.ui.graphics.Color(0xFFFF80AB),    // Pastel pink
        "Mars" to androidx.compose.ui.graphics.Color(0xFFEF5350),     // Soft red
        "Jupiter" to androidx.compose.ui.graphics.Color(0xFFBA68C8),  // Pastel purple
        "Saturn" to androidx.compose.ui.graphics.Color(0xFF90A4AE),   // Soft blue-gray
        "Uranus" to androidx.compose.ui.graphics.Color(0xFF4DD0E1),   // Pastel cyan
        "Neptune" to androidx.compose.ui.graphics.Color(0xFF7E57C2),  // Soft indigo
        "Pluto" to androidx.compose.ui.graphics.Color(0xFFAB47BC)     // Pastel magenta
    )

    androidx.compose.foundation.layout.FlowRow(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(FilterSpacing.chipHorizontalGap),
        verticalArrangement = Arrangement.spacedBy(FilterSpacing.chipVerticalGap)
    ) {
        // Eye toggle - show/hide filter badges
        if (onFiltersVisibilityChanged != null) {
            FilterChip(
                selected = filtersVisible,
                onClick = onFiltersVisibilityChanged,
                modifier = Modifier.height(FilterSpacing.chipHeight),
                label = {
                    Icon(
                        imageVector = if (filtersVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = if (filtersVisible) "Hide filters" else "Show filters",
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                    containerColor = Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = null
            )
        }

        // Clear All button with pastel background
        FilterChip(
            selected = false,
            onClick = {
                onPlanetsChanged(emptySet())
            },
            modifier = Modifier.height(FilterSpacing.chipHeight),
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

        if (filtersVisible) {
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
                    modifier = Modifier.height(FilterSpacing.chipHeight),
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
                        null
                    }
                )
            }
        }
                    onPlanetsChanged(newSelection)
                },
                modifier = Modifier.height(FilterSpacing.chipHeight),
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
    onAspectsChanged: (Set<String>) -> Unit,
    filtersVisible: Boolean = true,
    onFiltersVisibilityChanged: (() -> Unit)? = null
) {
    // Aspect colors - soft pastel tones for better visual harmony
    val aspectData = listOf(
        "conjunction" to androidx.compose.ui.graphics.Color(0xFFFDD835),  // Bright yellow
        "opposition" to androidx.compose.ui.graphics.Color(0xFFEF5350),   // Soft red
        "trine" to androidx.compose.ui.graphics.Color(0xFF66BB6A),        // Soft green
        "square" to androidx.compose.ui.graphics.Color(0xFFFF8A65),       // Soft orange
        "sextile" to androidx.compose.ui.graphics.Color(0xFF7E57C2)       // Soft purple
    )

    androidx.compose.foundation.layout.FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(FilterSpacing.chipHorizontalGap),
        verticalArrangement = Arrangement.spacedBy(FilterSpacing.chipVerticalGap)
    ) {
        // Eye toggle - show/hide filter badges
        if (onFiltersVisibilityChanged != null) {
            FilterChip(
                selected = filtersVisible,
                onClick = onFiltersVisibilityChanged,
                modifier = Modifier.height(FilterSpacing.chipHeight),
                label = {
                    Icon(
                        imageVector = if (filtersVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = if (filtersVisible) "Hide filters" else "Show filters",
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                    containerColor = Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = null
            )
        }

        // Clear All button
        FilterChip(
            selected = false,
            onClick = {
                onAspectsChanged(emptySet())
            },
            modifier = Modifier.height(FilterSpacing.chipHeight),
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

        if (filtersVisible) {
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
                modifier = Modifier.height(FilterSpacing.chipHeight),
                label = {
                    Text(
                        text = aspectName.capitalizedFirst(),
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
        // Tone colors - soft pastels matching aspect filter colors
        val toneOptions = listOf(
            "all" to ("All" to androidx.compose.ui.graphics.Color(0xFF90A4AE)),        // Soft blue-gray
            "harmonious" to ("Harmonious" to androidx.compose.ui.graphics.Color(0xFF66BB6A)),  // Soft green (matches trine)
            "challenging" to ("Challenging" to androidx.compose.ui.graphics.Color(0xFFEF5350)), // Soft red (matches opposition)
            "neutral" to ("Neutral" to androidx.compose.ui.graphics.Color(0xFFFDD835))  // Bright yellow (matches conjunction)
        )

        toneOptions.forEach { (toneValue, toneData) ->
            val (label, color) = toneData
            val count = toneCounts[toneValue] ?: 0

            FilterChip(
                selected = selectedTone == toneValue,
                onClick = { onToneChanged(toneValue) },
                modifier = Modifier.height(FilterSpacing.chipHeight),
                label = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelMedium
                        )
                        if (count > 0) {
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .background(
                                        color = if (selectedTone == toneValue)
                                            color.copy(alpha = 0.6f)
                                        else
                                            MaterialTheme.colorScheme.surfaceVariant,
                                        shape = CircleShape
                                    ),
                                contentAlignment = androidx.compose.ui.Alignment.Center
                            ) {
                                Text(
                                    text = count.toString(),
                                    fontSize = 9.sp,
                                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                                    color = if (selectedTone == toneValue)
                                        MaterialTheme.colorScheme.onSurface
                                    else
                                        MaterialTheme.colorScheme.onSurfaceVariant,
                                    lineHeight = 9.sp,
                                    modifier = Modifier.offset(y = (-0.5).dp)
                                )
                            }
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
