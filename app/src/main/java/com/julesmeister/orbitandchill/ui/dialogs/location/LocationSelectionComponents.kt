package com.julesmeister.orbitandchill.ui.dialogs.location

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Location
import com.julesmeister.orbitandchill.data.LocationData

/**
 * Location selection components (Country, Region, City)
 */

@Composable
fun CountrySelection(
    searchQuery: String,
    recentCountries: List<String>,
    onCountrySelected: (Location) -> Unit,
    onRemoveRecent: (String) -> Unit = {}
) {
    // Pastel colors for recent countries
    val pastelColors = listOf(
        androidx.compose.ui.graphics.Color(0xFFFFE5E5), // Light pink
        androidx.compose.ui.graphics.Color(0xFFE5F3FF), // Light blue
        androidx.compose.ui.graphics.Color(0xFFE5FFE5), // Light green
        androidx.compose.ui.graphics.Color(0xFFFFF5E5), // Light orange
        androidx.compose.ui.graphics.Color(0xFFF5E5FF), // Light purple
        androidx.compose.ui.graphics.Color(0xFFFFFFE5), // Light yellow
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
    ) {
        // Recent countries
        if (searchQuery.isEmpty() && recentCountries.isNotEmpty()) {
            Text(
                text = "Recent",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                recentCountries.forEachIndexed { index, countryName ->
                    val country = LocationData.allCountries.find { it.name == countryName }
                    country?.let {
                        LocationItemColoredWithRemove(
                            name = it.name,
                            color = pastelColors[index % pastelColors.size],
                            onClick = { onCountrySelected(it) },
                            onRemove = { onRemoveRecent(countryName) }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        // All countries
        Text(
            text = "All Countries",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 150.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val filteredCountries = LocationData.allCountries.filter {
                it.name.contains(searchQuery, ignoreCase = true)
            }
            items(filteredCountries) { country ->
                LocationGridItem(
                    name = country.name,
                    onClick = { onCountrySelected(country) }
                )
            }
        }
    }
}

@Composable
fun RegionSelection(
    country: Location,
    searchQuery: String,
    onRegionSelected: (Location) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
    ) {
        Text(
            text = "Select Region",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 150.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val filteredRegions = country.children.filter {
                it.name.contains(searchQuery, ignoreCase = true)
            }
            items(filteredRegions) { region ->
                LocationGridItem(
                    name = region.name,
                    onClick = { onRegionSelected(region) }
                )
            }
        }
    }
}

@Composable
fun CitySelection(
    region: Location,
    searchQuery: String,
    onCitySelected: (Location) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
    ) {
        Text(
            text = "Select City",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 150.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val filteredCities = region.children.filter {
                it.name.contains(searchQuery, ignoreCase = true)
            }
            items(filteredCities) { city ->
                LocationGridItem(
                    name = city.name,
                    onClick = { onCitySelected(city) }
                )
            }
        }
    }
}
