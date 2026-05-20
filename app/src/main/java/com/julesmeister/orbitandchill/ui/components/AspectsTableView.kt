package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.AspectPattern
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.AspectArchetypeService
import com.julesmeister.orbitandchill.service.DetectedArchetype
import com.julesmeister.orbitandchill.ui.components.aspectdialog.ArchetypeDetailDialog
import com.julesmeister.orbitandchill.ui.components.aspectdialog.AspectArchetypeCard
import com.julesmeister.orbitandchill.ui.components.aspects.AspectsFilterSection
import com.julesmeister.orbitandchill.ui.components.aspects.AspectsListLayout
import com.julesmeister.orbitandchill.ui.components.aspects.filterAspects
import com.julesmeister.orbitandchill.ui.components.aspects.paginateAspects
import com.julesmeister.orbitandchill.ui.components.aspects.scoreAndSortAspects

// Re-export calculateAspectPages so existing callers don't break
@Suppress("unused")
public fun calculateAspectPages(chartData: NatalChartData, aspectsPerPage: Int = 12): Int =
    com.julesmeister.orbitandchill.ui.components.aspects.calculateAspectPages(chartData, aspectsPerPage)

/**
 * Main aspects table component with adaptive layout.
 * Displays filtered aspects with responsive design for tablets.
 * @param showFilters Whether to show filter buttons (false for PDF export)
 * @param pageIndex For PDF export pagination (0 = first page, 1 = second page, etc.)
 * @param aspectsPerPage Number of aspects per page for PDF export (default 12)
 */
@Composable
fun AspectsTable(
    chartData: NatalChartData,
    showFilters: Boolean = true,
    pageIndex: Int = 0,
    aspectsPerPage: Int = 12
) {
    var selectedAspect by remember { mutableStateOf<ChartAspect?>(null) }
    var selectedPattern by remember { mutableStateOf<AspectPattern?>(null) }

    // Detect tablet mode for adaptive layout
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    // Filter state
    var selectedPlanets by remember {
        mutableStateOf(setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto"))
    }
    var selectedAspectTypes by remember {
        mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile"))
    }
    var selectedTone by remember { mutableStateOf("all") }
    var filtersVisible by remember { mutableStateOf(true) }

    // Filter, score, and paginate aspects
    val filterResult = filterAspects(chartData.aspects, selectedPlanets, selectedAspectTypes, selectedTone)

    val allScoredAspects = scoreAndSortAspects(filterResult.filteredAspects)

    val scoredAspects = paginateAspects(allScoredAspects, showFilters, pageIndex, aspectsPerPage)

    // Detect archetypes for the archetype card
    val planetPositions = chartData.planets.associateBy { it.name.lowercase() }
    val allAspects = scoredAspects.map { it.aspect }
    val detectedArchetypes = AspectArchetypeService.getTopArchetypes(allAspects, planetPositions, limit = 5) as List<DetectedArchetype>

    var selectedArchetypeIndex by remember { mutableStateOf<Int?>(null) }
    val selectedArchetype = selectedArchetypeIndex?.let { detectedArchetypes.getOrNull(it) }

    val hasPatterns = chartData.aspectPatterns.isNotEmpty() && pageIndex == 0

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(if (isTablet) 16.dp else 12.dp)
    ) {
        // Chart Strengths Summary (only on first page)
        if (pageIndex == 0) {
            ChartStrengthsComponent(chartData = chartData)
        }

        Column(modifier = Modifier.fillMaxWidth()) {
            // Aspect archetypes first (above filters)
            if (detectedArchetypes.isNotEmpty()) {
                AspectArchetypeCard(
                    archetypes = detectedArchetypes,
                    onArchetypeClick = { archetype ->
                        val index = detectedArchetypes.indexOf(archetype)
                        selectedArchetypeIndex = if (index >= 0) index else null
                    }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Filters below archetypes (hidden for PDF export)
            if (showFilters) {
                AspectsFilterSection(
                    isTablet = isTablet,
                    selectedPlanets = selectedPlanets,
                    onPlanetsChanged = { selectedPlanets = it },
                    selectedAspectTypes = selectedAspectTypes,
                    onAspectTypesChanged = { selectedAspectTypes = it },
                    selectedTone = selectedTone,
                    onToneChanged = { selectedTone = it },
                    toneCounts = filterResult.toneCounts,
                    filtersVisible = filtersVisible,
                    onFiltersVisibilityChanged = { filtersVisible = !filtersVisible }
                )
            }

            // Patterns and aspects list (archetypes already shown above)
            AspectsListLayout(
                isTablet = isTablet,
                hasPatterns = hasPatterns,
                aspectPatterns = chartData.aspectPatterns,
                scoredAspects = scoredAspects,
                planetPositions = planetPositions,
                chartData = chartData,
                onAspectClick = { selectedAspect = it },
                onPatternClick = { selectedPattern = it },
                showArchetypes = false
            )
        }
    }

    // Show dialog when an aspect is selected
    selectedAspect?.let { aspect ->
        val score = scoredAspects.find { it.aspect == aspect }?.score ?: 0
        AspectInfoDialog(
            aspect = aspect,
            score = score,
            onDismiss = { selectedAspect = null }
        )
    }

    // Show dialog when an aspect pattern is selected
    selectedPattern?.let { pattern ->
        AspectPatternInfoDialog(
            pattern = pattern,
            onDismiss = { selectedPattern = null }
        )
    }

    // Archetype detail dialog
    selectedArchetype?.let { archetype ->
        ArchetypeDetailDialog(
            archetype = archetype,
            chartData = chartData,
            onDismiss = { selectedArchetypeIndex = null }
        )
    }
}