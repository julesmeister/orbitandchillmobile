package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart

@Composable
fun BaziGuidance(baziChart: BaziChart) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text(text = "Guidance & Advice", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Life Stage Guidance", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                Text(text = baziChart.summary.lifeStageGuidance, style = MaterialTheme.typography.bodyMedium)
            }
            
            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Actionable Advice", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                Text(text = baziChart.summary.actionableAdvice, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
