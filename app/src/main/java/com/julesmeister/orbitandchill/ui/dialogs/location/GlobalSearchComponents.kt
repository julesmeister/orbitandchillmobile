package com.julesmeister.orbitandchill.ui.dialogs.location

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Location
import com.julesmeister.orbitandchill.data.LocationData
import com.julesmeister.orbitandchill.data.LocationType
import com.julesmeister.orbitandchill.data.WorldCities
import com.julesmeister.orbitandchill.service.GeocodingResult
import com.julesmeister.orbitandchill.service.GeocodingService
import com.julesmeister.orbitandchill.ui.components.OrbitFormFieldBg
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private fun CitySearchResult.dedupKey() =
    "${city.name.lowercase()}-${country.name.lowercase()}-${String.format("%.2f", city.latitude)}-${String.format("%.2f", city.longitude)}"

private fun GeocodingResult.toCitySearchResult(): CitySearchResult? {
    if (latitude.isNaN() || longitude.isNaN()) return null
    return CitySearchResult(
        city = Location(name, latitude, longitude, LocationType.CITY),
        region = region?.let { Location(it, type = LocationType.REGION) },
        country = Location(country, type = LocationType.COUNTRY)
    )
}

private sealed class ApiState {
    object Idle : ApiState()
    object Loading : ApiState()
    data class Success(val items: List<CitySearchResult>) : ApiState()
    object Error : ApiState()
}

@Composable
fun GlobalSearchResults(
    searchQuery: String,
    onCitySelected: (Location, Location?, Location) -> Unit
) {
    var apiState by remember { mutableStateOf<ApiState>(ApiState.Idle) }

    val localResults = remember(searchQuery) {
        val results = mutableListOf<CitySearchResult>()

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

        val worldResults = WorldCities.searchCities(searchQuery, limit = 30).map { worldCity ->
            CitySearchResult(
                city = Location(worldCity.name, worldCity.latitude, worldCity.longitude, LocationType.CITY),
                region = Location(worldCity.region, type = LocationType.REGION),
                country = Location(worldCity.country, type = LocationType.COUNTRY)
            )
        }

        (results + worldResults).distinctBy { it.dedupKey() }
    }

    LaunchedEffect(searchQuery) {
        if (searchQuery.length >= 2 && localResults.isEmpty()) {
            apiState = ApiState.Loading
            try {
                val results = withContext(Dispatchers.IO) {
                    GeocodingService.searchLocations(searchQuery, limit = 5)
                }
                apiState = ApiState.Success(results.mapNotNull { it.toCitySearchResult() })
            } catch (e: Exception) {
                apiState = ApiState.Error
            }
        } else {
            apiState = ApiState.Idle
        }
    }

    val apiResults = (apiState as? ApiState.Success)?.items.orEmpty()
    val isLoadingApi = apiState is ApiState.Loading
    val apiError = apiState is ApiState.Error

    val allResults = (localResults + apiResults).distinctBy { it.dedupKey() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        if (allResults.isEmpty() && !isLoadingApi) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (apiError) "Could not search online. Try a different query."
                    else "No locations found",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
            }
        } else {
            Text(
                text = "${allResults.size} result${if (allResults.size > 1) "s" else ""}",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(allResults) { result ->
                    CitySearchResultItem(
                        result = result,
                        onClick = {
                            onCitySelected(result.city, result.region, result.country)
                        }
                    )
                }

                if (isLoadingApi) {
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Searching online...",
                                style = MaterialTheme.typography.bodySmall,
                                color = OrbitOnSurfaceVariant
                            )
                        }
                    }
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
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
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
            color = OrbitOnSurfaceVariant,
            maxLines = 1,
            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
        )
    }
}
