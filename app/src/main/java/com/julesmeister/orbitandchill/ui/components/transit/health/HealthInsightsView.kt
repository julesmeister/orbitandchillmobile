package com.julesmeister.orbitandchill.ui.components.transit.health

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.TransitAspect
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.HealthAstrologyService
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

/**
 * 6th House Health Data
 * Tracks harmonious vs challenging aspects to the health house
 */
data class SixthHouseHealth(
    val isActive: Boolean,
    val harmonious: Int,
    val challenging: Int,
    val score: Int
)

/**
 * Health Insights View
 *
 * Shows medical astrology analysis based on current transits.
 * Displays body systems affected by transits with health recommendations.
 */
@Composable
fun HealthInsightsView(
    transitAspects: List<TransitAspect>,
    natalPlanets: List<PlanetPosition>,
    transitPlanets: List<PlanetPosition> = emptyList(),
    natalHouses: List<com.julesmeister.orbitandchill.data.HousePosition>? = null,
    onForecastClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    // Analyze health transits
    val healthInsights = remember(transitAspects, natalPlanets, transitPlanets, natalHouses) {
        HealthAstrologyService.analyzeHealthTransits(
            transitAspects,
            natalPlanets,
            transitPlanets,
            natalHouses
        )
    }

    // Get vitality score
    val vitalityScore = remember(transitAspects) {
        HealthAstrologyService.getVitalityScore(transitAspects)
    }

    // Get overall health outlook
    val healthOutlook = remember(healthInsights) {
        HealthAstrologyService.getHealthOutlook(healthInsights)
    }

    // Filter to show active systems first
    val displayInsights = remember(healthInsights) {
        healthInsights.filter { it.totalAspects > 0 }
    }

    // Check if 6th house is involved and calculate health quality
    val sixthHouseHealth = remember(healthInsights) {
        val hasInfluence = healthInsights.any { it.sixthHouseInfluence }
        if (hasInfluence) {
            val harmonious = healthInsights.filter { it.sixthHouseInfluence }.sumOf { it.harmonious }
            val challenging = healthInsights.filter { it.sixthHouseInfluence }.sumOf { it.challenging }
            val score = harmonious - challenging
            SixthHouseHealth(true, harmonious, challenging, score)
        } else {
            SixthHouseHealth(false, 0, 0, 0)
        }
    }

    // Health overview header
    HealthOverviewHeader(
        healthOutlook = healthOutlook,
        vitalityScore = vitalityScore,
        activeSystemsCount = displayInsights.size,
        sixthHouseHealth = sixthHouseHealth,
        onForecastClick = onForecastClick
    )

    Spacer(modifier = Modifier.height(16.dp))

    // Selected insight for detail dialog
    var selectedInsight by remember { mutableStateOf<HealthAstrologyService.HealthInsight?>(null) }

    if (displayInsights.isEmpty()) {
        // Empty state
        EmptyHealthState()
    } else {
        // Render health insight cards directly (just like THEMES tab)
        displayInsights.forEach { insight ->
            HealthInsightCard(
                insight = insight,
                isCompact = !isTablet,
                onClick = { selectedInsight = insight }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }

    // Show detail dialog when insight is clicked
    selectedInsight?.let { insight ->
        HealthDetailDialog(
            insight = insight,
            onDismiss = { selectedInsight = null }
        )
    }
}
