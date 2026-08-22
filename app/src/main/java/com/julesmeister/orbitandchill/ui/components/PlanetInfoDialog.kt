package com.julesmeister.orbitandchill.ui.components

import com.julesmeister.orbitandchill.R
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.CelestialPointSignInterpretationService
import com.julesmeister.orbitandchill.service.SignInterpretationService
import com.julesmeister.orbitandchill.ui.components.planetdialog.*
import com.julesmeister.orbitandchill.ui.utils.getPlanetGradientColors
import com.julesmeister.orbitandchill.ui.utils.getPlanetInfo

/**
 * Main dialog for displaying detailed planet information
 * Includes natal chart planet data with full interpretations
 */
@Composable
fun PlanetInfoDialog(
    planet: PlanetPosition,
    onDismiss: () -> Unit
) {
    val closeLabel = stringResource(id = R.string.common_close)

    // Prepare display data
    val dialogData = preparePlanetDialogData(planet.name, planet.longitude)
    val planetInfo = dialogData.planetInfo
    val planetColors = dialogData.planetColors
    val signName = dialogData.signName
    val degreeInSign = dialogData.degreeInSign
    val minuteInSign = dialogData.minuteInSign

    // Format position text
    val positionText = "$signName ${degreeInSign}° ${minuteInSign}'"

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 600.dp),
            shape = RoundedCornerShape(OrbitRadius24),
            colors = CardDefaults.cardColors(
                containerColor = OrbitWhite
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Cosmic header section
                PlanetDialogCosmicHeader(
                    planetInfo = planetInfo,
                    planetColors = planetColors,
                    displayName = planetInfo.displayName,
                    positionText = positionText,
                    showRetrograde = planet.retrograde,
                    headerHeight = 200,
                    symbolSize = 72
                )

                // Content section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(OrbitSpace20),
                    verticalArrangement = Arrangement.spacedBy(OrbitSpace16)
                ) {
                    // Planet description
                    PlanetDescriptionSection(
                        description = planetInfo.description
                    )

                    ContentDivider()

                    // Planet in Sign interpretation
                    PlanetInSignSection(
                        planetName = planet.name,
                        displayName = planetInfo.displayName,
                        signName = signName,
                        planetColors = planetColors
                    )

                    ContentDivider()

                    // Zodiac Sign Ruler Information
                    ZodiacRulerInfoSection(
                        signName = signName,
                        planetColors = planetColors
                    )

                    // Only show divider if ruler info exists
                    val rulerInfo = com.julesmeister.orbitandchill.service.ZodiacRulerService.getRulerInfo(signName)
                    if (rulerInfo != null) {
                        ContentDivider()
                    }

                    // Degree Position Interpretation
                    DegreePositionSection(
                        degreeInSign = degreeInSign,
                        signName = signName,
                        planetColors = planetColors
                    )

                    // Vedic Health Section (Moon only)
                    if (planet.name.lowercase() == "moon" && planet.house > 0) {
                        ContentDivider()
                        VedicMoonHealthSection(
                            house = planet.house,
                            planetColors = planetColors
                        )
                    }

                    ContentDivider()

                    // Keywords section
                    KeywordsSection(
                        planetInfo = planetInfo,
                        planetColors = planetColors
                    )
                }

                // Close button
                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = OrbitSpace20, vertical = OrbitSpace12)
                        .height(48.dp),
                    shape = RoundedCornerShape(OrbitRadius24),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = planetColors.last(),
                        contentColor = OrbitWhite
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 0.dp,
                        pressedElevation = 2.dp
                    )
                ) {
                    Text(
                        closeLabel,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

/**
 * Simplified dialog for displaying transit planet information
 * Does not include degree/ruler sections (transit-specific)
 */
@Composable
fun TransitPlanetInfoDialog(
    transit: com.julesmeister.orbitandchill.data.Transit,
    onDismiss: () -> Unit
) {
    val closeLabel = stringResource(id = R.string.common_close)

    val planetInfo = getPlanetInfo(transit.planetName)
    val planetColors = getPlanetGradientColors(transit.planetName)

    // Format position text
    val positionText = "${transit.sign} ${transit.degree.toInt()}°"

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 500.dp),
            shape = RoundedCornerShape(OrbitRadius24),
            colors = CardDefaults.cardColors(
                containerColor = OrbitWhite
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Cosmic header section (smaller for transit)
                PlanetDialogCosmicHeader(
                    planetInfo = planetInfo,
                    planetColors = planetColors,
                    displayName = "Transit ${planetInfo.displayName}",
                    positionText = positionText,
                    showRetrograde = transit.retrograde,
                    headerHeight = 180,
                    symbolSize = 64
                )

                // Content section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(OrbitSpace20),
                    verticalArrangement = Arrangement.spacedBy(OrbitSpace16)
                ) {
                    // Description
                    Text(
                        text = "Current transit position of ${planetInfo.displayName}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OrbitBodyNeutral,
                        lineHeight = OrbitText22
                    )

                    ContentDivider()

                    // Transit interpretation (planet in sign only)
                    val isCelestialPoint = CelestialPointSignInterpretationService.isCelestialPoint(transit.planetName)
                    val signInterpretation = if (isCelestialPoint) {
                        CelestialPointSignInterpretationService.getInterpretation(transit.planetName, transit.sign)
                    } else {
                        SignInterpretationService.getInterpretation(transit.planetName, transit.sign)
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace8)) {
                        Text(
                            text = "${planetInfo.displayName} transiting ${transit.sign}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = planetColors[1]
                        )
                        Text(
                            text = signInterpretation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = OrbitBodyNeutral,
                            lineHeight = OrbitText22
                        )
                    }
                }

                // Close button
                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = OrbitSpace20, vertical = OrbitSpace12)
                        .height(48.dp),
                    shape = RoundedCornerShape(OrbitRadius24),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = planetColors.last(),
                        contentColor = OrbitWhite
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 0.dp,
                        pressedElevation = 2.dp
                    )
                ) {
                    Text(
                        closeLabel,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
