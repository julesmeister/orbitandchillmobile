package com.julesmeister.orbitandchill.ui.components.transit.themes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.data.TransitAspect
import com.julesmeister.orbitandchill.service.HouseThemesService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors

/**
 * Theme Detail Dialog
 * Shows comprehensive information about a selected life theme in bubble format
 */
@Composable
fun ThemeDetailDialog(
    activation: HouseThemesService.ThemeActivation,
    transitAspects: List<TransitAspect>,
    natalPlanets: List<com.julesmeister.orbitandchill.data.PlanetPosition>,
    onDismiss: () -> Unit
) {
    val isPositive = activation.score > 0
    val isNegative = activation.score < 0

    // Get all aspects affecting this theme's houses
    val planetHouses = natalPlanets.associate { it.name.lowercase() to it.house }
    val relevantAspects = transitAspects.filter { aspect ->
        val natalHouse = planetHouses[aspect.natalPlanet.lowercase()]
        natalHouse != null && natalHouse in activation.theme.houses
    }

    // Theme colors based on score
    val themeColors = when {
        isPositive -> Pair(Color(0xFF4CAF50), Color(0xFFFFFFFF))
        isNegative -> Pair(Color(0xFFFF9800), Color(0xFFFFFFFF))
        else -> Pair(Color(0xFF03A9F4), Color(0xFFFFFFFF))
    }

    // Animation state for dialog
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    // Handle dismissal with animation
    fun dismissWithAnimation() {
        visible = false
    }

    // Wait for animation to complete before actually dismissing
    LaunchedEffect(visible) {
        if (!visible) {
            kotlinx.coroutines.delay(300)
            onDismiss()
        }
    }

    Dialog(
        onDismissRequest = { dismissWithAnimation() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.9f)
        ) {
            // Blurred animated background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(100.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                themeColors.first.copy(alpha = 0.4f),
                                themeColors.first.copy(alpha = 0.2f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Floating header bubble with theme icon and name
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    themeColors.first.copy(alpha = 0.95f),
                                    themeColors.first.copy(alpha = 0.85f)
                                )
                            ),
                            shape = RoundedCornerShape(32.dp)
                        )
                        .padding(24.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = activation.theme.icon,
                                style = MaterialTheme.typography.displaySmall,
                                fontSize = 40.sp
                            )
                            Column {
                                Text(
                                    text = activation.theme.displayName,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = themeColors.second
                                )
                                Text(
                                    text = "Score: ${if (activation.score >= 0) "+" else ""}${activation.score}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = themeColors.second.copy(alpha = 0.9f)
                                )
                            }
                        }
                        Surface(
                            onClick = { dismissWithAnimation() },
                            shape = CircleShape,
                            color = themeColors.second.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = themeColors.second,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }

                // Scrollable content with interpretation bubbles
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Summary bubble
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFF8F9FA),
                        delay = 100,
                        straightEdgeOnLeft = false,
                        dialogVisible = visible
                    ) {
                        Text(
                            text = HouseThemesService.getThemeSummary(activation),
                            style = MaterialTheme.typography.bodyLarge,
                            color = AppColors.ZodiacText,
                            lineHeight = 24.sp
                        )
                    }

                    // Theme description bubble
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFF0F4F8),
                        delay = 200,
                        straightEdgeOnLeft = true,
                        dialogVisible = visible
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "About This Theme",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = AppColors.ZodiacText
                            )
                            Text(
                                text = activation.theme.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF4a4a4a),
                                lineHeight = 22.sp
                            )
                        }
                    }

                    // Actionable insights bubbles
                    val insights = getActionableInsights(activation)
                    if (insights.isNotEmpty()) {
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = when {
                                isPositive -> Color(0xFFE8F5E9)
                                isNegative -> Color(0xFFFFE0B2)
                                else -> Color(0xFFE1F5FE)
                            },
                            delay = 300,
                            straightEdgeOnLeft = false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(
                                    text = "Actionable Insights",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = AppColors.ZodiacText
                                )
                                insights.forEach { insight ->
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Text(
                                            text = insight.icon,
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontSize = 20.sp
                                        )
                                        Text(
                                            text = insight.text,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFF2a2a2a),
                                            lineHeight = 22.sp,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Active aspects bubble
                    if (relevantAspects.isNotEmpty()) {
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFF5F5F5),
                            delay = 400,
                            straightEdgeOnLeft = true,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(
                                    text = "Active Transit Aspects (${relevantAspects.size})",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = AppColors.ZodiacText
                                )
                                relevantAspects.forEach { aspect ->
                                    val aspectColor = when (aspect.aspectType.lowercase()) {
                                        "trine", "sextile" -> Color(0xFF10B981)
                                        "square", "opposition" -> Color(0xFFF59E0B)
                                        else -> Color(0xFF6B7280)
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = aspectColor.copy(alpha = 0.1f)
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(12.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = "${aspect.transitingPlanet} ${aspect.aspectType} Natal ${aspect.natalPlanet}",
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = AppColors.ZodiacText
                                                )
                                                Text(
                                                    text = "House ${planetHouses[aspect.natalPlanet.lowercase()]}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = Color(0xFF666666)
                                                )
                                            }
                                            Surface(
                                                shape = RoundedCornerShape(8.dp),
                                                color = aspectColor.copy(alpha = 0.2f)
                                            ) {
                                                Text(
                                                    text = aspect.aspectType,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = aspectColor,
                                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Bottom padding
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}