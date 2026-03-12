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
import com.julesmeister.orbitandchill.data.Person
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

            val timezone = when {
                longitude in 100.0..135.0 && latitude in -10.0..25.0 -> "Asia/Manila"
                longitude in -125.0..-65.0 && latitude in 25.0..50.0 -> "America/New_York"
                longitude in -125.0..-110.0 && latitude in 32.0..42.0 -> "America/Los_Angeles"
                else -> "UTC"
            }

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

        // Birth Place field
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Birth Place",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = OrbitOnSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(OrbitFormFieldBg)
                    .then(
                        if (birthPlaceError) Modifier.border(
                            1.5.dp,
                            Color(0xFFEF4444),
                            RoundedCornerShape(14.dp)
                        )
                        else Modifier
                    )
                    .clickable { showLocationPicker = true }
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = birthPlace.ifEmpty { "Select location" },
                    fontSize = 16.sp,
                    color = if (birthPlace.isNotEmpty()) OrbitOnSurface
                    else OrbitOnSurfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.weight(1f),
                )
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = OrbitOnSurfaceVariant,
                )
            }

            if (birthPlaceError) {
                Text(
                    text = "Birth place is required",
                    fontSize = 12.sp,
                    color = Color(0xFFEF4444),
                    modifier = Modifier.padding(top = 6.dp, start = 4.dp),
                )
            } else {
                Text(
                    text = "Tap to select location with coordinates",
                    fontSize = 12.sp,
                    color = OrbitOnSurfaceVariant.copy(alpha = 0.7f),
                    modifier = Modifier.padding(top = 6.dp, start = 4.dp),
                )
            }

            // Coordinates display
            if (birthPlace.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                ) {
                    Column {
                        Text(
                            text = "Latitude",
                            fontSize = 11.sp,
                            color = OrbitOnSurfaceVariant.copy(alpha = 0.7f),
                        )
                        Text(
                            text = String.format("%.4f", latitude),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = OrbitOnSurface,
                        )
                    }
                    Column {
                        Text(
                            text = "Longitude",
                            fontSize = 11.sp,
                            color = OrbitOnSurfaceVariant.copy(alpha = 0.7f),
                        )
                        Text(
                            text = String.format("%.4f", longitude),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = OrbitOnSurface,
                        )
                    }
                }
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
