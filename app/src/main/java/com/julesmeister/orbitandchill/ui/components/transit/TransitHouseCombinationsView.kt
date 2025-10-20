package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.TransitAspect
import com.julesmeister.orbitandchill.service.HouseThemesService
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.ui.components.transit.themes.ThemeCard
import com.julesmeister.orbitandchill.ui.components.transit.themes.ThemeDetailDialog

/**
 * Transit House Combinations View
 *
 * Shows life themes being activated by transit aspects to natal house placements.
 * Uses adaptive layout: Grid for tablets, List for phones.
 *
 * Example: If 2nd house (money) and 8th house (shared resources) are both aspected,
 * shows "Money & Resources" theme with score based on harmonious vs challenging aspects.
 */
@Composable
fun TransitHouseCombinationsView(
    transitAspects: List<TransitAspect>,
    natalPlanets: List<com.julesmeister.orbitandchill.data.PlanetPosition>,
    transitPlanets: List<com.julesmeister.orbitandchill.data.PlanetPosition> = emptyList(),
    modifier: Modifier = Modifier
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    // Analyze life themes
    val themeActivations = remember(transitAspects, natalPlanets, transitPlanets) {
        val result = HouseThemesService.analyzeLifeThemes(transitAspects, natalPlanets, transitPlanets)
        android.util.Log.d("TransitThemes", "Analyzed ${result.size} themes, transitAspects: ${transitAspects.size}, natalPlanets: ${natalPlanets.size}, transitPlanets: ${transitPlanets.size}")
        result
    }

    // Filter to show only active themes (themes with aspects > 0)
    val displayThemes = remember(themeActivations) {
        val activeThemes = themeActivations.filter { it.totalAspects > 0 }
        android.util.Log.d("TransitThemes", "Displaying ${activeThemes.size} active themes")
        activeThemes
    }

    // Game-style monthly header
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🗓️ YOUR COSMIC REPORT",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    letterSpacing = 1.sp
                )
            }

            Text(
                text = "Life themes being activated by current transits",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
                fontSize = 12.sp
            )

            // Active theme count
            val activeThemeCount = displayThemes.count { it.totalAspects > 0 }
            if (activeThemeCount > 0) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🎮",
                        fontSize = 14.sp
                    )
                    Text(
                        text = "$activeThemeCount areas active",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
    Spacer(modifier = Modifier.height(16.dp))

    // Selected theme for dialog
    var selectedTheme by remember { mutableStateOf<HouseThemesService.ThemeActivation?>(null) }

    if (displayThemes.isEmpty()) {
        // Empty state
        EmptyThemesState()
    } else {
        // Render theme cards directly without LazyColumn (just like GROUPED and LIST tabs)
        android.util.Log.d("TransitThemes", "Rendering ${displayThemes.size} theme cards directly")
        displayThemes.forEach { activation ->
            ThemeCard(
                activation = activation,
                isCompact = !isTablet,
                onClick = { selectedTheme = activation }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }

    // Show detail dialog when theme is clicked
    selectedTheme?.let { theme ->
        ThemeDetailDialog(
            activation = theme,
            transitAspects = transitAspects,
            natalPlanets = natalPlanets,
            onDismiss = { selectedTheme = null }
        )
    }
}

/**
 * Empty state when no themes are active
 */
@Composable
private fun EmptyThemesState() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "🌙",
                style = MaterialTheme.typography.displayMedium
            )
            Text(
                text = "No active life themes",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
            Text(
                text = "Change the transit time to explore different periods",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                textAlign = TextAlign.Center
            )
        }
    }
}