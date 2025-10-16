package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.NatalChartData

@Composable
fun AspectsTable(chartData: NatalChartData) {
    var selectedAspect by remember { mutableStateOf<ChartAspect?>(null) }

    // Filter out celestial points - only show major planet aspects
    val celestialPoints = setOf(
        "vertex", "chiron", "partoffortune", "southnode", "northnode", "lilith"
    )

    val filteredAspects = chartData.aspects.filter { aspect ->
        val planet1Lower = aspect.planet1.lowercase()
        val planet2Lower = aspect.planet2.lowercase()
        !celestialPoints.contains(planet1Lower) && !celestialPoints.contains(planet2Lower)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Planetary Aspects",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Display filtered aspects in adaptive split-button style
        if (filteredAspects.isEmpty()) {
            Text(
                text = "No planetary aspects found",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            filteredAspects.forEach { aspect ->
                AspectRow(
                    aspect = aspect,
                    onClick = { selectedAspect = aspect }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    // Show dialog when an aspect is selected
    selectedAspect?.let { aspect ->
        AspectInfoDialog(
            aspect = aspect,
            onDismiss = { selectedAspect = null }
        )
    }
}

@Composable
fun AspectRow(
    aspect: ChartAspect,
    onClick: () -> Unit = {}
) {
    // Get color for aspect type
    val aspectColors = getAspectColors(aspect.aspect)

    // M3 Split Button style with soft outer edges, sharper connecting edges
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
        // Left section: Planet pair (70% width)
        Surface(
            modifier = Modifier
                .weight(0.7f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(
                topStart = 16.dp,
                bottomStart = 16.dp,
                topEnd = 4.dp,      // Slightly sharp on connecting side
                bottomEnd = 4.dp    // Slightly sharp on connecting side
            ),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = 1.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Planet 1
                Text(
                    text = aspect.planet1.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Arrow
                Text(
                    text = "→",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Planet 2
                Text(
                    text = aspect.planet2.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Middle section: Aspect type (color coded with pastel colors)
        Surface(
            modifier = Modifier
                .weight(0.4f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(
                topStart = 4.dp,    // Slightly sharp on connecting sides
                bottomStart = 4.dp,
                topEnd = 4.dp,
                bottomEnd = 4.dp
            ),
            color = aspectColors.first
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = aspect.aspect.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = aspectColors.second
                )
            }
        }

        // Right section: Orb and status
        Surface(
            modifier = Modifier
                .weight(0.3f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(
                topStart = 4.dp,      // Slightly sharp on connecting side
                bottomStart = 4.dp,   // Slightly sharp on connecting side
                topEnd = 16.dp,
                bottomEnd = 16.dp
            ),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = 1.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${String.format("%.1f", aspect.orb)}°",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (aspect.applying) "Applying" else "Separating",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        }
    }
}

// Get pastel colors for different aspect types with proper contrast
@Composable
fun getAspectColors(aspectType: String): Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color> {
    return when (aspectType.lowercase()) {
        "conjunction" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFFFD4B8), // Pastel Peach
            androidx.compose.ui.graphics.Color(0xFF8B4513) // Brown text
        )
        "opposition" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFFFB3BA), // Pastel Pink/Red
            androidx.compose.ui.graphics.Color(0xFF991B1B) // Dark red text
        )
        "trine" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFBBF7D0), // Pastel Green
            androidx.compose.ui.graphics.Color(0xFF166534) // Dark green text
        )
        "square" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFFFC9C9), // Pastel Light Red
            androidx.compose.ui.graphics.Color(0xFFB91C1C) // Dark red text
        )
        "sextile" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFBFDBFE), // Pastel Blue
            androidx.compose.ui.graphics.Color(0xFF1E3A8A) // Dark blue text
        )
        "quincunx" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFE9D5FF), // Pastel Purple
            androidx.compose.ui.graphics.Color(0xFF6B21A8) // Dark purple text
        )
        "semisextile" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFCFFAFE), // Pastel Cyan
            androidx.compose.ui.graphics.Color(0xFF155E75) // Dark cyan text
        )
        "semisquare" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFFFE4B5), // Pastel Amber/Moccasin
            androidx.compose.ui.graphics.Color(0xFF92400E) // Dark amber text
        )
        "sesquisquare" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFFEF3C7), // Pastel Yellow
            androidx.compose.ui.graphics.Color(0xFF854D0E) // Dark yellow/brown text
        )
        else -> Pair(
            MaterialTheme.colorScheme.secondaryContainer,
            MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun TransitsContent(person: com.julesmeister.orbitandchill.data.Person, chartData: NatalChartData) {
    var selectedGroupedTransit by remember { mutableStateOf<com.julesmeister.orbitandchill.data.GroupedTransitAspects?>(null) }
    var showFilter by remember { mutableStateOf(false) }

    // Planet filter state
    val allPlanets = listOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")
    var selectedPlanets by remember { mutableStateOf(allPlanets.toSet()) }

    // Calculate current transits
    val currentTransits = remember { com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits() }

    // Calculate transit aspects to natal planets
    val transitAspects = remember(currentTransits, chartData) {
        com.julesmeister.orbitandchill.service.TransitService.calculateTransitAspects(
            currentTransits,
            chartData.planets
        )
    }

    // Group aspects by transiting planet
    val groupedAspects = remember(currentTransits, transitAspects) {
        com.julesmeister.orbitandchill.service.TransitService.groupTransitAspects(
            currentTransits,
            transitAspects
        )
    }

    // Filter by selected planets
    val filteredGroupedAspects = groupedAspects.filter { it.transitingPlanet in selectedPlanets }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Current Planetary Positions Section
        var showPositions by remember { mutableStateOf(true) }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.secondaryContainer,
            tonalElevation = 2.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showPositions = !showPositions },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Current Planetary Positions",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = if (showPositions) "▲" else "▼",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }

                if (showPositions) {
                    Spacer(modifier = Modifier.height(12.dp))

                    currentTransits.forEach { transit ->
                        TransitPositionCard(transit = transit)
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Filter button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Transit Aspects by Planet",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            androidx.compose.material3.FilterChip(
                selected = showFilter,
                onClick = { showFilter = !showFilter },
                label = { Text("Filter (${selectedPlanets.size}/${allPlanets.size})") }
            )
        }

        // Filter chips
        if (showFilter) {
            Spacer(modifier = Modifier.height(12.dp))
            androidx.compose.foundation.layout.FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                allPlanets.forEach { planet ->
                    androidx.compose.material3.FilterChip(
                        selected = planet in selectedPlanets,
                        onClick = {
                            selectedPlanets = if (planet in selectedPlanets) {
                                selectedPlanets - planet
                            } else {
                                selectedPlanets + planet
                            }
                        },
                        label = {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(com.julesmeister.orbitandchill.service.TransitService.getPlanetGlyph(planet))
                                Text(planet)
                            }
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Display grouped transit aspects
        if (filteredGroupedAspects.isEmpty()) {
            Text(
                text = if (selectedPlanets.isEmpty()) {
                    "Select planets to see their transit aspects"
                } else {
                    "No significant transit aspects for selected planets"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            filteredGroupedAspects.forEach { groupedTransit ->
                GroupedTransitCard(
                    groupedTransit = groupedTransit,
                    onClick = { selectedGroupedTransit = groupedTransit }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    // Show dialog when a grouped transit is selected
    selectedGroupedTransit?.let { groupedTransit ->
        GroupedTransitDialog(
            groupedTransit = groupedTransit,
            onDismiss = { selectedGroupedTransit = null }
        )
    }
}

@Composable
fun TransitPositionCard(transit: com.julesmeister.orbitandchill.data.Transit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Planet glyph
                Text(
                    text = com.julesmeister.orbitandchill.service.TransitService.getPlanetGlyph(transit.planetName),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                // Planet name
                Text(
                    text = transit.planetName,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Retrograde indicator
                if (transit.retrograde) {
                    Text(
                        text = "℞",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            // Position
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = transit.sign.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "${String.format("%.1f", transit.degree)}°",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun TransitAspectRow(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    onClick: () -> Unit = {}
) {
    val aspectColors = getAspectColors(transitAspect.aspectType)

    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            // Left section: Transit planet → Natal planet
            Surface(
                modifier = Modifier
                    .weight(0.7f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    bottomStart = 16.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Transit planet
                    Text(
                        text = "T ${transitAspect.transitingPlanet}",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    // Arrow
                    Text(
                        text = "→",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    // Natal planet
                    Text(
                        text = "N ${transitAspect.natalPlanet.replaceFirstChar { it.uppercase() }}",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Middle section: Aspect type
            Surface(
                modifier = Modifier
                    .weight(0.4f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = aspectColors.first
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = transitAspect.aspectType.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = aspectColors.second
                    )
                }
            }

            // Right section: Orb
            Surface(
                modifier = Modifier
                    .weight(0.3f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 16.dp,
                    bottomEnd = 16.dp
                ),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 8.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${String.format("%.1f", transitAspect.orb)}°",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (transitAspect.applying) "Applying" else "Separating",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun TransitAspectInfoDialog(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Transit ${transitAspect.transitingPlanet} ${transitAspect.aspectType.replaceFirstChar { it.uppercase() }} Natal ${transitAspect.natalPlanet.replaceFirstChar { it.uppercase() }}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Aspect details
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHighest
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Orb:",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${String.format("%.2f", transitAspect.orb)}°",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Status:",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = if (transitAspect.applying) "Applying" else "Separating",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // Interpretation
                Text(
                    text = com.julesmeister.orbitandchill.data.getTransitAspectInterpretation(
                        transitAspect.transitingPlanet,
                        transitAspect.natalPlanet,
                        transitAspect.aspectType
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
fun GroupedTransitCard(
    groupedTransit: com.julesmeister.orbitandchill.data.GroupedTransitAspects,
    onClick: () -> Unit
) {
    val toneColor = when (groupedTransit.overallTone) {
        com.julesmeister.orbitandchill.data.AspectTone.HIGHLY_BENEFICIAL -> androidx.compose.ui.graphics.Color(0xFFBBF7D0)
        com.julesmeister.orbitandchill.data.AspectTone.BENEFICIAL -> androidx.compose.ui.graphics.Color(0xFFD1FAE5)
        com.julesmeister.orbitandchill.data.AspectTone.MIXED -> androidx.compose.ui.graphics.Color(0xFFE5E7EB)
        com.julesmeister.orbitandchill.data.AspectTone.CHALLENGING -> androidx.compose.ui.graphics.Color(0xFFFFE4B5)
        com.julesmeister.orbitandchill.data.AspectTone.HIGHLY_CHALLENGING -> androidx.compose.ui.graphics.Color(0xFFFFB3BA)
    }

    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = toneColor,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header: Planet info
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = com.julesmeister.orbitandchill.service.TransitService.getPlanetGlyph(groupedTransit.transitingPlanet),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Column {
                        Text(
                            text = groupedTransit.transitingPlanet,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${groupedTransit.transit.sign.replaceFirstChar { it.uppercase() }} ${String.format("%.1f", groupedTransit.transit.degree)}°",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (groupedTransit.transit.retrograde) {
                        Text(
                            text = "℞",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }

                // Aspect count badge
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "${groupedTransit.aspects.size} aspects",
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            // Weighted summary
            Text(
                text = groupedTransit.weightedSummary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Show top 3 aspects
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                groupedTransit.aspects.take(3).forEach { aspect ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${aspect.aspectType} natal ${aspect.natalPlanet}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${String.format("%.1f", aspect.orb)}°",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                if (groupedTransit.aspects.size > 3) {
                    Text(
                        text = "+ ${groupedTransit.aspects.size - 3} more...",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun GroupedTransitDialog(
    groupedTransit: com.julesmeister.orbitandchill.data.GroupedTransitAspects,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(com.julesmeister.orbitandchill.service.TransitService.getPlanetGlyph(groupedTransit.transitingPlanet))
                Text(
                    text = "${groupedTransit.transitingPlanet} Transits",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Transit position
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHighest
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Position:",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = com.julesmeister.orbitandchill.data.getTransitDescription(groupedTransit.transit),
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // Summary
                Text(
                    text = groupedTransit.weightedSummary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // All aspects
                Text(
                    text = "All Aspects:",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                groupedTransit.aspects.forEach { aspect ->
                    val aspectColors = getAspectColors(aspect.aspectType)
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        color = aspectColors.first
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${aspect.aspectType.replaceFirstChar { it.uppercase() }} natal ${aspect.natalPlanet.replaceFirstChar { it.uppercase() }}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = aspectColors.second
                                )
                                Text(
                                    text = "${String.format("%.1f", aspect.orb)}°",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    color = aspectColors.second
                                )
                            }
                            Text(
                                text = com.julesmeister.orbitandchill.data.getTransitAspectInterpretation(
                                    aspect.transitingPlanet,
                                    aspect.natalPlanet,
                                    aspect.aspectType
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = aspectColors.second
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}
