package com.julesmeister.orbitandchill.ui.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.CardSectionHeader
import com.julesmeister.orbitandchill.ui.components.OrbitBadgeRow
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Shared info screen components used by PillarInfoScreen, NinePalacesInfoScreen, etc.
 * Provides consistent card-based layouts for educational/explanation screens.
 */

@Composable
fun InfoIntroCard(
    title: String,
    description: String,
    icon: ImageVector = Icons.Default.Psychology,
    dividerColor: Color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
    content: @Composable () -> Unit = {}
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OrbitTonalBadge(text = title, icon = icon, color = MaterialTheme.colorScheme.primary)
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            WavyDivider(color = dividerColor, amplitude = 2.dp, wavelength = 15.dp)
            content()
        }
    }
}

@Composable
fun InfoDetailCard(
    title: String,
    subtitle: String = "",
    titleColor: Color = MaterialTheme.colorScheme.primary,
    positionLabel: String = "",
    headerBadges: @Composable () -> Unit = {},
    sections: @Composable () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = titleColor
                    )
                    if (subtitle.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                if (positionLabel.isNotEmpty()) {
                    val circleColor = MaterialTheme.colorScheme.primaryContainer
                    val isMultiChar = positionLabel.length > 1
                    Box(
                        modifier = Modifier
                            .size(if (isMultiChar) 40.dp else 28.dp)
                            .clip(CircleShape)
                            .background(circleColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = positionLabel,
                            style = if (isMultiChar) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            maxLines = 1
                        )
                    }
                }
            }

            headerBadges()
            sections()
        }
    }
}

@Composable
fun InfoSection(
    icon: ImageVector,
    title: String,
    color: Color = MaterialTheme.colorScheme.primary,
    content: @Composable () -> Unit
) {
    CardSectionHeader(icon = icon, title = title, color = color)
    content()
}

@Composable
fun InfoGuideCard(
    title: String,
    containerColor: Color = OrbitCardBg,
    icon: ImageVector = Icons.Default.Psychology,
    bulletPoints: List<String>
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = containerColor),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OrbitTonalBadge(text = title, icon = icon, color = MaterialTheme.colorScheme.primary)
            bulletPoints.forEach { point ->
                InfoBulletPoint(text = point)
            }
        }
    }
}

@Composable
fun InfoBulletPoint(text: String) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
