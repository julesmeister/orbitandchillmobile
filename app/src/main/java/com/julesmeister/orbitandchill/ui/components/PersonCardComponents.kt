package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person

/**
 * Person Card Components - Cards for displaying person data
 * Provides compact and detailed person card variants
 */

/**
 * Compact person card for lists
 * Used for: Person selection, lists
 */
@Composable
fun CompactPersonCard(
    person: Person,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = person.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = person.birthPlace,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Text(
                    text = person.birthDateTime.toLocalDate().toString(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }
    }
}

/**
 * Detailed person card with birth info bubbles
 */
@Composable
fun DetailedPersonCard(
    person: Person,
    modifier: Modifier = Modifier,
    gradientColors: List<Color> = listOf(
        Color(0xFFE3F2FD),
        Color(0xFFF3E5F5)
    )
) {
    GradientCard(
        modifier = modifier,
        gradientColors = gradientColors
    ) {
        Text(
            text = person.name,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = AppColors.ZodiacText
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Birth Date
        InfoBubble(
            color = Color(0xFF1976D2),
            label = "Birth Date",
            value = person.birthDateTime.toLocalDate().toString(),
            straightEdgeOnLeft = false
        )

        // Birth Time
        InfoBubble(
            color = Color(0xFF7B1FA2),
            label = "Birth Time",
            value = person.birthDateTime.toLocalTime().toString(),
            straightEdgeOnLeft = true
        )

        // Location
        InfoBubble(
            color = Color(0xFFD32F2F),
            label = "Location",
            value = person.birthPlace,
            straightEdgeOnLeft = false
        )
    }
}
