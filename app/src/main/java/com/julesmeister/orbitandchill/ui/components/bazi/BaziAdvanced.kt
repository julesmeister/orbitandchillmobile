package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.ui.components.AccentSectionCard
import com.julesmeister.orbitandchill.ui.components.CompactInfoButton
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.TintedChip
import com.julesmeister.orbitandchill.ui.components.TintedCircleText
import com.julesmeister.orbitandchill.ui.components.TintedItem

@Composable
fun BaziLuckPillars(baziChart: BaziChart, currentAge: Int, onLuckPillarInfoClick: () -> Unit = {}) {
    val luckPillars = baziChart.summary.luckPillars
    AccentSectionCard(label = "Luck Pillars", accent = OrbitAccent.Violet) {
        SectionIntro(text = "10-year cycles", infoLabel = "Luck Pillars", onInfoClick = onLuckPillarInfoClick)
        luckPillars.take(4).forEach { luckPillar ->
            val ageRange = "${luckPillar.ageStart}-${luckPillar.ageStart + 9}"
            val isCurrent = currentAge in luckPillar.ageStart..(luckPillar.ageStart + 9)
            val tint = luckPillar.pillar.stem.element.color
            TintedItem(tint = tint, active = isCurrent) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TintedCircleText(text = luckPillar.pillar.stem.chinese, tint = tint)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = luckPillar.pillar.displayName, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = tint)
                        Text(text = "Ages $ageRange", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    TintedChip(text = if (isCurrent) "NOW" else "10-YEAR", tint = if (isCurrent) OrbitAccent.Violet else tint)
                }
            }
        }
    }
}

@Composable
fun BaziHiddenStems(baziChart: BaziChart, onHiddenStemInfoClick: () -> Unit = {}) {
    val hiddenStems = baziChart.summary.hiddenStems
    AccentSectionCard(label = "Hidden Stems", accent = OrbitAccent.Teal) {
        SectionIntro(text = "Secret talents", infoLabel = "Hidden Stems", onInfoClick = onHiddenStemInfoClick)
        hiddenStems.forEach { hiddenStem ->
            val tint = hiddenStem.element.color
            TintedItem(tint = tint) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TintedCircleText(text = hiddenStem.branch.chinese, tint = tint)
                    Text(text = hiddenStem.trait, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f))
                    TintedChip(text = hiddenStem.hiddenStem.chinese, tint = tint)
                }
            }
        }
    }
}

@Composable
private fun SectionIntro(text: String, infoLabel: String, onInfoClick: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(text = text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f))
        CompactInfoButton(text = infoLabel, onClick = onInfoClick)
    }
}