package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.QimenChart

@Composable
fun FortuneAnalysis(qimenChart: QimenChart) {
    val analysis = qimenChart.analysis
    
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
                text = "Fortune Analysis",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            FortuneRow("Overall", analysis.overallFortune, MaterialTheme.colorScheme.primary)
            FortuneRow("Career", analysis.careerFortune, MaterialTheme.colorScheme.tertiary)
            FortuneRow("Wealth", analysis.wealthFortune, Color(0xFFFFD700))
            FortuneRow("Relationships", analysis.relationshipFortune, Color(0xFFFF69B4))
            FortuneRow("Health", analysis.healthFortune, Color(0xFF90EE90))
        }
    }
}

@Composable
private fun FortuneRow(category: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Column {
        Text(
            text = category,
            style = MaterialTheme.typography.labelMedium,
            color = color,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}