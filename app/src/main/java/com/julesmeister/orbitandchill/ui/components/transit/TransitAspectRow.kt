package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.runtime.Composable
import com.julesmeister.orbitandchill.data.TransitAspect
import com.julesmeister.orbitandchill.ui.components.AspectRow
import com.julesmeister.orbitandchill.ui.components.calculateTransitAspectScore

@Composable
fun TransitAspectRow(
    transitAspect: TransitAspect,
    isTablet: Boolean = false,
    onClick: () -> Unit = {}
) {
    val score = calculateTransitAspectScore(
        transitAspect.aspectType,
        transitAspect.orb,
        transitAspect.applying
    )

    AspectRow(
        planet1 = transitAspect.transitingPlanet,
        planet2 = transitAspect.natalPlanet,
        aspectType = transitAspect.aspectType,
        orb = transitAspect.orb,
        score = score,
        isTablet = isTablet,
        orbStatus = if (transitAspect.applying) "Applying" else "Separating",
        onClick = onClick
    )
}
