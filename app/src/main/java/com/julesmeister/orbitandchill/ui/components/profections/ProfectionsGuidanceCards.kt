package com.julesmeister.orbitandchill.ui.components.profections

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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

// ── Lucky Correspondences ────────────────────────────────────────────────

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
        color = chipColor.copy(alpha = 0.18f)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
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

// ── Advice Card (Call to Action) ────────────────────────────────────────

@Composable
internal fun AdviceCard(profection: ProfectionResult) {
    val accentColor = Color(0xFF2E7D32)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = accentColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.15f),
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("✓", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = accentColor)
                    }
                }
                Text("What to Do This Year", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, color = accentColor)
            }

            profection.adviceItems.forEachIndexed { index, item ->
                BulletItem(number = index + 1, text = item, accentColor = accentColor)
            }

            if (profection.adviceFooter.isNotBlank()) {
                Text(
                    text = profection.adviceFooter,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = accentColor.copy(alpha = 0.8f),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

// ── Alignment Effects Card ───────────────────────────────────────────────

@Composable
internal fun AlignmentEffectsCard(profection: ProfectionResult) {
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
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = signColor.copy(alpha = 0.15f),
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("✦", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = signColor)
                    }
                }
                Text("When You Align", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, color = signColor)
            }
            Text(
                text = profection.alignmentEffects,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
            )
        }
    }
}

// ── Avoidance Card ──────────────────────────────────────────────────────

@Composable
internal fun AvoidanceCard(profection: ProfectionResult) {
    val accentColor = Color(0xFFC62828)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = accentColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.12f),
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("✗", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = accentColor)
                    }
                }
                Text("What to Avoid", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, color = accentColor)
            }

            profection.avoidanceItems.forEachIndexed { index, item ->
                BulletItem(number = index + 1, text = item, accentColor = accentColor)
            }
        }
    }
}

// ── Shared Bullet Item ──────────────────────────────────────────────────

@Composable
private fun BulletItem(number: Int, text: String, accentColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Surface(
            shape = CircleShape,
            color = accentColor.copy(alpha = 0.12f),
            modifier = Modifier.size(22.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "$number",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
            }
        }
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
    }
}
