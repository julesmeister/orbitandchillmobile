package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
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
    LIST("List"),
    THEMES("Themes"),
    HEALTH("Health")
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun TransitsContent(
    person: com.julesmeister.orbitandchill.data.Person,
    chartData: NatalChartData,
    selectedDateTime: java.time.LocalDateTime,
    onDateTimeChange: (java.time.LocalDateTime) -> Unit,
    selectedTimeSpan: com.julesmeister.orbitandchill.ui.components.transit.TimeSpan = com.julesmeister.orbitandchill.ui.components.transit.TimeSpan.ONE_MONTH,
    onTimeSpanChange: (com.julesmeister.orbitandchill.ui.components.transit.TimeSpan) -> Unit = {},
    externalSelectedAspects: Set<String>? = null,
    showCelestialAspects: Boolean = false,
    onHealthForecastClick: () -> Unit = {}
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val sharedPrefs = remember { context.getSharedPreferences("transit_prefs", android.content.Context.MODE_PRIVATE) }

    var selectedGroupedTransit by remember { mutableStateOf<com.julesmeister.orbitandchill.data.GroupedTransitAspects?>(null) }
    var selectedTransitAspect by remember { mutableStateOf<com.julesmeister.orbitandchill.data.TransitAspect?>(null) }
    var viewMode by remember { mutableStateOf(TransitViewMode.GROUPED) }

    // Planet filter state
    val allPlanets = listOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")
    var selectedPlanets by remember { mutableStateOf(allPlanets.toSet()) }

    // Aspect filter state - use external filters if provided, otherwise default
    var selectedAspects by remember(externalSelectedAspects) {
        mutableStateOf(externalSelectedAspects ?: setOf("conjunction", "opposition", "trine", "square", "sextile"))
    }

    // Update local state when external filters change
    LaunchedEffect(externalSelectedAspects) {
        externalSelectedAspects?.let { selectedAspects = it }
    }

    // Tone filter state - "all" by default
    var selectedTone by remember { mutableStateOf("all") }

    // Calculate transits for selected date/time
    val currentTransits = remember(selectedDateTime) { com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits(selectedDateTime) }

    // Filter natal planets based on celestial aspects setting
    val mainPlanets = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto")
    val filteredNatalPlanets = remember(chartData, showCelestialAspects) {
        if (showCelestialAspects) {
            chartData.planets  // Show all planets including celestial points
        } else {
            chartData.planets.filter { mainPlanets.contains(it.name.lowercase()) }  // Only main planets
        }
    }

    // Convert transit data to PlanetPosition with houses (for theme analysis)
    val transitPlanetsWithHouses = remember(currentTransits, chartData) {
        currentTransits.map { transit ->
            // Convert sign + degree to ecliptic longitude (0-360)
            val signIndex = com.julesmeister.orbitandchill.constants.SIGNS.indexOf(transit.sign.lowercase())
            val eclipticLongitude = if (signIndex >= 0) {
                signIndex * 30.0 + transit.degree
            } else {
                transit.degree  // Fallback
            }

            val house = com.julesmeister.orbitandchill.service.determineHouse(eclipticLongitude, chartData.houses)
            android.util.Log.d("TransitHouses", "Transit ${transit.planetName} at ${transit.degree}° ${transit.sign} (ecliptic: ${eclipticLongitude}°) is in house $house")
            com.julesmeister.orbitandchill.data.PlanetPosition(
                name = transit.planetName,
                longitude = eclipticLongitude,  // Use full ecliptic longitude
                sign = transit.sign,
                house = house,
                retrograde = transit.retrograde
            )
        }
    }

    // Calculate transit aspects to natal planets - use filtered planets
    val transitAspects = remember(currentTransits, filteredNatalPlanets, chartData.houses) {
        com.julesmeister.orbitandchill.service.TransitService.calculateTransitAspects(
            currentTransits,
            filteredNatalPlanets,
            chartData.houses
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

        // Current Planetary Positions Section - persist collapse state
        var showPositions by remember {
            mutableStateOf(sharedPrefs.getBoolean("show_planetary_positions", true))
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
            color = androidx.compose.ui.graphics.Color(0xFFE3F2FD),  // Light blue - consistent on all devices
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
                        .clickable(
                            indication = null,
                            interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                        ) {
                            showPositions = !showPositions
                            sharedPrefs.edit().putBoolean("show_planetary_positions", showPositions).apply()
                        },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Current Planetary Positions",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = androidx.compose.ui.graphics.Color(0xFF1565C0)  // Dark blue for light background
                    )
                    Icon(
                        imageVector = if (showPositions)
                            androidx.compose.material.icons.Icons.Filled.KeyboardArrowUp
                        else
                            androidx.compose.material.icons.Icons.Filled.KeyboardArrowDown,
                        contentDescription = if (showPositions) "Collapse" else "Expand",
                        tint = androidx.compose.ui.graphics.Color(0xFF1565C0).copy(alpha = 0.6f),
                        modifier = Modifier.size(24.dp)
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

        // View mode toggle and title - stacked vertically for better mobile UX
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Transit Aspects",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Split button style view toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                TransitViewMode.values().forEachIndexed { index, mode ->
                    val isFirst = index == 0
                    val isLast = index == TransitViewMode.values().size - 1

                    Surface(
                        onClick = { viewMode = mode },
                        modifier = Modifier
                            .weight(1f)  // Equal width distribution
                            .height(40.dp)
                            .padding(0.dp),
                        shape = when {
                            isFirst -> RoundedCornerShape(
                                topStart = 12.dp, bottomStart = 12.dp,
                                topEnd = 4.dp, bottomEnd = 4.dp
                            )
                            isLast -> RoundedCornerShape(
                                topStart = 4.dp, bottomStart = 4.dp,
                                topEnd = 12.dp, bottomEnd = 12.dp
                            )
                            else -> RoundedCornerShape(4.dp)
                        },
                        color = if (viewMode == mode)
                            MaterialTheme.colorScheme.primaryContainer
                        else
                            MaterialTheme.colorScheme.surfaceContainerHigh,
                        tonalElevation = if (viewMode == mode) 3.dp else 1.dp
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 8.dp)  // Reduced padding for mobile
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

        // Only show filters for GROUPED and LIST views, not THEMES or HEALTH
        if (viewMode != TransitViewMode.THEMES && viewMode != TransitViewMode.HEALTH) {
            Spacer(modifier = Modifier.height(12.dp))

            // Planet filter chips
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

            // Aspect filter chips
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
        } else {
            // Just a small spacer for THEMES mode
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Display transit aspects based on view mode
        // For THEMES and HEALTH modes, fill remaining height to avoid nested scrolling
        if (viewMode == TransitViewMode.THEMES) {
            com.julesmeister.orbitandchill.ui.components.transit.TransitHouseCombinationsView(
                transitAspects = transitAspects,
                natalPlanets = filteredNatalPlanets,  // Use filtered planets
                transitPlanets = transitPlanetsWithHouses,
                modifier = Modifier.weight(1f)  // Take remaining height
            )
        } else if (viewMode == TransitViewMode.HEALTH) {
            com.julesmeister.orbitandchill.ui.components.transit.health.HealthInsightsView(
                transitAspects = transitAspects,
                natalPlanets = filteredNatalPlanets,  // Use filtered planets
                transitPlanets = transitPlanetsWithHouses,
                natalHouses = chartData.houses,  // Pass natal houses for 6th house detection
                onForecastClick = onHealthForecastClick,
                modifier = Modifier.weight(1f)  // Take remaining height
            )
        } else {
            // For GROUPED and LIST modes, continue using Column layout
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
                else -> { /* THEMES and HEALTH handled above */ }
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
