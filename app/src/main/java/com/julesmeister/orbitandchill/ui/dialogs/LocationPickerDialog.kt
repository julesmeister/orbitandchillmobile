package com.julesmeister.orbitandchill.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.ui.components.OrbitFormDialogBg
import com.julesmeister.orbitandchill.ui.components.OrbitFormFieldBg
import com.julesmeister.orbitandchill.ui.dialogs.location.*

/**
 * Main location picker dialog with hierarchical navigation
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationPickerDialog(
    onDismiss: () -> Unit,
    onLocationSelected: (LocationSelection) -> Unit
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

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
                .fillMaxWidth(0.92f)
                .wrapContentHeight()
                .heightIn(max = 560.dp),
            shape = RoundedCornerShape(24.dp),
            color = OrbitFormDialogBg,
            tonalElevation = 6.dp
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                // Header with close button
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(top = 18.dp, bottom = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Select Location",
                        style = MaterialTheme.typography.titleLarge,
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
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    Text(
                        text = "Search",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 6.dp)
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
                                    OrbitFormFieldBg,
                                    shape = RoundedCornerShape(12.dp)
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

                Spacer(modifier = Modifier.height(12.dp))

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
                                onRemoveRecent = removeRecentCountry,
                                isTablet = isTablet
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
                        currentSelection.city == null && currentSelection.region == null && currentSelection.country?.children?.isEmpty() == true -> {
                            WorldCitiesCitySelection(
                                country = currentSelection.country!!,
                                onCitySelected = { city ->
                                    currentSelection = currentSelection.copy(city = city)
                                    onLocationSelected(currentSelection.copy(city = city))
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
                            onLocationSelected(currentSelection)
                        }
                    }
                }
            }
        }
    }
}
