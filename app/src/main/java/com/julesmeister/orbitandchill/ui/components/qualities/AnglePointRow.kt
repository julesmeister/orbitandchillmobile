package com.julesmeister.orbitandchill.ui.components.qualities

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.ui.components.getZodiacGlyph
import com.julesmeister.orbitandchill.ui.components.getZodiacPastelColor
import com.julesmeister.orbitandchill.ui.components.zodiacFontFamily
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

@Composable
fun AnglePointRow(
    point: PlanetPosition,
    onClick: (PlanetPosition) -> Unit = { }
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    val zodiacGlyph = getZodiacGlyph(point.sign)
    val isDarkMode = false  // Force light mode
    val zodiacColor = getZodiacPastelColor(point.sign, isDarkMode)
    val zodiacTextColor = if (isDarkMode)
        MaterialTheme.colorScheme.onSurface
    else
        androidx.compose.ui.graphics.Color(0xFF1a1a1a)

    val degreeText = formatDegree(point.longitude)

    val angleColor = when (point.name.uppercase()) {
        "AC", "ASCENDANT" -> Color(0xFFE3F2FD)
        "IC" -> Color(0xFFFFF3E0)
        "MC" -> Color(0xFFE8F5E9)
        "DC" -> Color(0xFFFCE4EC)
        else -> MaterialTheme.colorScheme.surfaceContainerHigh
    }

    val angleTextColor = when (point.name.uppercase()) {
        "AC", "ASCENDANT" -> Color(0xFF1565C0)
        "IC" -> Color(0xFFE65100)
        "MC" -> Color(0xFF2E7D32)
        "DC" -> Color(0xFFC2185B)
        else -> MaterialTheme.colorScheme.onSurface
    }

    Surface(
        onClick = { onClick(point) },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Surface(
                modifier = Modifier
                    .weight(0.35f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    bottomStart = 16.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = angleColor,
                tonalElevation = 1.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (isTablet) {
                            point.name.uppercase()
                        } else {
                            getShortPlanetName(point.name)
                        },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = angleTextColor
                    )
                }
            }

            Surface(
                modifier = Modifier
                    .weight(0.65f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 16.dp,
                    bottomEnd = 16.dp
                ),
                color = zodiacColor,
                tonalElevation = 1.dp
            ) {
                if (isTablet) {
                    // Tablet: Horizontal layout - sign, glyph, degree all in a row
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = point.sign.replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium,
                            color = zodiacTextColor,
                            modifier = Modifier.padding(end = 8.dp)
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = zodiacGlyph,
                                fontFamily = zodiacFontFamily,
                                style = MaterialTheme.typography.titleMedium,
                                fontSize = 20.sp,
                                color = zodiacTextColor
                            )

                            Text(
                                text = degreeText,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Medium,
                                color = zodiacTextColor
                            )
                        }
                    }
                } else {
                    // Phone: Compact layout - just glyph and degree (no sign name)
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp, vertical = 6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = zodiacGlyph,
                                fontFamily = zodiacFontFamily,
                                style = MaterialTheme.typography.titleMedium,
                                fontSize = 20.sp,
                                color = zodiacTextColor
                            )

                            Text(
                                text = degreeText,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Medium,
                                color = zodiacTextColor,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }
}