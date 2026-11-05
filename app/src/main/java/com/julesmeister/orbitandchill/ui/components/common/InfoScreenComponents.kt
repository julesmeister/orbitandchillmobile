package com.julesmeister.orbitandchill.ui.components.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Psychology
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
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge
import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import com.julesmeister.orbitandchill.ui.components.TintedCircleText
import com.julesmeister.orbitandchill.ui.components.TintedItem
import com.julesmeister.orbitandchill.ui.components.WavyDivider

/**
 * Shared info screen components used by the Bazi/Qimen "Learn More" screens.
 * Styled after the Solar Return tab: accent-tinted intro, white detail cards,
 * and each section as its own tile tinted with the section color.
 */

@Composable
fun InfoIntroCard(
    title: String,
    description: String,
    icon: ImageVector = Icons.Default.Psychology,
    accent: Color = OrbitAccent.Indigo,
    content: @Composable () -> Unit = {}
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.08f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OrbitTonalBadge(text = title, icon = icon, color = accent)
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            WavyDivider(color = accent.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)
            content()
        }
    }
}

@Composable
fun InfoDetailCard(
    title: String,
    subtitle: String = "",
    titleColor: Color = OrbitAccent.Indigo,
    positionLabel: String = "",
    headerBadges: @Composable () -> Unit = {},
    sections: @Composable () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = OrbitWhite),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (positionLabel.isNotEmpty()) {
                    TintedCircleText(
                        text = positionLabel,
                        tint = titleColor,
                        size = if (positionLabel.length > 2) 44.dp else 40.dp
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = titleColor
                    )
                    if (subtitle.isNotEmpty()) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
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
    color: Color = OrbitAccent.Indigo,
    content: @Composable () -> Unit
) {
    TintedItem(tint = color, spacing = 4.dp) {
        CardSectionHeader(icon = icon, title = title, color = color)
        content()
    }
}

@Composable
fun InfoGuideCard(
    title: String,
    accent: Color = OrbitAccent.Sky,
    icon: ImageVector = Icons.Default.Psychology,
    bulletPoints: List<String>
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = OrbitWhite),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OrbitTonalBadge(text = title, icon = icon, color = accent)
            TintedItem(tint = accent, spacing = 6.dp) {
                bulletPoints.forEach { point ->
                    InfoBulletPoint(text = point, color = accent)
                }
            }
        }
    }
}

@Composable
fun InfoBulletPoint(text: String, color: Color = OrbitAccent.Indigo) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyMedium,
            color = color
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}