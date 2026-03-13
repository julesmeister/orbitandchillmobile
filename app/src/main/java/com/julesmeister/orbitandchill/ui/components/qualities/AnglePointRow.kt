package com.julesmeister.orbitandchill.ui.components.qualities

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.ZodiacGlyphWithDegree
import com.julesmeister.orbitandchill.ui.components.getZodiacGlyph
import com.julesmeister.orbitandchill.ui.components.getZodiacPastelColor
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

@Composable
fun AnglePointRow(
    point: PlanetPosition,
    onClick: (PlanetPosition) -> Unit = { }
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    val zodiacGlyph = getZodiacGlyph(point.sign)
    val isDarkMode = AppColors.FORCE_LIGHT_MODE
    val zodiacColor = getZodiacPastelColor(point.sign, isDarkMode)
    val zodiacTextColor = if (isDarkMode)
        MaterialTheme.colorScheme.onSurface
    else
        AppColors.ZodiacText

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

    val dims = getRowDimensions(isTablet)

    SplitButtonRow(
        dims = dims,
        onClick = { onClick(point) },
        sections = listOf(
            // Left section: Angle name (35%)
            SplitSection(
                weight = 0.35f,
                color = angleColor
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = dims.horizontalPadding, vertical = dims.verticalPadding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (isTablet) point.name.uppercase() else getShortPlanetName(point.name),
                        style = if (isTablet) MaterialTheme.typography.labelLarge else MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = angleTextColor
                    )
                }
            },

            // Right section: Sign + glyph + degree (65%)
            SplitSection(
                weight = 0.65f,
                color = zodiacColor
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            horizontal = dims.horizontalPadding,
                            vertical = if (isTablet) dims.verticalPadding else 2.dp
                        )
                ) {
                    ZodiacGlyphWithDegree(
                        zodiacGlyph = zodiacGlyph,
                        degreeText = degreeText,
                        isTablet = isTablet,
                        zodiacTextColor = zodiacTextColor,
                        showSignName = isTablet,
                        signName = point.sign.capitalizedFirst()
                    )
                }
            }
        )
    )
}
