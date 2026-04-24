package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*

/**
 * Compact city item - Energy bar visualization
 */
@Composable
internal fun CompactCityItem(
    rank: Int,
    cityEnergy: CityEnergy,
    onClick: () -> Unit
) {
    // M3 Surface - no elevation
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
                // Rank badge
                RankBadge(rank = rank)
                
                // City info
                Column(
                    modifier = Modifier.weight(1f)
                ) {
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
            }
            
            // Energy bar
            Spacer(modifier = Modifier.height(8.dp))
            EnergyBar(
                energy = cityEnergy.energyLevel,
                modifier = Modifier.fillMaxWidth()
            )
            
            // Active planets row
            if (cityEnergy.activePlanets.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Active: ${cityEnergy.activePlanets.joinToString(", ")}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * Expanded city card - Energy bar with full details
 */
@Composable
internal fun ExpandedCityCard(
    rank: Int,
    cityEnergy: CityEnergy,
    onClick: () -> Unit
) {
    var showDetails by remember { mutableStateOf(false) }
    
    // M3 Surface - no elevation
    Surface(
        onClick = { showDetails = !showDetails },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Main row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Rank badge
                RankBadge(rank = rank)
                
                // City info
                Column(
                    modifier = Modifier.weight(1f)
                ) {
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
            }
            
            // Energy bar
            Spacer(modifier = Modifier.height(12.dp))
            EnergyBar(
                energy = cityEnergy.energyLevel,
                modifier = Modifier.fillMaxWidth()
            )
            
            // Best line badge
            cityEnergy.bestLine?.let { line ->
                Spacer(modifier = Modifier.height(8.dp))
                PlanetaryBadge(
                    planet = line.planet,
                    lineType = line.lineType,
                    isPositive = true
                )
            }
            
            // Expandable details
            AnimatedVisibility(
                visible = showDetails,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier.padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    HorizontalDivider()
                    
                    // Active planets
                    if (cityEnergy.activePlanets.isNotEmpty()) {
                        DetailRow(
                            icon = Icons.Default.TrendingUp,
                            iconColor = MaterialTheme.colorScheme.primary,
                            label = "Active Planets",
                            value = cityEnergy.activePlanets.joinToString(", ")
                        )
                    }
                    
                    // Paran count
                    if (cityEnergy.paranCount > 0) {
                        DetailRow(
                            icon = Icons.Default.Star,
                            iconColor = Color(0xFFB8860B),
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
                    
                    // Tap hint
                    Text(
                        text = "Tap to view on map",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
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
