package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.CityEnergy
import com.julesmeister.orbitandchill.data.WorldCity

/**
 * Compact city list - Shows top cities with energy bars
 * Uses 2-column grid in tablet mode for better space utilization
 */
@Composable
internal fun CompactCityList(
    cities: List<CityEnergy>,
    onCityClick: (WorldCity) -> Unit
) {
    val screenWidthDp = LocalConfiguration.current.screenWidthDp
    val isTablet = screenWidthDp >= 600

    if (isTablet) {
        // Two-column grid layout for tablet
        val leftColumn = cities.filterIndexed { i, _ -> i % 2 == 0 }
        val rightColumn = cities.filterIndexed { i, _ -> i % 2 == 1 }

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                leftColumn.forEachIndexed { index, cityEnergy ->
                    CompactCityItem(
                        rank = (index * 2) + 1,
                        cityEnergy = cityEnergy,
                        onClick = { onCityClick(cityEnergy.city) }
                    )
                }
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rightColumn.forEachIndexed { index, cityEnergy ->
                    CompactCityItem(
                        rank = (index * 2) + 2,
                        cityEnergy = cityEnergy,
                        onClick = { onCityClick(cityEnergy.city) }
                    )
                }
            }
        }
    } else {
        // Single column for phone
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            cities.forEachIndexed { index, cityEnergy ->
                CompactCityItem(
                    rank = index + 1,
                    cityEnergy = cityEnergy,
                    onClick = { onCityClick(cityEnergy.city) }
                )
            }
        }
    }
}

/**
 * Expanded city list - Shows all cities with energy details
 * Uses 2-column grid in tablet mode for better space utilization
 */
@Composable
internal fun ExpandedCityList(
    cities: List<CityEnergy>,
    onCityClick: (WorldCity) -> Unit
) {
    val screenWidthDp = LocalConfiguration.current.screenWidthDp
    val isTablet = screenWidthDp >= 600

    if (isTablet) {
        // Two-column grid layout for tablet
        val leftColumn = cities.filterIndexed { i, _ -> i % 2 == 0 }
        val rightColumn = cities.filterIndexed { i, _ -> i % 2 == 1 }

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                leftColumn.forEachIndexed { index, cityEnergy ->
                    ExpandedCityCard(
                        rank = (index * 2) + 1,
                        cityEnergy = cityEnergy,
                        onClick = { onCityClick(cityEnergy.city) }
                    )
                }
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rightColumn.forEachIndexed { index, cityEnergy ->
                    ExpandedCityCard(
                        rank = (index * 2) + 2,
                        cityEnergy = cityEnergy,
                        onClick = { onCityClick(cityEnergy.city) }
                    )
                }
            }
        }
    } else {
        // Single column for phone
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            cities.forEachIndexed { index, cityEnergy ->
                ExpandedCityCard(
                    rank = index + 1,
                    cityEnergy = cityEnergy,
                    onClick = { onCityClick(cityEnergy.city) }
                )
            }
        }
    }
}
