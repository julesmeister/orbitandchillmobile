package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.CityEnergy
import com.julesmeister.orbitandchill.data.WorldCity

/**
 * Compact city list - Shows top cities with energy bars
 */
@Composable
internal fun CompactCityList(
    cities: List<CityEnergy>,
    onCityClick: (WorldCity) -> Unit
) {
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

/**
 * Expanded city list - Shows all cities with energy details
 */
@Composable
internal fun ExpandedCityList(
    cities: List<CityEnergy>,
    onCityClick: (WorldCity) -> Unit
) {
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
