package com.julesmeister.orbitandchill.ui.components.aspects

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.*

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

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
private fun TabletFilterLayout(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    selectedAspectTypes: Set<String>,
    onAspectTypesChanged: (Set<String>) -> Unit,
    selectedTone: String,
    onToneChanged: (String) -> Unit,
    toneCounts: Map<String, Int>,
    filtersVisible: Boolean,
    onFiltersVisibilityChanged: (() -> Unit)?
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            FilterLabel("Filter by Planet")
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(FilterSpacing.chipHorizontalGap),
                verticalArrangement = Arrangement.spacedBy(FilterSpacing.chipVerticalGap)
            ) {
                if (onFiltersVisibilityChanged != null) EyeToggleChip(filtersVisible, onFiltersVisibilityChanged)
                ClearAllChip(onClear = { onPlanetsChanged(emptySet()) })
                if (filtersVisible) {
                    AllPlanetsToggleChip(selectedPlanets, onPlanetsChanged)
                    PlanetFilterChips(selectedPlanets, onPlanetsChanged, showGlyphs = false)
                }
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            FilterLabel("Filter by Aspect Type")
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(FilterSpacing.chipHorizontalGap),
                verticalArrangement = Arrangement.spacedBy(FilterSpacing.chipVerticalGap)
            ) {
                if (onFiltersVisibilityChanged != null) EyeToggleChip(filtersVisible, onFiltersVisibilityChanged)
                ClearAllChip(onClear = { onAspectTypesChanged(emptySet()) })
                if (filtersVisible) {
                    AspectTypeFilterChips(selectedAspectTypes, onAspectTypesChanged)
                }
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            FilterLabel("Filter by Tone")
            ToneFilterButtons(selectedTone, onToneChanged, toneCounts)
        }
    }
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
private fun PhoneFilterLayout(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    selectedAspectTypes: Set<String>,
    onAspectTypesChanged: (Set<String>) -> Unit,
    selectedTone: String,
    onToneChanged: (String) -> Unit,
    toneCounts: Map<String, Int>,
    filtersVisible: Boolean,
    onFiltersVisibilityChanged: (() -> Unit)?
) {
    FilterLabel("Filter by Planet")
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(FilterSpacing.chipHorizontalGap),
        verticalArrangement = Arrangement.spacedBy(FilterSpacing.chipVerticalGap)
    ) {
        if (onFiltersVisibilityChanged != null) EyeToggleChip(filtersVisible, onFiltersVisibilityChanged)
        ClearAllChip(onClear = { onPlanetsChanged(emptySet()) })
        if (filtersVisible) {
            AllPlanetsToggleChip(selectedPlanets, onPlanetsChanged)
            PlanetFilterChips(selectedPlanets, onPlanetsChanged, showGlyphs = false)
        }
    }

    Spacer(modifier = Modifier.height(FilterSpacing.betweenGroups))

    FilterLabel("Filter by Aspect Type")
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(FilterSpacing.chipHorizontalGap),
        verticalArrangement = Arrangement.spacedBy(FilterSpacing.chipVerticalGap)
    ) {
        if (onFiltersVisibilityChanged != null) EyeToggleChip(filtersVisible, onFiltersVisibilityChanged)
        ClearAllChip(onClear = { onAspectTypesChanged(emptySet()) })
        if (filtersVisible) {
            AspectTypeFilterChips(selectedAspectTypes, onAspectTypesChanged)
        }
    }

    Spacer(modifier = Modifier.height(FilterSpacing.betweenGroups))

    FilterLabel("Filter by Tone")
    ToneFilterButtons(selectedTone, onToneChanged, toneCounts)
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
