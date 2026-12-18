package com.julesmeister.orbitandchill.ui.dialogs

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.WorldCity
import com.julesmeister.orbitandchill.ui.components.FormDatePicker
import com.julesmeister.orbitandchill.ui.components.FormTextField
import com.julesmeister.orbitandchill.ui.components.FormTimePicker
import com.julesmeister.orbitandchill.ui.components.OrbitDialogSurface
import com.julesmeister.orbitandchill.ui.components.OrbitFormFieldBg
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant
import com.julesmeister.orbitandchill.ui.components.OrbitOutline
import java.time.LocalDate
import java.time.LocalTime

@Composable
fun NameField(
    value: String,
    onValueChange: (String) -> Unit,
    isError: Boolean
) {
    FormTextField(
        value = value,
        onValueChange = onValueChange,
        label = "Name",
        placeholder = "Enter person's name",
        icon = Icons.Default.Person,
        isError = isError,
        errorText = if (isError) "Name is required" else null,
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Words,
            keyboardType = KeyboardType.Text
        )
    )
}

@Composable
fun DateTimeRow(
    birthDate: LocalDate?,
    onDateChange: (LocalDate?) -> Unit,
    birthDateError: Boolean,
    birthTime: LocalTime?,
    onTimeChange: (LocalTime?) -> Unit,
    birthTimeError: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        FormDatePicker(
            value = birthDate,
            onValueChange = onDateChange,
            label = "Birth Date",
            placeholder = "Select date",
            modifier = Modifier.weight(1f),
            isError = birthDateError,
            errorText = if (birthDateError) "Required" else null
        )
        FormTimePicker(
            value = birthTime,
            onValueChange = onTimeChange,
            label = "Birth Time",
            placeholder = "Select time",
            modifier = Modifier.weight(1f),
            isError = birthTimeError,
            errorText = if (birthTimeError) "Required" else null
        )
    }
}

@Composable
fun BirthPlaceSection(
    birthPlace: String,
    onBirthPlaceChange: (String) -> Unit,
    birthPlaceError: Boolean,
    latitude: Double,
    onLatitudeChange: (Double) -> Unit,
    longitude: Double,
    onLongitudeChange: (Double) -> Unit,
    showAutocomplete: Boolean,
    allAutocompleteResults: List<WorldCity>,
    isLoadingAutocomplete: Boolean,
    onLocationSearchClick: () -> Unit,
    onMapClick: () -> Unit,
    onCitySelected: (WorldCity) -> Unit
) {
    val hasSelectedCoordinates = latitude != 0.0 || longitude != 0.0
    val timezoneText = remember(latitude, longitude) {
        if (latitude != 0.0 && longitude != 0.0) {
            com.julesmeister.orbitandchill.util.determineTimezoneFromCoordinates(latitude, longitude)
        } else null
    }
    val noResultsFound = showAutocomplete && birthPlace.length >= 2 && !isLoadingAutocomplete && allAutocompleteResults.isEmpty()

    Column(modifier = Modifier.fillMaxWidth()) {
        FormTextField(
            value = birthPlace,
            onValueChange = onBirthPlaceChange,
            label = "Birth Place",
            placeholder = "Enter city name",
            isError = birthPlaceError,
            errorText = if (birthPlaceError) "Birth place is required" else null,
            icon = Icons.Default.Place,
            onIconClick = onLocationSearchClick,
            iconContentDescription = "Search for a city",
            trailingIcon = Icons.Default.Map,
            onTrailingIconClick = onMapClick,
            trailingIconContentDescription = "Pick location on map",
            helperText = if (hasSelectedCoordinates) "Location confirmed" else "Type a city, or use the map search for a precise place"
        )

        AnimatedVisibility(
            visible = noResultsFound,
            enter = fadeIn() + slideInVertically(initialOffsetY = { -12 }),
            exit = fadeOut() + slideOutVertically(targetOffsetY = { -12 })
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, OrbitOutline.copy(alpha = 0.7f))
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "No exact match found",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Try a broader city name, or choose the exact place from the map.",
                        style = MaterialTheme.typography.bodySmall,
                        color = OrbitOnSurfaceVariant
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = onMapClick) {
                            Text("Use map")
                        }
                        TextButton(onClick = onLocationSearchClick) {
                            Text("Open location search")
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = showAutocomplete && (allAutocompleteResults.isNotEmpty() || isLoadingAutocomplete),
            enter = fadeIn() + slideInVertically(initialOffsetY = { -16 }),
            exit = fadeOut() + slideOutVertically(targetOffsetY = { -16 })
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp)
                    .heightIn(max = 240.dp),
                shape = RoundedCornerShape(14.dp),
                color = OrbitDialogSurface,
                shadowElevation = 0.dp,
                border = BorderStroke(1.dp, OrbitOutline)
            ) {
                if (isLoadingAutocomplete && allAutocompleteResults.isEmpty()) {
                    AutocompleteLoadingIndicator()
                } else {
                    AutocompleteDropdown(
                        results = allAutocompleteResults,
                        onCitySelected = onCitySelected
                    )
                }
            }
        }

        if (hasSelectedCoordinates && birthPlace.isNotBlank()) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, OrbitOutline.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Selected birth location",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = birthPlace,
                        style = MaterialTheme.typography.bodyMedium,
                        color = OrbitOnSurface,
                        maxLines = 2,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${String.format("%.4f", latitude)}°, ${String.format("%.4f", longitude)}°" +
                            if (timezoneText != null) " • $timezoneText" else "",
                        style = MaterialTheme.typography.bodySmall,
                        color = OrbitOnSurfaceVariant
                    )
                }
            }
        }

        CoordinatesRow(
            latitude = latitude,
            onLatitudeChange = onLatitudeChange,
            longitude = longitude,
            onLongitudeChange = onLongitudeChange,
            birthPlace = birthPlace
        )
    }
}

@Composable
private fun AutocompleteLoadingIndicator() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(18.dp),
            strokeWidth = 2.dp,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = "Searching online...",
            style = MaterialTheme.typography.bodySmall,
            color = OrbitOnSurfaceVariant
        )
    }
}

@Composable
private fun AutocompleteDropdown(
    results: List<WorldCity>,
    onCitySelected: (WorldCity) -> Unit
) {
    LazyColumn {
        items(results, key = { "${it.name}-${it.country}-${it.latitude}" }) { city ->
            val isLast = city == results.last()
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = { onCitySelected(city) })
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = city.name,
                        style = MaterialTheme.typography.bodyLarge,
                        color = OrbitOnSurface,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${city.country}${if (city.region.isNotEmpty() && city.region != city.country) ", ${city.region}" else ""}",
                        style = MaterialTheme.typography.bodySmall,
                        color = OrbitOnSurfaceVariant,
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                    )
                }
            }
            if (!isLast) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = OrbitOutline.copy(alpha = 0.5f),
                    thickness = 0.5.dp
                )
            }
        }
    }
}

@Composable
private fun CoordinatesRow(
    latitude: Double,
    onLatitudeChange: (Double) -> Unit,
    longitude: Double,
    onLongitudeChange: (Double) -> Unit,
    birthPlace: String
) {
    Spacer(modifier = Modifier.height(16.dp))
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        var latText by remember(latitude) {
            mutableStateOf(if (latitude == 0.0 && birthPlace.isEmpty()) "" else String.format("%.4f", latitude))
        }
        var lngText by remember(longitude) {
            mutableStateOf(if (longitude == 0.0 && birthPlace.isEmpty()) "" else String.format("%.4f", longitude))
        }

        FormTextField(
            value = latText,
            onValueChange = {
                latText = it
                it.toDoubleOrNull()?.let { onLatitudeChange(it) }
            },
            label = "Latitude",
            placeholder = "0.0000",
            modifier = Modifier.weight(1f),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            helperText = "Decimal degrees"
        )
        FormTextField(
            value = lngText,
            onValueChange = {
                lngText = it
                it.toDoubleOrNull()?.let { onLongitudeChange(it) }
            },
            label = "Longitude",
            placeholder = "0.0000",
            modifier = Modifier.weight(1f),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            helperText = "Decimal degrees"
        )
    }
}
