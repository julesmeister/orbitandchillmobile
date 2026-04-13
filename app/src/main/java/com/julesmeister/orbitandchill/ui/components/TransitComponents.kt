package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.ui.components.transit.*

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
    val currentTransits = remember(selectedDateTime) {
        com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits(selectedDateTime)
    }

    // Filter natal planets based on celestial aspects setting
    val mainPlanets = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto")
    val filteredNatalPlanets = remember(chartData.planets.size, showCelestialAspects) {
        if (showCelestialAspects) {
            chartData.planets  // Show all planets including celestial points
        } else {
            chartData.planets.filter { mainPlanets.contains(it.name.lowercase()) }  // Only main planets
        }
    }

    // Convert transit data to PlanetPosition with houses (for theme analysis)
    val transitPlanetsWithHouses = remember(currentTransits.hashCode(), chartData.houses.size) {
        currentTransits.map { transit ->
            // Convert sign + degree to ecliptic longitude (0-360)
            val signIndex = com.julesmeister.orbitandchill.constants.SIGNS.indexOf(transit.sign.lowercase())
            val eclipticLongitude = if (signIndex >= 0) {
                signIndex * 30.0 + transit.degree
            } else {
                transit.degree  // Fallback
            }

            val house = com.julesmeister.orbitandchill.service.determineHouse(eclipticLongitude, chartData.houses)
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

    // Flattened list for list view - filter by planet and aspect type, sorted by score (descending)
    // Pre-calculate scores ONCE, then sort - avoid calculating score hundreds of times
    val flattenedAspects = remember(filteredGroupedAspects) {
        filteredGroupedAspects.flatMap { group -> group.aspects }
            .map { aspect ->
                // Calculate score once per aspect
                val score = calculateTransitAspectScore(
                    aspect.aspectType,
                    aspect.orb,
                    aspect.applying
                )
                Pair(aspect, kotlin.math.abs(score))
            }
            .sortedByDescending { it.second }  // Sort by pre-calculated score
            .map { it.first }  // Extract just the aspects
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
            onTimeSpanChange = onTimeSpanChange,
            birthDateTime = person.birthDateTime
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Current Planetary Positions Section
        TransitPositionsSection(
            currentTransits = currentTransits,
            sharedPrefs = sharedPrefs
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Mars Transit Injury Tracker (NEW: Podcast-derived feature)
        val marsInjuryAnalysis = remember(chartData, currentTransits) {
            com.julesmeister.orbitandchill.service.TransitService.analyzeMarsInjuryRisk(
                natalChart = chartData,
                currentTransits = currentTransits,
                currentTime = selectedDateTime
            )
        }
        MarsInjuryTrackerCard(analysis = marsInjuryAnalysis)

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
            TransitFiltersSection(
                selectedPlanets = selectedPlanets,
                onPlanetsChanged = { selectedPlanets = it },
                selectedAspects = selectedAspects,
                onAspectsChanged = { selectedAspects = it },
                selectedTone = selectedTone,
                onToneChanged = { selectedTone = it },
                transitAspects = transitAspects
            )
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
            // For GROUPED and LIST modes, use modular view components
            when (viewMode) {
                TransitViewMode.GROUPED -> {
                    TransitGroupedView(
                        filteredGroupedAspects = filteredGroupedAspects,
                        selectedPlanets = selectedPlanets,
                        selectedAspects = selectedAspects,
                        onGroupedTransitClick = { selectedGroupedTransit = it }
                    )
                }
                TransitViewMode.LIST -> {
                    TransitListView(
                        flattenedAspects = flattenedAspects,
                        selectedPlanets = selectedPlanets,
                        selectedAspects = selectedAspects,
                        onTransitAspectClick = { selectedTransitAspect = it }
                    )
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
