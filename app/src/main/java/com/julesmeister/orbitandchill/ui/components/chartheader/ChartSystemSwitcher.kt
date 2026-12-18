package com.julesmeister.orbitandchill.ui.components.chartheader

import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.ui.components.OrbitAlphaTint

/**
 * Chart system switcher component that looks similar to the PLAC badge
 * but functions as a tab switcher between Tropical, Draconian, and Vedic systems
 */
@Composable
fun ChartSystemSwitcher(
    selectedSystem: ChartSystemType,
    onSystemChanged: (ChartSystemType) -> Unit
) {
    val onContainer = MaterialTheme.colorScheme.onPrimaryContainer
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(onContainer.copy(alpha = OrbitAlphaTint))
            .padding(horizontal = 2.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ChartSystemType.entries.forEach { system ->
            val isSelected = system == selectedSystem
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(3.dp))
                    .background(
                        if (isSelected) onContainer.copy(alpha = 0.30f)
                        else Color.Transparent
                    )
                    .selectable(selected = isSelected, role = Role.Tab, onClick = { onSystemChanged(system) })
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text(
                    text = system.abbreviation,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSelected) onContainer else onContainer.copy(alpha = 0.7f)
                )
            }
        }
    }
}
