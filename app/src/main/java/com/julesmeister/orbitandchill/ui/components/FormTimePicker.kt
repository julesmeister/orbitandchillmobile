package com.julesmeister.orbitandchill.ui.components

import com.julesmeister.orbitandchill.R
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormTimePicker(
    value: LocalTime?,
    onValueChange: (LocalTime) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "Select time",
    helperText: String? = null,
    icon: ImageVector = Icons.Default.AccessTime,
    isError: Boolean = false,
    errorText: String? = null
) {
    var showDialog by remember { mutableStateOf(false) }
    val okLabel = stringResource(id = R.string.common_ok)
    val cancelLabel = stringResource(id = R.string.common_cancel)
    val formatter = DateTimeFormatter.ofPattern("hh:mm a")
    val timePickerState = rememberTimePickerState(
        initialHour = value?.hour ?: LocalTime.now().hour,
        initialMinute = value?.minute ?: LocalTime.now().minute,
        is24Hour = false
    )

    Column(modifier = modifier.fillMaxWidth()) {
        // Label
        Text(
            text = label,
            fontSize = OrbitText14,
            fontWeight = FontWeight.Medium,
            color = OrbitOnSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(OrbitSpace6))

        // Clickable field with Lotel-style background
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(OrbitRadius14))
                .background(OrbitFormFieldBg)
                .then(
                    if (isError) Modifier.border(
                        1.5.dp,
                        OrbitError,
                        RoundedCornerShape(OrbitRadius14)
                    )
                    else Modifier
                )
                .clickable { showDialog = true }
                .padding(horizontal = OrbitSpace16, vertical = OrbitSpace14),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = value?.format(formatter) ?: placeholder,
                fontSize = OrbitText16,
                color = if (value != null) OrbitOnSurface
                else OrbitOnSurfaceVariantMuted,
                modifier = Modifier.weight(1f),
            )
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(OrbitIcon18),
                tint = OrbitOnSurfaceVariant,
            )
        }

        // Helper or error text
        if (isError && errorText != null) {
            Text(
                text = errorText,
                fontSize = OrbitText12,
                color = OrbitError,
                modifier = Modifier.padding(top = OrbitSpace6, start = OrbitSpace4),
            )
        } else if (helperText != null) {
            Text(
                text = helperText,
                fontSize = OrbitText12,
                color = OrbitOnSurfaceVariantHelper,
                modifier = Modifier.padding(top = OrbitSpace6, start = OrbitSpace4),
            )
        }
    }

    // Time Picker Dialog
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(onClick = {
                    val time = LocalTime.of(timePickerState.hour, timePickerState.minute)
                    onValueChange(time)
                    showDialog = false
                }) {
                    Text(okLabel)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text(cancelLabel)
                }
            },
            text = {
                TimePicker(state = timePickerState)
            }
        )
    }
}
