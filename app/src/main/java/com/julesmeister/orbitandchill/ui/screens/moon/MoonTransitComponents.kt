package com.julesmeister.orbitandchill.ui.screens.moon

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.MoonDay
import com.julesmeister.orbitandchill.data.MoonTransit

/**
 * Main Moon Transits Content with compact cards and modals
 */
@Composable
fun MoonTransitsContent(transits: List<MoonTransit>, calendar: List<MoonDay>) {
    var selectedTransit by remember { mutableStateOf<MoonTransit?>(null) }
    var selectedMoonDay by remember { mutableStateOf<MoonDay?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Upcoming Moon Sign Transits",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        items(transits) { transit ->
            CompactMoonTransitCard(
                transit = transit,
                onClick = { selectedTransit = transit }
            )
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Daily Moon Calendar",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        items(calendar) { moonDay ->
            CompactMoonDayCard(
                moonDay = moonDay,
                onClick = { selectedMoonDay = moonDay }
            )
        }
    }

    // Modal dialogs
    selectedTransit?.let { transit ->
        MoonTransitDetailModal(
            transit = transit,
            onDismiss = { selectedTransit = null }
        )
    }

    selectedMoonDay?.let { moonDay ->
        MoonDayDetailModal(
            moonDay = moonDay,
            onDismiss = { selectedMoonDay = null }
        )
    }
}

/**
 * Legacy MoonTransitCard - kept for backward compatibility
 * Consider migrating to CompactMoonTransitCard
 */
@Composable
fun MoonTransitCard(transit: MoonTransit) {
    // Deprecated - redirects to compact version with no-op onClick
    CompactMoonTransitCard(transit = transit, onClick = {})
}

/**
 * Legacy MoonDayCard - kept for backward compatibility
 * Consider migrating to CompactMoonDayCard
 */
@Composable
fun MoonDayCard(moonDay: MoonDay) {
    val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("EEE, MMM d")

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = if (moonDay.isVoidOfCourse)
            MaterialTheme.colorScheme.tertiaryContainer
        else
            MaterialTheme.colorScheme.surfaceContainerHigh,
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = moonDay.date.format(dateFormatter),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${moonDay.phase} • ${moonDay.sign.replaceFirstChar { it.uppercase() }}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (moonDay.isVoidOfCourse) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "⚠️ Void of Course",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }

                Text(
                    text = "${(moonDay.illumination * 100).toInt()}%",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (moonDay.magicalCorrespondences.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Column(
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    moonDay.magicalCorrespondences.take(3).forEach { correspondence ->
                        Text(
                            text = correspondence,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
