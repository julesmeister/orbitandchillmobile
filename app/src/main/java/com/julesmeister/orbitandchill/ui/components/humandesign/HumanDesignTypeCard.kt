package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignType

// ═════════════════════════════════════════════════════════════════════════════
// HUMAN DESIGN TYPE CARD
// Detailed Type analysis with strengths, challenges, and life advice
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun HumanDesignTypeCard(
    type: HumanDesignType,
    strategy: String,
    description: String,
    strengths: String,
    challenges: String,
    lifeAdvice: String,
    auraDescription: String
) {
    val typeColor = getTypeColor(type)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = typeColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            CardHeader(
                icon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = typeColor,
                        modifier = Modifier.size(22.dp)
                    )
                },
                title = type.displayName,
                subtitle = "Strategy: $strategy",
                importance = ImportanceLevel.CRITICAL,
                accentColor = typeColor
            )

            // Description
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = typeColor.copy(alpha = 0.12f)
            ) {
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Medium,
                    lineHeight = MaterialTheme.typography.bodyMedium.lineHeight,
                    modifier = Modifier.padding(14.dp)
                )
            }

            // Aura description
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = CircleShape,
                    color = typeColor.copy(alpha = 0.15f),
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "◉",
                            style = MaterialTheme.typography.labelMedium,
                            color = typeColor
                        )
                    }
                }
                Text(
                    text = "How you come across: $auraDescription",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            HorizontalDivider(color = typeColor.copy(alpha = 0.1f))

            // Strengths & Challenges
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StrengthChallengesColumn(
                    title = "Strengths",
                    content = strengths,
                    accentColor = Color(0xFF2E7D32),
                    modifier = Modifier.weight(1f)
                )
                StrengthChallengesColumn(
                    title = "Challenges",
                    content = challenges,
                    accentColor = Color(0xFFF57C00),
                    modifier = Modifier.weight(1f)
                )
            }

            // Life Advice
            Subsection(
                title = "Living Your Design",
                icon = {
                    Surface(
                        shape = CircleShape,
                        color = typeColor.copy(alpha = 0.2f),
                        modifier = Modifier.size(24.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "★",
                                style = MaterialTheme.typography.labelSmall,
                                color = typeColor
                            )
                        }
                    }
                },
                accentColor = typeColor
            ) {
                Text(
                    text = lifeAdvice,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                )
            }
        }
    }
}

@Composable
private fun StrengthChallengesColumn(
    title: String,
    content: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = accentColor
        )
        Text(
            text = content,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = MaterialTheme.typography.bodySmall.lineHeight
        )
    }
}

/**
 * Get aura description based on Type
 */
internal fun getAuraDescription(type: HumanDesignType): String = when (type) {
    HumanDesignType.MANIFESTOR -> "Self-contained. People feel your strong presence, and some find it intimidating"
    HumanDesignType.GENERATOR -> "Warm and welcoming. People and opportunities tend to come to you"
    HumanDesignType.MANIFESTING_GENERATOR -> "Warm and fast-moving. People are drawn in, and things start happening around you"
    HumanDesignType.PROJECTOR -> "Focused. People often feel truly seen by you, one-on-one"
    HumanDesignType.REFLECTOR -> "Light and open. You take on the mood of a place and reflect it back"
}
