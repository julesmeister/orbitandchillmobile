package com.julesmeister.orbitandchill.ui.components.astrocartography.filters

import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import com.julesmeister.orbitandchill.ui.components.OrbitWhite70
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.ui.components.FilterSpacing
import com.julesmeister.orbitandchill.ui.components.HangingLabelCard
import com.julesmeister.orbitandchill.ui.components.WavyDivider

/**
 * Filter components for Astrocartography
 */

@Composable
fun BirthLocationCard(
    lat: Double,
    lng: Double,
    birthPlace: String? = null
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FilledIconButton(
                    onClick = { },
                    modifier = Modifier.size(40.dp),
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Place,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Your Birth Place",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    birthPlace?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold
                        )
                    }
                    Text(
                        text = "${"%.4f".format(lat)}, ${"%.4f".format(lng)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun PlanetFilterChips(
    selectedPlanets: Set<String>,
    onPlanetToggle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Planet colors unified with PlanetColors for consistency across Astrocartography
    val planetData = listOf(
        "Sun" to PlanetColors.getColor("Sun"),
        "Moon" to PlanetColors.getColor("Moon"),
        "Mercury" to PlanetColors.getColor("Mercury"),
        "Venus" to PlanetColors.getColor("Venus"),
        "Mars" to PlanetColors.getColor("Mars"),
        "Jupiter" to PlanetColors.getColor("Jupiter"),
        "Saturn" to PlanetColors.getColor("Saturn"),
        "Uranus" to PlanetColors.getColor("Uranus"),
        "Neptune" to PlanetColors.getColor("Neptune"),
        "Pluto" to PlanetColors.getColor("Pluto")
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(FilterSpacing.betweenGroups)
    ) {
        // Planet filters - matching chart style
        Text(
            text = "Planet Filters",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = FilterSpacing.labelBottom)
        )

        androidx.compose.foundation.layout.FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(FilterSpacing.chipHorizontalGap),
            verticalArrangement = Arrangement.spacedBy(FilterSpacing.chipVerticalGap)
        ) {
            // Clear All button
            FilterChip(
                selected = false,
                onClick = {
                    val defaults = setOf("Sun", "Moon", "Venus", "Mars", "Jupiter", "Saturn")
                    selectedPlanets.minus(defaults).forEach(onPlanetToggle)
                    defaults.minus(selectedPlanets).forEach(onPlanetToggle)
                },
                modifier = Modifier.height(FilterSpacing.chipHeight),
                label = { Text("Reset", style = MaterialTheme.typography.labelMedium) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = OrbitWhite70,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = null
            )

            planetData.forEach { (planetName, planetColor) ->
                FilterChip(
                    selected = planetName in selectedPlanets,
                    onClick = { onPlanetToggle(planetName) },
                    modifier = Modifier.height(FilterSpacing.chipHeight),
                    label = { Text(planetName, style = MaterialTheme.typography.labelMedium) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = planetColor.copy(alpha = 0.3f),
                        selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                        containerColor = Color.Transparent,
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    border = if (planetName in selectedPlanets) {
                        FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = true,
                            borderColor = planetColor
                        )
                    } else null
                )
            }
        }
    }
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun FilterSection(
    selectedPlanets: Set<String>,
    onPlanetToggle: (String) -> Unit,
    selectedLineTypes: Set<AstroLineType> = emptySet(),
    onLineTypeToggle: (AstroLineType) -> Unit = {},
    showParans: Boolean = false,
    onShowParansToggle: () -> Unit = {},
    paransCount: Int = 0,
    showLineTypes: Boolean = true,
    showParansToggle: Boolean = true
) {
    val lineTypes = listOf(
        AstroLineType.MC to "MC (Career)",
        AstroLineType.IC to "IC (Home)",
        AstroLineType.AC to "AC (Self)",
        AstroLineType.DC to "DC (Relationships)"
    )

    HangingLabelCard(
        label = "Filters",
        containerColor = OrbitWhite,
        labelColor = OrbitAccent.Violet,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(FilterSpacing.betweenGroups)
        ) {
            PlanetFilterChips(
                selectedPlanets = selectedPlanets,
                onPlanetToggle = onPlanetToggle
            )

            // Wavy separator between planets and line types
            if (showLineTypes) {
                WavyDivider(
                    modifier = Modifier.padding(vertical = 8.dp),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
                )

                // Line type filters - matching chart style
                Text(
                    text = "Line Type Filters",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = FilterSpacing.labelBottom)
                )

                androidx.compose.foundation.layout.FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(FilterSpacing.chipHorizontalGap),
                    verticalArrangement = Arrangement.spacedBy(FilterSpacing.chipVerticalGap)
                ) {
                    lineTypes.forEach { (type, label) ->
                        val isSelected = type in selectedLineTypes
                        val typeColor = when (type) {
                            AstroLineType.MC -> Color(0xFF4CAF50) // Green
                            AstroLineType.IC -> Color(0xFF2196F3) // Blue
                            AstroLineType.AC -> Color(0xFFFF9800) // Orange
                            AstroLineType.DC -> Color(0xFF9C27B0) // Purple
                        }

                        FilterChip(
                            selected = isSelected,
                            onClick = { onLineTypeToggle(type) },
                            modifier = Modifier.height(FilterSpacing.chipHeight),
                            label = { Text(label, style = MaterialTheme.typography.labelMedium) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = typeColor.copy(alpha = 0.2f),
                                selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                                containerColor = Color.Transparent,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            border = if (isSelected) {
                                FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = true,
                                    borderColor = typeColor
                                )
                            } else null
                        )
                    }

                    // Show Parans toggle chip
                    if (showParansToggle) {
                        val paranColor = Color(0xFF9A6A16)
                        FilterChip(
                            selected = showParans,
                            onClick = onShowParansToggle,
                            modifier = Modifier.height(FilterSpacing.chipHeight),
                            label = {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Show Parans", style = MaterialTheme.typography.labelMedium)
                                    if (paransCount > 0) {
                                        Text(
                                            text = "($paransCount)",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = paranColor.copy(alpha = 0.2f),
                                selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                                containerColor = Color.Transparent,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            border = if (showParans) {
                                FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = true,
                                    borderColor = paranColor
                                )
                            } else {
                                FilterChipDefaults.filterChipBorder(
                                    enabled = false,
                                    selected = false,
                                    borderColor = Color.Transparent
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
