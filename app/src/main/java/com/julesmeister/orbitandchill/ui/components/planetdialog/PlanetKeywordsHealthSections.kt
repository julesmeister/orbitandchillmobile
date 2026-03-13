package com.julesmeister.orbitandchill.ui.components.planetdialog

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.service.VedicMoonHealthService
import com.julesmeister.orbitandchill.ui.utils.PlanetInfoData

/**
 * Keywords section with flowing chips
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun KeywordsSection(
    planetInfo: PlanetInfoData,
    planetColors: List<Color>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Key Themes",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = planetColors[1]
        )

        // Keywords in flowing chip style
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            planetInfo.keywords.forEach { keyword ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = planetColors.last().copy(alpha = 0.1f),
                    border = BorderStroke(1.dp, planetColors.last().copy(alpha = 0.3f))
                ) {
                    Text(
                        text = keyword,
                        style = MaterialTheme.typography.labelMedium,
                        color = planetColors.last(),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

/**
 * Vedic health interpretation section for Moon
 */
@Composable
internal fun VedicMoonHealthSection(
    house: Int,
    planetColors: List<Color>,
    modifier: Modifier = Modifier
) {
    val healthInterpretation = VedicMoonHealthService.getMoonHealthInterpretation(house)

    if (healthInterpretation != null) {
        Column(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Section title
            Text(
                text = "Vedic Medical Astrology",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = planetColors[1]
            )

            // Body area highlight
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF00B894).copy(alpha = 0.1f),
                border = BorderStroke(1.dp, Color(0xFF00B894).copy(alpha = 0.3f))
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "\uD83D\uDD0D Sensitive Body Area",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF00B894)
                    )
                    Text(
                        text = healthInterpretation.bodyArea,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2d3436)
                    )
                }
            }

            // Sensitivity description
            Text(
                text = healthInterpretation.sensitivity,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF2d3436),
                lineHeight = 22.sp
            )

            // Common symptoms
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFE17055).copy(alpha = 0.08f)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "\u26A0\uFE0F Common Stress Symptoms",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE17055)
                    )
                    Text(
                        text = healthInterpretation.symptoms,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF2d3436),
                        lineHeight = 20.sp
                    )
                }
            }

            // Healing approach
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF6C5CE7).copy(alpha = 0.08f)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "\u2728 Healing Approach",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6C5CE7)
                    )
                    Text(
                        text = healthInterpretation.healingApproach,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF2d3436),
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}
