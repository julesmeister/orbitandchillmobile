package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ActivePlanetInfo
import com.julesmeister.orbitandchill.data.CityEnergy
import com.julesmeister.orbitandchill.ui.components.WavyDivider

/**
 * Shared component for displaying planet badges row
 * Used by both compact and expanded views
 */
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
internal fun PlanetBadgesRow(
    activePlanets: List<ActivePlanetInfo>,
    isCompact: Boolean = true,
    modifier: Modifier = Modifier
) {
    if (activePlanets.isEmpty()) return
    
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(if (isCompact) 4.dp else 6.dp),
        verticalArrangement = Arrangement.spacedBy(if (isCompact) 2.dp else 4.dp)
    ) {
        activePlanets.forEach { activePlanet ->
            PlanetBadge(
                planet = activePlanet.planet,
                lineType = activePlanet.lineType,
                distanceKm = activePlanet.distanceKm,
                isCompact = isCompact
            )
        }
    }
}

/**
 * Shared expanded details content
 */
@Composable
internal fun ExpandedDetailsContent(
    cityEnergy: CityEnergy,
    isCompact: Boolean = false
) {
    Column(
        modifier = Modifier.padding(top = if (isCompact) 8.dp else 12.dp),
        verticalArrangement = Arrangement.spacedBy(if (isCompact) 6.dp else 8.dp)
    ) {
        WavyDivider(
            modifier = Modifier.padding(vertical = 4.dp),
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
        )
        
        // Best line detail
        cityEnergy.bestLine?.let { line ->
            DetailRow(
                icon = Icons.AutoMirrored.Filled.TrendingUp,
                iconColor = MaterialTheme.colorScheme.primary,
                label = "Strongest Influence",
                value = "${line.planet} ${line.lineType.name} - ${line.distanceKm.toInt()}km away"
            )
        }
        
        // Paran count
        if (cityEnergy.paranCount > 0) {
            DetailRow(
                icon = Icons.Default.Star,
                iconColor = Color(0xFF9A6A16),
                label = "Planetary Crossings",
                value = "${cityEnergy.paranCount} crossing${if (cityEnergy.paranCount == 1) "" else "s"}"
            )
        }
        
        // Distance from birth
        if (cityEnergy.distanceToBirthPlaceKm > 100) {
            val distanceText = when {
                cityEnergy.distanceToBirthPlaceKm > 10000 ->
                    "${(cityEnergy.distanceToBirthPlaceKm / 1000).toInt()}K km from birthplace"
                else ->
                    "${cityEnergy.distanceToBirthPlaceKm.toInt()} km from birthplace"
            }
            DetailRow(
                icon = Icons.Default.Place,
                iconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                label = "Distance",
                value = distanceText
            )
        }
        
        Text(
            text = "Tap to view on map",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

/**
 * Detail row for expanded card information
 */
@Composable
internal fun DetailRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(18.dp)
        )
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
