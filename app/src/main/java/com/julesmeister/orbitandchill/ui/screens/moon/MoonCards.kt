package com.julesmeister.orbitandchill.ui.screens.moon

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.MoonDay
import com.julesmeister.orbitandchill.data.MoonTransit
import com.julesmeister.orbitandchill.ui.components.getZodiacGlyph
import com.julesmeister.orbitandchill.ui.components.getZodiacPastelColor
import com.julesmeister.orbitandchill.ui.components.zodiacFontFamily
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.OrbitListRow
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst
import java.time.format.DateTimeFormatter

// ── Row variants for grouped OrbitListCard ───────────────────────────────────

/**
 * Moon Transit Row - flat row for use inside OrbitListCard
 */
@Composable
fun CompactMoonTransitRow(
    transit: MoonTransit,
    onClick: () -> Unit
) {
    val dateFormatter = DateTimeFormatter.ofPattern("MMM d, h:mm a")
    val zodiacGlyph = getZodiacGlyph(transit.sign)
    val zodiacColor = getZodiacPastelColor(transit.sign, false)
    val zodiacTextColor = AppColors.ZodiacText

    OrbitListRow(
        icon = {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = zodiacColor,
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = zodiacGlyph,
                    fontFamily = zodiacFontFamily,
                    fontSize = 20.sp,
                    color = zodiacTextColor
                )
            }
        },
        label = "Moon in ${transit.sign.capitalizedFirst()}",
        description = transit.startTime.format(dateFormatter),
        onClick = onClick,
        trailing = {
            Text(
                text = "→",
                style = MaterialTheme.typography.titleMedium,
                color = OrbitOnSurface.copy(alpha = 0.3f)
            )
        }
    )
}

/**
 * Rotating gradient ring drawn around the day icon to spotlight today's moon phase cell.
 */
@Composable
private fun TodayIconRing(size: Dp) {
    val infiniteTransition = rememberInfiniteTransition(label = "todayRing")
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing)),
        label = "todayRingAngle"
    )
    val ringColors = listOf(
        Color(0xFF6366F1), Color(0xFFA855F7), Color(0xFFEC4899), Color(0xFF6366F1)
    )
    Canvas(modifier = Modifier.size(size)) {
        rotate(angle) {
            drawRoundRect(
                brush = Brush.sweepGradient(ringColors, center = center),
                cornerRadius = CornerRadius(size.toPx() / 3f, size.toPx() / 3f),
                style = Stroke(width = 3.dp.toPx())
            )
        }
    }
}

/**
 * Moon Day Row - flat row for use inside OrbitListCard.
 * When [isToday] is true, the row gets a pulsing highlight and the icon gets a spinning ring.
 */
@Composable
fun CompactMoonDayRow(
    moonDay: MoonDay,
    onClick: () -> Unit,
    isToday: Boolean = false
) {
    val dateFormatter = DateTimeFormatter.ofPattern("EEE, MMM d")
    val zodiacGlyph = getZodiacGlyph(moonDay.sign)
    val zodiacColor = getZodiacPastelColor(moonDay.sign, false)
    val zodiacTextColor = AppColors.ZodiacText

    val rowModifier = if (isToday) {
        val infiniteTransition = rememberInfiniteTransition(label = "todayPulse")
        val pulseAlpha by infiniteTransition.animateFloat(
            initialValue = 0.05f,
            targetValue = 0.16f,
            animationSpec = infiniteRepeatable(
                animation = tween(1200, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "todayPulseAlpha"
        )
        Modifier.background(
            color = Color(0xFF6366F1).copy(alpha = pulseAlpha),
            shape = RoundedCornerShape(12.dp)
        )
    } else {
        Modifier
    }

    OrbitListRow(
        modifier = rowModifier,
        icon = {
            Box(contentAlignment = Alignment.Center) {
                if (isToday) {
                    TodayIconRing(size = 48.dp)
                }
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            color = if (moonDay.isVoidOfCourse)
                                MaterialTheme.colorScheme.tertiaryContainer
                            else
                                zodiacColor,
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = zodiacGlyph,
                        fontFamily = zodiacFontFamily,
                        fontSize = 20.sp,
                        color = zodiacTextColor
                    )
                }
            }
        },
        label = if (isToday) "Today, ${moonDay.date.format(dateFormatter)}" else moonDay.date.format(dateFormatter),
        description = "${moonDay.phase} • ${moonDay.sign.capitalizedFirst()}" +
                if (moonDay.isVoidOfCourse) " • ⚠️ VOC" else "",
        onClick = onClick,
        trailing = {
            Text(
                text = "${(moonDay.illumination * 100).toInt()}%",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = OrbitOnSurfaceVariant
            )
        }
    )
}

// ── Legacy card variants (standalone Surface-wrapped) ────────────────────────

/**
 * Compact Moon Transit Card - shows minimal info, opens modal on click
 */
@Composable
fun CompactMoonTransitCard(
    transit: MoonTransit,
    onClick: () -> Unit
) {
    val dateFormatter = DateTimeFormatter.ofPattern("MMM d, h:mm a")
    val zodiacGlyph = getZodiacGlyph(transit.sign)
    val isDarkMode = AppColors.FORCE_LIGHT_MODE
    val zodiacColor = getZodiacPastelColor(transit.sign, isDarkMode)
    val zodiacTextColor = if (isDarkMode)
        MaterialTheme.colorScheme.onSurface
    else
        AppColors.ZodiacText

    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Moon in ${transit.sign.capitalizedFirst()}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Text(
                    text = transit.startTime.format(dateFormatter),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                )
            }

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = zodiacColor,
                        shape = RoundedCornerShape(
                            topStart = 20.dp,
                            topEnd = 20.dp,
                            bottomEnd = 20.dp,
                            bottomStart = 5.dp
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = zodiacGlyph,
                    fontFamily = zodiacFontFamily,
                    fontSize = 20.sp,
                    color = zodiacTextColor
                )
            }
        }
    }
}

/**
 * Compact Moon Day Card - shows minimal info, opens modal on click
 */
@Composable
fun CompactMoonDayCard(
    moonDay: MoonDay,
    onClick: () -> Unit
) {
    val dateFormatter = DateTimeFormatter.ofPattern("EEE, MMM d")

    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(12.dp),
        color = if (moonDay.isVoidOfCourse)
            MaterialTheme.colorScheme.tertiaryContainer
        else
            MaterialTheme.colorScheme.surfaceContainerHigh,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = moonDay.date.format(dateFormatter),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${moonDay.phase} • ${moonDay.sign.capitalizedFirst()}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (moonDay.isVoidOfCourse) {
                        Text(
                            text = "⚠️ VOC",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${(moonDay.illumination * 100).toInt()}%",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "→",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                )
            }
        }
    }
}
