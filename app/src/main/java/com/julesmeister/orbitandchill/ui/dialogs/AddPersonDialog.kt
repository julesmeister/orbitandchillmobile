package com.julesmeister.orbitandchill.ui.dialogs

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.WorldCities
import com.julesmeister.orbitandchill.data.WorldCity
import com.julesmeister.orbitandchill.service.GeocodingService
import com.julesmeister.orbitandchill.service.toWorldCity
import com.julesmeister.orbitandchill.ui.components.OrbitFormDialog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPersonDialog(
    onDismiss: () -> Unit,
    onSave: (Person) -> Unit,
    existingPerson: Person? = null
) {
    var name by remember { mutableStateOf(existingPerson?.name ?: "") }
    var birthDate by remember { mutableStateOf(existingPerson?.birthDateTime?.toLocalDate()) }
    var birthTime by remember { mutableStateOf(existingPerson?.birthDateTime?.toLocalTime()) }
    var birthPlace by remember { mutableStateOf(existingPerson?.birthPlace ?: "") }
    var latitude by remember { mutableStateOf(existingPerson?.latitude ?: 0.0) }
    var longitude by remember { mutableStateOf(existingPerson?.longitude ?: 0.0) }
    var showLocationPicker by remember { mutableStateOf(false) }
    var showMapPicker by remember { mutableStateOf(false) }
    var showAutocomplete by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val autocompleteResults = remember(birthPlace) {
        if (birthPlace.length >= 2) WorldCities.searchCities(birthPlace, limit = 8)
        else emptyList()
    }

    var apiAutocompleteResults by remember { mutableStateOf<List<WorldCity>>(emptyList()) }
    var isLoadingAutocomplete by remember { mutableStateOf(false) }

    LaunchedEffect(birthPlace) {
        if (birthPlace.length >= 2 && autocompleteResults.isEmpty()) {
            isLoadingAutocomplete = true
            try {
                val results = withContext(Dispatchers.IO) {
                    GeocodingService.searchLocations(birthPlace, limit = 3)
                }
                apiAutocompleteResults = results.mapNotNull { it.toWorldCity() }
                if (results.isNotEmpty() && apiAutocompleteResults.isEmpty()) {
                    snackbarHostState.showSnackbar("No locations found online")
                }
            } catch (e: Exception) {
                apiAutocompleteResults = emptyList()
                snackbarHostState.showSnackbar("Could not reach location service")
            }
            isLoadingAutocomplete = false
        } else {
            apiAutocompleteResults = emptyList()
            isLoadingAutocomplete = false
        }
    }

    val allAutocompleteResults = autocompleteResults + apiAutocompleteResults

    var nameError by remember { mutableStateOf(false) }
    var birthDateError by remember { mutableStateOf(false) }
    var birthTimeError by remember { mutableStateOf(false) }
    var birthPlaceError by remember { mutableStateOf(false) }

    fun validate(): Boolean {
        var hasError = false
        if (name.isBlank()) { nameError = true; hasError = true }
        if (birthDate == null) { birthDateError = true; hasError = true }
        if (birthTime == null) { birthTimeError = true; hasError = true }
        if (birthPlace.isBlank()) { birthPlaceError = true; hasError = true }
        return !hasError
    }

    OrbitFormDialog(
        title = if (existingPerson != null) "Edit Person" else "Add Person",
        icon = if (existingPerson != null) Icons.Default.Edit else Icons.Default.Person,
        onDismiss = onDismiss,
        onConfirm = {
            if (!validate()) return@OrbitFormDialog

            val dateTime = LocalDateTime.of(
                birthDate ?: LocalDate.now(),
                birthTime ?: LocalTime.now()
            )

            val timezone = com.julesmeister.orbitandchill.util.determineTimezoneFromCoordinates(
                latitude = latitude,
                longitude = longitude
            )

            val person = Person(
                id = existingPerson?.id ?: UUID.randomUUID().toString(),
                name = name,
                birthDateTime = dateTime,
                birthPlace = birthPlace,
                latitude = latitude,
                longitude = longitude,
                timezone = timezone
            )
            onSave(person)
        },
        confirmLabel = if (existingPerson != null) "Update" else "Save",
        snackbarHostState = snackbarHostState,
    ) {
        NameField(
            value = name,
            onValueChange = { name = it; nameError = false },
            isError = nameError
        )

        DateTimeRow(
            birthDate = birthDate,
            onDateChange = { birthDate = it; birthDateError = false },
            birthDateError = birthDateError,
            birthTime = birthTime,
            onTimeChange = { birthTime = it; birthTimeError = false },
            birthTimeError = birthTimeError
        )

        BirthPlaceSection(
            birthPlace = birthPlace,
            onBirthPlaceChange = {
                birthPlace = it
                birthPlaceError = false
                showAutocomplete = it.length >= 2
            },
            birthPlaceError = birthPlaceError,
            latitude = latitude,
            onLatitudeChange = { latitude = it },
            longitude = longitude,
            onLongitudeChange = { longitude = it },
            showAutocomplete = showAutocomplete,
            allAutocompleteResults = allAutocompleteResults,
            isLoadingAutocomplete = isLoadingAutocomplete,
            onLocationSearchClick = { showLocationPicker = true },
            onMapClick = { showMapPicker = true },
            onCitySelected = { city ->
                birthPlace = "${city.name}, ${city.country}"
                latitude = city.latitude
                longitude = city.longitude
                showAutocomplete = false
                birthPlaceError = false
                scope.launch {
                    snackbarHostState.showSnackbar(
                        message = "Location set to ${city.name}, ${city.country}",
                        duration = SnackbarDuration.Short
                    )
                }
            }
        )
    }

    if (showLocationPicker) {
        LocationPickerDialog(
            onDismiss = { showLocationPicker = false },
            onLocationSelected = { selection ->
                birthPlace = selection.getDisplayName()
                latitude = selection.getLatitude()
                longitude = selection.getLongitude()
                birthPlaceError = false
                showLocationPicker = false
                scope.launch {
                    snackbarHostState.showSnackbar(
                        message = "Location set to ${selection.getDisplayName()}",
                        duration = SnackbarDuration.Short
                    )
                }
            }
        )
    }

    if (showMapPicker) {
        MapPickerDialog(
            onDismiss = { showMapPicker = false },
            initialLatitude = latitude,
            initialLongitude = longitude,
            onLocationPicked = { lat, lng ->
                latitude = lat
                longitude = lng
                birthPlace = String.format("Map: %.4f, %.4f", lat, lng)
                birthPlaceError = false
                showMapPicker = false
                scope.launch {
                    snackbarHostState.showSnackbar(
                        message = String.format("Location set to %.4f, %.4f", lat, lng),
                        duration = SnackbarDuration.Short
                    )
                }
            }
        )
    }
}
