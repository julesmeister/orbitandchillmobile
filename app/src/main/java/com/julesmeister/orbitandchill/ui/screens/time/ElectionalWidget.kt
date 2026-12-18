package com.julesmeister.orbitandchill.ui.screens.time

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.components.*

@Composable
fun ElectionalWidget(
    personsCount: Int,
    onGoToElectional: () -> Unit,
) {
    val accentColor = Color(0xFF10B981)

    OrbitDashboardCard(
        label = "Electional",
        labelColor = accentColor,
        animationDelay = 120,
        actions = if (personsCount > 0) {
            {
                OrbitTonalActionButton(
                    icon = Icons.AutoMirrored.Filled.ArrowForward,
                    onClick = onGoToElectional,
                    tint = accentColor,
                    contentDescription = "Open electional planner",
                )
            }
        } else null,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                "Find the perfect timing for important life events based on planetary transits.",
                fontSize = 14.sp,
                color = OrbitOnSurfaceVariant,
                lineHeight = 20.sp,
            )

            OrbitTonalBadge(
                text = "$personsCount ${if (personsCount == 1) "person" else "people"} available",
                icon = Icons.Default.People,
                color = accentColor,
            )

            if (personsCount == 0) {
                Text(
                    "Add people in the Persons tab first",
                    fontSize = 12.sp,
                    color = OrbitOnSurfaceVariant.copy(alpha = 0.7f),
                )
            }
        }
    }
}
