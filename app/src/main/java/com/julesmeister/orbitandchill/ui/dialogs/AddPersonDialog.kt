package com.julesmeister.orbitandchill.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.window.PopupProperties
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.WorldCities
import com.julesmeister.orbitandchill.ui.components.FormDatePicker
import com.julesmeister.orbitandchill.ui.components.FormTextField
import com.julesmeister.orbitandchill.ui.components.FormTimePicker
import com.julesmeister.orbitandchill.ui.components.OrbitFormDialog
import com.julesmeister.orbitandchill.ui.components.OrbitFormFieldBg
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant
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
    var showAutocomplete by remember { mutableStateOf(false) }
    val autocompleteResults = remember(birthPlace) {
        if (birthPlace.length >= 2) WorldCities.searchCities(birthPlace, limit = 8)
        else emptyList()
    }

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
    ) {
        // Name field
        FormTextField(
            value = name,
            onValueChange = { name = it; nameError = false },
            label = "Name",
            placeholder = "Enter person's name",
            icon = Icons.Default.Person,
            isError = nameError,
            errorText = if (nameError) "Name is required" else null,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                keyboardType = KeyboardType.Text
            )
        )

        // Date and Time row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            FormDatePicker(
                value = birthDate,
                onValueChange = { birthDate = it; birthDateError = false },
                label = "Birth Date",
                placeholder = "Select date",
                modifier = Modifier.weight(1f),
                isError = birthDateError,
                errorText = if (birthDateError) "Required" else null
            )

            FormTimePicker(
                value = birthTime,
                onValueChange = { birthTime = it; birthTimeError = false },
                label = "Birth Time",
                placeholder = "Select time",
                modifier = Modifier.weight(1f),
                isError = birthTimeError,
                errorText = if (birthTimeError) "Required" else null
            )
        }

        // Birth Place field with autocomplete
        Column(modifier = Modifier.fillMaxWidth()) {
            FormTextField(
                value = birthPlace,
                onValueChange = {
                    birthPlace = it
                    birthPlaceError = false
                    showAutocomplete = it.length >= 2
                },
                label = "Birth Place",
                placeholder = "Enter city name",
                isError = birthPlaceError,
                errorText = if (birthPlaceError) "Birth place is required" else null,
                icon = Icons.Default.Place,
                onIconClick = { showLocationPicker = true },
                helperText = "Type or use search to find coordinates"
            )

            if (showAutocomplete && autocompleteResults.isNotEmpty()) {
                DropdownMenu(
                    expanded = true,
                    onDismissRequest = { showAutocomplete = false },
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .heightIn(max = 240.dp),
                    properties = PopupProperties(focusable = false)
                ) {
                    autocompleteResults.forEach { city ->
                        DropdownMenuItem(
                            text = {
                                Column {
                                    Text(
                                        text = city.name,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Text(
                                        text = "${city.country}${if (city.region.isNotEmpty() && city.region != city.country) ", ${city.region}" else ""}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = OrbitOnSurfaceVariant
                                    )
                                }
                            },
                            onClick = {
                                birthPlace = "${city.name}, ${city.country}"
                                latitude = city.latitude
                                longitude = city.longitude
                                showAutocomplete = false
                                birthPlaceError = false
                            }
                        )
                    }
                }
            }

            // Coordinates input
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                var latText by remember(latitude) { mutableStateOf(if (latitude == 0.0 && birthPlace.isEmpty()) "" else String.format("%.4f", latitude)) }
                var lngText by remember(longitude) { mutableStateOf(if (longitude == 0.0 && birthPlace.isEmpty()) "" else String.format("%.4f", longitude)) }

                FormTextField(
                    value = latText,
                    onValueChange = { 
                        latText = it
                        it.toDoubleOrNull()?.let { latitude = it }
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
                        it.toDoubleOrNull()?.let { longitude = it }
                    },
                    label = "Longitude",
                    placeholder = "0.0000",
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    helperText = "Decimal degrees"
                )
            }
        }
    }

    // Location Picker Dialog
    if (showLocationPicker) {
        LocationPickerDialog(
            onDismiss = { showLocationPicker = false },
            onLocationSelected = { selection ->
                birthPlace = selection.getDisplayName()
                latitude = selection.getLatitude()
                longitude = selection.getLongitude()
                birthPlaceError = false
                showLocationPicker = false
            }
        )
    }
}
