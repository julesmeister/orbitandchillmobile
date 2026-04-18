package com.julesmeister.orbitandchill.ui.components.splitbutton

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.PersonDropdownMenu

/**
 * Person selector for split button - transparent background, integrated into parent surface.
 * Reuses shared PersonSelectorLabel and PersonDropdownMenu from PersonSelector.kt.
 */
@Composable
internal fun SplitButtonPersonSelector(
    persons: List<Person>,
    selectedPerson: Person?,
    isCurrentDayChartMode: Boolean,
    expanded: Boolean,
    onExpandChange: (Boolean) -> Unit,
    onPersonSelected: (Person) -> Unit
) {
    Box {
        TextButton(
            onClick = { if (!isCurrentDayChartMode && persons.isNotEmpty()) onExpandChange(true) },
            modifier = Modifier.height(40.dp),
            colors = ButtonDefaults.textButtonColors(
                containerColor = Color.Transparent,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ),
            contentPadding = PaddingValues(start = 12.dp, end = 8.dp, top = 8.dp, bottom = 8.dp)
        ) {
            CurrentDayPersonSelectorLabel(
                selectedPerson = selectedPerson,
                isCurrentDayChartMode = isCurrentDayChartMode
            )
        }

        if (!isCurrentDayChartMode && persons.isNotEmpty()) {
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
 * Label for person selector that shows "Current" in current day chart mode
 */
@Composable
private fun CurrentDayPersonSelectorLabel(
    selectedPerson: Person?,
    isCurrentDayChartMode: Boolean
) {
    Icon(
        imageVector = if (isCurrentDayChartMode) Icons.Default.Today else Icons.Default.Person,
        contentDescription = null,
        modifier = Modifier.size(18.dp)
    )
    Spacer(modifier = Modifier.width(8.dp))
    Text(
        text = if (isCurrentDayChartMode) "Current" else (selectedPerson?.name ?: "Select Person"),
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
