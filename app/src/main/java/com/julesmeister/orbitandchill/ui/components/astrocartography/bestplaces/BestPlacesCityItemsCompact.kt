package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.CityEnergy

/**
 * Compact city item - Entry point that routes to phone or tablet layout
 */
@Composable
internal fun CompactCityItem(
    rank: Int,
    cityEnergy: CityEnergy,
    onClick: () -> Unit
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED
    
    if (isTablet) {
        CompactCityItemTablet(rank, cityEnergy, onClick)
    } else {
        CompactCityItemPhone(rank, cityEnergy, onClick)
    }
}

@Composable
private fun CompactCityItemPhone(
    rank: Int,
    cityEnergy: CityEnergy,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                RankBadge(rank = rank)
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = cityEnergy.city.name,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = cityEnergy.city.country,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                EnergyBar(energy = cityEnergy.energyLevel, isCompact = true)
            }
            
            if (cityEnergy.activePlanets.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                PlanetBadgesRow(activePlanets = cityEnergy.activePlanets, isCompact = true)
            }
        }
    }
}

@Composable
private fun CompactCityItemTablet(
    rank: Int,
    cityEnergy: CityEnergy,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            RankBadge(rank = rank)
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${cityEnergy.city.name}, ${cityEnergy.city.country}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            
            PlanetBadgesRow(
                activePlanets = cityEnergy.activePlanets,
                isCompact = true,
                modifier = Modifier.weight(1.5f)
            )
            
            EnergyBar(energy = cityEnergy.energyLevel, isCompact = true)
        }
    }
}
