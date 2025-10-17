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
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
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
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.window.DialogProperties
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class, androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun AddPersonDialog(
    onDismiss: () -> Unit,
    onSave: (Person) -> Unit,
    existingPerson: Person? = null
) {
    // Initialize state from existingPerson if editing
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

    // Animation state for dialog
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    // Handle dismissal with animation
    fun dismissWithAnimation() {
        visible = false
    }

    // Wait for animation to complete before actually dismissing
    LaunchedEffect(visible) {
        if (!visible) {
            delay(300)
            onDismiss()
        }
    }

    Dialog(
        onDismissRequest = { dismissWithAnimation() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.9f)
        ) {
            // Blurred animated background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(100.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Floating header bubble
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.95f),
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
                                )
                            ),
                            shape = RoundedCornerShape(32.dp)
                        )
                        .padding(24.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = if (existingPerson != null) Icons.Default.Edit else Icons.Default.Person,
                                contentDescription = null,
                                modifier = Modifier.size(32.dp),
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                            Text(
                                text = if (existingPerson != null) "Edit Person" else "Add Person",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        Surface(
                            onClick = { dismissWithAnimation() },
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }

                // Scrollable form content with bubbles
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Name field bubble
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFF8F9FA),
                        delay = 100,
                        straightEdgeOnLeft = false,
                        dialogVisible = visible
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
                    }

                    // Date and Time bubble (adaptive FlowRow layout)
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFE8F5E9),
                        delay = 200,
                        straightEdgeOnLeft = true,
                        dialogVisible = visible
                    ) {
                        androidx.compose.foundation.layout.FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            FormDatePicker(
                                value = birthDate,
                                onValueChange = {
                                    birthDate = it
                                    birthDateError = false
                                },
                                label = "Birth Date",
                                placeholder = "Select date",
                                modifier = Modifier.weight(1f).widthIn(min = 200.dp),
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
                                modifier = Modifier.weight(1f).widthIn(min = 200.dp),
                                isError = birthTimeError,
                                errorText = if (birthTimeError) "Required" else null
                            )
                        }
                    }

                    // Birth Place bubble
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFE3F2FD),
                        delay = 300,
                        straightEdgeOnLeft = false,
                        dialogVisible = visible
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = "Birth Place",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1a1a1a),
                                modifier = Modifier.padding(bottom = 12.dp)
                            )

                            Surface(
                                onClick = { showLocationPicker = true },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White.copy(alpha = 0.7f),
                                border = if (birthPlaceError) {
                                    androidx.compose.foundation.BorderStroke(2.dp, MaterialTheme.colorScheme.error)
                                } else null
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = birthPlace.ifEmpty { "Select location" },
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = if (birthPlace.isNotEmpty()) {
                                            Color(0xFF1a1a1a)
                                        } else {
                                            Color(0xFF1a1a1a).copy(alpha = 0.5f)
                                        },
                                        modifier = Modifier.weight(1f)
                                    )
                                    Icon(
                                        imageVector = Icons.Default.Place,
                                        contentDescription = null,
                                        modifier = Modifier.size(24.dp),
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }

                            if (birthPlaceError) {
                                Text(
                                    text = "Birth place is required",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            } else {
                                Text(
                                    text = "Tap to select location with coordinates",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF1a1a1a).copy(alpha = 0.7f),
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            }

                            // Display coordinates if place is selected
                            if (birthPlace.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(12.dp))
                                androidx.compose.foundation.layout.FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Column {
                                        Text(
                                            text = "Latitude",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFF1a1a1a).copy(alpha = 0.7f)
                                        )
                                        Text(
                                            text = String.format("%.4f", latitude),
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium,
                                            color = Color(0xFF1a1a1a)
                                        )
                                    }
                                    Column {
                                        Text(
                                            text = "Longitude",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFF1a1a1a).copy(alpha = 0.7f)
                                        )
                                        Text(
                                            text = String.format("%.4f", longitude),
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium,
                                            color = Color(0xFF1a1a1a)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Action buttons bubble
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        delay = 400,
                        straightEdgeOnLeft = true,
                        dialogVisible = visible
                    ) {
                        androidx.compose.foundation.layout.FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = { dismissWithAnimation() },
                                modifier = Modifier.weight(1f).widthIn(min = 120.dp)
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
                                    dismissWithAnimation()
                                },
                                modifier = Modifier.weight(1f).widthIn(min = 120.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(if (existingPerson != null) "Update" else "Save")
                            }
                        }
                    }

                    // Bottom spacing
                    Spacer(modifier = Modifier.height(16.dp))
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
