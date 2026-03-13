package com.julesmeister.orbitandchill.ui.components.qualities

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.ui.components.getZodiacGlyph
import com.julesmeister.orbitandchill.ui.components.getZodiacPastelColor
import com.julesmeister.orbitandchill.ui.components.zodiacFontFamily

@Composable
fun HouseQualityRow(
    house: HousePosition,
    isTablet: Boolean = false,
    onClick: (HousePosition) -> Unit = { }
) {
    val zodiacGlyph = getZodiacGlyph(house.sign)
    val isDarkMode = false  // Force light mode
    val zodiacColor = getZodiacPastelColor(house.sign, isDarkMode)
    val zodiacTextColor = if (isDarkMode)
        MaterialTheme.colorScheme.onSurface
    else
        androidx.compose.ui.graphics.Color(0xFF1a1a1a)

    val degreeText = formatDegree(house.cusp)
    val dims = getRowDimensions(isTablet)

    SplitButtonRow(
        dims = dims,
        onClick = { onClick(house) },
        sections = listOf(
            // Left section: House number (35%)
            SplitSection(
                weight = 0.35f,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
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
                if (isTablet) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = dims.horizontalPadding, vertical = dims.verticalPadding),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = house.sign.replaceFirstChar { it.uppercase() },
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
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = dims.horizontalPadding, vertical = 2.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = house.sign.replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Medium,
                            color = zodiacTextColor
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = zodiacGlyph,
                                fontFamily = zodiacFontFamily,
                                fontSize = 15.sp,
                                color = zodiacTextColor
                            )
                            Text(
                                text = degreeText,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Medium,
                                color = zodiacTextColor,
                                fontSize = 10.sp
                            )
                        }
                    }
                }
            }
        )
    )
}
