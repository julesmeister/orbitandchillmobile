package com.julesmeister.orbitandchill.ui.screens.moon

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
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
 * Moon Day Row - flat row for use inside OrbitListCard.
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

    val rowModifier = Modifier

    OrbitListRow(
        modifier = rowModifier,
        icon = {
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
