package com.julesmeister.orbitandchill.ui.components

import com.julesmeister.orbitandchill.R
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
    val okLabel = stringResource(id = R.string.common_ok)
    val cancelLabel = stringResource(id = R.string.common_cancel)
    val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy")
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = value?.atStartOfDay(ZoneId.systemDefault())?.toInstant()?.toEpochMilli()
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
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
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
                    Text(okLabel)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text(cancelLabel)
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
