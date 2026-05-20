package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.ui.components.AspectRow

@Composable
fun SynastryAspectRow(
    person1Name: String,
    person2Name: String,
    aspect: SynastryAspect,
    score: Int = 0,
    onClick: () -> Unit = {}
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    AspectRow(
        planet1 = aspect.person1Planet,
        planet2 = aspect.person2Planet,
        aspectType = aspect.aspect,
        orb = aspect.orb,
        score = score,
        isTablet = isTablet,
        person1Name = person1Name,
        person2Name = person2Name,
        onClick = onClick
    )
}
