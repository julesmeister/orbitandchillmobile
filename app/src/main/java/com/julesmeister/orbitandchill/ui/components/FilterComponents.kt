package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.components.chart.AspectShapeIcon
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

object FilterSpacing {
    val chipHorizontalGap: Dp = 8.dp
    val chipVerticalGap: Dp = 6.dp
    val betweenGroups: Dp = 12.dp
    val labelBottom: Dp = 8.dp
    val afterFilters: Dp = 16.dp
    val chipHeight: Dp = 28.dp
}

val FILTER_PLANET_DATA = listOf(
    "Sun" to Color(0xFFFDD835),
    "Moon" to Color(0xFFE0E0E0),
    "Mercury" to Color(0xFF4FC3F7),
    "Venus" to Color(0xFFFF80AB),
    "Mars" to Color(0xFFEF5350),
    "Jupiter" to Color(0xFFBA68C8),
    "Saturn" to Color(0xFF90A4AE),
    "Uranus" to Color(0xFF4DD0E1),
    "Neptune" to Color(0xFF7E57C2),
    "Pluto" to Color(0xFFAB47BC)
)

val FILTER_ASPECT_DATA = listOf(
    "conjunction" to Color(0xFFFDD835),
    "opposition" to Color(0xFFEF5350),
    "trine" to Color(0xFF66BB6A),
    "square" to Color(0xFFFF8A65),
    "sextile" to Color(0xFF7E57C2)
)

private val FilterChipColors
    @Composable get() = FilterChipDefaults.filterChipColors(
        containerColor = Color.Transparent,
        labelColor = MaterialTheme.colorScheme.onSurfaceVariant
    )

@Composable
fun EyeToggleChip(
    filtersVisible: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = filtersVisible,
        onClick = onClick,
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

@Composable
fun ClearAllChip(
    onClear: () -> Unit,
    label: String = "Clear Aspects",
    icon: ImageVector = Icons.Default.Clear
) {
    FilterChip(
        selected = false,
        onClick = onClear,
        modifier = Modifier.height(FilterSpacing.chipHeight),
        label = {
            Text(text = label, style = MaterialTheme.typography.labelMedium)
        },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(16.dp)
            )
        },
        colors = FilterChipDefaults.filterChipColors(
            containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f),
            labelColor = MaterialTheme.colorScheme.onErrorContainer
        ),
        border = null
    )
}

@Composable
fun AllPlanetsToggleChip(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit
) {
    val allSelected = selectedPlanets.size == FILTER_PLANET_DATA.size
    FilterChip(
        selected = allSelected,
        onClick = {
            if (allSelected) onPlanetsChanged(emptySet())
            else onPlanetsChanged(FILTER_PLANET_DATA.map { it.first }.toSet())
        },
        modifier = Modifier.height(FilterSpacing.chipHeight),
        label = {
            Text(
                text = if (allSelected) "Clear Planets" else "All Planets",
                style = MaterialTheme.typography.labelMedium
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
            selectedLabelColor = MaterialTheme.colorScheme.onSurface,
            containerColor = Color.Transparent,
            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = if (allSelected) {
            FilterChipDefaults.filterChipBorder(enabled = true, selected = true)
        } else null
    )
}

@Composable
fun PlanetFilterChips(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    showGlyphs: Boolean = true
) {
    FILTER_PLANET_DATA.forEach { (planetName, planetColor) ->
        FilterChip(
            selected = planetName in selectedPlanets,
            onClick = {
                val newSelection = if (planetName in selectedPlanets) selectedPlanets - planetName else selectedPlanets + planetName
                onPlanetsChanged(newSelection)
            },
            modifier = Modifier.height(FilterSpacing.chipHeight),
            label = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (showGlyphs) {
                        Text(com.julesmeister.orbitandchill.service.TransitService.getPlanetGlyph(planetName))
                    }
                    Text(planetName)
                }
            },
            leadingIcon = if (!showGlyphs) {
                {
                    Box(
                        modifier = Modifier
                            .size(14.dp)
                            .background(color = planetColor, shape = CircleShape)
                    )
                }
            } else null,
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = planetColor.copy(alpha = 0.3f),
                selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                containerColor = Color.Transparent,
                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            border = if (planetName in selectedPlanets) {
                FilterChipDefaults.filterChipBorder(enabled = true, selected = true)
            } else null
        )
    }
}

@Composable
fun AspectTypeFilterChips(
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    aspectCounts: Map<String, Int> = emptyMap()
) {
    FILTER_ASPECT_DATA.forEach { (aspectName, aspectColor) ->
        FilterChip(
            selected = aspectName in selectedAspects,
            onClick = {
                val newSelection = if (aspectName in selectedAspects) selectedAspects - aspectName else selectedAspects + aspectName
                onAspectsChanged(newSelection)
            },
            modifier = Modifier.height(FilterSpacing.chipHeight),
            label = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = aspectName.capitalizedFirst(),
                        style = MaterialTheme.typography.labelMedium
                    )
                    val count = aspectCounts[aspectName] ?: 0
                    if (count > 0) {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .background(
                                    color = if (aspectName in selectedAspects) aspectColor.copy(alpha = 0.6f) else MaterialTheme.colorScheme.surfaceVariant,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = count.toString(),
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (aspectName in selectedAspects) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = 9.sp,
                                modifier = Modifier.offset(y = (-0.5).dp)
                            )
                        }
                    }
                }
            },
            leadingIcon = {
                AspectShapeIcon(aspectType = aspectName, color = aspectColor)
            },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = aspectColor.copy(alpha = 0.3f),
                selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                containerColor = Color.Transparent,
                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            border = if (aspectName in selectedAspects) {
                FilterChipDefaults.filterChipBorder(enabled = true, selected = true)
            } else null
        )
    }
}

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
            "all" to ("All" to Color(0xFF90A4AE)),
            "harmonious" to ("Harmonious" to Color(0xFF66BB6A)),
            "challenging" to ("Challenging" to Color(0xFFEF5350)),
            "neutral" to ("Neutral" to Color(0xFFFDD835))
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
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = label, style = MaterialTheme.typography.labelMedium)
                        if (count > 0) {
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .background(
                                        color = if (selectedTone == toneValue) color.copy(alpha = 0.6f) else MaterialTheme.colorScheme.surfaceVariant,
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = count.toString(),
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (selectedTone == toneValue) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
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
                    containerColor = Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = if (selectedTone == toneValue) {
                    FilterChipDefaults.filterChipBorder(enabled = true, selected = true)
                } else null
            )
        }
    }
}

fun getAspectTone(aspectType: String): String {
    return when (aspectType.lowercase()) {
        "trine", "sextile" -> "harmonious"
        "square", "opposition" -> "challenging"
        "conjunction" -> "neutral"
        else -> "neutral"
    }
}
