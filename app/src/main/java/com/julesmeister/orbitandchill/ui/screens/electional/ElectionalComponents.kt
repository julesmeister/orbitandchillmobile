package com.julesmeister.orbitandchill.ui.screens.electional

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.ui.components.*

/**
 * Goal Selection Screen — lotel dashboard style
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
            .background(OrbitSurfaceBg)
            .padding(horizontal = 12.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        Column(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = "Choose your moment",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = OrbitOnSurface,
            )
            Text(
                text = "Find a supportive window for what matters next.",
                fontSize = 14.sp,
                color = OrbitOnSurfaceVariant,
            )
        }

        // Person header — dashboard card with "PERSON" label
        OrbitDashboardCard(
            label = "Person",
            labelColor = Color(0xFF4F46E5),
            animationDelay = 0,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OrbitIconBox(
                    icon = Icons.Default.Person,
                    tint = Color(0xFF4F46E5),
                    size = 44.dp,
                    iconSize = 22.dp,
                )
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = person.name,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = OrbitOnSurface,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${person.birthDateTime.toLocalDate()} · ${person.birthPlace}",
                        fontSize = 13.sp,
                        color = OrbitOnSurfaceVariant,
                    )
                }

            }
        }

        // Goals — dashboard card with "GOAL" label
        OrbitDashboardCard(
            label = "Goal",
            labelColor = Color(0xFF8B5CF6),
            animationDelay = 80,
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                val goals = remember { ElectionGoalType.values().toList() }
                goals.chunked(3).forEachIndexed { rowIndex, rowGoals ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        rowGoals.forEachIndexed { colIndex, goalType ->
                            Box(modifier = Modifier.weight(1f)) {
                                GoalChip(
                                    goalType = goalType,
                                    isSelected = selectedGoal == goalType,
                                    onClick = { onGoalSelected(goalType) },
                                    animationDelay = (rowIndex * 3 + colIndex) * 40,
                                )
                            }
                        }
                        repeat(3 - rowGoals.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }

                selectedGoal?.let { goal ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFF5F3FF))
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(text = goal.icon, fontSize = 18.sp)
                        Column {
                            Text(
                                text = goal.displayName,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF6D28D9),
                            )
                            Text(
                                text = goal.description,
                                fontSize = 12.sp,
                                color = OrbitOnSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }

        // Time range + action — appear when goal selected
        if (selectedGoal != null) {
            OrbitDashboardCard(
                label = "Time Range",
                labelColor = Color(0xFF0EA5E9),
                animationDelay = 160,
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    val accentColor = Color(0xFF4F46E5)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        TimeRange.values().forEach { range ->
                            val isSelected = range == selectedTimeRange
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (isSelected) accentColor
                                        else accentColor.copy(alpha = 0.08f)
                                    )
                                    .selectable(selected = isSelected, role = Role.RadioButton, onClick = { onTimeRangeSelected(range) })
                                    .padding(horizontal = 16.dp, vertical = 10.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    range.displayName,
                                    fontSize = 14.sp,
                                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                                    color = if (isSelected) Color.White else accentColor,
                                )
                            }
                        }
                    }

                    Button(
                        onClick = onFindTiming,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF4F46E5),
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Find Optimal Timing",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

/**
 * Goal chip — compact tonal card with accent border when selected
 */
@Composable
private fun GoalChip(
    goalType: ElectionGoalType,
    isSelected: Boolean,
    onClick: () -> Unit,
    animationDelay: Int = 0,
) {
    val alpha = remember { Animatable(0f) }
    val translationY = remember { Animatable(20f) }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        alpha.animateTo(1f, tween(250))
    }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        translationY.animateTo(0f, spring(stiffness = Spring.StiffnessMediumLow))
    }

    val accentColor = remember(goalType) {
        when (goalType) {
            ElectionGoalType.LAUNCH_PROJECT -> Color(0xFF8B5CF6)
            ElectionGoalType.CAREER_MOVE -> Color(0xFFF59E0B)
            ElectionGoalType.ROMANCE -> Color(0xFFEC4899)
            ElectionGoalType.SIGN_CONTRACT -> Color(0xFF7C3AED)
            ElectionGoalType.REAL_ESTATE -> Color(0xFF10B981)
            ElectionGoalType.MEDICAL -> Color(0xFFEF4444)
            ElectionGoalType.TRAVEL -> Color(0xFF06B6D4)
            ElectionGoalType.CREATIVE_WORK -> Color(0xFFF59E0B)
            ElectionGoalType.SOCIAL_EVENT -> Color(0xFFF97316)
            ElectionGoalType.STUDY_EXAM -> Color(0xFF4F46E5)
            ElectionGoalType.FINANCIAL -> Color(0xFF059669)
            ElectionGoalType.COMMUNICATION -> Color(0xFF0EA5E9)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.82f)
            .graphicsLayer {
                this.alpha = alpha.value
                this.translationY = translationY.value
            }
            .clip(RoundedCornerShape(20.dp))
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) accentColor else Color(0xFFE5E7EB),
                shape = RoundedCornerShape(20.dp),
            )
            .background(
                if (isSelected) accentColor.copy(alpha = 0.10f)
                else OrbitSurfaceBg
            )
            .selectable(
                selected = isSelected,
                onClick = onClick,
                role = Role.RadioButton,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = goalType.icon,
                fontSize = 26.sp,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = goalType.displayName,
                fontSize = 11.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                color = if (isSelected) accentColor else OrbitOnSurface,
                maxLines = 2,
                lineHeight = 14.sp,
            )
            if (isSelected) {
                Spacer(modifier = Modifier.height(3.dp))
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .clip(RoundedCornerShape(50))
                        .background(accentColor),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(10.dp),
                    )
                }
            }
        }
    }
}
