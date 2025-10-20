package com.julesmeister.orbitandchill.ui.components.qualities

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
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.ui.components.getZodiacGlyph
import com.julesmeister.orbitandchill.ui.components.getZodiacPastelColor
import com.julesmeister.orbitandchill.ui.components.zodiacFontFamily

@Composable
fun HouseQualityRow(
    house: HousePosition,
    onClick: (HousePosition) -> Unit = { }
) {
    // Get zodiac glyph and color
    val zodiacGlyph = getZodiacGlyph(house.sign)
    val isDarkMode = false  // Force light mode
    val zodiacColor = getZodiacPastelColor(house.sign, isDarkMode)
    val zodiacTextColor = if (isDarkMode)
        MaterialTheme.colorScheme.onSurface
    else
        androidx.compose.ui.graphics.Color(0xFF1a1a1a)

    // Format degree display
    val degreeText = formatDegree(house.cusp)

    // M3 Split Button style
    Surface(
        onClick = { onClick(house) },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            // Left section: House number (35%)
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
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 1.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${getOrdinalHouse(house.number)} House",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Right section: Sign label + glyph + degree (65%)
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
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Sign name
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
                        // Zodiac glyph with custom font
                        Text(
                            text = zodiacGlyph,
                            fontFamily = zodiacFontFamily,
                            style = MaterialTheme.typography.titleMedium,
                            fontSize = 20.sp,
                            color = zodiacTextColor
                        )

                        // Degree
                        Text(
                            text = degreeText,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium,
                            color = zodiacTextColor
                        )
                    }
                }
            }
        }
    }
}