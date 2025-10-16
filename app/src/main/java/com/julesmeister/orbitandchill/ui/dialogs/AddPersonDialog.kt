package com.julesmeister.orbitandchill.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardCapitalization
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.FormDatePicker
import com.julesmeister.orbitandchill.ui.components.FormTextField
import com.julesmeister.orbitandchill.ui.components.FormTimePicker
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.UUID
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Brush

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPersonDialog(
    onDismiss: () -> Unit,
    onSave: (Person) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var birthDate by remember { mutableStateOf<LocalDate?>(null) }
    var birthTime by remember { mutableStateOf<LocalTime?>(null) }
    var birthPlace by remember { mutableStateOf("") }
    var latitude by remember { mutableStateOf(0.0) }
    var longitude by remember { mutableStateOf(0.0) }
    var showLocationPicker by remember { mutableStateOf(false) }

    var nameError by remember { mutableStateOf(false) }
    var birthDateError by remember { mutableStateOf(false) }
    var birthTimeError by remember { mutableStateOf(false) }
    var birthPlaceError by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 0.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                // Header
                Text(
                    text = "Add Person",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Form fields in a scrollable column
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    FormTextField(
                        value = name,
                        onValueChange = {
                            name = it
                            nameError = false
                        },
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

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        FormDatePicker(
                            value = birthDate,
                            onValueChange = {
                                birthDate = it
                                birthDateError = false
                            },
                            label = "Birth Date",
                            placeholder = "Select date",
                            modifier = Modifier.weight(1f),
                            isError = birthDateError,
                            errorText = if (birthDateError) "Required" else null
                        )

                        FormTimePicker(
                            value = birthTime,
                            onValueChange = {
                                birthTime = it
                                birthTimeError = false
                            },
                            label = "Birth Time",
                            placeholder = "Select time",
                            modifier = Modifier.weight(1f),
                            isError = birthTimeError,
                            errorText = if (birthTimeError) "Required" else null
                        )
                    }

                    // Custom clickable birth place field
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Birth Place",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    width = 1.dp,
                                    color = when {
                                        birthPlaceError -> MaterialTheme.colorScheme.error
                                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                                    },
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clickable { showLocationPicker = true }
                                .padding(
                                    start = 16.dp,
                                    end = 48.dp,
                                    top = 14.dp,
                                    bottom = 14.dp
                                )
                        ) {
                            Text(
                                text = birthPlace.ifEmpty { "Select location" },
                                style = MaterialTheme.typography.bodyLarge,
                                color = if (birthPlace.isNotEmpty()) {
                                    MaterialTheme.colorScheme.onSurface
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                                }
                            )

                            Box(
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .offset(x = 32.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Place,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                                )
                            }
                        }

                        if (birthPlaceError) {
                            Text(
                                text = "Birth place is required",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                                modifier = Modifier.padding(top = 8.dp, start = 4.dp)
                            )
                        } else {
                            Text(
                                text = "Tap to select location with coordinates",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                                modifier = Modifier.padding(top = 8.dp, start = 4.dp)
                            )
                        }
                    }

                    // Display coordinates (read-only, set by location picker)
                    if (birthPlace.isNotEmpty()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Latitude",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = String.format("%.4f", latitude),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Longitude",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = String.format("%.4f", longitude),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TextButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel")
                    }

                    Button(
                        onClick = {
                            // Validate
                            var hasError = false

                            if (name.isBlank()) {
                                nameError = true
                                hasError = true
                            }
                            if (birthDate == null) {
                                birthDateError = true
                                hasError = true
                            }
                            if (birthTime == null) {
                                birthTimeError = true
                                hasError = true
                            }
                            if (birthPlace.isBlank()) {
                                birthPlaceError = true
                                hasError = true
                            }

                            if (hasError) return@Button

                            // Create person
                            val dateTime = LocalDateTime.of(
                                birthDate ?: LocalDate.now(),
                                birthTime ?: LocalTime.now()
                            )

                            // Determine timezone based on longitude (simple approximation)
                            // TODO: Use proper timezone database (e.g., java.time ZoneId with coordinates)
                            val timezone = when {
                                longitude in 100.0..135.0 && latitude in -10.0..25.0 -> "Asia/Manila" // Southeast Asia
                                longitude in -125.0..-65.0 && latitude in 25.0..50.0 -> "America/New_York" // Eastern US
                                longitude in -125.0..-110.0 && latitude in 32.0..42.0 -> "America/Los_Angeles" // Western US
                                else -> "UTC" // Default to UTC if unknown
                            }

                            val person = Person(
                                id = UUID.randomUUID().toString(),
                                name = name,
                                birthDateTime = dateTime,
                                birthPlace = birthPlace,
                                latitude = latitude,
                                longitude = longitude,
                                timezone = timezone
                            )

                            onSave(person)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Save")
                    }
                }
            }
        }
    }

    // Location Picker Dialog (on top of Add Person Dialog)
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
