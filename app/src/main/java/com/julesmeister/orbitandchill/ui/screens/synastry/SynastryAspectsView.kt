package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.aspects.AspectsFilterSection
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.launch

/**
 * Synastry Aspects View - displays synastry chart and cross-chart aspects with filters
 */
@Composable
fun SynastryAspectsView(
    person1: Person,
    person2: Person,
    chart1: NatalChartData,
    chart2: NatalChartData,
    snackbarHostState: SnackbarHostState
) {
    val coroutineScope = rememberCoroutineScope()
    val prefsContext = androidx.compose.ui.platform.LocalContext.current

    // Aspect filter state for chart (persisted in SharedPreferences)
    var selectedAspects by remember {
        mutableStateOf(UserPreferences.getChartSelectedAspects(prefsContext))
    }

    // Remember what was cleared so "Restore" can bring it back
    var lastClearedAspects by remember { mutableStateOf<Set<String>?>(null) }

    // Celestial points toggle state (persisted in SharedPreferences)
    var showCelestialAspects by remember {
        mutableStateOf(UserPreferences.getChartShowCelestial(prefsContext))
    }

    // State for clicked synastry planet (Person 2)
    var selectedPerson2Planet by remember { mutableStateOf<String?>(null) }
    // State for clicked inner planet (Person 1)
    var selectedPerson1Planet by remember { mutableStateOf<String?>(null) }

    // Calculate synastry aspects - use derivedStateOf for expensive calculation
    val synastryAspects = remember {
        derivedStateOf {
            calculateSynastryAspects(chart1, chart2, includeCelestialPoints = showCelestialAspects)
        }
    }.value

    // Planet filter state (persisted in SharedPreferences)
    var selectedPlanets by remember {
        mutableStateOf(UserPreferences.getChartSelectedPlanets(prefsContext))
    }

    // Aspect type filter state - all major aspects selected by default (persisted)
    var selectedAspectTypes by remember {
        mutableStateOf(UserPreferences.getSynastrySelectedAspectTypes(prefsContext))
    }

    // Tone filter state - "all" by default (persisted)
    var selectedTone by remember {
        mutableStateOf(UserPreferences.getSynastrySelectedTone(prefsContext))
    }
    var filtersVisible by remember {
        mutableStateOf(UserPreferences.getSynastryFiltersVisible(prefsContext))
    }

    // Persist filter state whenever it changes
    LaunchedEffect(selectedAspects) {
        UserPreferences.saveChartSelectedAspects(prefsContext, selectedAspects)
    }
    LaunchedEffect(selectedPlanets) {
        UserPreferences.saveChartSelectedPlanets(prefsContext, selectedPlanets)
    }
    LaunchedEffect(showCelestialAspects) {
        UserPreferences.saveChartShowCelestial(prefsContext, showCelestialAspects)
    }
    LaunchedEffect(selectedAspectTypes) {
        UserPreferences.saveSynastrySelectedAspectTypes(prefsContext, selectedAspectTypes)
    }
    LaunchedEffect(selectedTone) {
        UserPreferences.saveSynastrySelectedTone(prefsContext, selectedTone)
    }
    LaunchedEffect(filtersVisible) {
        UserPreferences.saveSynastryFiltersVisible(prefsContext, filtersVisible)
    }

    // First, get aspects without tone filter to calculate counts - use derivedStateOf for expensive filtering
    val aspectsForCounting = remember(synastryAspects, selectedPlanets, selectedAspectTypes) {
        synastryAspects.filter { aspect ->
            val matchesPlanetFilter = selectedPlanets.any {
                it.equals(aspect.person1Planet, ignoreCase = true) || it.equals(aspect.person2Planet, ignoreCase = true)
            }
            val matchesAspectType = aspect.aspect.lowercase() in selectedAspectTypes

            matchesPlanetFilter && matchesAspectType
        }
    }

    // Calculate tone counts
    val toneCounts = remember(aspectsForCounting) {
        val counts = mutableMapOf(
            "all" to aspectsForCounting.size,
            "harmonious" to 0,
            "challenging" to 0,
            "neutral" to 0
        )
        aspectsForCounting.forEach { aspect ->
            val tone = com.julesmeister.orbitandchill.ui.components.getAspectTone(aspect.aspect)
            counts[tone] = (counts[tone] ?: 0) + 1
        }
        counts
    }

    // Now apply tone filter for display
    val filteredAspects = remember(aspectsForCounting, selectedTone) {
        aspectsForCounting.filter { aspect ->
            selectedTone == "all" || com.julesmeister.orbitandchill.ui.components.getAspectTone(aspect.aspect) == selectedTone
        }
    }

    // Score and sort all filtered aspects by importance
    val scoredAspects = remember(filteredAspects) {
        filteredAspects.map { aspect ->
            // Convert SynastryAspect to ChartAspect for scoring
            val chartAspect = com.julesmeister.orbitandchill.data.ChartAspect(
                planet1 = aspect.person1Planet,
                planet2 = aspect.person2Planet,
                aspect = aspect.aspect,
                angle = aspect.angle,
                orb = aspect.orb,
                color = aspect.color,
                applying = aspect.applying
            )
            val scored = com.julesmeister.orbitandchill.service.ChartScoringService.calculateAspectScore(chartAspect)
            aspect to scored.score
        }.sortedByDescending { kotlin.math.abs(it.second) }
    }

    // Dialog state for selected aspect
    var selectedAspect by remember { mutableStateOf<SynastryAspect?>(null) }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Synastry Chart Card at the top
        SynastryChartCard(
            person1Name = person1.name,
            person2Name = person2.name,
            chart1 = chart1,
            chart2 = chart2,
            selectedAspects = selectedAspects,
            onAspectsChanged = { newAspects ->
                val previouslySelected = selectedAspects
                val isRestoring = newAspects == lastClearedAspects && previouslySelected.isEmpty()
                if (newAspects.isEmpty() && previouslySelected.isNotEmpty()) {
                    // Clear All: remember what was cleared and show snackbar
                    lastClearedAspects = previouslySelected
                    val count = previouslySelected.size
                    coroutineScope.launch {
                        val result = snackbarHostState.showSnackbar(
                            message = "Cleared $count aspect ${if (count == 1) "line" else "lines"}",
                            actionLabel = "Restore",
                            duration = SnackbarDuration.Short
                        )
                        if (result == SnackbarResult.ActionPerformed) {
                            // User tapped Restore in the snackbar
                            val toRestore = lastClearedAspects
                            if (toRestore != null) {
                                selectedAspects = toRestore
                                lastClearedAspects = null
                            }
                        }
                    }
                } else if (isRestoring) {
                    // Restore was clicked - clear the saved state
                    lastClearedAspects = null
                }
                selectedAspects = newAspects
            },
            showCelestialAspects = showCelestialAspects,
            onCelestialAspectsChanged = { showCelestialAspects = it },
            restoreAspects = lastClearedAspects,
            selectedPlanets = selectedPlanets,
            onPlanetsChanged = { selectedPlanets = it },
            onPlanetClick = { planetName ->
                selectedPerson1Planet = planetName
            },
            onSynastryPlanetClick = { planetName ->
                selectedPerson2Planet = planetName
            },
            filtersVisible = filtersVisible,
            onFiltersVisibilityChanged = { filtersVisible = !filtersVisible }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Column {
            Text(
                text = "Synastry Aspects",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                text = "${person1.name} ↔ ${person2.name}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            AspectsFilterSection(
                isTablet = false,
                selectedPlanets = selectedPlanets,
                onPlanetsChanged = { selectedPlanets = it },
                selectedAspectTypes = selectedAspectTypes,
                onAspectTypesChanged = { selectedAspectTypes = it },
                selectedTone = selectedTone,
                onToneChanged = { selectedTone = it },
                toneCounts = toneCounts,
                filtersVisible = filtersVisible,
                onFiltersVisibilityChanged = { filtersVisible = !filtersVisible }
            )

            // Display scored aspects ordered by importance
            if (scoredAspects.isEmpty()) {
                Text(
                    text = "No synastry aspects found",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            } else {
                scoredAspects.forEach { (aspect, score) ->
                    SynastryAspectRow(
                        person1Name = person1.name,
                        person2Name = person2.name,
                        aspect = aspect,
                        score = score,
                        onClick = { selectedAspect = aspect }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }

    // Show dialog when an aspect is selected
    selectedAspect?.let { aspect ->
        SynastryAspectInfoDialog(
            person1Name = person1.name,
            person2Name = person2.name,
            aspect = aspect,
            onDismiss = { selectedAspect = null }
        )
    }

    // Show dialog when Person 1's planet is clicked (inner ring)
    selectedPerson1Planet?.let { planetName ->
        SynastryPlanetDialog(
            person1Name = person2.name,  // Swap: Show aspects to Person 2
            person2Name = person1.name,  // Swap: From Person 1's planet
            person2PlanetName = planetName,
            chart1 = chart2,  // Swap charts
            chart2 = chart1,  // Swap charts
            onDismiss = { selectedPerson1Planet = null },
            onAspectClick = { aspect ->
                selectedPerson1Planet = null // Close planet dialog
                selectedAspect = aspect // Open aspect dialog
            }
        )
    }

    // Show dialog when Person 2's planet is clicked (outer ring)
    selectedPerson2Planet?.let { planetName ->
        SynastryPlanetDialog(
            person1Name = person1.name,
            person2Name = person2.name,
            person2PlanetName = planetName,
            chart1 = chart1,
            chart2 = chart2,
            onDismiss = { selectedPerson2Planet = null },
            onAspectClick = { aspect ->
                selectedPerson2Planet = null // Close planet dialog
                selectedAspect = aspect // Open aspect dialog
            }
        )
    }
}

/**
 * Synastry chart card using Canvas renderer
 */
@Composable
private fun SynastryChartCard(
    person1Name: String,
    person2Name: String,
    chart1: NatalChartData,
    chart2: NatalChartData,
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    showCelestialAspects: Boolean,
    onCelestialAspectsChanged: (Boolean) -> Unit,
    restoreAspects: Set<String>? = null,
    selectedPlanets: Set<String> = setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto"),
    onPlanetsChanged: (Set<String>) -> Unit = {},
    onPlanetClick: (String) -> Unit = {},
    onSynastryPlanetClick: (String) -> Unit = {},
    filtersVisible: Boolean = true,
    onFiltersVisibilityChanged: (() -> Unit)? = null
) {
    var localFiltersVisible by remember { mutableStateOf(filtersVisible) }
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Synastry Chart",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Aspect filter buttons - Matrix view hidden in synastry; Clear All toggles to Restore when empty
        com.julesmeister.orbitandchill.ui.components.chart.AspectFilterButtons(
            selectedAspects = selectedAspects,
            onAspectsChanged = onAspectsChanged,
            showCelestialAspects = showCelestialAspects,
            onCelestialAspectsChanged = onCelestialAspectsChanged,
            hideMatrixView = true,
            restoreAspects = restoreAspects,
            selectedPlanets = selectedPlanets,
            onPlanetsChanged = onPlanetsChanged,
            horizontalPadding = 0.dp,
            filtersVisible = localFiltersVisible,
            onFiltersVisibilityChanged = { localFiltersVisible = !localFiltersVisible }
        )

        // Canvas-based synastry chart
        com.julesmeister.orbitandchill.ui.components.chart.ChartCanvasView(
            chartData = chart1,  // Person 1 (inner ring)
            synastryChartData = chart2,  // Person 2 (outer ring)
            isSynastryView = true,
            selectedAspects = selectedAspects,
            showCelestialAspects = showCelestialAspects,
            selectedPlanets = selectedPlanets,
            onPlanetClick = onPlanetClick,  // Person 1's planet clicked
            onSynastryPlanetClick = onSynastryPlanetClick,  // Person 2's planet clicked
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        )
    }
}
