package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.CityEnergy

/**
 * Expanded city card - Entry point that routes to phone or tablet layout
 */
@Composable
internal fun ExpandedCityCard(
    rank: Int,
    cityEnergy: CityEnergy,
    onClick: () -> Unit
) {
    var showDetails by remember { mutableStateOf(false) }
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED
    
    Surface(
        onClick = { showDetails = !showDetails },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(if (isTablet) 12.dp else 16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
    ) {
        if (isTablet) {
            ExpandedCityCardTablet(rank, cityEnergy, showDetails)
        } else {
            ExpandedCityCardPhone(rank, cityEnergy, showDetails)
        }
    }
}

@Composable
private fun ExpandedCityCardPhone(
    rank: Int,
    cityEnergy: CityEnergy,
    showDetails: Boolean
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            RankBadge(rank = rank)
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${cityEnergy.city.name}, ${cityEnergy.city.country}",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = cityEnergy.city.region,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            EnergyBar(energy = cityEnergy.energyLevel, isCompact = false)
        }
        
        if (cityEnergy.activePlanets.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            PlanetBadgesRow(activePlanets = cityEnergy.activePlanets, isCompact = false)
        }
        
        AnimatedVisibility(
            visible = showDetails,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            ExpandedDetailsContent(cityEnergy = cityEnergy)
        }
    }
}

@Composable
private fun ExpandedCityCardTablet(
    rank: Int,
    cityEnergy: CityEnergy,
    showDetails: Boolean
) {
    Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            RankBadge(rank = rank)
            
            Column(modifier = Modifier.weight(0.8f)) {
                Text(
                    text = "${cityEnergy.city.name}, ${cityEnergy.city.country}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = cityEnergy.city.region,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            PlanetBadgesRow(
                activePlanets = cityEnergy.activePlanets,
                isCompact = true,
                modifier = Modifier.weight(1.2f)
            )
            
            EnergyBar(energy = cityEnergy.energyLevel, isCompact = true)
        }
        
        AnimatedVisibility(
            visible = showDetails,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            ExpandedDetailsContent(cityEnergy = cityEnergy, isCompact = true)
        }
    }
}
