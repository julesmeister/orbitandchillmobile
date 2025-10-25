package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.SignInterpretationService
import com.julesmeister.orbitandchill.service.CelestialPointSignInterpretationService
import com.julesmeister.orbitandchill.service.ZodiacRulerService
import com.julesmeister.orbitandchill.service.DegreeInterpretationService
import com.julesmeister.orbitandchill.ui.utils.PlanetInfoData
import com.julesmeister.orbitandchill.ui.utils.getPlanetGradientColors
import com.julesmeister.orbitandchill.ui.utils.getPlanetInfo

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PlanetInfoDialog(
    planet: PlanetPosition,
    onDismiss: () -> Unit
) {
    val planetInfo = getPlanetInfo(planet.name)
    val signNames = listOf("Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo", "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces")

    val signIndex = (planet.longitude / 30).toInt() % 12
    val signName = if (signIndex < 12) signNames[signIndex] else "Unknown"
    val degreeInSign = (planet.longitude % 30).toInt()
    val minuteInSign = (((planet.longitude % 30) - degreeInSign) * 60).toInt()

    // Get planet-specific colors
    val planetColors = getPlanetGradientColors(planet.name)

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 600.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Cosmic header section with gradient
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                ) {
                    // Gradient background - planet-specific colors
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = planetColors
                                )
                            )
                    )

                    // Decorative stars/dots
                    Box(
                        modifier = Modifier
                            .offset(x = 40.dp, y = 30.dp)
                            .size(4.dp)
                            .background(Color.White.copy(alpha = 0.8f), CircleShape)
                    )
                    Box(
                        modifier = Modifier
                            .offset(x = 120.dp, y = 50.dp)
                            .size(3.dp)
                            .background(Color.White.copy(alpha = 0.6f), CircleShape)
                    )
                    Box(
                        modifier = Modifier
                            .offset(x = 200.dp, y = 35.dp)
                            .size(2.dp)
                            .background(Color.White.copy(alpha = 0.7f), CircleShape)
                    )
                    Box(
                        modifier = Modifier
                            .offset(x = 280.dp, y = 60.dp)
                            .size(4.dp)
                            .background(Color.White.copy(alpha = 0.5f), CircleShape)
                    )
                    Box(
                        modifier = Modifier
                            .offset(x = 60.dp, y = 100.dp)
                            .size(2.dp)
                            .background(Color.White.copy(alpha = 0.6f), CircleShape)
                    )
                    Box(
                        modifier = Modifier
                            .offset(x = 250.dp, y = 120.dp)
                            .size(3.dp)
                            .background(Color.White.copy(alpha = 0.8f), CircleShape)
                    )

                    // Large planet symbol
                    Box(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .offset(y = (-10).dp)
                    ) {
                        // Glow effect
                        Box(
                            modifier = Modifier
                                .size(100.dp)
                                .background(
                                    Color.White.copy(alpha = 0.1f),
                                    CircleShape
                                )
                        )
                        Text(
                            text = planetInfo.symbol,
                            style = MaterialTheme.typography.displayLarge,
                            fontSize = 72.sp,
                            color = Color.White,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    // Planet name and position overlay at bottom
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        planetColors.last().copy(alpha = 0.9f)
                                    )
                                )
                            )
                            .padding(16.dp)
                    ) {
                        Text(
                            text = planetInfo.displayName,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "$signName ${degreeInSign}° ${minuteInSign}'",
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                            if (planet.retrograde) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFFF6B6B).copy(alpha = 0.3f)
                                ) {
                                    Text(
                                        text = "℞ Retrograde",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Content section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Description
                    Text(
                        text = planetInfo.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF2d3436),
                        lineHeight = 22.sp
                    )

                    HorizontalDivider(
                        color = Color(0xFFe0e0e0),
                        thickness = 1.dp,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )

                    // Planet in Sign Interpretation
                    val isCelestialPoint = CelestialPointSignInterpretationService.isCelestialPoint(planet.name)
                    val signInterpretation = if (isCelestialPoint) {
                        CelestialPointSignInterpretationService.getInterpretation(planet.name, signName)
                    } else {
                        SignInterpretationService.getInterpretation(planet.name, signName)
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "${planetInfo.displayName} in $signName",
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

                    HorizontalDivider(
                        color = Color(0xFFe0e0e0),
                        thickness = 1.dp,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )

                    // Zodiac Sign Ruler Information
                    val rulerInfo = ZodiacRulerService.getRulerInfo(signName)
                    if (rulerInfo != null) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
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
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = Color(0xFF6C5CE7).copy(alpha = 0.1f),
                                    border = BorderStroke(1.dp, Color(0xFF6C5CE7).copy(alpha = 0.3f))
                                ) {
                                    Text(
                                        text = "♃ Ruled by ${rulerInfo.modernRuler ?: rulerInfo.traditionalRuler}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color(0xFF6C5CE7),
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }

                                // Element chip
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = Color(0xFFE17055).copy(alpha = 0.1f),
                                    border = BorderStroke(1.dp, Color(0xFFE17055).copy(alpha = 0.3f))
                                ) {
                                    Text(
                                        text = "🔥 ${rulerInfo.element}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color(0xFFE17055),
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }

                                // Modality chip
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = Color(0xFF00B894).copy(alpha = 0.1f),
                                    border = BorderStroke(1.dp, Color(0xFF00B894).copy(alpha = 0.3f))
                                ) {
                                    Text(
                                        text = "⚡ ${rulerInfo.modality}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color(0xFF00B894),
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }

                            Text(
                                text = rulerInfo.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF636e72),
                                lineHeight = 20.sp
                            )
                        }

                        HorizontalDivider(
                            color = Color(0xFFe0e0e0),
                            thickness = 1.dp,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }

                    // Degree Position Interpretation
                    val degreeInfo = DegreeInterpretationService.getDegreeInterpretation(degreeInSign)
                    val isCritical = DegreeInterpretationService.isCriticalDegree(degreeInSign, signName)
                    val decanInfo = DegreeInterpretationService.getDecanRuler(degreeInSign, signName)

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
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

                    HorizontalDivider(
                        color = Color(0xFFe0e0e0),
                        thickness = 1.dp,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )

                    // Keywords section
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

                // Elegant close button
                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp)
                        .height(48.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = planetColors.last(),
                        contentColor = Color.White
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 0.dp,
                        pressedElevation = 2.dp
                    )
                ) {
                    Text(
                        "Close",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TransitPlanetInfoDialog(
    transit: com.julesmeister.orbitandchill.data.Transit,
    onDismiss: () -> Unit
) {
    val planetInfo = getPlanetInfo(transit.planetName)

    // Get planet-specific colors
    val planetColors = getPlanetGradientColors(transit.planetName)

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 500.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Cosmic header section with gradient
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                ) {
                    // Gradient background - planet-specific colors
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = planetColors
                                )
                            )
                    )

                    // Large planet symbol
                    Box(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .offset(y = (-10).dp)
                    ) {
                        // Glow effect
                        Box(
                            modifier = Modifier
                                .size(90.dp)
                                .background(
                                    Color.White.copy(alpha = 0.1f),
                                    CircleShape
                                )
                        )
                        Text(
                            text = planetInfo.symbol,
                            style = MaterialTheme.typography.displayLarge,
                            fontSize = 64.sp,
                            color = Color.White,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    // Planet name and position overlay at bottom
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        planetColors.last().copy(alpha = 0.9f)
                                    )
                                )
                            )
                            .padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Transit ${planetInfo.displayName}",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${transit.sign} ${transit.degree.toInt()}°",
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                            if (transit.retrograde) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFFF6B6B).copy(alpha = 0.3f)
                                ) {
                                    Text(
                                        text = "℞ Retrograde",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Content section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Description
                    Text(
                        text = "Current transit position of ${planetInfo.displayName}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF2d3436),
                        lineHeight = 22.sp
                    )

                    HorizontalDivider(
                        color = Color(0xFFe0e0e0),
                        thickness = 1.dp,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )

                    // Transit interpretation
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "${planetInfo.displayName} transiting ${transit.sign}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = planetColors[1]
                        )
                        val isCelestialPoint = CelestialPointSignInterpretationService.isCelestialPoint(transit.planetName)
                        val signInterpretation = if (isCelestialPoint) {
                            CelestialPointSignInterpretationService.getInterpretation(transit.planetName, transit.sign)
                        } else {
                            SignInterpretationService.getInterpretation(transit.planetName, transit.sign)
                        }
                        Text(
                            text = signInterpretation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF2d3436),
                            lineHeight = 22.sp
                        )
                    }
                }

                // Close button
                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp)
                        .height(48.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = planetColors.last(),
                        contentColor = Color.White
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 0.dp,
                        pressedElevation = 2.dp
                    )
                ) {
                    Text(
                        "Close",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
