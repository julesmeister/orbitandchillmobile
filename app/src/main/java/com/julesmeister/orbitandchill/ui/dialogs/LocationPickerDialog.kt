package com.julesmeister.orbitandchill.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.data.Location
import com.julesmeister.orbitandchill.data.LocationData
import com.julesmeister.orbitandchill.data.LocationType
import com.julesmeister.orbitandchill.ui.components.FormTextField

data class LocationSelection(
    val country: Location? = null,
    val region: Location? = null,
    val city: Location? = null
) {
    fun getDisplayName(): String {
        return when {
            city != null && region != null -> "${city.name}, ${region.name}, ${country?.name}"
            city != null -> "${city.name}, ${country?.name}"
            region != null -> "${region.name}, ${country?.name}"
            country != null -> country.name
            else -> ""
        }
    }

    fun getLatitude(): Double = city?.latitude ?: region?.latitude ?: country?.latitude ?: 0.0
    fun getLongitude(): Double = city?.longitude ?: region?.longitude ?: country?.longitude ?: 0.0
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationPickerDialog(
    onDismiss: () -> Unit,
    onLocationSelected: (LocationSelection) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var currentSelection by remember { mutableStateOf(LocationSelection()) }
    var recentCountries by remember { mutableStateOf(listOf("Philippines", "United States", "United Kingdom")) }

    val removeRecentCountry: (String) -> Unit = { countryName ->
        recentCountries = recentCountries.filter { it != countryName }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Header with close button
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Select Location",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }

                // Breadcrumb chips
                if (currentSelection.country != null) {
                    BreadcrumbChips(
                        selection = currentSelection,
                        onChipClick = { level ->
                            currentSelection = when (level) {
                                0 -> LocationSelection() // Reset to countries
                                1 -> currentSelection.copy(region = null, city = null) // Reset to regions
                                2 -> currentSelection.copy(city = null) // Reset to cities
                                else -> currentSelection
                            }
                        }
                    )
                }

                // Search field with clear button
                Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                    Text(
                        text = "Search",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Box(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        androidx.compose.foundation.text.BasicTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                    shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
                                )
                                .padding(
                                    start = 16.dp,
                                    end = if (searchQuery.isNotEmpty()) 80.dp else 48.dp,
                                    top = 14.dp,
                                    bottom = 14.dp
                                ),
                            textStyle = MaterialTheme.typography.bodyLarge.copy(
                                color = MaterialTheme.colorScheme.onSurface
                            ),
                            decorationBox = { innerTextField ->
                                if (searchQuery.isEmpty()) {
                                    Text(
                                        text = "Search for a city...",
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                                    )
                                }
                                innerTextField()
                            }
                        )

                        Row(
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .padding(end = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            // Clear button
                            if (searchQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = { searchQuery = "" },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(
                                        Icons.Default.Close,
                                        contentDescription = "Clear search",
                                        modifier = Modifier.size(18.dp),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            // Search icon
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .padding(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Content based on current selection level or global search
                if (searchQuery.isNotEmpty()) {
                    // Global search across all cities
                    GlobalSearchResults(
                        searchQuery = searchQuery,
                        onCitySelected = { city, region, country ->
                            val selection = LocationSelection(
                                country = country,
                                region = region,
                                city = city
                            )
                            onLocationSelected(selection)
                        }
                    )
                } else {
                    when {
                        currentSelection.country == null -> {
                            CountrySelection(
                                searchQuery = searchQuery,
                                recentCountries = recentCountries,
                                onCountrySelected = { country ->
                                    currentSelection = currentSelection.copy(country = country)
                                },
                                onRemoveRecent = removeRecentCountry
                            )
                        }
                        currentSelection.region == null && currentSelection.country?.children?.isNotEmpty() == true -> {
                            RegionSelection(
                                country = currentSelection.country!!,
                                searchQuery = searchQuery,
                                onRegionSelected = { region ->
                                    currentSelection = currentSelection.copy(region = region)
                                }
                            )
                        }
                        currentSelection.city == null && (currentSelection.region?.children?.isNotEmpty() == true) -> {
                            CitySelection(
                                region = currentSelection.region!!,
                                searchQuery = searchQuery,
                                onCitySelected = { city ->
                                    currentSelection = currentSelection.copy(city = city)
                                    onLocationSelected(currentSelection.copy(city = city))
                                }
                            )
                        }
                        else -> {
                            // Country without regions - select directly
                            onLocationSelected(currentSelection)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BreadcrumbChips(
    selection: LocationSelection,
    onChipClick: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Country chip
        selection.country?.let {
            FilterChip(
                selected = true,
                onClick = { onChipClick(0) },
                label = { Text(it.name) }
            )
            if (selection.region != null || selection.city != null) {
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Region chip
        selection.region?.let {
            FilterChip(
                selected = true,
                onClick = { onChipClick(1) },
                label = { Text(it.name) }
            )
            if (selection.city != null) {
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // City chip
        selection.city?.let {
            FilterChip(
                selected = true,
                onClick = { onChipClick(2) },
                label = { Text(it.name) }
            )
        }
    }
}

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

@Composable
fun LocationItem(
    name: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun LocationItemColored(
    name: String,
    color: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun LocationItemColoredWithRemove(
    name: String,
    color: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit,
    onRemove: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )

        IconButton(
            onClick = {
                onRemove()
            },
            modifier = Modifier.size(32.dp)
        ) {
            Icon(
                Icons.Default.Close,
                contentDescription = "Remove",
                modifier = Modifier.size(18.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
fun LocationGridItem(
    name: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .aspectRatio(2f)
            .background(
                MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

data class CitySearchResult(
    val city: Location,
    val region: Location?,
    val country: Location
)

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
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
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
