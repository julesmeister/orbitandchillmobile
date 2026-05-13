package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.service.bazi.BaziInterpretations
import com.julesmeister.orbitandchill.ui.components.WavyDivider

@Composable
fun BaziPillarInterpretations(baziChart: BaziChart) {
    val pillars = listOf("Year" to baziChart.yearPillar, "Month" to baziChart.monthPillar, "Day" to baziChart.dayPillar, "Hour" to baziChart.hourPillar)
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = "Pillar Meanings", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            pillars.forEach { (name, pillar) ->
                val meaning = when (name) { "Year" -> "Ancestral legacy, father, early childhood" "Month" -> "Parents, family, upbringing" "Day" -> "You (Day Master), career, spouse" "Hour" -> "Children, later life, public face" else -> "" }
                Column {
                    Text(text = name, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = pillar.branchElement.color)
                    Text(text = "${pillar.stem.chinese} ${pillar.branch.chinese} — $meaning", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun BaziWesternMapping(baziChart: BaziChart) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(text = "Western Astrology", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onTertiaryContainer)
            Text(text = BaziInterpretations.getWesternMappingExplanation(), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f))
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = BaziInterpretations.getPillarWesternMapping(baziChart.yearPillar, baziChart.monthPillar, baziChart.dayPillar, baziChart.hourPillar), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onTertiaryContainer)
        }
    }
}

@Composable
fun BaziCharacterTraits(baziChart: BaziChart) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = "Character Traits", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f), shape = RoundedCornerShape(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = "Year", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Text(text = BaziInterpretations.getCharacterTraits(baziChart.yearPillar, baziChart.monthPillar, baziChart.dayPillar, baziChart.hourPillar).substringBefore(". Hour"), style = MaterialTheme.typography.bodySmall)
                }
            }
            Surface(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f), shape = RoundedCornerShape(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = "Hour", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                    Text(text = BaziInterpretations.getCharacterTraits(baziChart.yearPillar, baziChart.monthPillar, baziChart.dayPillar, baziChart.hourPillar).substringAfter("expression: "), style = MaterialTheme.typography.bodySmall)
                }
            }
            WavyDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)
            Text(text = "Talents", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurfaceVariant)
            val talents = BaziInterpretations.getTalentsGifts(baziChart.dayPillar, baziChart.hourPillar)
            Text(text = talents.substringAfter("Day Pillar (core): ").substringBefore(". Hour"), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            Text(text = talents.substringAfter("Hour Pillar (hidden): "), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
fun BaziActionableAdvice(baziChart: BaziChart) {
    val summary = baziChart.summary
    val advice = BaziInterpretations.getActionableAdvice(baziChart.dayMasterElement, summary.dominantElement, summary.weakElement)
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = "Your Path Forward", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            val strengthText = advice.substringAfter("USE YOUR STRENGTH: ").substringBefore(" $")
            val avoidText = advice.substringAfter("AVOID: ").substringBefore(" $")
            val developText = advice.substringAfter("DEVELOP: ")
            Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f), shape = RoundedCornerShape(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = "DO", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.background(MaterialTheme.colorScheme.primary, RoundedCornerShape(4.dp)).padding(horizontal = 6.dp, vertical = 2.dp))
                    Text(text = strengthText, style = MaterialTheme.typography.bodySmall)
                }
            }
            Surface(color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f), shape = RoundedCornerShape(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = "AVOID", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error, modifier = Modifier.background(MaterialTheme.colorScheme.error.copy(alpha = 0.2f), RoundedCornerShape(4.dp)).padding(horizontal = 6.dp, vertical = 2.dp))
                    Text(text = avoidText, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Surface(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f), shape = RoundedCornerShape(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = "GROW", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.tertiary, modifier = Modifier.background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f), RoundedCornerShape(4.dp)).padding(horizontal = 6.dp, vertical = 2.dp))
                    Text(text = developText, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun BaziLifeStage(baziChart: BaziChart, currentAge: Int) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(text = "Life Stage Guidance", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(text = BaziInterpretations.getLifeStageGuidance(currentAge, baziChart.dayMasterElement), style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun BaziElementAnalysis(baziChart: BaziChart) {
    val summary = baziChart.summary
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = "Element Analysis", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(text = "Season: ${summary.season}", style = MaterialTheme.typography.bodyMedium)
            Row(modifier = Modifier.fillMaxWidth().height(24.dp), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                summary.elementBalance.forEach { (element, count) ->
                    val weight = (count * 20).coerceIn(5, 100)
                    androidx.compose.foundation.layout.Box(modifier = Modifier.weight(weight.toFloat()).fillMaxWidth().height(24.dp).clip(RoundedCornerShape(4.dp)).background(element.color))
                }
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                summary.elementBalance.forEach { (element, count) ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = element.chinese, style = MaterialTheme.typography.labelMedium, color = element.color, fontWeight = FontWeight.Bold)
                        Text(text = "$count", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            if (summary.dominantElement != null && summary.weakElement != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(text = "Strongest", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(text = "${summary.dominantElement.chinese} ${summary.dominantElement.name}", style = MaterialTheme.typography.bodyMedium, color = summary.dominantElement.color, fontWeight = FontWeight.Medium)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(text = "Weakest", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(text = "${summary.weakElement.chinese} ${summary.weakElement.name}", style = MaterialTheme.typography.bodyMedium, color = summary.weakElement.color, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}