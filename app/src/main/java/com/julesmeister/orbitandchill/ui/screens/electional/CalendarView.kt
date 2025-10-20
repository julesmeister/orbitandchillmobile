package com.julesmeister.orbitandchill.ui.screens.electional

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.DayColor
import com.julesmeister.orbitandchill.data.DayRating
import com.julesmeister.orbitandchill.data.ElectionGoalType
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.SurfaceCard
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * Calendar view with color-coded days - Modern pastel design
 */
@Composable
fun CalendarView(
    month: LocalDate,
    dayRatings: List<DayRating>,
    person: Person,
    goal: ElectionGoalType,
    onNextMonth: () -> Unit,
    onPreviousMonth: () -> Unit,
    onBackToResults: () -> Unit
) {
    val windowAdaptiveInfo = androidx.compose.material3.adaptive.currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == androidx.window.core.layout.WindowWidthSizeClass.EXPANDED

    var selectedDay by remember { mutableStateOf<DayRating?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(if (isTablet) 24.dp else 12.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(if (isTablet) 16.dp else 12.dp)
    ) {
        // Compact header with pastel background
        SurfaceCard(
            backgroundColor = Color(0xFFD1C4E9), // Soft lavender
            cornerRadius = 12.dp,
            padding = 12.dp
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = goal.icon,
                    style = MaterialTheme.typography.headlineMedium
                )
                Column {
                    Text(
                        text = goal.displayName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1a1a1a)
                    )
                    Text(
                        text = person.name,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF1a1a1a).copy(alpha = 0.7f)
                    )
                }
            }
        }

        // Back to list button
        Button(
            onClick = onBackToResults,
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.List,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text("Back to Windows", style = MaterialTheme.typography.bodyMedium)
        }

        // Month navigation
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onPreviousMonth) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Previous month",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Text(
                text = month.format(DateTimeFormatter.ofPattern("MMMM yyyy")),
                style = if (isTablet) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            IconButton(onClick = onNextMonth) {
                Icon(
                    imageVector = Icons.Default.ArrowForward,
                    contentDescription = "Next month",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        // Compact legend
        CalendarLegend(isTablet)

        // Calendar grid
        CalendarGrid(
            dayRatings = dayRatings,
            onDayClick = { selectedDay = it },
            isTablet = isTablet
        )

        // Selected day details
        selectedDay?.let { day ->
            DayDetailsCard(
                dayRating = day,
                onDismiss = { selectedDay = null },
                isTablet = isTablet
            )
        }
    }
}

/**
 * Compact legend with pastel colors
 */
@Composable
private fun CalendarLegend(isTablet: Boolean) {
    SurfaceCard(
        backgroundColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        cornerRadius = 12.dp,
        padding = 10.dp
    ) {
        Text(
            text = "Legend",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 6.dp)
        )
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                LegendItem("Power", Color(0xFFE1BEE7))
                LegendItem("Great", Color(0xFFC5E1A5))
                LegendItem("Good", Color(0xFFB3E5FC))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                LegendItem("Neutral", Color(0xFFEEEEEE))
                LegendItem("Caution", Color(0xFFFFF59D))
                LegendItem("Avoid", Color(0xFFFFCCBC))
            }
        }
    }
}

@Composable
private fun LegendItem(label: String, color: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
        )
    }
}

/**
 * Calendar grid - no borders, soft pastel backgrounds
 */
@Composable
private fun CalendarGrid(
    dayRatings: List<DayRating>,
    onDayClick: (DayRating) -> Unit,
    isTablet: Boolean
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Day headers
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf("S", "M", "T", "W", "T", "F", "S").forEach { day ->
                Text(
                    text = day,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // Calendar days
        val firstDay = dayRatings.first().date
        val startDayOffset = (firstDay.dayOfWeek.value % 7) // Sunday = 0

        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            modifier = Modifier.height(if (isTablet) 400.dp else 300.dp),
            horizontalArrangement = Arrangement.spacedBy(if (isTablet) 6.dp else 4.dp),
            verticalArrangement = Arrangement.spacedBy(if (isTablet) 6.dp else 4.dp)
        ) {
            // Empty cells before first day
            items(startDayOffset) {
                Box(modifier = Modifier.aspectRatio(1f))
            }

            // Actual days
            items(dayRatings) { dayRating ->
                DayCell(
                    dayRating = dayRating,
                    onClick = { onDayClick(dayRating) },
                    isTablet = isTablet
                )
            }
        }
    }
}

/**
 * Individual day cell - soft pastel backgrounds, no borders
 */
@Composable
private fun DayCell(
    dayRating: DayRating,
    onClick: () -> Unit,
    isTablet: Boolean
) {
    // Soft pastel backgrounds
    val backgroundColor = when (dayRating.color) {
        DayColor.POWER_DAY -> Color(0xFFE1BEE7)  // Soft purple
        DayColor.GREAT -> Color(0xFFC5E1A5)      // Soft green
        DayColor.GOOD -> Color(0xFFB3E5FC)       // Soft blue
        DayColor.NEUTRAL -> Color(0xFFEEEEEE)    // Very light gray
        DayColor.CAUTION -> Color(0xFFFFF59D)    // Soft yellow
        DayColor.AVOID -> Color(0xFFFFCCBC)      // Soft coral
    }

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = dayRating.date.dayOfMonth.toString(),
            style = if (isTablet) MaterialTheme.typography.bodyLarge else MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1a1a1a)
        )
    }
}

/**
 * Day details card - clean design, no shadows
 */
@Composable
private fun DayDetailsCard(
    dayRating: DayRating,
    onDismiss: () -> Unit,
    isTablet: Boolean
) {
    val cardColor = when (dayRating.color) {
        DayColor.POWER_DAY -> Color(0xFFE1BEE7)
        DayColor.GREAT -> Color(0xFFC5E1A5)
        DayColor.GOOD -> Color(0xFFB3E5FC)
        DayColor.NEUTRAL -> Color(0xFFEEEEEE)
        DayColor.CAUTION -> Color(0xFFFFF59D)
        DayColor.AVOID -> Color(0xFFFFCCBC)
    }

    SurfaceCard(
        backgroundColor = cardColor,
        cornerRadius = 12.dp,
        padding = if (isTablet) 20.dp else 16.dp
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = dayRating.date.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy")),
                style = if (isTablet) MaterialTheme.typography.titleLarge else MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1a1a1a)
            )
            TextButton(onClick = onDismiss) {
                Text("Close", color = MaterialTheme.colorScheme.primary)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Score with pastel progress bar
        LinearProgressIndicator(
            progress = { dayRating.score / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = when (dayRating.color) {
                DayColor.POWER_DAY -> Color(0xFF9C27B0)
                DayColor.GREAT -> Color(0xFF4CAF50)
                DayColor.GOOD -> Color(0xFF2196F3)
                DayColor.NEUTRAL -> Color(0xFF9E9E9E)
                DayColor.CAUTION -> Color(0xFFFFEB3B)
                DayColor.AVOID -> Color(0xFFF44336)
            },
            trackColor = Color.White.copy(alpha = 0.3f)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Score: ${dayRating.score}/100",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1a1a1a)
        )

        // Main factors
        if (dayRating.mainFactors.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))

            HorizontalDivider(color = Color.White.copy(alpha = 0.4f))

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Key Factors:",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1a1a1a)
            )

            Spacer(modifier = Modifier.height(4.dp))

            dayRating.mainFactors.forEach { factor ->
                Text(
                    text = "• $factor",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF1a1a1a).copy(alpha = 0.8f),
                    modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                )
            }
        }

        // Recommendation in lighter card
        Spacer(modifier = Modifier.height(12.dp))

        val recommendation = when (dayRating.color) {
            DayColor.POWER_DAY -> "POWER DAY! Multiple strong transits make this exceptional."
            DayColor.GREAT -> "Highly favorable - great day to proceed!"
            DayColor.GOOD -> "Good energy - proceed with confidence."
            DayColor.NEUTRAL -> "Neutral - no strong influences either way."
            DayColor.CAUTION -> "Proceed with care - some challenging aspects."
            DayColor.AVOID -> "Consider avoiding - unfavorable transits."
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White.copy(alpha = 0.5f))
                .padding(12.dp)
        ) {
            Text(
                text = recommendation,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF1a1a1a),
                fontWeight = FontWeight.Medium
            )
        }
    }
}
