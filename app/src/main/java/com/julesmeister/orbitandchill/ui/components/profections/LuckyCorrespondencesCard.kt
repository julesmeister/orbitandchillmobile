package com.julesmeister.orbitandchill.ui.components.profections

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.ProfectionResult
import com.julesmeister.orbitandchill.ui.components.OrbitWhite

@Composable
internal fun LuckyCorrespondencesCard(profection: ProfectionResult) {
    val signColor = getSignColor(profection.profectedSign)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = signColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Lucky Correspondences",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CorrespondenceChip(label = "Day", value = profection.luckyDay, chipColor = signColor, modifier = Modifier.weight(1f))
                CorrespondenceChip(label = "Color", value = profection.luckyColor, chipColor = signColor, modifier = Modifier.weight(1f))
                CorrespondenceChip(label = "Number", value = profection.luckyNumber, chipColor = signColor, modifier = Modifier.weight(1f))
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CorrespondenceChip(label = "Element", value = profection.element, chipColor = signColor, modifier = Modifier.weight(1f))
                CorrespondenceChip(label = "Modality", value = profection.modality, chipColor = signColor, modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun CorrespondenceChip(label: String, value: String, chipColor: Color, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = OrbitWhite
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = chipColor
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
        }
    }
}