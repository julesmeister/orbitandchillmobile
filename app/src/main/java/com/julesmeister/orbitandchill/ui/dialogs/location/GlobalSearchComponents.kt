package com.julesmeister.orbitandchill.ui.dialogs.location

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Location
import com.julesmeister.orbitandchill.data.LocationData
import com.julesmeister.orbitandchill.data.LocationType
import com.julesmeister.orbitandchill.data.WorldCities
import com.julesmeister.orbitandchill.ui.components.OrbitFormFieldBg
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant

/**
 * Global search components for location picker
 */

@Composable
fun GlobalSearchResults(
    searchQuery: String,
    onCitySelected: (Location, Location?, Location) -> Unit
) {
    val filteredCities = remember(searchQuery) {
        val results = mutableListOf<CitySearchResult>()

        // 1. Search through our structured LocationData
        LocationData.allCountries.forEach { country ->
            if (country.children.isEmpty()) {
                if (country.name.contains(searchQuery, ignoreCase = true)) {
                    results.add(CitySearchResult(country, null, country))
                }
            } else {
                country.children.forEach { region ->
                    if (region.children.isEmpty()) {
                        if (region.name.contains(searchQuery, ignoreCase = true)) {
                            results.add(CitySearchResult(region, region, country))
                        }
                    } else {
                        region.children.forEach { city ->
                            if (city.name.contains(searchQuery, ignoreCase = true) ||
                                region.name.contains(searchQuery, ignoreCase = true) ||
                                country.name.contains(searchQuery, ignoreCase = true)) {
                                results.add(CitySearchResult(city, region, country))
                            }
                        }
                    }
                }
            }
        }

        // 2. Search through WorldCities database (from Astrocartography)
        val worldResults = WorldCities.searchCities(searchQuery, limit = 30).map { worldCity ->
            CitySearchResult(
                city = Location(worldCity.name, worldCity.latitude, worldCity.longitude, LocationType.CITY),
                region = Location(worldCity.region, type = LocationType.REGION),
                country = Location(worldCity.country, type = LocationType.COUNTRY)
            )
        }

        // Combine and de-duplicate by name and coordinates to avoid duplicates between the two sources
        (results + worldResults).distinctBy { 
            "${it.city.name.lowercase()}-${it.country.name.lowercase()}-${String.format("%.2f", it.city.latitude)}-${String.format("%.2f", it.city.longitude)}"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        if (filteredCities.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No locations found",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
            }
        } else {
            Text(
                text = "${filteredCities.size} result${if (filteredCities.size > 1) "s" else ""}",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(filteredCities) { result ->
                    CitySearchResultItem(
                        result = result,
                        onClick = {
                            onCitySelected(result.city, result.region, result.country)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CitySearchResultItem(
    result: CitySearchResult,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                OrbitFormFieldBg,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Text(
            text = result.city.name,
            style = MaterialTheme.typography.bodyLarge,
            color = OrbitOnSurface,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = buildString {
                result.region?.let {
                    append(it.name)
                    append(", ")
                }
                append(result.country.name)
            },
            style = MaterialTheme.typography.bodySmall,
            color = OrbitOnSurfaceVariant
        )
    }
}
