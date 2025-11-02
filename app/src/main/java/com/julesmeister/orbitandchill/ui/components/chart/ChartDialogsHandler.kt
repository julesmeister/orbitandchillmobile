package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.runtime.Composable
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Chart Dialogs Handler - Manages all dialog states for chart interactions
 * Displays planet info, transit aspects, and natal aspect interpretations
 */
@Composable
fun ChartDialogsHandler(
    selectedPlanet: PlanetPosition?,
    chartData: NatalChartData?,
    onPlanetDismiss: () -> Unit,
    selectedGroupedTransit: GroupedTransitAspects?,
    onGroupedTransitDismiss: () -> Unit,
    selectedTransitAspectInfo: Triple<String, String, String>?,
    onTransitAspectDismiss: () -> Unit,
    selectedNatalAspect: ChartAspect?,
    onNatalAspectDismiss: () -> Unit
) {
    // Planet Dignity Dialog (when clicking planet on chart)
    PlanetDignityDialog(
        selectedPlanet = selectedPlanet,
        chartData = chartData,
        onDismiss = onPlanetDismiss
    )

    // Grouped Transit Dialog (when clicking transit planet)
    GroupedTransitDialogWrapper(
        selectedGroupedTransit = selectedGroupedTransit,
        onDismiss = onGroupedTransitDismiss
    )

    // Transit Aspect Dialog (when clicking transit aspect line)
    TransitAspectDialogWrapper(
        selectedTransitAspectInfo = selectedTransitAspectInfo,
        onDismiss = onTransitAspectDismiss
    )

    // Natal Aspect Dialog (when clicking natal aspect line)
    NatalAspectDialogWrapper(
        selectedNatalAspect = selectedNatalAspect,
        onDismiss = onNatalAspectDismiss
    )
}
