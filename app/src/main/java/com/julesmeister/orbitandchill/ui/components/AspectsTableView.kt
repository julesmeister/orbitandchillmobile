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
import com.julesmeister.orbitandchill.data.AspectPattern
import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * Main aspects table component with adaptive layout
 * Displays filtered aspects with responsive design for tablets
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
    val allScoredAspects = remember(filteredAspects) {
        filteredAspects.map { aspect ->
            com.julesmeister.orbitandchill.service.ChartScoringService.calculateAspectScore(aspect)
        }.sortedByDescending { kotlin.math.abs(it.score) }
    }

    // For PDF export, paginate aspects; otherwise show all
    val scoredAspects = remember(allScoredAspects, pageIndex, aspectsPerPage, showFilters) {
        if (!showFilters && pageIndex >= 0) {
            // PDF mode: show only aspects for this page
            val startIndex = pageIndex * aspectsPerPage
            val endIndex = startIndex + aspectsPerPage
            allScoredAspects.drop(startIndex).take(aspectsPerPage)
        } else {
            // Normal mode: show all aspects
            allScoredAspects
        }
    }

    // Calculate total pages for PDF
    val totalPages = remember(allScoredAspects, aspectsPerPage) {
        (allScoredAspects.size + aspectsPerPage - 1) / aspectsPerPage
    }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Chart Strengths Summary (only on first page)
        if (pageIndex == 0) {
            ChartStrengthsComponent(chartData = chartData)
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
        // Filters layout - horizontal on tablet, vertical on phone (hidden for PDF export)
        if (showFilters) {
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
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Display aspect patterns and scored aspects
        val hasPatterns = chartData.aspectPatterns.isNotEmpty() && pageIndex == 0
        val hasAspects = scoredAspects.isNotEmpty()

        // DEBUG: Show pattern status
        Text(
            text = "DEBUG: Patterns=${chartData.aspectPatterns.size}, hasPatterns=$hasPatterns, pageIndex=$pageIndex",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(vertical = 4.dp)
        )

        if (!hasPatterns && !hasAspects) {
            Text(
                text = "No planetary aspects found",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            if (isTablet) {
                // Tablet: Two-column grid layout - uses parent scroll
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Add aspect patterns at the top (first page only)
                    if (hasPatterns) {
                        // Section header for patterns
                        Text(
                            text = "Major Aspect Patterns (${chartData.aspectPatterns.size})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )

                        val chunkedPatterns = remember(chartData.aspectPatterns) {
                            chartData.aspectPatterns.chunked(2)
                        }
                        chunkedPatterns.forEach { rowPatterns ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                rowPatterns.forEach { pattern ->
                                    Box(modifier = Modifier.weight(1f)) {
                                        AspectPatternRow(
                                            pattern = pattern,
                                            isTablet = isTablet,
                                            onClick = { selectedPattern = pattern }
                                        )
                                    }
                                }
                                // Add empty box to fill space if odd number
                                if (rowPatterns.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }

                        // Spacer between patterns and aspects
                        Spacer(modifier = Modifier.height(8.dp))

                        // Section header for aspects
                        Text(
                            text = "Planetary Aspects",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }

                    // Add regular aspects
                    val chunkedAspects = remember(scoredAspects) { scoredAspects.chunked(2) }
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
                                        isTablet = isTablet,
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
                    // Add aspect patterns at the top (first page only)
                    if (hasPatterns) {
                        // Section header for patterns
                        Text(
                            text = "Major Aspect Patterns (${chartData.aspectPatterns.size})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )

                        chartData.aspectPatterns.forEach { pattern ->
                            AspectPatternRow(
                                pattern = pattern,
                                isTablet = isTablet,
                                onClick = { selectedPattern = pattern }
                            )
                        }

                        // Spacer between patterns and aspects
                        Spacer(modifier = Modifier.height(8.dp))

                        // Section header for aspects
                        Text(
                            text = "Planetary Aspects",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }

                    // Add regular aspects
                    scoredAspects.forEach { scoredAspect ->
                        AspectRow(
                            aspect = scoredAspect.aspect,
                            score = scoredAspect.score,
                            isTablet = isTablet,
                            onClick = { selectedAspect = scoredAspect.aspect }
                        )
                    }
                }
            }
        }
        }
    }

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

    // Show dialog when an aspect pattern is selected
    selectedPattern?.let { pattern ->
        AspectPatternInfoDialog(
            pattern = pattern,
            onDismiss = { selectedPattern = null }
        )
    }
}

/**
 * Calculate the number of pages needed for aspects in PDF export
 */
fun calculateAspectPages(chartData: NatalChartData, aspectsPerPage: Int = 12): Int {
    // Filter out celestial points - only count major planet aspects
    val celestialPoints = setOf(
        "vertex", "chiron", "partoffortune", "southnode", "northnode", "lilith"
    )

    val majorAspects = chartData.aspects.filter { aspect ->
        val planet1Lower = aspect.planet1.lowercase()
        val planet2Lower = aspect.planet2.lowercase()
        !celestialPoints.contains(planet1Lower) && !celestialPoints.contains(planet2Lower)
    }

    return kotlin.math.max(1, (majorAspects.size + aspectsPerPage - 1) / aspectsPerPage)
}
