package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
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
private fun FortuneRow(category: String, value: String, color: Color) {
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

@Composable
fun RecommendationsCard(qimenChart: QimenChart) {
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
                text = "Recommendations",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            Text(
                text = "Best Directions",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val sortedDirections = analysis.directionEfficacy.entries
                    .sortedByDescending { it.value }
                    .take(6)
                
                sortedDirections.forEach { (direction, efficacy) ->
                    DirectionWithEfficacy(
                        direction = direction,
                        efficacy = efficacy
                    )
                }
            }
            
            Text(
                text = "Best Activities",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                analysis.favorableActivities.take(6).forEach { activity ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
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
}

@Composable
private fun DirectionWithEfficacy(
    direction: String,
    efficacy: Float
) {
    val efficacyColor = when {
        efficacy >= 0.7f -> MaterialTheme.colorScheme.primary
        efficacy >= 0.4f -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.outline
    }
    
    val efficacyPercent = when {
        efficacy >= 0.7f -> "Excellent"
        efficacy >= 0.4f -> "Good"
        else -> "Low"
    }
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = direction,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
        
        Text(
            text = efficacyPercent,
            style = MaterialTheme.typography.labelSmall,
            color = efficacyColor,
            fontWeight = FontWeight.Bold
        )
    }
}