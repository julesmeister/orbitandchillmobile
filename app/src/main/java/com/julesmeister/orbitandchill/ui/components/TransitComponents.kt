package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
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

/**
 * Time span options for the transit time navigator
 */
enum class TimeSpan(val days: Int, val label: String) {
    ONE_DAY(1, "24H"),
    ONE_MONTH(30, "1M"),
    THREE_MONTHS(90, "3M"),
    ONE_YEAR(365, "1Y")
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun TransitsContent(
    person: com.julesmeister.orbitandchill.data.Person,
    chartData: NatalChartData,
    selectedDateTime: java.time.LocalDateTime,
    onDateTimeChange: (java.time.LocalDateTime) -> Unit
) {
    var selectedGroupedTransit by remember { mutableStateOf<com.julesmeister.orbitandchill.data.GroupedTransitAspects?>(null) }
    var showFilter by remember { mutableStateOf(false) }

    // Planet filter state
    val allPlanets = listOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")
    var selectedPlanets by remember { mutableStateOf(allPlanets.toSet()) }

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

    // Filter by selected planets
    val filteredGroupedAspects = groupedAspects.filter { it.transitingPlanet in selectedPlanets }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Time slider for transit navigation
        TransitTimeSlider(
            selectedDateTime = selectedDateTime,
            onDateTimeChange = onDateTimeChange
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
    val isDarkMode = androidx.compose.foundation.isSystemInDarkTheme()

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(12.dp),
        color = if (isDarkMode) {
            MaterialTheme.colorScheme.surfaceContainerHigh
        } else {
            MaterialTheme.colorScheme.surface // Better contrast in light mode
        },
        tonalElevation = 2.dp // Increase elevation for better shadow/depth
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

/**
 * Time slider for navigating through different transit dates
 * Styled like an audio recording timeline with markers
 */
@Composable
fun TransitTimeSlider(
    selectedDateTime: java.time.LocalDateTime,
    onDateTimeChange: (java.time.LocalDateTime) -> Unit
) {
    val isDarkMode = androidx.compose.foundation.isSystemInDarkTheme()
    var selectedTimeSpan by remember { mutableStateOf(TimeSpan.ONE_MONTH) }

    // Date range: X days before to X days after current time
    val now = java.time.LocalDateTime.now()
    val minDate = now.minusDays((selectedTimeSpan.days / 2).toLong())
    val maxDate = now.plusDays((selectedTimeSpan.days / 2).toLong())

    // For 24H mode, use hours instead of days for precision
    val isHourMode = selectedTimeSpan == TimeSpan.ONE_DAY
    val totalUnits = if (isHourMode) 24f else selectedTimeSpan.days.toFloat()

    val currentOffset = if (isHourMode) {
        // Calculate hours between minDate and selectedDateTime
        java.time.Duration.between(minDate, selectedDateTime).toMinutes() / 60f
    } else {
        // Calculate days between minDate and selectedDateTime
        java.time.Duration.between(minDate, selectedDateTime).toDays().toFloat()
    }

    // Date formatter
    val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm")

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Transit Time Navigator",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Time span selector buttons
                    TimeSpan.values().forEach { span ->
                        androidx.compose.material3.FilledTonalButton(
                            onClick = {
                                selectedTimeSpan = span
                                // Reset to center when changing span
                                onDateTimeChange(java.time.LocalDateTime.now())
                            },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            colors = androidx.compose.material3.ButtonDefaults.filledTonalButtonColors(
                                containerColor = if (selectedTimeSpan == span)
                                    MaterialTheme.colorScheme.primary
                                else
                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                contentColor = if (selectedTimeSpan == span)
                                    MaterialTheme.colorScheme.onPrimary
                                else
                                    MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.height(32.dp),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = span.label,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (selectedTimeSpan == span) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Reset to now button
                    androidx.compose.material3.FilledTonalButton(
                        onClick = { onDateTimeChange(java.time.LocalDateTime.now()) },
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                        colors = androidx.compose.material3.ButtonDefaults.filledTonalButtonColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                        ),
                        modifier = Modifier.height(32.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "Now",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Selected date/time display
            Text(
                text = selectedDateTime.format(dateFormatter),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary
            )

            // Slider with timeline markers
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                // Timeline markers (vertical lines)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Draw markers every 5 days
                    for (i in 0..12) {
                        Box(
                            modifier = Modifier
                                .width(2.dp)
                                .fillMaxHeight()
                                .background(
                                    color = if (i == 6) {
                                        // Middle marker (today) - highlighted
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.3f)
                                    }
                                )
                        )
                    }
                }

                // Slider on top of markers
                androidx.compose.material3.Slider(
                    value = currentOffset,
                    onValueChange = { newValue ->
                        val newDateTime = if (isHourMode) {
                            // Add hours for 24H mode
                            minDate.plusMinutes((newValue * 60).toLong())
                        } else {
                            // Add days for other modes
                            minDate.plusDays(newValue.toLong())
                        }
                        onDateTimeChange(newDateTime)
                    },
                    valueRange = 0f..totalUnits,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    colors = androidx.compose.material3.SliderDefaults.colors(
                        thumbColor = MaterialTheme.colorScheme.primary,
                        activeTrackColor = MaterialTheme.colorScheme.primary,
                        inactiveTrackColor = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.2f)
                    )
                )
            }

            // Date range labels
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = minDate.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd")),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                )
                Text(
                    text = "Today",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = maxDate.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd")),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                )
            }
        }
    }
}
