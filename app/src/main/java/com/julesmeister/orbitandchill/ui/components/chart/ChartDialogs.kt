package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.runtime.Composable
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.DignityInterpretationService
import com.julesmeister.orbitandchill.ui.components.AspectInfoDialog
import com.julesmeister.orbitandchill.ui.components.DignityInfoDialog
import com.julesmeister.orbitandchill.ui.components.GroupedTransitDialog
import com.julesmeister.orbitandchill.ui.components.TransitAspectInfoDialog

/**
 * All chart-related dialogs in one place
 * Handles planet info, transit info, and aspect info dialogs
 */

/**
 * Shows planet dignity information dialog when a planet is selected
 */
@Composable
fun PlanetDignityDialog(
    selectedPlanet: PlanetPosition?,
    chartData: NatalChartData?,
    onDismiss: () -> Unit
) {
    if (selectedPlanet != null) {
        val dignity = DignityInterpretationService.getDignity(
            selectedPlanet.name.lowercase(),
            selectedPlanet.sign.lowercase()
        )
        val sunLongitude = if (selectedPlanet.name.lowercase() == "moon") {
            chartData?.planets?.find { it.name.equals("Sun", ignoreCase = true) }?.longitude
        } else null

        DignityInfoDialog(
            planet = selectedPlanet,
            dignity = dignity,
            houses = chartData?.houses ?: emptyList(),
            sunLongitude = sunLongitude,
            onDismiss = onDismiss
        )
    }
}

/**
 * Shows grouped transit aspects dialog
 */
@Composable
fun GroupedTransitDialogWrapper(
    selectedGroupedTransit: GroupedTransitAspects?,
    onDismiss: () -> Unit
) {
    selectedGroupedTransit?.let { groupedTransit ->
        GroupedTransitDialog(
            groupedTransit = groupedTransit,
            onDismiss = onDismiss
        )
    }
}

/**
 * Shows transit aspect information dialog
 */
@Composable
fun TransitAspectDialogWrapper(
    selectedTransitAspectInfo: Triple<String, String, String>?,
    onDismiss: () -> Unit
) {
    selectedTransitAspectInfo?.let { (transitPlanet, natalPlanet, aspectType) ->
        val transitAspect = com.julesmeister.orbitandchill.data.TransitAspect(
            transitingPlanet = transitPlanet,
            natalPlanet = natalPlanet,
            aspectType = aspectType,
            orb = 0.0,
            applying = true,
            transitDegree = 0.0,
            natalDegree = 0.0,
            exactDate = null
        )

        TransitAspectInfoDialog(
            transitAspect = transitAspect,
            onDismiss = onDismiss
        )
    }
}

/**
 * Shows natal aspect information dialog
 */
@Composable
fun NatalAspectDialogWrapper(
    selectedNatalAspect: ChartAspect?,
    onDismiss: () -> Unit
) {
    selectedNatalAspect?.let { aspect ->
        AspectInfoDialog(
            aspect = aspect,
            onDismiss = onDismiss
        )
    }
}
