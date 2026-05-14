package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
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
import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.data.QimenPosition
import com.julesmeister.orbitandchill.service.QimenCalculationService
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.transit.CompactTimeNavigatorSlider
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun GeJuFormationsCard(qimenChart: QimenChart) {
    val formations = calculateGeJuFormations(qimenChart.pan)

    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "格局 Ge Ju Formations",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            if (formations.isEmpty()) {
                Text(
                    text = "No special formations detected in current chart.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                formations.forEach { (name, description, isFavorable) ->
                    Surface(
                        color = if (isFavorable) 
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                        else 
                            MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f),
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
                                color = if (isFavorable) 
                                    MaterialTheme.colorScheme.primary 
                                else 
                                    MaterialTheme.colorScheme.error
                            )
                            Column {
                                Text(
                                    text = name,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TimingAnalysisCard(qimenChart: QimenChart, birthDateTime: LocalDateTime, timezone: String) {
    var selectedDateTime by remember { mutableStateOf(LocalDateTime.now()) }
    var selectedTimeSpan by remember { mutableStateOf(TimeSpan.ONE_MONTH) }
    
    val timing = calculateTimingForDateTime(selectedDateTime, birthDateTime, timezone)
    val monthlyHeatmap = remember(selectedTimeSpan, birthDateTime, timezone) {
        generateMonthlyHeatmap(birthDateTime, timezone)
    }
    
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "时机 Timing Analysis",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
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
                        modifier = Modifier
                            .weight(1f)
                            .clickable { selectedTimeSpan = span }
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
                selectedTimeSpan = selectedTimeSpan
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Energy Window",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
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
            
            Text(
                text = timing.advice,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            WavyDivider(
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                amplitude = 2.dp,
                wavelength = 15.dp
            )
            
            Text(
                text = "Best Activities",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold
            )
            
            timing.bestActivities.forEach { activity ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                    )
                    Text(
                        text = activity,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            
            WavyDivider(
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                amplitude = 2.dp,
                wavelength = 15.dp
            )
            
            Text(
                text = "Monthly Energy Heatmap (12 months)",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold
            )
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                monthlyHeatmap.forEach { (monthName, score) ->
                    MonthlyHeatmapCell(monthName, score)
                }
            }
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Low", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("High", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun MonthlyHeatmapCell(monthName: String, score: Float) {
    val color = when {
        score >= 0.8f -> MaterialTheme.colorScheme.primary
        score >= 0.6f -> MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
        score >= 0.4f -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.6f)
        score >= 0.2f -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
        modifier = Modifier.width(48.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = String.format("%.0f", score * 100),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = if (score >= 0.4f) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            text = monthName,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private data class TimingInfo(
    val window: String,
    val quality: String,
    val advice: String,
    val bestActivities: List<String>
)

private fun calculateGeJuFormations(pan: List<QimenPosition>): List<Triple<String, String, Boolean>> {
    val formations = mutableListOf<Triple<String, String, Boolean>>()
    
    if (pan.isEmpty()) return formations
    
    pan.forEach { pos ->
        if (pos.tian.startsWith("六") || pos.fuShen.contains("辅")) {
            formations.add(Triple("六合 Formation", "Harmony and cooperation energy present", true))
        }
        if (pos.tian.startsWith("白")) {
            formations.add(Triple("白虎 Xing Sun", "Power and authority, but potential conflicts", false))
        }
        if (pos.tian.startsWith("腾")) {
            formations.add(Triple("腾蛇 Transformation", "Hidden, winding energy - caution needed", false))
        }
        if (pos.tian.startsWith("九") && pos.tian.length > 1 && pos.tian[1] == '天') {
            formations.add(Triple("九天 Heaven", "High visibility, ambitious energy", true))
        }
        if (pos.tian.startsWith("九") && pos.tian.length > 1 && pos.tian[1] == '地') {
            formations.add(Triple("九地 Earth", "Stable, grounding energy", true))
        }
    }
    
    return formations.distinctBy { it.first }.take(4)
}

private fun calculateTimingForDateTime(dateTime: LocalDateTime, birthDateTime: LocalDateTime, timezone: String): TimingInfo {
    val tempChart = QimenCalculationService.calculateChart(dateTime, timezone)
    val centerPalace = tempChart.pan.find { it.position == 5 }
    val star = centerPalace?.fuShen ?: ""
    val god = centerPalace?.tian ?: ""
    val door = centerPalace?.ke ?: ""
    
    val hour = dateTime.hour
    val dayOfWeek = dateTime.dayOfWeek.value
    val month = dateTime.monthValue
    
    val hourQuality = when (hour) {
        in 5..7, in 11..13, in 17..19 -> 0.9f
        in 3..5, in 9..11, in 15..17, in 21..23 -> 0.7f
        else -> 0.4f
    }
    
    val monthQuality = when (month) {
        in 2..4 -> 0.85f
        in 5..7 -> 0.75f
        in 8..10 -> 0.65f
        else -> 0.5f
    }
    
    val dayQuality = when (dayOfWeek) {
        1, 3, 5 -> 0.8f
        2, 4 -> 0.7f
        else -> 0.6f
    }
    
    val chartQuality = when {
        star.startsWith("天辅") || star.startsWith("天任") -> 0.95f
        god.startsWith("值符") || god.startsWith("九天") -> 0.9f
        door.startsWith("生") || door.startsWith("开") -> 0.75f
        god.startsWith("值") || star.startsWith("天") -> 0.65f
        else -> 0.4f
    }
    
    val overallScore = (hourQuality * 0.25f + monthQuality * 0.25f + dayQuality * 0.2f + chartQuality * 0.3f).coerceIn(0f, 1f)
    
    val (quality, advice, activities) = when {
        overallScore >= 0.85f -> Triple(
            "Excellent",
            "Peak energy window - highly favorable for major decisions, launches, and bold moves.",
            listOf("Start new projects", "Sign important agreements", "Make key decisions", "Network strategically")
        )
        overallScore >= 0.7f -> Triple(
            "Good",
            "Strong supportive energy - good for growth, partnerships, and steady progress.",
            listOf("Build relationships", "Plan long-term", "Invest in self", "Expand network")
        )
        overallScore >= 0.5f -> Triple(
            "Moderate",
            "Balanced period - focus on routine tasks, review, and preparation.",
            listOf("Complete pending work", "Maintain routines", "Review goals", "Organize files")
        )
        else -> Triple(
            "Poor",
            "Low energy window - rest, reflect, and avoid major commitments.",
            listOf("Rest and recharge", "Meditate", "Review past lessons", "Plan quietly")
        )
    }
    
    val windowName = when {
        god.startsWith("值符") -> "值符时 Value God Hour"
        god.startsWith("九天") -> "九天时 Heaven Nine Hour"
        god.startsWith("九地") -> "九地时 Earth Nine Hour"
        star.startsWith("天辅") -> "天辅时 Assistant Heaven Hour"
        star.startsWith("天任") -> "天任时 Responsibility Hour"
        hour in 5..7 -> "卯时 Dawn Window"
        hour in 11..13 -> "午时 Noon Window"
        hour in 17..19 -> "酉时 Sunset Window"
        else -> "平常时段 Normal Period"
    }
    
    return TimingInfo(windowName, quality, advice, activities)
}

private fun generateMonthlyHeatmap(birthDateTime: LocalDateTime, timezone: String): List<Pair<String, Float>> {
    val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
    val currentYear = LocalDateTime.now().year
    
    return months.mapIndexed { index, monthName ->
        val midMonthDateTime = LocalDateTime.of(currentYear, index + 1, 15, 12, 0)
        val chart = QimenCalculationService.calculateChart(midMonthDateTime, timezone)
        val centerPalace = chart.pan.find { it.position == 5 }
        val star = centerPalace?.fuShen ?: ""
        val god = centerPalace?.tian ?: ""
        val door = centerPalace?.ke ?: ""
        
        val score = when {
            star.startsWith("天辅") || star.startsWith("天任") -> 0.95f
            god.startsWith("值符") || god.startsWith("九天") -> 0.9f
            door.startsWith("生") || door.startsWith("开") -> 0.75f
            god.startsWith("值") || star.startsWith("天") -> 0.65f
            star.startsWith("天蓬") || god.startsWith("白虎") -> 0.3f
            else -> 0.5f
        }
        
        monthName to score
    }
}