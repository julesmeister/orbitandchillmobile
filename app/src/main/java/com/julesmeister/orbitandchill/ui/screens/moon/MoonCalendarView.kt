package com.julesmeister.orbitandchill.ui.screens.moon

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.MoonDay
import com.julesmeister.orbitandchill.data.getPhaseEmoji
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant
import com.julesmeister.orbitandchill.ui.components.getZodiacGlyph
import com.julesmeister.orbitandchill.ui.components.getZodiacPastelColor
import com.julesmeister.orbitandchill.ui.components.zodiacFontFamily
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

private val TodayBorder = Color(0xFF6366F1)
private val VocBg = Color(0xFFFEF3C7)
private val VocBorder = Color(0xFFF59E0B)

/**
 * Calendar grid view of the moon data — shows month with phase emojis,
 * zodiac glyphs, and VOC indicators per day.
 */
@Composable
fun MoonCalendarView(
    calendar: List<MoonDay>,
    modifier: Modifier = Modifier,
) {
    var selectedDay by remember { mutableStateOf<MoonDay?>(null) }
    val today = remember { LocalDate.now() }

    // Group calendar days by date for quick lookup
    val dayMap = remember(calendar) {
        calendar.associateBy { it.date.toLocalDate() }
    }

    // Determine the month range from calendar data
    val firstDate = remember(calendar) {
        calendar.firstOrNull()?.date?.toLocalDate() ?: today
    }
    val lastDate = remember(calendar) {
        calendar.lastOrNull()?.date?.toLocalDate() ?: today.plusDays(29)
    }

    // Build weeks covering the date range
    val weeks = remember(firstDate, lastDate) {
        buildCalendarWeeks(firstDate, lastDate)
    }

    val monthLabel = remember(firstDate, lastDate) {
        if (firstDate.month == lastDate.month) {
            firstDate.month.getDisplayName(TextStyle.FULL, Locale.getDefault()) + " " + firstDate.year
        } else {
            firstDate.month.getDisplayName(TextStyle.SHORT, Locale.getDefault()) +
                    " – " + lastDate.month.getDisplayName(TextStyle.SHORT, Locale.getDefault()) +
                    " " + lastDate.year
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        // Month title
        item {
            Text(
                text = monthLabel,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = OrbitOnSurface,
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp),
            )
        }

        // Day-of-week headers
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                DayOfWeek.entries.forEach { dow ->
                    Text(
                        text = dow.getDisplayName(TextStyle.SHORT, Locale.getDefault()),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = OrbitOnSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        // Calendar weeks
        weeks.forEach { week ->
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                ) {
                    week.forEach { date ->
                        if (date == null) {
                            // Empty cell
                            Box(modifier = Modifier.weight(1f).aspectRatio(0.85f))
                        } else {
                            val moonDay = dayMap[date]
                            CalendarDayCell(
                                date = date,
                                moonDay = moonDay,
                                isToday = date == today,
                                onClick = { moonDay?.let { selectedDay = it } },
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }
        }

        // Legend
        item {
            Spacer(modifier = Modifier.height(8.dp))
            CalendarLegend()
        }
    }

    // Detail modal
    selectedDay?.let { moonDay ->
        MoonDayDetailModal(
            moonDay = moonDay,
            onDismiss = { selectedDay = null }
        )
    }
}

@Composable
private fun CalendarDayCell(
    date: LocalDate,
    moonDay: MoonDay?,
    isToday: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bgColor = when {
        moonDay?.isVoidOfCourse == true -> VocBg
        moonDay != null -> getZodiacPastelColor(moonDay.sign, false).copy(alpha = 0.3f)
        else -> Color.Transparent
    }

    Box(
        modifier = modifier
            .aspectRatio(0.85f)
            .padding(2.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(bgColor)
            .then(
                if (isToday) Modifier.border(2.dp, TodayBorder, RoundedCornerShape(10.dp))
                else Modifier
            )
            .then(
                if (moonDay?.isVoidOfCourse == true)
                    Modifier.border(1.dp, VocBorder, RoundedCornerShape(10.dp))
                else Modifier
            )
            .clickable(enabled = moonDay != null, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(2.dp),
        ) {
            // Day number
            Text(
                text = "${date.dayOfMonth}",
                fontSize = 13.sp,
                fontWeight = if (isToday) FontWeight.Bold else FontWeight.Medium,
                color = if (isToday) TodayBorder else OrbitOnSurface,
            )

            if (moonDay != null) {
                // Phase emoji
                Text(
                    text = getPhaseEmoji(moonDay.phase),
                    fontSize = 14.sp,
                )

                // Zodiac glyph
                Text(
                    text = getZodiacGlyph(moonDay.sign),
                    fontFamily = zodiacFontFamily,
                    fontSize = 12.sp,
                    color = OrbitOnSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun CalendarLegend() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Today indicator
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .border(2.dp, TodayBorder, CircleShape)
            )
            Spacer(Modifier.width(4.dp))
            Text("Today", fontSize = 11.sp, color = OrbitOnSurfaceVariant)
        }

        // VOC indicator
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(VocBg)
                    .border(1.dp, VocBorder, CircleShape)
            )
            Spacer(Modifier.width(4.dp))
            Text("Void of Course", fontSize = 11.sp, color = OrbitOnSurfaceVariant)
        }

        // Tap hint
        Text(
            "Tap day for details",
            fontSize = 11.sp,
            color = OrbitOnSurfaceVariant.copy(alpha = 0.6f),
        )
    }
}

/**
 * Build a list of weeks (each a list of 7 nullable LocalDates) covering the range.
 */
private fun buildCalendarWeeks(
    firstDate: LocalDate,
    lastDate: LocalDate,
): List<List<LocalDate?>> {
    // Start from Monday of the week containing firstDate
    val startOfWeek = firstDate.with(DayOfWeek.MONDAY)
    // End at Sunday of the week containing lastDate
    val endOfWeek = lastDate.with(DayOfWeek.SUNDAY)

    val weeks = mutableListOf<List<LocalDate?>>()
    var current = startOfWeek

    while (!current.isAfter(endOfWeek)) {
        val week = (0 until 7).map { offset ->
            val d = current.plusDays(offset.toLong())
            if (d.isBefore(firstDate) || d.isAfter(lastDate)) null else d
        }
        weeks.add(week)
        current = current.plusWeeks(1)
    }
    return weeks
}
