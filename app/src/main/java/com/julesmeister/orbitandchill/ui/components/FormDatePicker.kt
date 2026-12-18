package com.julesmeister.orbitandchill.ui.components

import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.theme.OutfitFamily
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormDatePicker(
    value: LocalDate?,
    onValueChange: (LocalDate) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "Select date",
    helperText: String? = null,
    icon: ImageVector = Icons.Default.DateRange,
    isError: Boolean = false,
    errorText: String? = null
) {
    var showDialog by remember { mutableStateOf(false) }
    val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy")
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = value?.atStartOfDay(ZoneId.systemDefault())?.toInstant()?.toEpochMilli()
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
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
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

    // Date Picker Dialog
    if (showDialog) {
        DatePickerDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val date = Instant.ofEpochMilli(millis)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                        onValueChange(date)
                    }
                    showDialog = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
