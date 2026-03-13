package com.julesmeister.orbitandchill.ui.components.aspects

import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.ChartScoringService
import com.julesmeister.orbitandchill.ui.components.getAspectTone
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/** Shared constant for celestial point filtering */
val CELESTIAL_POINTS = setOf(
    "vertex", "chiron", "partoffortune", "southnode", "northnode", "lilith"
)

/**
 * Result of filtering and scoring aspects.
 * @param toneCounts Map of tone name to count (keys: "all", "harmonious", "challenging", "neutral")
 * @param filteredAspects Aspects that pass all filters
 */
data class FilterResult(
    val toneCounts: Map<String, Int>,
    val filteredAspects: List<ChartAspect>
)

/**
 * Single-pass filter: compute tone counts and filtered list together.
 * Filters by planet, aspect type, and tone.
 */
fun filterAspects(
    aspects: List<ChartAspect>,
    selectedPlanets: Set<String>,
    selectedAspectTypes: Set<String>,
    selectedTone: String
): FilterResult {
    val counts = mutableMapOf(
        "all" to 0,
        "harmonious" to 0,
        "challenging" to 0,
        "neutral" to 0
    )
    val filtered = mutableListOf<ChartAspect>()

    for (aspect in aspects) {
        val p1Lower = aspect.planet1.lowercase()
        val p2Lower = aspect.planet2.lowercase()

        // Skip celestial points
        if (p1Lower in CELESTIAL_POINTS || p2Lower in CELESTIAL_POINTS) continue

        // Check planet filter (capitalize first char for comparison)
        val p1Cap = aspect.planet1.capitalizedFirst()
        val p2Cap = aspect.planet2.capitalizedFirst()
        if (p1Cap !in selectedPlanets && p2Cap !in selectedPlanets) continue

        // Check aspect type filter
        if (aspect.aspect.lowercase() !in selectedAspectTypes) continue

        // Passed all base filters - compute tone once
        val tone = getAspectTone(aspect.aspect)
        counts["all"] = (counts["all"] ?: 0) + 1
        counts[tone] = (counts[tone] ?: 0) + 1

        // Apply tone filter for display
        if (selectedTone == "all" || tone == selectedTone) {
            filtered.add(aspect)
        }
    }
    return FilterResult(counts, filtered)
}

/**
 * Score and sort aspects by absolute score descending.
 */
fun scoreAndSortAspects(
    aspects: List<ChartAspect>
): List<ChartScoringService.ScoredAspect> {
    return aspects.map { aspect ->
        ChartScoringService.calculateAspectScore(aspect)
    }.sortedByDescending { kotlin.math.abs(it.score) }
}

/**
 * Paginate scored aspects for PDF export.
 * In normal mode (showFilters=true), returns all aspects.
 */
fun paginateAspects(
    allScoredAspects: List<ChartScoringService.ScoredAspect>,
    showFilters: Boolean,
    pageIndex: Int,
    aspectsPerPage: Int
): List<ChartScoringService.ScoredAspect> {
    return if (!showFilters && pageIndex >= 0) {
        allScoredAspects.drop(pageIndex * aspectsPerPage).take(aspectsPerPage)
    } else {
        allScoredAspects
    }
}

/**
 * Calculate the number of pages needed for aspects in PDF export
 */
fun calculateAspectPages(chartData: NatalChartData, aspectsPerPage: Int = 12): Int {
    val majorAspectCount = chartData.aspects.count { aspect ->
        aspect.planet1.lowercase() !in CELESTIAL_POINTS &&
        aspect.planet2.lowercase() !in CELESTIAL_POINTS
    }

    return kotlin.math.max(1, (majorAspectCount + aspectsPerPage - 1) / aspectsPerPage)
}
