package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.julesmeister.orbitandchill.data.TransitAspect
import com.julesmeister.orbitandchill.ui.components.FilterSpacing
import com.julesmeister.orbitandchill.ui.components.aspects.AspectsFilterSection
import com.julesmeister.orbitandchill.ui.components.getAspectTone

/**
 * Filter section for transit aspects.
 * Delegates to shared AspectsFilterSection after computing tone counts.
 */
@Composable
fun TransitFiltersSection(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    selectedTone: String,
    onToneChanged: (String) -> Unit,
    transitAspects: List<TransitAspect>,
    filtersVisible: Boolean = true,
    onFiltersVisibilityChanged: (() -> Unit)? = null
) {
    // Calculate tone counts from transit data
    val toneCounts = mapOf(
        "all" to transitAspects.size,
        "harmonious" to transitAspects.count { getAspectTone(it.aspectType) == "harmonious" },
        "challenging" to transitAspects.count { getAspectTone(it.aspectType) == "challenging" },
        "neutral" to transitAspects.count { getAspectTone(it.aspectType) == "neutral" }
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        Spacer(modifier = Modifier.height(FilterSpacing.betweenGroups))

        AspectsFilterSection(
            isTablet = false,
            selectedPlanets = selectedPlanets,
            onPlanetsChanged = onPlanetsChanged,
            selectedAspectTypes = selectedAspects,
            onAspectTypesChanged = onAspectsChanged,
            selectedTone = selectedTone,
            onToneChanged = onToneChanged,
            toneCounts = toneCounts,
            filtersVisible = filtersVisible,
            onFiltersVisibilityChanged = onFiltersVisibilityChanged
        )
    }
}
