package com.julesmeister.orbitandchill.ui.screens.electional

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.DayColor
import com.julesmeister.orbitandchill.data.DayRating
import com.julesmeister.orbitandchill.data.ElectionGoalType
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.calculatePlanetaryPositions
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.ui.components.chart.ChartCanvasView
import io.github.cosinekitty.astronomy.Time
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

/**
 * Calendar view — dashboard style with labeled cards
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

    // Compute natal chart data once for the person
    var natalChartData by remember { mutableStateOf<NatalChartData?>(null) }
    LaunchedEffect(person) {
        withContext(Dispatchers.Default) {
            val tz = ZoneId.of(person.timezone)
            val utc = person.birthDateTime.atZone(tz).withZoneSameInstant(ZoneOffset.UTC).toLocalDateTime()
            val astroTime = Time(utc.year, utc.monthValue, utc.dayOfMonth, utc.hour, utc.minute, utc.second.toDouble())
            natalChartData = calculatePlanetaryPositions(astroTime, person.latitude, person.longitude)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OrbitSurfaceBg)
            .padding(horizontal = 12.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        // Header card
        OrbitDashboardCard(
            label = goal.displayName,
            labelColor = Color(0xFF6366F1),
            animationDelay = 0,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Text(text = goal.icon, fontSize = 28.sp)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Calendar View",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = OrbitOnSurface,
                    )
                    Text(
                        text = person.name,
                        fontSize = 13.sp,
                        color = OrbitOnSurfaceVariant,
                    )
                }
                OrbitIconBox(
                    icon = Icons.AutoMirrored.Filled.List,
                    tint = Color(0xFF6366F1),
                    size = 44.dp,
                    iconSize = 22.dp,
                    modifier = Modifier.clickable(onClick = onBackToResults),
                )
            }
        }

        // Calendar card
        OrbitDashboardCard(
            label = month.format(DateTimeFormatter.ofPattern("MMMM yyyy")),
            labelColor = Color(0xFF0EA5E9),
            animationDelay = 80,
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // Month navigation
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(
                        onClick = onPreviousMonth,
                        modifier = Modifier.size(36.dp),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Previous",
                            tint = Color(0xFF6366F1),
                            modifier = Modifier.size(18.dp),
                        )
                    }
                    Text(
                        text = month.format(DateTimeFormatter.ofPattern("MMMM yyyy")),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = OrbitOnSurface,
                    )
                    IconButton(
                        onClick = onNextMonth,
                        modifier = Modifier.size(36.dp),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Next",
                            tint = Color(0xFF6366F1),
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }

                // Day headers
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                ) {
                    listOf("S", "M", "T", "W", "T", "F", "S").forEach { day ->
                        Text(
                            text = day,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.Center,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = OrbitOnSurfaceVariant,
                        )
                    }
                }

                // Calendar grid
                val firstDay = dayRatings.first().date
                val startDayOffset = (firstDay.dayOfWeek.value % 7)

                LazyVerticalGrid(
                    columns = GridCells.Fixed(7),
                    modifier = Modifier.height(if (isTablet) 360.dp else 260.dp),
                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    items(startDayOffset) {
                        Box(modifier = Modifier.aspectRatio(1f))
                    }
                    items(dayRatings) { dayRating ->
                        DayCell(
                            dayRating = dayRating,
                            onClick = { selectedDay = dayRating },
                        )
                    }
                }
            }
        }

        // Legend card
        OrbitDashboardCard(
            label = "Legend",
            labelColor = Color(0xFF64748B),
            animationDelay = 160,
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    LegendDot("Power", Color(0xFFD8B4FE))
                    LegendDot("Great", Color(0xFFBBF7D0))
                    LegendDot("Good", Color(0xFFBAE6FD))
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    LegendDot("Neutral", Color(0xFFE5E7EB))
                    LegendDot("Caution", Color(0xFFFEF08A))
                    LegendDot("Avoid", Color(0xFFFECDD3))
                }
            }
        }

        // Selected day details
        selectedDay?.let { day ->
            DayDetailsCard(
                dayRating = day,
                natalChartData = natalChartData,
                person = person,
                onDismiss = { selectedDay = null },
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun LegendDot(label: String, color: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(color),
        )
        Text(
            text = label,
            fontSize = 11.sp,
            color = OrbitOnSurfaceVariant,
        )
    }
}

/**
 * Day cell — soft tonal background
 */
@Composable
private fun DayCell(
    dayRating: DayRating,
    onClick: () -> Unit,
) {
    val backgroundColor = when (dayRating.color) {
        DayColor.POWER_DAY -> Color(0xFFD8B4FE)
        DayColor.GREAT -> Color(0xFFBBF7D0)
        DayColor.GOOD -> Color(0xFFBAE6FD)
        DayColor.NEUTRAL -> Color(0xFFE5E7EB)
        DayColor.CAUTION -> Color(0xFFFEF08A)
        DayColor.AVOID -> Color(0xFFFECDD3)
    }

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = dayRating.date.dayOfMonth.toString(),
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = OrbitOnSurface,
        )
    }
}

/**
 * Day details — dashboard card with accent
 */
@Composable
private fun DayDetailsCard(
    dayRating: DayRating,
    natalChartData: NatalChartData? = null,
    person: Person? = null,
    onDismiss: () -> Unit,
) {
    val accentColor = when (dayRating.color) {
        DayColor.POWER_DAY -> Color(0xFF8B5CF6)
        DayColor.GREAT -> Color(0xFF10B981)
        DayColor.GOOD -> Color(0xFF3B82F6)
        DayColor.NEUTRAL -> Color(0xFF6B7280)
        DayColor.CAUTION -> Color(0xFFF59E0B)
        DayColor.AVOID -> Color(0xFFEF4444)
    }

    val colorLabel = when (dayRating.color) {
        DayColor.POWER_DAY -> "Power Day"
        DayColor.GREAT -> "Great"
        DayColor.GOOD -> "Good"
        DayColor.NEUTRAL -> "Neutral"
        DayColor.CAUTION -> "Caution"
        DayColor.AVOID -> "Avoid"
    }

    val alpha = remember { Animatable(0f) }
    LaunchedEffect(dayRating) {
        alpha.snapTo(0f)
        alpha.animateTo(1f, tween(250))
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { this.alpha = alpha.value },
    ) {
        OrbitDashboardCard(
            label = colorLabel,
            labelColor = accentColor,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = dayRating.date.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy")),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = OrbitOnSurface,
                    )
                    TextButton(onClick = onDismiss) {
                        Text("Close", fontSize = 13.sp, color = Color(0xFF6366F1))
                    }
                }

                // Score
                LinearProgressIndicator(
                    progress = { dayRating.score / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = accentColor,
                    trackColor = accentColor.copy(alpha = 0.12f),
                )

                Text(
                    text = "Score: ${dayRating.score}/100",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = accentColor,
                )

                // Factors
                if (dayRating.mainFactors.isNotEmpty()) {
                    OrbitListDivider()

                    dayRating.mainFactors.forEach { factor ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top,
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 6.dp)
                                    .size(4.dp)
                                    .clip(CircleShape)
                                    .background(accentColor.copy(alpha = 0.5f)),
                            )
                            Text(
                                text = factor,
                                fontSize = 13.sp,
                                color = OrbitOnSurfaceVariant,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }

                // Recommendation
                val recommendation = when (dayRating.color) {
                    DayColor.POWER_DAY -> "POWER DAY! Multiple strong transits make this exceptional."
                    DayColor.GREAT -> "Highly favorable — great day to proceed!"
                    DayColor.GOOD -> "Good energy — proceed with confidence."
                    DayColor.NEUTRAL -> "Neutral — no strong influences either way."
                    DayColor.CAUTION -> "Proceed with care — some challenging aspects."
                    DayColor.AVOID -> "Consider avoiding — unfavorable transits."
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(accentColor.copy(alpha = 0.08f))
                        .padding(14.dp),
                ) {
                    Text(
                        text = recommendation,
                        fontSize = 13.sp,
                        color = accentColor,
                        fontWeight = FontWeight.Medium,
                    )
                }

                // Transit chart for the selected day
                if (natalChartData != null) {
                    OrbitListDivider()

                    Text(
                        text = "Transit Chart",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = OrbitOnSurface,
                    )

                    val transitDateTime = dayRating.date.atTime(12, 0) // Noon on selected day
                    ChartCanvasView(
                        chartData = natalChartData,
                        selectedTransitDateTime = transitDateTime,
                        isTransitView = true,
                        person = person,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(16.dp)),
                    )
                }
            }
        }
    }
}
