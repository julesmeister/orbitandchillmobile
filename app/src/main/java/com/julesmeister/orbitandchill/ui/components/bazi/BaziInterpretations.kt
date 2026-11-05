package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.service.bazi.BaziInterpretations
import com.julesmeister.orbitandchill.ui.components.AccentSectionCard
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.TintedChip
import com.julesmeister.orbitandchill.ui.components.TintedCircleText
import com.julesmeister.orbitandchill.ui.components.TintedItem

@Composable
fun BaziPillarInterpretations(baziChart: BaziChart) {
    val pillars = listOf("Year" to baziChart.yearPillar, "Month" to baziChart.monthPillar, "Day" to baziChart.dayPillar, "Hour" to baziChart.hourPillar)
    AccentSectionCard(label = "Pillar Meanings", accent = OrbitAccent.Indigo) {
        pillars.forEach { (name, pillar) ->
            val meaning = when (name) { "Year" -> "Ancestral legacy, father, early childhood" "Month" -> "Parents, family, upbringing" "Day" -> "You (Day Master), career, spouse" "Hour" -> "Children, later life, public face" else -> "" }
            val tint = pillar.branchElement.color
            TintedItem(tint = tint) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TintedCircleText(text = pillar.stem.chinese, tint = tint)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "$name Pillar", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        Text(text = meaning, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    TintedChip(text = "${pillar.stem.chinese}${pillar.branch.chinese}", tint = tint)
                }
            }
        }
    }
}

@Composable
fun BaziCharacterTraits(baziChart: BaziChart) {
    val traits = BaziInterpretations.getCharacterTraits(baziChart.yearPillar, baziChart.monthPillar, baziChart.dayPillar, baziChart.hourPillar)
    val talents = BaziInterpretations.getTalentsGifts(baziChart.dayPillar, baziChart.hourPillar)
    AccentSectionCard(label = "Character Traits", accent = OrbitAccent.Pink) {
        LabeledTint(label = "Year", tint = OrbitAccent.Indigo, text = traits.substringBefore(". Hour"))
        LabeledTint(label = "Hour", tint = OrbitAccent.Violet, text = traits.substringAfter("expression: "))
        Text(text = "Talents", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurfaceVariant)
        LabeledTint(label = "Core", tint = OrbitAccent.Pink, text = talents.substringAfter("Day Pillar (core): ").substringBefore(". Hour"))
        LabeledTint(label = "Hidden", tint = OrbitAccent.Teal, text = talents.substringAfter("Hour Pillar (hidden): "))
    }
}

@Composable
private fun LabeledTint(label: String, tint: Color, text: String) {
    TintedItem(tint = tint) {
        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            TintedChip(text = label.uppercase(), tint = tint)
            Text(text = text, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun BaziActionableAdvice(baziChart: BaziChart) {
    val advice = baziChart.summary.actionableAdvice
    AccentSectionCard(label = "Your Path Forward", accent = OrbitAccent.Orange) {
        LabeledTint(label = "Do", tint = OrbitAccent.Positive, text = advice.strength)
        LabeledTint(label = "Avoid", tint = OrbitAccent.Negative, text = advice.avoidItems.joinToString(", "))
        LabeledTint(label = "Grow", tint = OrbitAccent.Amber, text = advice.develop)
    }
}

@Composable
fun BaziLifeStage(baziChart: BaziChart, currentAge: Int) {
    AccentSectionCard(label = "Life Stage Guidance", accent = OrbitAccent.Amber) {
        TintedItem(tint = OrbitAccent.Amber) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TintedCircleText(text = "$currentAge", tint = OrbitAccent.Amber)
                Text(text = "Age $currentAge", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            }
            Text(text = BaziInterpretations.getLifeStageGuidance(currentAge, baziChart.dayMasterElement), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun BaziElementAnalysis(baziChart: BaziChart) {
    val summary = baziChart.summary
    AccentSectionCard(label = "Element Analysis", accent = OrbitAccent.Emerald, spacing = 12.dp) {
        Text(text = "Season: ${summary.season}", style = MaterialTheme.typography.bodyMedium)
        Row(modifier = Modifier.fillMaxWidth().height(24.dp), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            summary.elementBalance.forEach { (element, count) ->
                val weight = (count * 20).coerceIn(5, 100)
                Box(modifier = Modifier.weight(weight.toFloat()).fillMaxWidth().height(24.dp).clip(RoundedCornerShape(4.dp)).background(element.color))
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
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ElementExtreme(label = "Strongest", text = "${summary.dominantElement.chinese} ${summary.dominantElement.name}", tint = summary.dominantElement.color, modifier = Modifier.weight(1f))
                ElementExtreme(label = "Weakest", text = "${summary.weakElement.chinese} ${summary.weakElement.name}", tint = summary.weakElement.color, modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun ElementExtreme(label: String, text: String, tint: Color, modifier: Modifier) {
    TintedItem(tint = tint, modifier = modifier, spacing = 2.dp) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = text, style = MaterialTheme.typography.bodyMedium, color = tint, fontWeight = FontWeight.SemiBold)
    }
}