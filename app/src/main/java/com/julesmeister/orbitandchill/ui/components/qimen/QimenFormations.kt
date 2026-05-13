package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.data.QimenPosition
import com.julesmeister.orbitandchill.ui.components.WavyDivider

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
fun TimingAnalysisCard(qimenChart: QimenChart) {
    val timing = calculateCurrentTiming(qimenChart)
    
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
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Current Window",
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
                text = "Best Activities Now",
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
        }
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

private fun calculateCurrentTiming(qimenChart: QimenChart): TimingInfo {
    val centerPalace = qimenChart.pan.find { it.position == 5 }
    val star = centerPalace?.fuShen ?: ""
    val god = centerPalace?.tian ?: ""
    val door = centerPalace?.ke ?: ""
    
    val (quality, advice, activities) = when {
        star.startsWith("天辅") || star.startsWith("天任") -> Triple(
            "Excellent",
            "Current moment highly favorable for new beginnings, partnerships, and major decisions.",
            listOf("Start new projects", "Sign important agreements", "Make key decisions", "Network strategically")
        )
        god.startsWith("值符") || god.startsWith("九天") -> Triple(
            "Excellent",
            "High energy period - ideal for ambitious ventures and public-facing activities.",
            listOf("Launch initiatives", "Present ideas", "Seek promotions", "Take leadership")
        )
        door.startsWith("生") || door.startsWith("开") -> Triple(
            "Good",
            "Stable energy supporting growth and new opportunities.",
            listOf("Build relationships", "Plan long-term", "Invest in self", "Expand network")
        )
        god.startsWith("值") || star.startsWith("天") -> Triple(
            "Good",
            "Balanced period - good for routine tasks and steady progress.",
            listOf("Complete pending work", "Maintain routines", "Review goals", "Organize files")
        )
        else -> Triple(
            "Poor",
            "Low energy period - focus on rest and internal reflection.",
            listOf("Rest and recharge", "Meditate", "Review past lessons", "Plan quietly")
        )
    }
    
    val windowName = when {
        god.startsWith("值符") -> "值符时 Value God Hour"
        god.startsWith("九天") -> "九天时 Heaven Nine Hour"
        god.startsWith("九地") -> "九地时 Earth Nine Hour"
        star.startsWith("天辅") -> "天辅时 Assistant Heaven Hour"
        star.startsWith("天任") -> "天任时 Responsibility Hour"
        else -> "平常时段 Normal Period"
    }
    
    return TimingInfo(windowName, quality, advice, activities)
}