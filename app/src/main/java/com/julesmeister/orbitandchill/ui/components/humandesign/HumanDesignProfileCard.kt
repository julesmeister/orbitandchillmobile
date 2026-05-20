package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

// ═════════════════════════════════════════════════════════════════════════════
// HUMAN DESIGN PROFILE CARD
// Profile interpretation and life theme analysis
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun HumanDesignProfileCard(
    profile: String,
    profileLine1: Int,
    profileLine2: Int,
    interpretation: String
) {
    val profileColor = Color(0xFFF59E0B) // Amber for profile

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = profileColor.copy(alpha = 0.06f)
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
                        imageVector = Icons.Default.Face,
                        contentDescription = null,
                        tint = profileColor,
                        modifier = Modifier.size(22.dp)
                    )
                },
                title = "Profile $profile",
                subtitle = "Your Life Theme",
                importance = ImportanceLevel.MAJOR,
                accentColor = profileColor
            )

            // Profile breakdown
            ProfileBreakdown(profile, profileLine1, profileLine2, profileColor)

            // Main interpretation
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = profileColor.copy(alpha = 0.12f)
            ) {
                Text(
                    text = interpretation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = MaterialTheme.typography.bodyMedium.lineHeight,
                    modifier = Modifier.padding(14.dp)
                )
            }

            // Life phases for specific profiles
            if (profile in listOf("3/6", "4/6", "6/2", "6/3")) {
                LifePhasesSection(profile, profileColor)
            }
        }
    }
}

@Composable
private fun ProfileBreakdown(
    profile: String,
    line1: Int,
    line2: Int,
    accentColor: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ProfileLineCard(
            number = line1,
            type = "Conscious",
            description = getLineTheme(line1, true),
            accentColor = accentColor,
            modifier = Modifier.weight(1f)
        )
        ProfileLineCard(
            number = line2,
            type = "Unconscious",
            description = getLineTheme(line2, false),
            accentColor = accentColor.copy(alpha = 0.7f),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun ProfileLineCard(
    number: Int,
    type: String,
    description: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = OrbitCardBg
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.2f),
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = number.toString(),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = accentColor
                        )
                    }
                }
                Text(
                    text = type,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = MaterialTheme.typography.bodySmall.lineHeight
            )
        }
    }
}

@Composable
private fun LifePhasesSection(profile: String, accentColor: Color) {
    val phases = getLifePhases(profile)

    Subsection(
        title = "Your Life Phases",
        icon = {
            Surface(
                shape = CircleShape,
                color = accentColor.copy(alpha = 0.2f),
                modifier = Modifier.size(24.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "⏱",
                        style = MaterialTheme.typography.labelSmall,
                        color = accentColor
                    )
                }
            }
        },
        accentColor = accentColor
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            phases.forEach { phase ->
                PhaseRow(phase)
            }
        }
    }
}

@Composable
private fun PhaseRow(phase: LifePhase) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Surface(
            shape = RoundedCornerShape(4.dp),
            color = phase.color.copy(alpha = 0.2f)
        ) {
            Text(
                text = phase.ageRange,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = phase.color,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = phase.name,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = phase.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private data class LifePhase(
    val ageRange: String,
    val name: String,
    val description: String,
    val color: Color
)

private fun getLifePhases(profile: String): List<LifePhase> = when (profile) {
    "3/6", "6/3" -> listOf(
        LifePhase(
            "0-30",
            "Trial & Error",
            "Experimentation, making mistakes, building wisdom through experience",
            Color(0xFFFF7043)
        ),
        LifePhase(
            "30-50",
            "Observation",
            "Stepping back, processing, becoming an observer of life",
            Color(0xFF29B6F6)
        ),
        LifePhase(
            "50+",
            "Role Model",
            "Living authentically as an example for others",
            Color(0xFF66BB6A)
        )
    )
    "4/6" -> listOf(
        LifePhase(
            "0-30",
            "Networking & Experimenting",
            "Building relationships, learning through trial and error",
            Color(0xFFFF7043)
        ),
        LifePhase(
            "30-50",
            "Aloofness & Observation",
            "Retreating to process, becoming more selective",
            Color(0xFF29B6F6)
        ),
        LifePhase(
            "50+",
            "The Opportunist Role Model",
            "Re-emerging as a trusted guide through your network",
            Color(0xFF66BB6A)
        )
    )
    "6/2" -> listOf(
        LifePhase(
            "0-30",
            "Chaos & Discovery",
            "Intense experimentation, others projecting on you",
            Color(0xFFFF7043)
        ),
        LifePhase(
            "30-50",
            "Hermit Mode",
            "Withdrawing to develop your natural gifts",
            Color(0xFF29B6F6)
        ),
        LifePhase(
            "50+",
            "The Natural Role Model",
            "Called out to share your wisdom",
            Color(0xFF66BB6A)
        )
    )
    else -> emptyList()
}

private fun getLineTheme(line: Int, isConscious: Boolean): String = when (line) {
    1 -> if (isConscious) "Needs to investigate deeply" else "Needs solid foundation"
    2 -> if (isConscious) "Natural talent, called out" else "Needs alone time to develop gifts"
    3 -> if (isConscious) "Learns through trial and error" else "Adapts through experience"
    4 -> if (isConscious) "Influences through network" else "Opportunities come through others"
    5 -> if (isConscious) "Projected upon by others" else "Seen as having solutions"
    6 -> if (isConscious) "Moves from experience to wisdom" else "Becomes example over time"
    else -> "Unique life approach"
}
