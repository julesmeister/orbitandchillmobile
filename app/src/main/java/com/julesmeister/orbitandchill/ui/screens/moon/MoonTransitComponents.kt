package com.julesmeister.orbitandchill.ui.screens.moon

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.MoonDay
import com.julesmeister.orbitandchill.data.MoonTransit
import com.julesmeister.orbitandchill.ui.components.OrbitListCard
import com.julesmeister.orbitandchill.ui.components.OrbitListDivider
import com.julesmeister.orbitandchill.ui.components.OrbitSectionLabel
import java.time.LocalDate

/**
 * Main Moon Transits Content with grouped M3 card layout
 */
@Composable
fun MoonTransitsContent(
    transits: List<MoonTransit>,
    calendar: List<MoonDay>,
    modifier: Modifier = Modifier,
) {
    var selectedTransit by remember { mutableStateOf<MoonTransit?>(null) }
    var selectedMoonDay by remember { mutableStateOf<MoonDay?>(null) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Section header
        item {
            OrbitSectionLabel(
                icon = Icons.Default.DarkMode,
                title = "Upcoming Moon Sign Transits"
            )
        }

        // Grouped transit card
        item {
            OrbitListCard(animationDelay = 50) {
                transits.forEachIndexed { index, transit ->
                    CompactMoonTransitRow(
                        transit = transit,
                        onClick = { selectedTransit = transit }
                    )
                    if (index < transits.lastIndex) {
                        OrbitListDivider()
                    }
                }
            }
        }

        // Section header
        item {
            Spacer(modifier = Modifier.height(4.dp))
            OrbitSectionLabel(
                icon = Icons.Default.DateRange,
                title = "Daily Moon Calendar"
            )
        }

        // Grouped calendar card
        item {
            val today = remember { LocalDate.now() }
            OrbitListCard(animationDelay = 150) {
                calendar.forEachIndexed { index, moonDay ->
                    CompactMoonDayRow(
                        moonDay = moonDay,
                        onClick = { selectedMoonDay = moonDay },
                        isToday = moonDay.date.toLocalDate() == today
                    )
                    if (index < calendar.lastIndex) {
                        OrbitListDivider()
                    }
                }
            }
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
 */
@Composable
fun MoonTransitCard(transit: MoonTransit) {
    CompactMoonTransitCard(transit = transit, onClick = {})
}

/**
 * Legacy MoonDayCard - kept for backward compatibility
 */
@Composable
fun MoonDayCard(moonDay: MoonDay) {
    CompactMoonDayCard(moonDay = moonDay, onClick = {})
}