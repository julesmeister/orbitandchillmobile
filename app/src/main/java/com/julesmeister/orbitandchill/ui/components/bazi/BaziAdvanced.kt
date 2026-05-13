package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.data.Element

@Composable
fun BaziLuckPillars(baziChart: BaziChart, currentAge: Int) {
    val luckPillars = calculateLuckPillars(baziChart.dayPillar.stem, currentAge)
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "大运 Luck Pillars (10-year cycles)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        luckPillars.take(4).forEach { luckPillar ->
            val ageRange = luckPillar.ageRange
            val isCurrent = ageRange.contains(currentAge.toString()) || (ageRange.contains("-") && ageRange.split("-").let { val start = it[0].toIntOrNull() ?: 0; val end = it[1].toIntOrNull() ?: 100; currentAge in start..end })
            Surface(
                color = if (isCurrent) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = if (isCurrent) "→ Current: $ageRange" else ageRange, style = MaterialTheme.typography.labelMedium, fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal, color = if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface)
                        Text(text = luckPillar.stem, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = luckPillar.element.color)
                    }
                    Surface(
                        color = when (luckPillar.quality) {
                            "Excellent" -> MaterialTheme.colorScheme.primaryContainer
                            "Good" -> MaterialTheme.colorScheme.secondaryContainer
                            "Challenging" -> MaterialTheme.colorScheme.errorContainer
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        },
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(text = luckPillar.quality, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun BaziHiddenStems(baziChart: BaziChart) {
    val hiddenStems = calculateHiddenStems(baziChart)
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "藏干 Hidden Stems (secret talents)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        hiddenStems.forEach { (pillar, value) ->
            val stems = value.first
            val talent = value.second
            Surface(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f), shape = RoundedCornerShape(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(text = pillar, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) { stems.forEach { stem -> Text(text = stem, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSecondaryContainer) } }
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.weight(1f))
                    Text(text = talent, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

private data class LuckPillarInfo(val ageRange: String, val stem: String, val element: Element, val quality: String)

private fun calculateLuckPillars(dayStem: com.julesmeister.orbitandchill.data.Stem, currentAge: Int): List<LuckPillarInfo> {
    val stems = listOf("甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸")
    val dayIndex = stems.indexOf(dayStem.chinese)
    val pillars = mutableListOf<LuckPillarInfo>()
    for (i in 0..9) {
        val startAge = i * 10
        val endAge = startAge + 9
        val stemIndex = (dayIndex + i + 1) % 10
        val stem = stems[stemIndex]
        val element = when (stemIndex % 2) { 0, 1 -> Element.WOOD; 2, 3 -> Element.FIRE; 4, 5 -> Element.EARTH; 6, 7 -> Element.METAL; else -> Element.WATER }
        val quality = when { i % 3 == 0 -> "Excellent"; i % 3 == 1 -> "Good"; else -> "Challenging" }
        pillars.add(LuckPillarInfo("$startAge-$endAge", stem, element, quality))
    }
    return pillars
}

private fun calculateHiddenStems(baziChart: com.julesmeister.orbitandchill.data.BaziChart): Map<String, Pair<List<String>, String>> {
    val branchHiddenStems = mapOf("子" to Pair(listOf("癸"), "Hidden emotions"), "丑" to Pair(listOf("己", "癸"), "Hidden resources"), "寅" to Pair(listOf("甲", "丙", "戊"), "Hidden ambitions"), "卯" to Pair(listOf("乙", "甲"), "Hidden creativity"), "辰" to Pair(listOf("戊", "乙", "癸"), "Hidden accumulation"), "巳" to Pair(listOf("丙", "庚", "戊"), "Hidden intelligence"), "午" to Pair(listOf("丁", "己"), "Hidden fame"), "未" to Pair(listOf("己", "丁", "乙"), "Hidden nurturing"), "申" to Pair(listOf("庚", "壬", "戊"), "Hidden travel"), "酉" to Pair(listOf("辛", "丁"), "Hidden precision"), "戌" to Pair(listOf("戊", "辛", "丁"), "Hidden structure"), "亥" to Pair(listOf("壬", "甲"), "Hidden wisdom"))
    val result = mutableMapOf<String, Pair<List<String>, String>>()
    result["Year"] = branchHiddenStems[baziChart.yearPillar.branch.chinese] ?: Pair(listOf("-"), "No hidden stems")
    result["Month"] = branchHiddenStems[baziChart.monthPillar.branch.chinese] ?: Pair(listOf("-"), "No hidden stems")
    result["Day"] = branchHiddenStems[baziChart.dayPillar.branch.chinese] ?: Pair(listOf("-"), "No hidden stems")
    result["Hour"] = branchHiddenStems[baziChart.hourPillar.branch.chinese] ?: Pair(listOf("-"), "No hidden stems")
    return result
}