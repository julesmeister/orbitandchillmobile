package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.transit.CompactTimeNavigatorSlider
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun GeJuFormationsCard(qimenChart: QimenChart) {
    val formations = calculateGeJuFormations(qimenChart)
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "格局 Ge Ju Formations", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            if (formations.isEmpty()) {
                Text(text = "No special formations detected in current chart.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            } else {
                formations.forEach { (name, description, isFavorable) ->
                    Surface(
                        color = if (isFavorable) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f) else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = if (isFavorable) "✓" else "⚠",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isFavorable) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                            )
                            Column {
                                Text(text = name, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                Text(text = description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TimingAnalysisCard(qimenChart: QimenChart, timezone: String) {
    var selectedDateTime by remember { mutableStateOf(LocalDateTime.now()) }
    var selectedTimeSpan by remember { mutableStateOf(TimeSpan.ONE_MONTH) }
    val timing = calculateTimingForDateTime(selectedDateTime, timezone, qimenChart)
    val weekHeatmap = remember(selectedDateTime, qimenChart, timezone) {
        generateWeeklyHeatmap(selectedDateTime, qimenChart, timezone)
    }
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "时机 Timing Analysis", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val timeSpans = listOf(TimeSpan.ONE_DAY, TimeSpan.ONE_WEEK, TimeSpan.ONE_MONTH, TimeSpan.THREE_MONTHS, TimeSpan.ONE_YEAR)
                timeSpans.forEach { span ->
                    val isSelected = span == selectedTimeSpan
                    Surface(
                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.weight(1f).clickable { selectedTimeSpan = span }
                    ) {
                        Text(
                            text = span.label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 6.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
            val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy h:mm a")
            Text(
                text = selectedDateTime.format(formatter),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            CompactTimeNavigatorSlider(
                selectedDateTime = selectedDateTime,
                onDateTimeChange = { selectedDateTime = it },
                selectedTimeSpan = selectedTimeSpan,
                showDateLabel = false
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Energy Window", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(
                        text = timing.window,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = when (timing.quality) {
                            "Excellent" -> MaterialTheme.colorScheme.primary
                            "Good" -> MaterialTheme.colorScheme.tertiary
                            "Poor" -> MaterialTheme.colorScheme.error
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
                Surface(
                    color = when (timing.quality) {
                        "Excellent" -> MaterialTheme.colorScheme.primaryContainer
                        "Good" -> MaterialTheme.colorScheme.tertiaryContainer
                        "Poor" -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    },
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = timing.quality,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        color = when (timing.quality) {
                            "Excellent" -> MaterialTheme.colorScheme.onPrimaryContainer
                            "Good" -> MaterialTheme.colorScheme.onTertiaryContainer
                            "Poor" -> MaterialTheme.colorScheme.onErrorContainer
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }
            Text(text = timing.advice, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            WavyDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)
            Text(text = "Best Activities", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            timing.bestActivities.forEach { activity ->
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary))
                    Text(text = activity, style = MaterialTheme.typography.bodySmall)
                }
            }
            WavyDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)
            Text(text = "Weekly Energy Heatmap", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            WeeklyHeatmapTable(weekHeatmap, onCellClick = { selectedDateTime = it })
        }
    }
}

@Composable
private fun WeeklyHeatmapTable(heatmap: WeekHeatmap, onCellClick: (LocalDateTime) -> Unit) {
    val selectedHours = listOf(0, 3, 6, 9, 12, 15, 18, 21)
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(1.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.weight(0.22f))
            selectedHours.forEach { h ->
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    Text(
                        text = if (h == 0) "0" else if (h < 12) "${h}a" else if (h == 12) "12p" else "${h - 12}p",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
            Box(modifier = Modifier.weight(0.6f), contentAlignment = Alignment.CenterEnd) {
                Text("Day", style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
        }
        heatmap.weekDays.forEach { day ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(1.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(0.22f)) {
                    Text(text = day.dayLabel, style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp), fontWeight = FontWeight.SemiBold, lineHeight = 12.sp)
                    Text(text = day.dateLabel, style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp), color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 11.sp)
                }
                selectedHours.forEach { h ->
                    val score = day.hourScores[h]
                    HeatmapCell(
                        score = score,
                        onCellClick = { onCellClick(day.dateTime.withHour(h)) },
                        modifier = Modifier.weight(1f).aspectRatio(1f)
                    )
                }
                Box(modifier = Modifier.weight(0.6f), contentAlignment = Alignment.CenterEnd) {
                    Text(
                        text = String.format("%.0f", day.score * 100),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        fontWeight = FontWeight.Bold,
                        color = when {
                            day.score >= 0.7f -> MaterialTheme.colorScheme.primary
                            day.score >= 0.4f -> MaterialTheme.colorScheme.tertiary
                            else -> MaterialTheme.colorScheme.error
                        }
                    )
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth().padding(top = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Low", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("High", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun HeatmapCell(score: Float, onCellClick: () -> Unit, modifier: Modifier = Modifier) {
    val color = when {
        score >= 0.8f -> MaterialTheme.colorScheme.primary
        score >= 0.6f -> MaterialTheme.colorScheme.primary.copy(alpha = 0.65f)
        score >= 0.4f -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.55f)
        score >= 0.2f -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(3.dp))
            .background(color)
            .clickable(onClick = onCellClick)
    )
}