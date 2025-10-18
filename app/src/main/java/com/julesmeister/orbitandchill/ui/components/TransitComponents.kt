package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.ui.components.transit.TransitTimeSlider
import com.julesmeister.orbitandchill.ui.components.transit.TransitPositionCard
import com.julesmeister.orbitandchill.ui.components.transit.TransitAspectRow

/**
 * View mode for transit aspects display
 */
enum class TransitViewMode(val label: String) {
    GROUPED("Grouped"),
    LIST("List")
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun TransitsContent(
    person: com.julesmeister.orbitandchill.data.Person,
    chartData: NatalChartData,
    selectedDateTime: java.time.LocalDateTime,
    onDateTimeChange: (java.time.LocalDateTime) -> Unit,
    selectedTimeSpan: com.julesmeister.orbitandchill.ui.components.transit.TimeSpan = com.julesmeister.orbitandchill.ui.components.transit.TimeSpan.ONE_MONTH,
    onTimeSpanChange: (com.julesmeister.orbitandchill.ui.components.transit.TimeSpan) -> Unit = {}
) {
    var selectedGroupedTransit by remember { mutableStateOf<com.julesmeister.orbitandchill.data.GroupedTransitAspects?>(null) }
    var selectedTransitAspect by remember { mutableStateOf<com.julesmeister.orbitandchill.data.TransitAspect?>(null) }
    var viewMode by remember { mutableStateOf(TransitViewMode.GROUPED) }

    // Planet filter state
    val allPlanets = listOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")
    var selectedPlanets by remember { mutableStateOf(allPlanets.toSet()) }

    // Aspect filter state - all aspects enabled by default
    var selectedAspects by remember { mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile")) }

    // Tone filter state - "all" by default
    var selectedTone by remember { mutableStateOf("all") }

    // Calculate transits for selected date/time
    val currentTransits = remember(selectedDateTime) { com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits(selectedDateTime) }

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

    // Filter by selected planets, aspects, and tone
    val filteredGroupedAspects = groupedAspects.filter { group ->
        group.transitingPlanet in selectedPlanets &&
        group.aspects.any { aspect ->
            val matchesAspect = aspect.aspectType in selectedAspects
            val matchesTone = selectedTone == "all" || getAspectTone(aspect.aspectType) == selectedTone
            matchesAspect && matchesTone
        }
    }.map { group ->
        // Also filter aspects within each group by aspect type and tone
        group.copy(aspects = group.aspects.filter { aspect ->
            val matchesAspect = aspect.aspectType in selectedAspects
            val matchesTone = selectedTone == "all" || getAspectTone(aspect.aspectType) == selectedTone
            matchesAspect && matchesTone
        })
    }

    // Flattened list for list view - filter by planet and aspect type
    val flattenedAspects = remember(filteredGroupedAspects) {
        filteredGroupedAspects.flatMap { group -> group.aspects }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Time slider for transit navigation
        TransitTimeSlider(
            selectedDateTime = selectedDateTime,
            onDateTimeChange = onDateTimeChange,
            selectedTimeSpan = selectedTimeSpan,
            onTimeSpanChange = onTimeSpanChange
        )

        Spacer(modifier = Modifier.height(16.dp))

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

        // View mode toggle and title
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Transit Aspects",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Split button style view toggle
            Row(
                modifier = Modifier
                    .height(40.dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                TransitViewMode.values().forEach { mode ->
                    Surface(
                        onClick = { viewMode = mode },
                        modifier = Modifier
                            .height(40.dp)
                            .padding(0.dp),
                        shape = when (mode) {
                            TransitViewMode.GROUPED -> RoundedCornerShape(
                                topStart = 12.dp, bottomStart = 12.dp,
                                topEnd = 4.dp, bottomEnd = 4.dp
                            )
                            TransitViewMode.LIST -> RoundedCornerShape(
                                topStart = 4.dp, bottomStart = 4.dp,
                                topEnd = 12.dp, bottomEnd = 12.dp
                            )
                        },
                        color = if (viewMode == mode)
                            MaterialTheme.colorScheme.primaryContainer
                        else
                            MaterialTheme.colorScheme.surfaceContainerHigh,
                        tonalElevation = if (viewMode == mode) 3.dp else 1.dp
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .fillMaxHeight(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = mode.label,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (viewMode == mode) FontWeight.Bold else FontWeight.Medium,
                                color = if (viewMode == mode)
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                else
                                    MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Planet filter chips - always visible
        Text(
            text = "Filter by Planet",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        PlanetFilterButtons(
            selectedPlanets = selectedPlanets,
            onPlanetsChanged = { selectedPlanets = it },
            showGlyphs = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Aspect filter chips - always visible
        Text(
            text = "Filter by Aspect",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        AspectTypeFilterButtons(
            selectedAspects = selectedAspects,
            onAspectsChanged = { selectedAspects = it }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Tone filter chips
        Text(
            text = "Filter by Tone",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Calculate tone counts
        val toneCounts = remember(transitAspects) {
            val harmonious = transitAspects.count { getAspectTone(it.aspectType) == "harmonious" }
            val challenging = transitAspects.count { getAspectTone(it.aspectType) == "challenging" }
            val neutral = transitAspects.count { getAspectTone(it.aspectType) == "neutral" }
            val all = transitAspects.size

            mapOf(
                "all" to all,
                "harmonious" to harmonious,
                "challenging" to challenging,
                "neutral" to neutral
            )
        }

        ToneFilterButtons(
            selectedTone = selectedTone,
            onToneChanged = { selectedTone = it },
            toneCounts = toneCounts
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Display transit aspects based on view mode
        when (viewMode) {
            TransitViewMode.GROUPED -> {
                if (filteredGroupedAspects.isEmpty()) {
                    Text(
                        text = if (selectedPlanets.isEmpty()) {
                            "Select planets to see their transit aspects"
                        } else if (selectedAspects.isEmpty()) {
                            "Select aspects to see their transit aspects"
                        } else {
                            "No significant transit aspects for selected filters"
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
            TransitViewMode.LIST -> {
                if (flattenedAspects.isEmpty()) {
                    Text(
                        text = if (selectedPlanets.isEmpty()) {
                            "Select planets to see their transit aspects"
                        } else if (selectedAspects.isEmpty()) {
                            "Select aspects to see their transit aspects"
                        } else {
                            "No significant transit aspects for selected filters"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                } else {
                    flattenedAspects.forEach { transitAspect ->
                        TransitAspectRow(
                            transitAspect = transitAspect,
                            onClick = { selectedTransitAspect = transitAspect }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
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

    // Show dialog when a single transit aspect is selected
    selectedTransitAspect?.let { transitAspect ->
        TransitAspectDialog(
            transitAspect = transitAspect,
            onDismiss = { selectedTransitAspect = null }
        )
    }
}
