package com.julesmeister.orbitandchill.ui.screens.settings.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.data.COMMON_CURRENCIES
import com.julesmeister.orbitandchill.data.CONTINENTS
import com.julesmeister.orbitandchill.data.RegionPricing
import com.julesmeister.orbitandchill.ui.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegionPricingFormDialog(
    existing: RegionPricing? = null,
    onDismiss: () -> Unit,
    onSave: (RegionPricing) -> Unit,
    onDelete: (() -> Unit)? = null,
) {
    var regionName by remember { mutableStateOf(existing?.regionName ?: "") }
    var basePrice by remember { mutableStateOf(existing?.basePrice?.toString() ?: "") }
    var additionalPrice by remember { mutableStateOf(existing?.additionalPrice?.toString() ?: "") }
    var currency by remember { mutableStateOf(existing?.currency ?: "PHP") }
    var isDefault by remember { mutableStateOf(existing?.isDefault ?: false) }

    var regionExpanded by remember { mutableStateOf(false) }
    var currencyExpanded by remember { mutableStateOf(false) }

    val regionOptions = remember { CONTINENTS + "Global Default" }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = OrbitSurfaceBg,
            tonalElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .wrapContentHeight()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (existing == null) "Add Region" else "Edit Region",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = OrbitOnSurface
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = OrbitOnSurfaceVariant
                        )
                    }
                }

                // Region name dropdown
                ExposedDropdownMenuBox(
                    expanded = regionExpanded,
                    onExpandedChange = { regionExpanded = it }
                ) {
                    FormTextField(
                        value = regionName,
                        onValueChange = { regionName = it },
                        label = "Region",
                        placeholder = "Select or type a region",
                        helperText = "Choose a continent, country, or custom name",
                        modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryEditable, true)
                    )
                    ExposedDropdownMenu(
                        expanded = regionExpanded,
                        onDismissRequest = { regionExpanded = false }
                    ) {
                        regionOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    regionName = option
                                    regionExpanded = false
                                }
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FormTextField(
                        value = basePrice,
                        onValueChange = { basePrice = it.filter { c -> c.isDigit() } },
                        label = "Base",
                        placeholder = "100",
                        helperText = "1 person",
                        icon = Icons.Default.AttachMoney,
                        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                    FormTextField(
                        value = additionalPrice,
                        onValueChange = { additionalPrice = it.filter { c -> c.isDigit() } },
                        label = "Extra",
                        placeholder = "50",
                        helperText = "per add'l",
                        icon = Icons.Default.AttachMoney,
                        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                }

                // Currency dropdown
                ExposedDropdownMenuBox(
                    expanded = currencyExpanded,
                    onExpandedChange = { currencyExpanded = it }
                ) {
                    FormTextField(
                        value = currency,
                        onValueChange = { currency = it.uppercase() },
                        label = "Currency",
                        placeholder = "PHP",
                        helperText = "ISO 4217 code",
                        modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryEditable, true)
                    )
                    ExposedDropdownMenu(
                        expanded = currencyExpanded,
                        onDismissRequest = { currencyExpanded = false }
                    ) {
                        COMMON_CURRENCIES.forEach { code ->
                            DropdownMenuItem(
                                text = { Text(code) },
                                onClick = {
                                    currency = code
                                    currencyExpanded = false
                                }
                            )
                        }
                    }
                }

                // Default toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Default Region",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = OrbitOnSurface
                        )
                        Text(
                            "Used when no specific region matches",
                            style = MaterialTheme.typography.bodySmall,
                            color = OrbitOnSurfaceVariant
                        )
                    }
                    OrbitSwitch(
                        checked = isDefault,
                        onCheckedChange = { isDefault = it }
                    )
                }

                // Actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (onDelete != null) {
                        OutlinedIconButton(
                            onClick = { onDelete(); onDismiss() },
                            modifier = Modifier.size(48.dp),
                            colors = IconButtonDefaults.outlinedIconButtonColors(
                                contentColor = MaterialTheme.colorScheme.error
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete region",
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Button(
                        onClick = {
                            val tier = RegionPricing(
                                regionName = regionName.trim().ifEmpty { "Global Default" },
                                basePrice = basePrice.toIntOrNull() ?: 0,
                                additionalPrice = additionalPrice.toIntOrNull() ?: 0,
                                currency = currency.trim().ifEmpty { "PHP" }.uppercase(),
                                isDefault = isDefault
                            )
                            onSave(tier)
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f).height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = OrbitPrimary),
                        shape = RoundedCornerShape(12.dp),
                        enabled = regionName.isNotBlank() && basePrice.isNotBlank() && additionalPrice.isNotBlank()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Save,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Save")
                    }
                }
            }
        }
    }
}
