package com.julesmeister.orbitandchill.ui.components

import androidx.compose.ui.semantics.Role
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontFamily
import com.julesmeister.orbitandchill.ui.theme.OutfitFamily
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
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = OrbitOnSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(6.dp))

        // Clickable field with Lotel-style background
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(OrbitFormFieldBg)
                .then(
                    if (isError) Modifier.border(
                        1.5.dp,
                        Color(0xFFEF4444),
                        RoundedCornerShape(14.dp)
                    )
                    else Modifier
                )
                .clickable(role = Role.Button) { showDialog = true }
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = value?.format(formatter) ?: placeholder,
                fontFamily = OutfitFamily,
                fontSize = 16.sp,
                color = if (value != null) OrbitOnSurface
                else OrbitOnSurfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.weight(1f),
            )
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
                tint = OrbitOnSurfaceVariant,
            )
        }

        // Helper or error text
        if (isError && errorText != null) {
            Text(
                text = errorText,
                fontSize = 12.sp,
                color = Color(0xFFEF4444),
                modifier = Modifier.padding(top = 6.dp, start = 4.dp),
            )
        } else if (helperText != null) {
            Text(
                text = helperText,
                fontSize = 12.sp,
                color = OrbitOnSurfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier.padding(top = 6.dp, start = 4.dp),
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
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancel")
                }
            },
            text = {
                TimePicker(state = timePickerState)
            }
        )
    }
}
