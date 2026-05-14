package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
fun BaziLuckPillars(baziChart: BaziChart, currentAge: Int, onLuckPillarInfoClick: () -> Unit = {}) {
    val luckPillars = baziChart.summary.luckPillars
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text(text = "大运 Luck Pillars (10-year cycles)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            IconButton(onClick = onLuckPillarInfoClick) {
                Icon(imageVector = Icons.Default.Info, contentDescription = "Learn about Luck Pillars", tint = MaterialTheme.colorScheme.primary)
            }
        }
        luckPillars.take(4).forEach { luckPillar ->
            val ageRange = "${luckPillar.ageStart}-${luckPillar.ageStart + 9}"
            val isCurrent = currentAge in luckPillar.ageStart..(luckPillar.ageStart + 9)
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
                        Text(text = luckPillar.pillar.displayName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = luckPillar.pillar.stem.element.color)
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(text = "10-Year", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun BaziHiddenStems(baziChart: BaziChart, onHiddenStemInfoClick: () -> Unit = {}) {
    val hiddenStems = baziChart.summary.hiddenStems
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text(text = "藏干 Hidden Stems (secret talents)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            IconButton(onClick = onHiddenStemInfoClick) {
                Icon(imageVector = Icons.Default.Info, contentDescription = "Learn about Hidden Stems", tint = MaterialTheme.colorScheme.primary)
            }
        }
        hiddenStems.forEach { hiddenStem ->
            Surface(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f), shape = RoundedCornerShape(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(text = hiddenStem.branch, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                    Text(text = hiddenStem.hiddenStem, style = MaterialTheme.typography.bodyMedium, color = hiddenStem.element.color)
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.weight(1f))
                    Text(text = hiddenStem.trait, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}