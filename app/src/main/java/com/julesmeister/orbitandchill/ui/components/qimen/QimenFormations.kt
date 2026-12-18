package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.transit.CompactTimeNavigatorSlider
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import com.julesmeister.orbitandchill.ui.components.AccentSectionCard
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.OrbitAlphaItemFill
import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import com.julesmeister.orbitandchill.ui.components.TintedChip
import com.julesmeister.orbitandchill.ui.components.TintedCircleText
import com.julesmeister.orbitandchill.ui.components.TintedItem
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun GeJuFormationsCard(qimenChart: QimenChart) {
    val formations = calculateGeJuFormations(qimenChart)
    AccentSectionCard(label = "格局 Ge Ju Formations", accent = OrbitAccent.Amber) {
        if (formations.isEmpty()) {
            Text(text = "No special formations detected in current chart.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        } else {
            formations.forEach { (name, description, isFavorable) ->
                val tint = if (isFavorable) OrbitAccent.Positive else OrbitAccent.Negative
                TintedItem(tint = tint) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        TintedCircleText(text = if (isFavorable) "✓" else "!", tint = tint)
                        Text(text = name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                        TintedChip(text = if (isFavorable) "FAVORABLE" else "CAUTION", tint = tint)
                    }
                    Text(text = description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
    val qualityColor = when (timing.quality) {
        "Excellent" -> OrbitAccent.Positive
        "Good" -> OrbitAccent.Amber
        "Poor" -> OrbitAccent.Negative
        else -> MaterialTheme.colorScheme.outline
    }
    AccentSectionCard(label = "时机 Timing Analysis", accent = OrbitAccent.Violet, spacing = 12.dp) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val timeSpans = listOf(TimeSpan.ONE_DAY, TimeSpan.ONE_WEEK, TimeSpan.ONE_MONTH, TimeSpan.THREE_MONTHS, TimeSpan.ONE_YEAR)
                timeSpans.forEach { span ->
                    val isSelected = span == selectedTimeSpan
                    Surface(
                        color = if (isSelected) OrbitAccent.Violet else OrbitAccent.Violet.copy(alpha = OrbitAlphaItemFill),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.weight(1f).selectable(selected = isSelected, role = Role.RadioButton, onClick = { selectedTimeSpan = span })
                    ) {
                        Text(
                            text = span.label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) OrbitWhite else OrbitAccent.Violet,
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
            TintedItem(tint = qualityColor) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Energy Window", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            text = timing.window,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = qualityColor
                        )
                    }
                    TintedChip(text = timing.quality.uppercase(), tint = qualityColor)
                }
                Text(text = timing.advice, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text(text = "Best Activities", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            TintedItem(tint = OrbitAccent.Emerald, spacing = 4.dp) {
                timing.bestActivities.forEach { activity ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(OrbitAccent.Emerald))
                        Text(text = activity, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            WavyDivider(color = OrbitAccent.Violet.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)
            Text(text = "Weekly Energy Heatmap", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            WeeklyHeatmapTable(weekHeatmap, onCellClick = { selectedDateTime = it })
    }
}

@Composable
private fun WeeklyHeatmapTable(heatmap: WeekHeatmap, onCellClick: (LocalDateTime) -> Unit) {
    val selectedHours = listOf(0, 3, 6, 9, 12, 15, 18, 21)
    val hourLabels = mapOf(0 to "12:00a", 3 to "3:00a", 6 to "6:00a", 9 to "9:00a", 12 to "12:00p", 15 to "3:00p", 18 to "6:00p", 21 to "9:00p")
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.width(52.dp))
            selectedHours.forEach { h ->
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    Text(
                        text = hourLabels[h] ?: "",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
            Spacer(modifier = Modifier.width(32.dp))
        }
        heatmap.weekDays.forEach { day ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.width(52.dp)) {
                    Text(text = day.dayLabel, style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp), fontWeight = FontWeight.SemiBold, lineHeight = 14.sp)
                    Text(text = day.dateLabel, style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp), color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 12.sp)
                }
                selectedHours.forEach { h ->
                    val score = day.hourScores[h]
                    HeatmapCell(
                        score = score,
                        contentDescription = "${day.dayLabel}, ${day.dateLabel}, ${heatmap.hoursOfDay[h]}, score ${(score * 100).toInt()} percent",
                        onCellClick = { onCellClick(day.dateTime.withHour(h)) },
                        modifier = Modifier.weight(1f).height(28.dp)
                    )
                }
                Box(modifier = Modifier.width(32.dp), contentAlignment = Alignment.Center) {
                    Text(
                        text = String.format("%.0f", day.score * 100),
                        style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.sp),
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
private fun HeatmapCell(
    score: Float,
    contentDescription: String,
    onCellClick: () -> Unit,
    modifier: Modifier = Modifier
) {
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
            .semantics {
                this.contentDescription = contentDescription
                role = Role.Button
            }
            .clickable(onClick = onCellClick)
    )
}