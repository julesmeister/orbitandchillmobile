package com.julesmeister.orbitandchill.ui.screens.electional

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.ui.components.*

/**
 * Goal Selection Screen with shared components
 */
@Composable
fun ElectionalGoalSelection(
    person: Person,
    selectedGoal: ElectionGoalType?,
    selectedTimeRange: TimeRange,
    onGoalSelected: (ElectionGoalType) -> Unit,
    onTimeRangeSelected: (TimeRange) -> Unit,
    onFindTiming: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Compact person header
        SurfaceCard(
            backgroundColor = Color(0xFFD1C4E9), // Soft lavender
            cornerRadius = 12.dp,
            padding = 12.dp
        ) {
            Text(
                text = person.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1a1a1a)
            )
            Text(
                text = "${person.birthDateTime.toLocalDate()} • ${person.birthPlace}",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF1a1a1a).copy(alpha = 0.7f)
            )
        }

        // Compact section title
        Text(
            text = "Choose Your Goal",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )

        // Goal list - scrolls with the page
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ElectionGoalType.values().toList().chunked(3).forEach { rowGoals ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rowGoals.forEach { goalType ->
                        Box(modifier = Modifier.weight(1f)) {
                            GoalCard(
                                goalType = goalType,
                                isSelected = selectedGoal == goalType,
                                onClick = { onGoalSelected(goalType) }
                            )
                        }
                    }
                    // Fill remaining space if row has less than 3 items
                    repeat(3 - rowGoals.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        // Time range selection
        if (selectedGoal != null) {
            Text(
                text = "Time Range",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )

            SplitButtonTabs(
                tabs = TimeRange.values().map { it.displayName },
                selectedIndex = TimeRange.values().indexOf(selectedTimeRange),
                onTabSelected = { index ->
                    onTimeRangeSelected(TimeRange.values()[index])
                }
            )

            // Compact find timing button
            Button(
                onClick = onFindTiming,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Find Optimal Timing",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/**
 * Goal selection card with solid pastel backgrounds
 */
@Composable
private fun GoalCard(
    goalType: ElectionGoalType,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    // Soft pastel colors for each goal type
    val backgroundColor = when (goalType) {
        ElectionGoalType.LAUNCH_PROJECT -> Color(0xFFD1C4E9)  // Soft lavender
        ElectionGoalType.CAREER_MOVE -> Color(0xFFFFE0B2)     // Soft peach
        ElectionGoalType.ROMANCE -> Color(0xFFF8BBD0)         // Soft pink
        ElectionGoalType.SIGN_CONTRACT -> Color(0xFFE1BEE7)   // Soft purple
        ElectionGoalType.REAL_ESTATE -> Color(0xFFC5E1A5)     // Soft green
        ElectionGoalType.MEDICAL -> Color(0xFFFFCCBC)         // Soft coral
        ElectionGoalType.TRAVEL -> Color(0xFFB2EBF2)          // Soft cyan
        ElectionGoalType.CREATIVE_WORK -> Color(0xFFFFF59D)   // Soft yellow
        ElectionGoalType.SOCIAL_EVENT -> Color(0xFFFFCCBC)    // Soft rose
        ElectionGoalType.STUDY_EXAM -> Color(0xFFC5CAE9)      // Soft indigo
        ElectionGoalType.FINANCIAL -> Color(0xFFA5D6A7)       // Soft mint
        ElectionGoalType.COMMUNICATION -> Color(0xFFB3E5FC)   // Soft sky blue
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.85f)
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = goalType.icon,
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = goalType.displayName,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = Color(0xFF1a1a1a),
                    maxLines = 2
                )

                if (isSelected) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Selected",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
