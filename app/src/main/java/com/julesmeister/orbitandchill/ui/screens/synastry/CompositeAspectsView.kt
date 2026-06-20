package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.CompositeChartService
import com.julesmeister.orbitandchill.ui.components.aspects.AspectsFilterSection
import com.julesmeister.orbitandchill.ui.screens.synastry.composite.CompositePlanetInfoDialog
import com.julesmeister.orbitandchill.ui.screens.synastry.composite.CompositeQualitiesView
import com.julesmeister.orbitandchill.util.UserPreferences

/**
 * Composite Aspects View - displays composite chart and aspects between composite planets
 */
@Composable
fun CompositeAspectsView(
    person1: Person,
    person2: Person,
    compositeChart: CompositeChartService.CompositeChartData
) {
    val prefsContext = androidx.compose.ui.platform.LocalContext.current

    // Sub-tab state: 0 = Aspects, 1 = Qualities (persisted)
    var selectedSubTab by remember {
        mutableIntStateOf(UserPreferences.getCompositeSubTab(prefsContext))
    }

    // Aspect filter state for chart (persisted)
    var selectedAspects by remember {
        mutableStateOf(UserPreferences.getCompositeSelectedAspects(prefsContext))
    }

    // State for clicked composite planet
    var selectedPlanet by remember { mutableStateOf<String?>(null) }

    // Planet filter state (persisted)
    var selectedPlanets by remember {
        mutableStateOf(UserPreferences.getCompositeSelectedPlanets(prefsContext))
    }

    // Aspect type filter state (persisted)
    var selectedAspectTypes by remember {
        mutableStateOf(UserPreferences.getCompositeSelectedAspectTypes(prefsContext))
    }

    // Tone filter state (persisted)
    var selectedTone by remember {
        mutableStateOf(UserPreferences.getCompositeSelectedTone(prefsContext))
    }
    var filtersVisible by remember {
        mutableStateOf(UserPreferences.getCompositeFiltersVisible(prefsContext))
    }

    // Persist filter state
    LaunchedEffect(selectedSubTab) {
        UserPreferences.saveCompositeSubTab(prefsContext, selectedSubTab)
    }
    LaunchedEffect(selectedAspects) {
        UserPreferences.saveCompositeSelectedAspects(prefsContext, selectedAspects)
    }
    LaunchedEffect(selectedPlanets) {
        UserPreferences.saveCompositeSelectedPlanets(prefsContext, selectedPlanets)
    }
    LaunchedEffect(selectedAspectTypes) {
        UserPreferences.saveCompositeSelectedAspectTypes(prefsContext, selectedAspectTypes)
    }
    LaunchedEffect(selectedTone) {
        UserPreferences.saveCompositeSelectedTone(prefsContext, selectedTone)
    }
    LaunchedEffect(filtersVisible) {
        UserPreferences.saveCompositeFiltersVisible(prefsContext, filtersVisible)
    }

    // Filter composite aspects
    val aspectsForCounting = remember(compositeChart.compositeAspects, selectedPlanets, selectedAspectTypes) {
        compositeChart.compositeAspects.filter { aspect ->
            val matchesPlanetFilter = selectedPlanets.any {
                it.equals(aspect.planet1, ignoreCase = true) || it.equals(aspect.planet2, ignoreCase = true)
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

    // Apply tone filter for display
    val filteredAspects = remember(aspectsForCounting, selectedTone) {
        aspectsForCounting.filter { aspect ->
            selectedTone == "all" || com.julesmeister.orbitandchill.ui.components.getAspectTone(aspect.aspect) == selectedTone
        }
    }

    // Score and sort all filtered aspects by importance
    val scoredAspects = remember(filteredAspects) {
        filteredAspects.map { aspect ->
            val scored = com.julesmeister.orbitandchill.service.ChartScoringService.calculateAspectScore(aspect)
            aspect to scored.score
        }.sortedByDescending { kotlin.math.abs(it.second) }
    }

    // Dialog state for selected aspect
    var selectedAspect by remember { mutableStateOf<com.julesmeister.orbitandchill.data.ChartAspect?>(null) }

    // Get window size for adaptive layout
    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val windowWidthSizeClass = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass
    val isTablet = screenWidthDp >= 600 || windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Composite Chart Card at the top
        CompositeChartCard(
            person1Name = person1.name,
            person2Name = person2.name,
            compositeChart = compositeChart,
            selectedAspects = selectedAspects,
            onAspectsChanged = { selectedAspects = it },
            onPlanetClick = { planetName ->
                selectedPlanet = planetName
            },
            filtersVisible = filtersVisible,
            onFiltersVisibilityChanged = { filtersVisible = !filtersVisible }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Column {
            // Sub-tab selector (Aspects / Qualities)
            CompositeSubTabSelector(
                selectedSubTab = selectedSubTab,
                onSubTabSelected = { selectedSubTab = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Content based on selected sub-tab
            when (selectedSubTab) {
                0 -> {
                    // Aspects tab
                    CompositeAspectsContent(
                        person1 = person1,
                        person2 = person2,
                        compositeChart = compositeChart,
                        selectedPlanets = selectedPlanets,
                        onPlanetsChanged = { selectedPlanets = it },
                        selectedAspectTypes = selectedAspectTypes,
                        onAspectTypesChanged = { selectedAspectTypes = it },
                        selectedTone = selectedTone,
                        onToneChanged = { selectedTone = it },
                        isTablet = isTablet,
                        onAspectClick = { selectedAspect = it },
                        filtersVisible = filtersVisible,
                        onFiltersVisibilityChanged = { filtersVisible = !filtersVisible }
                    )
                }
                1 -> {
                    // Qualities tab
                    CompositeQualitiesView(
                        compositeChart = compositeChart,
                        person1Name = person1.name,
                        person2Name = person2.name
                    )
                }
            }
        }
    }

    // Show dialog when an aspect is selected - using the same beautiful dialog as Chart tab
    selectedAspect?.let { aspect ->
        val scoredAspects = remember(filteredAspects) {
            filteredAspects.map { aspect ->
                val scored = com.julesmeister.orbitandchill.service.ChartScoringService.calculateAspectScore(aspect)
                aspect to scored.score
            }.sortedByDescending { kotlin.math.abs(it.second) }
        }
        val score = scoredAspects.find { it.first == aspect }?.second ?: 0
        com.julesmeister.orbitandchill.ui.components.AspectInfoDialog(
            aspect = aspect,
            score = score,
            onDismiss = { selectedAspect = null }
        )
    }

    // Show dialog when a composite planet is clicked - using composite-specific dialog
    selectedPlanet?.let { planetName ->
        CompositePlanetInfoDialog(
            person1Name = person1.name,
            person2Name = person2.name,
            planetName = planetName,
            compositeChart = compositeChart,
            onDismiss = { selectedPlanet = null },
            onAspectClick = { aspect ->
                selectedPlanet = null
                selectedAspect = aspect
            }
        )
    }
}

/**
 * Sub-tab selector for Composite tab (Aspects / Qualities)
 */
@Composable
private fun CompositeSubTabSelector(
    selectedSubTab: Int,
    onSubTabSelected: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Aspects tab
        Surface(
            onClick = { onSubTabSelected(0) },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(
                topStart = 16.dp,
                bottomStart = 16.dp,
                topEnd = 4.dp,
                bottomEnd = 4.dp
            ),
            color = if (selectedSubTab == 0)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = if (selectedSubTab == 0) 2.dp else 0.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text(
                    text = "Aspects",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (selectedSubTab == 0) FontWeight.Bold else FontWeight.Medium,
                    color = if (selectedSubTab == 0)
                        MaterialTheme.colorScheme.onPrimaryContainer
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Qualities tab
        Surface(
            onClick = { onSubTabSelected(1) },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(
                topStart = 4.dp,
                bottomStart = 4.dp,
                topEnd = 16.dp,
                bottomEnd = 16.dp
            ),
            color = if (selectedSubTab == 1)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = if (selectedSubTab == 1) 2.dp else 0.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text(
                    text = "Qualities",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (selectedSubTab == 1) FontWeight.Bold else FontWeight.Medium,
                    color = if (selectedSubTab == 1)
                        MaterialTheme.colorScheme.onPrimaryContainer
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * Aspects content for Composite tab
 */
@Composable
private fun CompositeAspectsContent(
    person1: Person,
    person2: Person,
    compositeChart: CompositeChartService.CompositeChartData,
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    selectedAspectTypes: Set<String>,
    onAspectTypesChanged: (Set<String>) -> Unit,
    selectedTone: String,
    onToneChanged: (String) -> Unit,
    isTablet: Boolean,
    onAspectClick: (com.julesmeister.orbitandchill.data.ChartAspect) -> Unit,
    filtersVisible: Boolean = true,
    onFiltersVisibilityChanged: (() -> Unit)? = null
) {
    var localFiltersVisible by remember { mutableStateOf(filtersVisible) }
    // Filter composite aspects
    val aspectsForCounting = remember(compositeChart.compositeAspects, selectedPlanets, selectedAspectTypes) {
        compositeChart.compositeAspects.filter { aspect ->
            val matchesPlanetFilter = selectedPlanets.any {
                it.equals(aspect.planet1, ignoreCase = true) || it.equals(aspect.planet2, ignoreCase = true)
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

    // Apply tone filter for display
    val filteredAspects = remember(aspectsForCounting, selectedTone) {
        aspectsForCounting.filter { aspect ->
            selectedTone == "all" || com.julesmeister.orbitandchill.ui.components.getAspectTone(aspect.aspect) == selectedTone
        }
    }

    // Score and sort all filtered aspects by importance
    val scoredAspects = remember(filteredAspects) {
        filteredAspects.map { aspect ->
            val scored = com.julesmeister.orbitandchill.service.ChartScoringService.calculateAspectScore(aspect)
            aspect to scored.score
        }.sortedByDescending { kotlin.math.abs(it.second) }
    }

    Column {
        Text(
            text = "Composite Chart Aspects",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            text = "${person1.name} + ${person2.name} = The Relationship",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Meeting info if available
        if (compositeChart.meetingDateTime != null && compositeChart.meetingPlace != null) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp)
                ) {
                    Text(
                        text = "Meeting Chart",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    // Format date time nicely
                    val formatter = java.time.format.DateTimeFormatter.ofPattern("MMMM d, yyyy 'at' h:mm a")
                    Text(
                        text = "Met: ${compositeChart.meetingDateTime.format(formatter)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = "Place: ${compositeChart.meetingPlace}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }

        AspectsFilterSection(
            isTablet = false,
            selectedPlanets = selectedPlanets,
            onPlanetsChanged = onPlanetsChanged,
            selectedAspectTypes = selectedAspectTypes,
            onAspectTypesChanged = onAspectTypesChanged,
            selectedTone = selectedTone,
            onToneChanged = onToneChanged,
            toneCounts = toneCounts,
            filtersVisible = localFiltersVisible,
            onFiltersVisibilityChanged = { localFiltersVisible = !localFiltersVisible }
        )

        // Display scored aspects ordered by importance - single column
        if (scoredAspects.isEmpty()) {
            Text(
                text = "No composite aspects found with current filters",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                scoredAspects.forEach { (aspect, score) ->
                    com.julesmeister.orbitandchill.ui.components.AspectRow(
                        aspect = aspect,
                        score = score,
                        isTablet = isTablet,
                        onClick = { onAspectClick(aspect) }
                    )
                }
            }
        }
    }
}

/**
 * Composite chart card using Canvas renderer
 */
@Composable
private fun CompositeChartCard(
    person1Name: String,
    person2Name: String,
    compositeChart: CompositeChartService.CompositeChartData,
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    onPlanetClick: (String) -> Unit,
    filtersVisible: Boolean = true,
    onFiltersVisibilityChanged: (() -> Unit)? = null
) {
    var localFiltersVisible by remember { mutableStateOf(filtersVisible) }
    val compositeNatalData = remember(compositeChart) {
        com.julesmeister.orbitandchill.data.NatalChartData(
            planets = compositeChart.compositePlanets,
            houses = compositeChart.compositeHouses,
            aspects = compositeChart.compositeAspects,
            ascendant = compositeChart.compositeAscendant,
            midheaven = compositeChart.compositeMidheaven
        )
    }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Composite Chart",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            text = "$person1Name + $person2Name",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Aspect filter buttons
        com.julesmeister.orbitandchill.ui.components.chart.AspectFilterButtons(
            selectedAspects = selectedAspects,
            onAspectsChanged = onAspectsChanged,
            horizontalPadding = 0.dp,
            filtersVisible = localFiltersVisible,
            onFiltersVisibilityChanged = { localFiltersVisible = !localFiltersVisible }
        )

        // Canvas-based composite chart
        com.julesmeister.orbitandchill.ui.components.chart.ChartCanvasView(
            chartData = compositeNatalData,
            isSynastryView = false,
            selectedAspects = selectedAspects,
            onPlanetClick = onPlanetClick,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        )
    }
}
