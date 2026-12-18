package com.julesmeister.orbitandchill.ui.screens.synastry

import com.julesmeister.orbitandchill.ui.components.readableOnLight
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

/**
 * Elegant adaptive overall compatibility card with visual depth and responsive design
 */
@OptIn(androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun OverallCompatibilityCard(
    overallScore: Int,
    modifier: Modifier = Modifier
) {
    // Adaptive layout for tablet/phone
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    // Determine color palette based on score with vibrant gradient colors
    val scoreColor = when {
        overallScore >= 90 -> Color(0xFFFFD700) // Gold - Excellent
        overallScore >= 80 -> Color(0xFFE91E63) // Pink - Very Compatible
        overallScore >= 70 -> Color(0xFFFF6B9D) // Rose - Good
        overallScore >= 60 -> Color(0xFFFF9800) // Orange - Moderate
        else -> Color(0xFF2196F3) // Blue - Challenging
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = scoreColor.copy(alpha = 0.10f)
        ),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp  // Remove shadow that might look like gray border
        ),
        border = null
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Decorative background circles for depth and elegance
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (isTablet) 280.dp else 240.dp)
                    .drawBehind {
                        // Large circle top-right
                        drawCircle(
                            color = scoreColor.copy(alpha = 0.08f),
                            radius = if (isTablet) 180.dp.toPx() else 150.dp.toPx(),
                            center = Offset(
                                size.width + (if (isTablet) 60.dp.toPx() else 40.dp.toPx()),
                                -(if (isTablet) 60.dp.toPx() else 40.dp.toPx())
                            )
                        )
                        // Medium circle bottom-left
                        drawCircle(
                            color = scoreColor.copy(alpha = 0.06f),
                            radius = if (isTablet) 130.dp.toPx() else 100.dp.toPx(),
                            center = Offset(
                                -(if (isTablet) 40.dp.toPx() else 30.dp.toPx()),
                                size.height + (if (isTablet) 30.dp.toPx() else 20.dp.toPx())
                            )
                        )
                        // Small accent circle center-left for tablets
                        if (isTablet) {
                            drawCircle(
                                color = scoreColor.copy(alpha = 0.04f),
                                radius = 70.dp.toPx(),
                                center = Offset(
                                    size.width * 0.2f,
                                    size.height * 0.5f
                                )
                            )
                        }
                    }
            )

            // Content - adaptive layout for tablet
            if (isTablet) {
                // Tablet: Horizontal layout with score on left, details on right
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(36.dp),
                    horizontalArrangement = Arrangement.spacedBy(32.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left: Score circle
                    ScoreCircleDisplay(
                        score = overallScore,
                        scoreColor = scoreColor,
                        size = 160.dp,
                        fontSize = 64.sp
                    )

                    // Right: Text content
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = "❤️",
                            style = MaterialTheme.typography.displayMedium,
                            fontSize = 56.sp
                        )

                        Text(
                            text = "Overall Compatibility",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            letterSpacing = 1.2.sp
                        )

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = scoreColor.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = getCompatibilityLabel(overallScore),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = scoreColor.readableOnLight(),
                                modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
                            )
                        }
                    }
                }
            } else {
                // Phone: Vertical centered layout
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Heart icon
                    Text(
                        text = "❤️",
                        style = MaterialTheme.typography.displayMedium,
                        fontSize = 48.sp
                    )

                    // Overall Compatibility label
                    Text(
                        text = "Overall Compatibility",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        letterSpacing = 1.sp
                    )

                    // Score circle
                    ScoreCircleDisplay(
                        score = overallScore,
                        scoreColor = scoreColor,
                        size = 140.dp,
                        fontSize = 56.sp
                    )

                    // Compatibility label badge
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = scoreColor.copy(alpha = 0.2f),
                        modifier = Modifier.padding(horizontal = 8.dp)
                    ) {
                        Text(
                            text = getCompatibilityLabel(overallScore),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = scoreColor.readableOnLight(),
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                        )
                    }
                }
            }
        }
    }
}

/**
 * Circular score display with decorative rings
 */
@Composable
fun ScoreCircleDisplay(
    score: Int,
    scoreColor: Color,
    size: androidx.compose.ui.unit.Dp,
    fontSize: androidx.compose.ui.unit.TextUnit
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(size)
            .drawBehind {
                // Outer decorative ring
                drawCircle(
                    color = scoreColor.copy(alpha = 0.25f),
                    radius = size.toPx() / 2,
                    style = Stroke(width = 14.dp.toPx())
                )
                // Middle ring
                drawCircle(
                    color = scoreColor.copy(alpha = 0.15f),
                    radius = (size.toPx() / 2) - 14.dp.toPx(),
                    style = Stroke(width = 2.dp.toPx())
                )
                // Inner filled circle
                drawCircle(
                    color = scoreColor.copy(alpha = 0.12f),
                    radius = (size.toPx() / 2) - 16.dp.toPx()
                )
            }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "$score",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.ExtraBold,
                color = scoreColor.readableOnLight(),
                fontSize = fontSize,
                lineHeight = fontSize
            )
            Text(
                text = "%",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = scoreColor.readableOnLight(),
                modifier = Modifier.offset(y = (-6).dp)
            )
        }
    }
}
