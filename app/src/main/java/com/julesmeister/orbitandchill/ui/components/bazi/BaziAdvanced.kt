package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart

@Composable
fun BaziElementAnalysis(baziChart: BaziChart) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = "Element Analysis", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(text = "Day Master: ${baziChart.dayMaster} (${baziChart.dayMasterElement.name})", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun BaziLuckPillars(baziChart: BaziChart, currentAge: Int) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(text = "Luck Pillars (大运)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            val luckPillars = listOf(
                Triple(20..29, "戊子", "Wood"),
                Triple(30..39, "己丑", "Earth"),
                Triple(40..49, "庚寅", "Metal"),
                Triple(50..59, "辛卯", "Metal"),
                Triple(60..69, "壬辰", "Water")
            )
            luckPillars.forEach { (ageRange, pillars, element) ->
                val isCurrent = currentAge in ageRange
                Surface(color = if (isCurrent) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f) else MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(12.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = "${ageRange.first}-${ageRange.last}", style = MaterialTheme.typography.labelMedium, fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal, color = if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface)
                        Text(text = pillars, style = MaterialTheme.typography.bodyMedium)
                        Text(text = element, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}