package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person

// ── Shared dropdown colors ───────────────────────────────────────────────────

private val DropdownBg = Color(0xFF1C1B1F)
private val DropdownTextDefault = Color(0xFFE6E1E5)
private val DropdownTextSelected = Color(0xFFFFFFFF)
private val DropdownIconDefault = Color(0xFF938F99)
private val DropdownIconSelected = Color(0xFFD0BCFF)
private val DropdownSelectedBg = Color(0xFF6750A4)

/**
 * Standalone person selector with its own tonal button trigger (used on tablet).
 */
@Composable
fun PersonSelector(
    persons: List<Person>,
    selectedPerson: Person?,
    expanded: Boolean,
    onExpandChange: (Boolean) -> Unit,
    onPersonSelected: (Person) -> Unit,
    modifier: Modifier = Modifier
) {
    if (persons.isNotEmpty()) {
        Box(modifier = modifier.padding(end = 16.dp)) {
            FilledTonalButton(
                onClick = { onExpandChange(true) },
                modifier = Modifier.height(40.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
            ) {
                PersonSelectorLabel(selectedPerson)
            }

            PersonDropdownMenu(
                persons = persons,
                selectedPerson = selectedPerson,
                expanded = expanded,
                onExpandChange = onExpandChange,
                onPersonSelected = onPersonSelected,
            )
        }
    }
}

/**
 * Person icon + name + dropdown arrow — shared label content for both selector variants.
 */
@Composable
fun PersonSelectorLabel(selectedPerson: Person?) {
    Icon(
        imageVector = Icons.Default.Person,
        contentDescription = null,
        modifier = Modifier.size(18.dp)
    )
    Spacer(modifier = Modifier.width(8.dp))
    Text(
        text = selectedPerson?.name ?: "Select Person",
        style = MaterialTheme.typography.labelLarge,
        maxLines = 1,
        fontWeight = FontWeight.Medium
    )
    Spacer(modifier = Modifier.width(4.dp))
    Icon(
        imageVector = Icons.Default.ArrowDropDown,
        contentDescription = null,
        modifier = Modifier.size(20.dp)
    )
}

/**
 * Shared dark-themed person dropdown menu — capped at 60% screen height.
 */
@Composable
fun PersonDropdownMenu(
    persons: List<Person>,
    selectedPerson: Person?,
    expanded: Boolean,
    onExpandChange: (Boolean) -> Unit,
    onPersonSelected: (Person) -> Unit,
) {
    val screenHeightDp = LocalConfiguration.current.screenHeightDp.dp
    val maxDropdownHeight = screenHeightDp * 0.6f

    DropdownMenu(
        expanded = expanded,
        onDismissRequest = { onExpandChange(false) },
        offset = DpOffset(x = 0.dp, y = 4.dp),
        modifier = Modifier
            .widthIn(min = 200.dp)
            .heightIn(max = maxDropdownHeight)
            .background(color = DropdownBg, shape = RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp)
    ) {
        persons.forEach { person ->
            val isSelected = selectedPerson?.id == person.id
            DropdownMenuItem(
                text = {
                    Text(
                        text = person.name,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) DropdownTextSelected else DropdownTextDefault
                    )
                },
                onClick = {
                    onPersonSelected(person)
                    onExpandChange(false)
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = if (isSelected) DropdownIconSelected else DropdownIconDefault,
                        modifier = Modifier.size(22.dp)
                    )
                },
                colors = MenuDefaults.itemColors(
                    textColor = if (isSelected) DropdownTextSelected else DropdownTextDefault
                ),
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 4.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        if (isSelected) DropdownSelectedBg.copy(alpha = 0.85f)
                        else Color.Transparent
                    ),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
            )
        }
    }
}
