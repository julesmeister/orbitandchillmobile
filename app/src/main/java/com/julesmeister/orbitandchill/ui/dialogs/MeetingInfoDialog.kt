package com.julesmeister.orbitandchill.ui.dialogs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Relationship
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.BaseAnimatedDialog
import com.julesmeister.orbitandchill.ui.components.DialogCloseButton
import com.julesmeister.orbitandchill.ui.components.FormDatePicker
import com.julesmeister.orbitandchill.ui.components.FormTextField
import com.julesmeister.orbitandchill.ui.components.FormTimePicker
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MeetingInfoDialog(
    person1Name: String,
    person2Name: String,
    existingRelationship: Relationship? = null,
    onDismiss: () -> Unit,
    onSave: (LocalDateTime?, String?, Double?, Double?, String?) -> Unit
) {
    // Initialize state from existingRelationship if editing
    var meetingDate by remember { mutableStateOf(existingRelationship?.meetingDateTime?.toLocalDate()) }
    var meetingTime by remember { mutableStateOf(existingRelationship?.meetingDateTime?.toLocalTime()) }
    var meetingPlace by remember { mutableStateOf(existingRelationship?.meetingPlace ?: "") }
    var latitude by remember { mutableStateOf(existingRelationship?.meetingLatitude ?: 0.0) }
    var longitude by remember { mutableStateOf(existingRelationship?.meetingLongitude ?: 0.0) }
    var notes by remember { mutableStateOf(existingRelationship?.notes ?: "") }
    var showLocationPicker by remember { mutableStateOf(false) }

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = MaterialTheme.colorScheme.tertiary,
        headerContent = { onClose, closeButtonTint ->
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = closeButtonTint
                    )
                    Text(
                        text = "Meeting Info",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = closeButtonTint
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$person1Name & $person2Name",
                    style = MaterialTheme.typography.bodyMedium,
                    color = closeButtonTint.copy(alpha = 0.8f)
                )
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        }
    ) { visible ->
        // Date and Time bubble (adaptive FlowRow layout)
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFFCE4EC),
            delay = 100,
            straightEdgeOnLeft = false,
            dialogVisible = visible
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "When did you meet?",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.ZodiacText,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FormDatePicker(
                        value = meetingDate,
                        onValueChange = { meetingDate = it },
                        label = "Meeting Date",
                        placeholder = "Optional",
                        modifier = Modifier.weight(1f).widthIn(min = 200.dp),
                        isError = false
                    )

                    FormTimePicker(
                        value = meetingTime,
                        onValueChange = { meetingTime = it },
                        label = "Meeting Time",
                        placeholder = "Optional",
                        modifier = Modifier.weight(1f).widthIn(min = 200.dp),
                        isError = false
                    )
                }

                Text(
                    text = "Optional - adds electional astrology insights",
                    style = MaterialTheme.typography.bodySmall,
                    color = AppColors.ZodiacText.copy(alpha = 0.7f),
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }

        // Meeting Place bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFF3E5F5),
            delay = 200,
            straightEdgeOnLeft = true,
            dialogVisible = visible
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Where did you meet?",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.ZodiacText,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Surface(
                    onClick = { showLocationPicker = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White.copy(alpha = 0.7f)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = meetingPlace.ifEmpty { "Select location (optional)" },
                            style = MaterialTheme.typography.bodyLarge,
                            color = if (meetingPlace.isNotEmpty()) {
                                AppColors.ZodiacText
                            } else {
                                AppColors.ZodiacText.copy(alpha = 0.5f)
                            },
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = Icons.Default.Place,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }

                Text(
                    text = "Optional - tap to select location",
                    style = MaterialTheme.typography.bodySmall,
                    color = AppColors.ZodiacText.copy(alpha = 0.7f),
                    modifier = Modifier.padding(top = 8.dp)
                )

                // Display coordinates if place is selected
                if (meetingPlace.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Column {
                            Text(
                                text = "Latitude",
                                style = MaterialTheme.typography.labelSmall,
                                color = AppColors.ZodiacText.copy(alpha = 0.7f)
                            )
                            Text(
                                text = String.format("%.4f", latitude),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = AppColors.ZodiacText
                            )
                        }
                        Column {
                            Text(
                                text = "Longitude",
                                style = MaterialTheme.typography.labelSmall,
                                color = AppColors.ZodiacText.copy(alpha = 0.7f)
                            )
                            Text(
                                text = String.format("%.4f", longitude),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = AppColors.ZodiacText
                            )
                        }
                    }
                }
            }
        }

        // Notes bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFE0F2F1),
            delay = 300,
            straightEdgeOnLeft = false,
            dialogVisible = visible
        ) {
            FormTextField(
                value = notes,
                onValueChange = { notes = it },
                label = "Notes (Optional)",
                placeholder = "Add any notes about your meeting...",
                icon = Icons.Default.Info,
                isError = false,
                maxLines = 4,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    keyboardType = KeyboardType.Text
                )
            )
        }

        // Action buttons bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFFFF9C4),
            delay = 400,
            straightEdgeOnLeft = true,
            dialogVisible = visible
        ) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f).widthIn(min = 120.dp)
                ) {
                    Text("Cancel")
                }

                Button(
                    onClick = {
                        // Create meeting date time if both are provided
                        val meetingDateTime = if (meetingDate != null && meetingTime != null) {
                            LocalDateTime.of(meetingDate, meetingTime)
                        } else null

                        // Determine timezone based on longitude (simple approximation)
                        val timezone = if (meetingPlace.isNotEmpty()) {
                            when {
                                longitude in 100.0..135.0 && latitude in -10.0..25.0 -> "Asia/Manila"
                                longitude in -125.0..-65.0 && latitude in 25.0..50.0 -> "America/New_York"
                                longitude in -125.0..-110.0 && latitude in 32.0..42.0 -> "America/Los_Angeles"
                                else -> "UTC"
                            }
                        } else null

                        onSave(
                            meetingDateTime,
                            meetingPlace.ifBlank { null },
                            if (meetingPlace.isNotBlank()) latitude else null,
                            if (meetingPlace.isNotBlank()) longitude else null,
                            timezone
                        )
                        onDismiss()
                    },
                    modifier = Modifier.weight(1f).widthIn(min = 120.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Save")
                }
            }
        }
    }

    // Location Picker Dialog (on top of Meeting Info Dialog)
    if (showLocationPicker) {
        LocationPickerDialog(
            onDismiss = { showLocationPicker = false },
            onLocationSelected = { selection ->
                meetingPlace = selection.getDisplayName()
                latitude = selection.getLatitude()
                longitude = selection.getLongitude()
                showLocationPicker = false
            }
        )
    }
}
