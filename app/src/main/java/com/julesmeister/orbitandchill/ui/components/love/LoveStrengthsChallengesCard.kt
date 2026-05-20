@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.love

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.common.*
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Strengths & Challenges Card
 * Displays the user's love patterns, strengths, and challenges
 */

@Composable
internal fun LoveStrengthsChallengesCard(
    strengths: List<String>,
    challenges: List<String>
) {
    val loveColor = getLoveColor()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = OrbitCardBg
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Psychology,
                    contentDescription = null,
                    tint = loveColor,
                    modifier = Modifier.size(28.dp)
                )
                Text(
                    text = "Your Love Patterns",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (strengths.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Strengths",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFF4CAF50),
                        fontWeight = FontWeight.Medium
                    )
                    strengths.forEach { strength ->
                        LoveBulletItem(text = strength, color = Color(0xFF4CAF50))
                    }
                }
            }

            if (challenges.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Watch For",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFFFF9800),
                        fontWeight = FontWeight.Medium
                    )
                    challenges.forEach { challenge ->
                        LoveBulletItem(text = challenge, color = Color(0xFFFF9800))
                    }
                }
            }

            if (strengths.isEmpty() && challenges.isEmpty()) {
                Text(
                    text = "Pattern analysis not available for this chart configuration.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
            }
        }
    }
}
