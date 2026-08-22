package com.julesmeister.orbitandchill.ui.screens.electional

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.ui.components.*
import java.time.format.DateTimeFormatter

/**
 * Results Display — dashboard-style cards with labels
 */
@Composable
fun ElectionalResults(
    windows: List<ElectionWindow>,
    person: Person,
    goal: ElectionGoalType,
    onShowCalendar: () -> Unit
) {
    val windowAdaptiveInfo = androidx.compose.material3.adaptive.currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == androidx.window.core.layout.WindowWidthSizeClass.EXPANDED

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OrbitSurfaceBg)
            .padding(horizontal = 12.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        // Header card with label
        OrbitDashboardCard(
            label = goal.displayName,
            labelColor = Color(0xFF6366F1),
            animationDelay = 0,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Text(
                    text = goal.icon,
                    fontSize = if (isTablet) 32.sp else 28.sp,
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${windows.size} Window${if (windows.size > 1) "s" else ""} Found",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = OrbitOnSurface,
                    )
                    Text(
                        text = person.name,
                        fontSize = 13.sp,
                        color = OrbitOnSurfaceVariant,
                    )
                }
                OrbitIconBox(
                    icon = Icons.Default.CalendarMonth,
                    tint = Color(0xFF6366F1),
                    size = 44.dp,
                    iconSize = 22.dp,
                    modifier = Modifier
                        .clickable(onClick = onShowCalendar)
                        .semantics { contentDescription = "Open calendar view" },
                )
            }
        }

        // Results
        if (windows.isEmpty()) {
            NoResultsCard()
        } else {
            // Windows — dashboard cards with staggered entry
            OrbitDashboardCard(
                label = "Best Windows",
                labelColor = Color(0xFF10B981),
                animationDelay = 80,
            ) {
                Column(
                    modifier = Modifier.padding(vertical = 8.dp),
                ) {
                    windows.take(10).forEachIndexed { index, window ->
                        if (index > 0) {
                            OrbitListDivider()
                        }
                        WindowRow(
                            window = window,
                            rank = index + 1,
                            isTablet = isTablet,
                            animationDelay = index * 50,
                        )
                    }
                }
            }

            if (windows.size > 10) {
                Text(
                    text = "+${windows.size - 10} more in calendar view",
                    fontSize = 12.sp,
                    color = Color(0xFF6366F1),
                    modifier = Modifier.padding(horizontal = 8.dp),
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

/**
 * Window row — list-style inside dashboard card, tappable
 */
@Composable
private fun WindowRow(
    window: ElectionWindow,
    rank: Int,
    isTablet: Boolean = false,
    animationDelay: Int = 0,
) {
    var showDialog by remember { mutableStateOf(false) }

    val alpha = remember { Animatable(0f) }
    val translationX = remember { Animatable(-12f) }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        alpha.animateTo(1f, tween(250))
    }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        translationX.animateTo(
            0f,
            spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium)
        )
    }

    val accentColor = remember(rank) {
        val palette = listOf(
            Color(0xFF8B5CF6), Color(0xFF10B981), Color(0xFF3B82F6),
            Color(0xFFF59E0B), Color(0xFFEC4899), Color(0xFF06B6D4),
            Color(0xFF7C3AED), Color(0xFF6366F1), Color(0xFF0EA5E9),
            Color(0xFF059669),
        )
        palette[(rank - 1) % palette.size]
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                this.alpha = alpha.value
                this.translationX = translationX.value
            }
            .clickable { showDialog = true }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        // Top row: rank badge + rating + date
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // Rank — tonal squircle
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(accentColor.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "#$rank",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                )
            }

            // Date
            val dateFormatter = remember { DateTimeFormatter.ofPattern("MMM dd, yyyy") }
            val isSingleDay = window.startDate == window.endDate
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isSingleDay) {
                        window.startDate.format(dateFormatter)
                    } else {
                        "${window.startDate.format(dateFormatter)} – ${window.endDate.format(dateFormatter)}"
                    },
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = OrbitOnSurface,
                )
                // Best moment inline
                window.bestMoment?.let { moment ->
                    val timeFormatter = remember { DateTimeFormatter.ofPattern("h:mm a") }
                    Text(
                        text = "Best: ${moment.format(timeFormatter)}",
                        fontSize = 12.sp,
                        color = OrbitOnSurfaceVariant,
                    )
                }
            }

            // Rating segments
            Row(
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                repeat(5) { index ->
                    Box(
                        modifier = Modifier
                            .width(16.dp)
                            .height(4.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(
                                if (index < window.rating) accentColor
                                else accentColor.copy(alpha = 0.12f)
                            ),
                    )
                }
            }
        }

        // Strategy tips — compact
        if (window.strategyTips.isNotEmpty()) {
            window.strategyTips.take(2).forEach { tip ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 6.dp)
                            .size(4.dp)
                            .clip(CircleShape)
                            .background(accentColor.copy(alpha = 0.4f)),
                    )
                    Text(
                        text = tip,
                        fontSize = 12.sp,
                        color = OrbitOnSurfaceVariant,
                        modifier = Modifier.weight(1f),
                        lineHeight = 16.sp,
                        maxLines = 2,
                    )
                }
            }
        }
    }

    if (showDialog) {
        WindowDetailsDialog(
            window = window,
            rank = rank,
            backgroundColor = accentColor,
            onDismiss = { showDialog = false },
        )
    }
}

/**
 * No results — empty state in dashboard card
 */
@Composable
private fun NoResultsCard() {
    OrbitDashboardCard(
        label = "Results",
        labelColor = Color(0xFF64748B),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text(
                text = "No Strong Windows Found",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = OrbitOnSurface,
            )
            Text(
                text = "Try a longer time range or view the calendar to see all days",
                fontSize = 13.sp,
                color = OrbitOnSurfaceVariant,
            )
        }
    }
}
