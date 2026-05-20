package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.FilterSpacing
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Aspect filter buttons with counts displayed as badges.
 * Includes planet filters merged into the same FlowRow.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AspectFilterButtons(
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    showNatalAspects: Boolean = true,
    onNatalAspectsChanged: (Boolean) -> Unit = {},
    showCelestialAspects: Boolean = false,
    onCelestialAspectsChanged: (Boolean) -> Unit = {},
    showMatrixView: Boolean = false,
    onMatrixViewChanged: (Boolean) -> Unit = {},
    isTransitView: Boolean = false,
    aspectCounts: Map<String, Int> = emptyMap(),
    hideNonMatrixFilters: Boolean = false,
    selectedPlanets: Set<String> = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto"),
    onPlanetsChanged: (Set<String>) -> Unit = {},
    horizontalPadding: androidx.compose.ui.unit.Dp = 16.dp,
    filtersVisible: Boolean = true,
    onFiltersVisibilityChanged: (() -> Unit)? = null
) {
    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = horizontalPadding, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(FilterSpacing.chipHorizontalGap),
        verticalArrangement = Arrangement.spacedBy(FilterSpacing.chipVerticalGap)
    ) {
        // Eye toggle - show/hide filter badges
        if (onFiltersVisibilityChanged != null) {
            FilterChip(
                selected = filtersVisible,
                onClick = onFiltersVisibilityChanged,
                modifier = Modifier.height(28.dp),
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
                    containerColor = androidx.compose.ui.graphics.Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = null
            )
        }

        // Only show non-Matrix filters when Matrix view is not active
        if (!hideNonMatrixFilters) {
            ClearAllAspectsChip(onClear = { onAspectsChanged(emptySet()) })

            // Natal aspects filter - only show in transit view
            if (isTransitView) {
                SimpleFilterChip(
                    selected = showNatalAspects,
                    onClick = { onNatalAspectsChanged(!showNatalAspects) },
                    label = "Natal",
                    iconColor = androidx.compose.ui.graphics.Color(0xFF6B7280)
                )
            }

            CelestialFilterChip(
                showCelestialAspects = showCelestialAspects,
                onCelestialAspectsChanged = onCelestialAspectsChanged
            )
        }

        // Matrix of Destiny view toggle - always shown
        MatrixViewChip(
            showMatrixView = showMatrixView,
            onMatrixViewChanged = onMatrixViewChanged
        )

        // Aspect type filter chips when not in Matrix view
        if (!hideNonMatrixFilters && filtersVisible) {
            AspectTypeChips(
                selectedAspects = selectedAspects,
                onAspectsChanged = onAspectsChanged,
                aspectCounts = aspectCounts
            )
        }

        // Planet filters when not in Matrix view
        if (!hideNonMatrixFilters && filtersVisible) {
            AllPlanetsToggleChip(
                selectedPlanets = selectedPlanets,
                onPlanetsChanged = onPlanetsChanged
            )

            PlanetFilterChips(
                selectedPlanets = selectedPlanets,
                onPlanetsChanged = onPlanetsChanged
            )
        }
    }
}

/**
 * Individual aspect type filter chips (Conjunction, Opposition, Trine, Square, Sextile).
 */
@Composable
private fun AspectTypeChips(
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    aspectCounts: Map<String, Int>
) {
    ASPECT_DATA.forEach { (aspectName, aspectColor) ->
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
            modifier = Modifier.height(28.dp),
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
                                .size(22.dp)
                                .background(
                                    color = if (aspectName in selectedAspects)
                                        aspectColor.copy(alpha = 0.6f)
                                    else
                                        MaterialTheme.colorScheme.surfaceVariant,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = count.toString(),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (aspectName in selectedAspects)
                                    MaterialTheme.colorScheme.onSurface
                                else
                                    MaterialTheme.colorScheme.onSurfaceVariant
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

/**
 * Individual planet filter chips.
 */
@Composable
private fun PlanetFilterChips(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit
) {
    PLANET_DATA.forEach { (planetKey, planetName) ->
        val planetColor = getPlanetColorFromConstants(planetKey)

        FilterChip(
            selected = planetKey in selectedPlanets,
            onClick = {
                val newSelection = if (planetKey in selectedPlanets) {
                    selectedPlanets - planetKey
                } else {
                    selectedPlanets + planetKey
                }
                onPlanetsChanged(newSelection)
            },
            modifier = Modifier.height(28.dp),
            label = {
                Text(
                    text = planetName,
                    style = MaterialTheme.typography.labelMedium
                )
            },
            leadingIcon = {
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .background(
                            color = planetColor,
                            shape = CircleShape
                        )
                )
            },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = planetColor.copy(alpha = 0.3f),
                selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                containerColor = androidx.compose.ui.graphics.Color.Transparent,
                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            border = if (planetKey in selectedPlanets) {
                FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = true
                )
            } else null
        )
    }
}
