package com.julesmeister.orbitandchill.ui.components.qualities

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.ZodiacGlyphWithDegree
import com.julesmeister.orbitandchill.ui.components.getZodiacGlyph
import com.julesmeister.orbitandchill.ui.components.getZodiacPastelColor
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

@Composable
fun HouseQualityRow(
    house: HousePosition,
    isTablet: Boolean = false,
    onClick: (HousePosition) -> Unit = { }
) {
    val zodiacGlyph = getZodiacGlyph(house.sign)
    val isDarkMode = AppColors.FORCE_LIGHT_MODE
    val zodiacColor = getZodiacPastelColor(house.sign, isDarkMode)
    val zodiacTextColor = if (isDarkMode)
        MaterialTheme.colorScheme.onSurface
    else
        AppColors.ZodiacText

    val degreeText = formatDegree(house.cusp)
    val dims = getRowDimensions(isTablet)

    SplitButtonRow(
        dims = dims,
        onClick = { onClick(house) },
        sections = listOf(
            // Left section: House number (35%)
            SplitSection(
                weight = 0.35f,
                color = Color.White,
                tonalElevation = 0.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = dims.horizontalPadding, vertical = dims.verticalPadding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${getOrdinalHouse(house.number)} House",
                        style = if (isTablet) MaterialTheme.typography.labelLarge else MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            },

            // Right section: Sign label + glyph + degree (65%)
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
                        showSignName = true,
                        signName = house.sign.capitalizedFirst()
                    )
                }
            }
        )
    )
}
