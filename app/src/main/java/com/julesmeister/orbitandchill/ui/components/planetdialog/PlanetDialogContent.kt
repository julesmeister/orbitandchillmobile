package com.julesmeister.orbitandchill.ui.components.planetdialog

import androidx.compose.foundation.BorderStroke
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
import com.julesmeister.orbitandchill.service.*
import com.julesmeister.orbitandchill.ui.utils.PlanetInfoData

/**
 * Main description section for the planet
 */
@Composable
internal fun PlanetDescriptionSection(
    description: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = description,
        style = MaterialTheme.typography.bodyMedium,
        color = Color(0xFF2d3436),
        lineHeight = 22.sp,
        modifier = modifier
    )
}

/**
 * Planet in Sign interpretation section
 */
@Composable
internal fun PlanetInSignSection(
    planetName: String,
    displayName: String,
    signName: String,
    planetColors: List<Color>,
    modifier: Modifier = Modifier
) {
    val isCelestialPoint = CelestialPointSignInterpretationService.isCelestialPoint(planetName)
    val signInterpretation = if (isCelestialPoint) {
        CelestialPointSignInterpretationService.getInterpretation(planetName, signName)
    } else {
        SignInterpretationService.getInterpretation(planetName, signName)
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "$displayName in $signName",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = planetColors[1]
        )
        Text(
            text = signInterpretation,
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF2d3436),
            lineHeight = 22.sp
        )
    }
}

/**
 * Zodiac sign ruler information section with chips
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ZodiacRulerInfoSection(
    signName: String,
    planetColors: List<Color>,
    modifier: Modifier = Modifier
) {
    val rulerInfo = ZodiacRulerService.getRulerInfo(signName)

    if (rulerInfo != null) {
        Column(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "About $signName ${rulerInfo.symbol}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = planetColors[1]
            )

            // Sign attributes
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Ruler chip
                AttributeChip(
                    text = "♃ Ruled by ${rulerInfo.modernRuler ?: rulerInfo.traditionalRuler}",
                    color = Color(0xFF6C5CE7)
                )

                // Element chip
                AttributeChip(
                    text = "🔥 ${rulerInfo.element}",
                    color = Color(0xFFE17055)
                )

                // Modality chip
                AttributeChip(
                    text = "⚡ ${rulerInfo.modality}",
                    color = Color(0xFF00B894)
                )
            }

            Text(
                text = rulerInfo.description,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF636e72),
                lineHeight = 20.sp
            )
        }
    }
}

/**
 * Reusable attribute chip component
 */
@Composable
private fun AttributeChip(
    text: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = color.copy(alpha = 0.1f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.3f)),
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = color,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

/**
 * Degree position interpretation section
 */
@Composable
internal fun DegreePositionSection(
    degreeInSign: Int,
    signName: String,
    planetColors: List<Color>,
    modifier: Modifier = Modifier
) {
    val degreeInfo = DegreeInterpretationService.getDegreeInterpretation(degreeInSign)
    val isCritical = DegreeInterpretationService.isCriticalDegree(degreeInSign, signName)
    val decanInfo = DegreeInterpretationService.getDecanRuler(degreeInSign, signName)

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Degree Position: ${degreeInSign}°",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = planetColors[1]
            )
            if (isCritical) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFFFD700).copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, Color(0xFFFFD700))
                ) {
                    Text(
                        text = "⭐ Critical",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFD4AF37),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        // Degree theme
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = planetColors.last().copy(alpha = 0.08f)
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = degreeInfo.theme,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = planetColors.last()
                )
                Text(
                    text = degreeInfo.interpretation,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF2d3436),
                    lineHeight = 18.sp
                )
            }
        }

        // Decan information
        Text(
            text = decanInfo,
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF636e72),
            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
        )
    }
}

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
                        text = "🔍 Sensitive Body Area",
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
                        text = "⚠️ Common Stress Symptoms",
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
                        text = "✨ Healing Approach",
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

/**
 * Simple divider component
 */
@Composable
internal fun ContentDivider(modifier: Modifier = Modifier) {
    HorizontalDivider(
        color = Color(0xFFe0e0e0),
        thickness = 1.dp,
        modifier = modifier.padding(vertical = 4.dp)
    )
}
