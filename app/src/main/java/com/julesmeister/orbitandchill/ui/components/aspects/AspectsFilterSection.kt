package com.julesmeister.orbitandchill.ui.components.aspects

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.AspectTypeFilterButtons
import com.julesmeister.orbitandchill.ui.components.FilterSpacing
import com.julesmeister.orbitandchill.ui.components.PlanetFilterButtons
import com.julesmeister.orbitandchill.ui.components.ToneFilterButtons

/**
 * Filter section for the aspects table.
 * Displays planet, aspect type, and tone filters in adaptive layout
 * (row on tablet, column on phone).
 */
@Composable
fun AspectsFilterSection(
    isTablet: Boolean,
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    selectedAspectTypes: Set<String>,
    onAspectTypesChanged: (Set<String>) -> Unit,
    selectedTone: String,
    onToneChanged: (String) -> Unit,
    toneCounts: Map<String, Int>,
    filtersVisible: Boolean = true,
    onFiltersVisibilityChanged: (() -> Unit)? = null
) {
    if (isTablet) {
        TabletFilterLayout(
            selectedPlanets = selectedPlanets,
            onPlanetsChanged = onPlanetsChanged,
            selectedAspectTypes = selectedAspectTypes,
            onAspectTypesChanged = onAspectTypesChanged,
            selectedTone = selectedTone,
            onToneChanged = onToneChanged,
            toneCounts = toneCounts,
            filtersVisible = filtersVisible,
            onFiltersVisibilityChanged = onFiltersVisibilityChanged
        )
    } else {
        PhoneFilterLayout(
            selectedPlanets = selectedPlanets,
            onPlanetsChanged = onPlanetsChanged,
            selectedAspectTypes = selectedAspectTypes,
            onAspectTypesChanged = onAspectTypesChanged,
            selectedTone = selectedTone,
            onToneChanged = onToneChanged,
            toneCounts = toneCounts,
            filtersVisible = filtersVisible,
            onFiltersVisibilityChanged = onFiltersVisibilityChanged
        )
    }
    Spacer(modifier = Modifier.height(FilterSpacing.afterFilters))
}

@Composable
private fun TabletFilterLayout(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    selectedAspectTypes: Set<String>,
    onAspectTypesChanged: (Set<String>) -> Unit,
    selectedTone: String,
    onToneChanged: (String) -> Unit,
    toneCounts: Map<String, Int>,
    filtersVisible: Boolean = true,
    onFiltersVisibilityChanged: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Planet filter column
        Column(modifier = Modifier.weight(1f)) {
            FilterLabel("Filter by Planet")
            PlanetFilterButtons(
                selectedPlanets = selectedPlanets,
                onPlanetsChanged = onPlanetsChanged,
                showGlyphs = false,
                filtersVisible = filtersVisible,
                onFiltersVisibilityChanged = onFiltersVisibilityChanged
            )
        }

        // Aspect type filter column
        Column(modifier = Modifier.weight(1f)) {
            FilterLabel("Filter by Aspect Type")
            AspectTypeFilterButtons(
                selectedAspects = selectedAspectTypes,
                onAspectsChanged = onAspectTypesChanged,
                filtersVisible = filtersVisible,
                onFiltersVisibilityChanged = onFiltersVisibilityChanged
            )
        }

        // Tone filter column
        Column(modifier = Modifier.weight(1f)) {
            FilterLabel("Filter by Tone")
            ToneFilterButtons(
                selectedTone = selectedTone,
                onToneChanged = onToneChanged,
                toneCounts = toneCounts
            )
        }
    }
}

@Composable
private fun PhoneFilterLayout(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    selectedAspectTypes: Set<String>,
    onAspectTypesChanged: (Set<String>) -> Unit,
    selectedTone: String,
    onToneChanged: (String) -> Unit,
    toneCounts: Map<String, Int>,
    filtersVisible: Boolean = true,
    onFiltersVisibilityChanged: (() -> Unit)? = null
) {
    // Planet filter
    FilterLabel("Filter by Planet")
    PlanetFilterButtons(
        selectedPlanets = selectedPlanets,
        onPlanetsChanged = onPlanetsChanged,
        showGlyphs = false,
        filtersVisible = filtersVisible,
        onFiltersVisibilityChanged = onFiltersVisibilityChanged
    )
    Spacer(modifier = Modifier.height(FilterSpacing.betweenGroups))

    // Aspect type filter
    FilterLabel("Filter by Aspect Type")
    AspectTypeFilterButtons(
        selectedAspects = selectedAspectTypes,
        onAspectsChanged = onAspectTypesChanged,
        filtersVisible = filtersVisible,
        onFiltersVisibilityChanged = onFiltersVisibilityChanged
    )
    Spacer(modifier = Modifier.height(FilterSpacing.betweenGroups))

    // Tone filter
    FilterLabel("Filter by Tone")
    ToneFilterButtons(
        selectedTone = selectedTone,
        onToneChanged = onToneChanged,
        toneCounts = toneCounts
    )
}

@Composable
private fun FilterLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(bottom = FilterSpacing.labelBottom)
    )
}
