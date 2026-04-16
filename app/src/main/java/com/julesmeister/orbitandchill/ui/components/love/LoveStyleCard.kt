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

/**
 * Love Style Profile Card
 * Displays information about the user's love style and approach
 */

@Composable
internal fun LoveStyleCard(
    primaryStyle: String,
    secondaryStyle: String,
    description: String,
    idealDate: String,
    flirtingStyle: String,
    relationshipPace: String
) {
    val loveColor = getLoveColor()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = loveColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LoveCardHeader(
                title = "Your Love Style: $primaryStyle",
                subtitle = "With $secondaryStyle qualities",
                icon = Icons.Default.LocalBar,
                color = loveColor
            )

            LoveDetailSection("Your Approach", description)
            LoveDetailSection("Ideal Date", idealDate)
            LoveDetailSection("Flirting Style", flirtingStyle)

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = loveColor.copy(alpha = 0.1f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = loveColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Relationship Pace: $relationshipPace",
                        style = MaterialTheme.typography.bodyMedium,
                        color = loveColor,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
