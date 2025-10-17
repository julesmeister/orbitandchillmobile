package com.julesmeister.orbitandchill.ui.dialogs.location

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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

/**
 * Global search components for location picker
 */

@Composable
fun GlobalSearchResults(
    searchQuery: String,
    onCitySelected: (Location, Location?, Location) -> Unit
) {
    val allCities = remember {
        val results = mutableListOf<CitySearchResult>()

        // Search through all countries
        LocationData.allCountries.forEach { country ->
            if (country.children.isEmpty()) {
                // Country without regions/cities (can be selected as-is)
                if (country.name.contains(searchQuery, ignoreCase = true)) {
                    results.add(CitySearchResult(country, null, country))
                }
            } else {
                // Countries with regions
                country.children.forEach { region ->
                    if (region.children.isEmpty()) {
                        // Region without cities
                        if (region.name.contains(searchQuery, ignoreCase = true)) {
                            results.add(CitySearchResult(region, region, country))
                        }
                    } else {
                        // Regions with cities
                        region.children.forEach { city ->
                            results.add(CitySearchResult(city, region, country))
                        }
                    }
                }
            }
        }

        results
    }

    val filteredCities = allCities.filter {
        it.city.name.contains(searchQuery, ignoreCase = true) ||
        it.region?.name?.contains(searchQuery, ignoreCase = true) == true ||
        it.country.name.contains(searchQuery, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
    ) {
        if (filteredCities.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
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
                modifier = Modifier.padding(bottom = 12.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 280.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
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
                MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Text(
            text = result.city.name,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = buildString {
                result.region?.let {
                    append(it.name)
                    append(", ")
                }
                append(result.country.name)
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
        )
    }
}
