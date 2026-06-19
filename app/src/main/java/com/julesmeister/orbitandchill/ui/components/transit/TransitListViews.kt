package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.data.TransitAspect
import com.julesmeister.orbitandchill.ui.components.transit.GroupedTransitCard

/**
 * Grouped view - transit aspects grouped by transiting planet (uses parent scroll)
 */
@Composable
fun TransitGroupedView(
    filteredGroupedAspects: List<GroupedTransitAspects>,
    selectedPlanets: Set<String>,
    selectedAspects: Set<String>,
    onGroupedTransitClick: (GroupedTransitAspects) -> Unit
) {
    if (filteredGroupedAspects.isEmpty()) {
        Text(
            text = if (selectedPlanets.isEmpty()) {
                "Select planets to see their transit aspects"
            } else if (selectedAspects.isEmpty()) {
                "Select aspects to see their transit aspects"
            } else {
                "No significant transit aspects for selected filters"
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(vertical = 16.dp)
        )
    } else {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            filteredGroupedAspects.forEach { groupedTransit ->
                GroupedTransitCard(
                    groupedTransit = groupedTransit,
                    onClick = { onGroupedTransitClick(groupedTransit) }
                )
            }
        }
    }
}

/**
 * List view - flattened list of all transit aspects (uses parent scroll)
 */
@Composable
fun TransitListView(
    flattenedAspects: List<TransitAspect>,
    selectedPlanets: Set<String>,
    selectedAspects: Set<String>,
    onTransitAspectClick: (TransitAspect) -> Unit
) {
    // Calculate isTablet ONCE for all rows
    val windowAdaptiveInfo = androidx.compose.material3.adaptive.currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == androidx.window.core.layout.WindowWidthSizeClass.EXPANDED

    if (flattenedAspects.isEmpty()) {
        Text(
            text = if (selectedPlanets.isEmpty()) {
                "Select planets to see their transit aspects"
            } else if (selectedAspects.isEmpty()) {
                "Select aspects to see their transit aspects"
            } else {
                "No significant transit aspects for selected filters"
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(vertical = 16.dp)
        )
    } else {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            flattenedAspects.forEach { transitAspect ->
                TransitAspectRow(
                    transitAspect = transitAspect,
                    isTablet = isTablet,  // Pass down calculated value
                    onClick = { onTransitAspectClick(transitAspect) }
                )
            }
        }
    }
}