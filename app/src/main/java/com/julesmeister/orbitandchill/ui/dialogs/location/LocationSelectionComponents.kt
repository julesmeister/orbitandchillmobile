package com.julesmeister.orbitandchill.ui.dialogs.location

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Location
import com.julesmeister.orbitandchill.data.LocationData
import com.julesmeister.orbitandchill.data.WorldCities

/**
 * Location selection components (Country, Region, City)
 */

@Composable
fun CountrySelection(
    searchQuery: String,
    recentCountries: List<String>,
    onCountrySelected: (Location) -> Unit,
    onRemoveRecent: (String) -> Unit = {},
    isTablet: Boolean = false
) {
    val pastelColors = listOf(
        androidx.compose.ui.graphics.Color(0xFFFFE5E5),
        androidx.compose.ui.graphics.Color(0xFFE5F3FF),
        androidx.compose.ui.graphics.Color(0xFFE5FFE5),
        androidx.compose.ui.graphics.Color(0xFFFFF5E5),
        androidx.compose.ui.graphics.Color(0xFFF5E5FF),
        androidx.compose.ui.graphics.Color(0xFFFFFFE5),
    )

    val allCountries = remember {
        val structured = LocationData.allCountries
        val structuredNames = structured.map { it.name.lowercase() }.toSet()
        val worldCountries = WorldCities.getAllCountriesAsLocations()
            .filter { it.name.lowercase() !in structuredNames }
        (structured + worldCountries).sortedBy { it.name }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        if (isTablet && searchQuery.isEmpty() && recentCountries.isNotEmpty()) {
            Text(
                text = "Recent",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp)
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

            Spacer(modifier = Modifier.height(16.dp))
        }

        Text(
            text = "All Countries",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 140.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            val filteredCountries = allCountries.filter {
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
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        Text(
            text = "Select Region",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 140.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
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
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        Text(
            text = "Select City",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 140.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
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

@Composable
fun WorldCitiesCitySelection(
    country: Location,
    onCitySelected: (Location) -> Unit
) {
    val cities = remember(country.name) {
        WorldCities.getCitiesForCountry(country.name)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        Text(
            text = "Cities in ${country.name}",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        if (cities.isEmpty()) {
            Text(
                text = "No cities available for this country",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(6.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(cities) { city ->
                    LocationItem(
                        name = city.name,
                        onClick = { onCitySelected(city) }
                    )
                }
            }
        }
    }
}
