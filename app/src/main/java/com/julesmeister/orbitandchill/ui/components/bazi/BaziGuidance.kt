package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.ui.components.AccentSectionCard
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge
import com.julesmeister.orbitandchill.ui.components.TintedItem

@Composable
fun BaziGuidance(baziChart: BaziChart) {
    val summary = baziChart.summary
    val advice = summary.actionableAdvice

    AccentSectionCard(label = "Guidance & Advice", accent = OrbitAccent.Orange, spacing = 12.dp) {
        TintedItem(tint = OrbitAccent.Indigo, spacing = 8.dp) {
            OrbitTonalBadge(text = "Life Stage", icon = Icons.Default.Psychology, color = OrbitAccent.Indigo)
            Text(text = summary.lifeStageGuidance, style = MaterialTheme.typography.bodyMedium)
        }

        OrbitTonalBadge(text = "Actionable Advice", icon = Icons.Default.AutoAwesome, color = OrbitAccent.Pink)

        TintedItem(tint = OrbitAccent.Positive) {
            OrbitTonalBadge(text = "DO", icon = Icons.Default.CheckCircle, color = OrbitAccent.Positive)
            Text(text = advice.strength, style = MaterialTheme.typography.bodySmall)
        }

        TintedItem(tint = OrbitAccent.Negative) {
            OrbitTonalBadge(text = "AVOID", icon = Icons.Default.WarningAmber, color = OrbitAccent.Negative)
            advice.avoidItems.forEach { item ->
                Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "\u2022",
                        style = MaterialTheme.typography.bodySmall,
                        color = OrbitAccent.Negative,
                        modifier = Modifier.padding(top = 1.dp)
                    )
                    Text(text = item, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        TintedItem(tint = OrbitAccent.Amber) {
            OrbitTonalBadge(text = "GROW", icon = Icons.AutoMirrored.Filled.TrendingUp, color = OrbitAccent.Amber)
            Text(text = advice.develop, style = MaterialTheme.typography.bodySmall)
        }
    }
}