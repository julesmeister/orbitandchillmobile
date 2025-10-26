package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * Main aspects table component with adaptive layout
 * Displays filtered aspects with responsive design for tablets
 */
@Composable
fun AspectsTable(chartData: NatalChartData) {
    val recomposeStart = System.currentTimeMillis()
    android.util.Log.d("PERF_COMPOSE", "🔄 AspectsTable START - ${chartData.aspects.size} aspects")

    var selectedAspect by remember { mutableStateOf<ChartAspect?>(null) }

    // Detect tablet mode for adaptive layout
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    // Planet filter state - all major planets selected by default
    var selectedPlanets by remember { mutableStateOf(setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")) }

    // Aspect type filter state - all major aspects selected by default
    var selectedAspectTypes by remember { mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile")) }

    // Tone filter state - "all" by default
    var selectedTone by remember { mutableStateOf("all") }

    // Filter out celestial points - only show major planet aspects
    val celestialPoints = setOf(
        "vertex", "chiron", "partoffortune", "southnode", "northnode", "lilith"
    )

    // First, get aspects without tone filter to calculate counts
    val aspectsForCounting = chartData.aspects.filter { aspect ->
        val planet1Lower = aspect.planet1.lowercase()
        val planet2Lower = aspect.planet2.lowercase()
        val planet1Capitalized = aspect.planet1.replaceFirstChar { it.uppercase() }
        val planet2Capitalized = aspect.planet2.replaceFirstChar { it.uppercase() }

        val notCelestialPoint = !celestialPoints.contains(planet1Lower) && !celestialPoints.contains(planet2Lower)
        val matchesPlanetFilter = (planet1Capitalized in selectedPlanets || planet2Capitalized in selectedPlanets)
        val matchesAspectType = aspect.aspect.lowercase() in selectedAspectTypes

        notCelestialPoint && matchesPlanetFilter && matchesAspectType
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
            val tone = getAspectTone(aspect.aspect)
            counts[tone] = (counts[tone] ?: 0) + 1
        }
        counts
    }

    // Now apply tone filter for display
    val filteredAspects = aspectsForCounting.filter { aspect ->
        selectedTone == "all" || getAspectTone(aspect.aspect) == selectedTone
    }

    // Score all filtered aspects and sort by score
    val scoringStart = System.currentTimeMillis()
    val scoredAspects = remember(filteredAspects) {
        val scored = filteredAspects.map { aspect ->
            com.julesmeister.orbitandchill.service.ChartScoringService.calculateAspectScore(aspect)
        }.sortedByDescending { kotlin.math.abs(it.score) }
        android.util.Log.d("PERF_COMPOSE", "⏱️ Aspect scoring took ${System.currentTimeMillis() - scoringStart}ms for ${filteredAspects.size} aspects")
        scored
    }

    val layoutStart = System.currentTimeMillis()
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Chart Strengths Summary
        val strengthsStart = System.currentTimeMillis()
        ChartStrengthsComponent(chartData = chartData)
        android.util.Log.d("PERF_COMPOSE", "⏱️ ChartStrengthsComponent took ${System.currentTimeMillis() - strengthsStart}ms")

        // Major Aspect Patterns (Grand Trines, T-Squares, etc.)
        if (chartData.aspectPatterns.isNotEmpty()) {
            AspectPatternsCard(patterns = chartData.aspectPatterns)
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

        // Filters layout - horizontal on tablet, vertical on phone
        val filtersStart = System.currentTimeMillis()
        if (isTablet) {
            // Tablet: Row layout with three filter columns
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Planet filter column
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Filter by Planet",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    PlanetFilterButtons(
                        selectedPlanets = selectedPlanets,
                        onPlanetsChanged = { selectedPlanets = it },
                        showGlyphs = false
                    )
                }

                // Aspect type filter column
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Filter by Aspect Type",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    AspectTypeFilterButtons(
                        selectedAspects = selectedAspectTypes,
                        onAspectsChanged = { selectedAspectTypes = it }
                    )
                }

                // Tone filter column
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Filter by Tone",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    ToneFilterButtons(
                        selectedTone = selectedTone,
                        onToneChanged = { selectedTone = it },
                        toneCounts = toneCounts
                    )
                }
            }
        } else {
            // Phone: Column layout (original)
            // Planet filter
            Text(
                text = "Filter by Planet",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            PlanetFilterButtons(
                selectedPlanets = selectedPlanets,
                onPlanetsChanged = { selectedPlanets = it },
                showGlyphs = false
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Aspect type filter
            Text(
                text = "Filter by Aspect Type",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            AspectTypeFilterButtons(
                selectedAspects = selectedAspectTypes,
                onAspectsChanged = { selectedAspectTypes = it }
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Tone filter
            Text(
                text = "Filter by Tone",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            ToneFilterButtons(
                selectedTone = selectedTone,
                onToneChanged = { selectedTone = it },
                toneCounts = toneCounts
            )
        }
        android.util.Log.d("PERF_COMPOSE", "⏱️ Filter buttons took ${System.currentTimeMillis() - filtersStart}ms")
        Spacer(modifier = Modifier.height(16.dp))

        // Display scored aspects ordered by importance
        val aspectsRenderStart = System.currentTimeMillis()
        if (scoredAspects.isEmpty()) {
            Text(
                text = "No planetary aspects found",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            if (isTablet) {
                // Tablet: Two-column grid layout - uses parent scroll
                val chunkedAspects = remember(scoredAspects) { scoredAspects.chunked(2) }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    chunkedAspects.forEach { rowAspects ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowAspects.forEach { scoredAspect ->
                                Box(modifier = Modifier.weight(1f)) {
                                    AspectRow(
                                        aspect = scoredAspect.aspect,
                                        score = scoredAspect.score,
                                        isTablet = isTablet,  // Pass down calculated value
                                        onClick = { selectedAspect = scoredAspect.aspect }
                                    )
                                }
                            }
                            // Add empty box to fill space if odd number
                            if (rowAspects.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            } else {
                // Phone: Single column layout - uses parent scroll
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    scoredAspects.forEach { scoredAspect ->
                        AspectRow(
                            aspect = scoredAspect.aspect,
                            score = scoredAspect.score,
                            isTablet = isTablet,  // Pass down calculated value
                            onClick = { selectedAspect = scoredAspect.aspect }
                        )
                    }
                }
            }
        }
        android.util.Log.d("PERF_COMPOSE", "⏱️ Aspect rows rendering took ${System.currentTimeMillis() - aspectsRenderStart}ms for ${scoredAspects.size} aspects")
        }
    }
    android.util.Log.d("PERF_COMPOSE", "⏱️ AspectsTable recomposition took ${System.currentTimeMillis() - recomposeStart}ms")

    // Show dialog when an aspect is selected
    selectedAspect?.let { aspect ->
        // Find the score for this aspect
        val score = scoredAspects.find { it.aspect == aspect }?.score ?: 0

        AspectInfoDialog(
            aspect = aspect,
            score = score,
            onDismiss = { selectedAspect = null }
        )
    }
}
