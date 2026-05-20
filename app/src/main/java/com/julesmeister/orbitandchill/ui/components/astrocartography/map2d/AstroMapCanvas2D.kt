package com.julesmeister.orbitandchill.ui.components.astrocartography.map

import android.util.Log
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * World Map Canvas for drawing planetary lines on a world map
 * Now with tap-to-analyze functionality
 */
@Composable
fun WorldMapCard(
    astroData: AstrocartographyResultExtended,
    selectedPlanets: Set<String>,
    selectedLineTypes: Set<AstroLineType>,
    onMapTap: (Double, Double) -> Unit,
    modifier: Modifier = Modifier,
    showParans: Boolean = true
) {
    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(
            containerColor = OrbitCardBg
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(2f)
                    .padding(12.dp)
            ) {
                // World Map Canvas with tap gesture
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(Unit) {
                            detectTapGestures { offset ->
                                val width = size.width.toFloat()
                                val height = size.height.toFloat()
                                // Convert tap coordinates back to lat/lng
                                val lng = (offset.x / width * 360) - 180
                                val lat = 90 - (offset.y / height * 180)
                                onMapTap(lat.toDouble(), lng.toDouble())
                            }
                        }
                ) {
                    val width = size.width
                    val height = size.height

                    // Draw simplified world map background
                    drawRect(
                        color = Color(0xFF1A3D5C),
                        size = size
                    )

                    // Draw continents and grid
                    drawContinents(width, height)
                    drawGridLines(width, height)

                    // Draw planetary lines
                    drawPlanetaryLines(astroData, selectedPlanets, selectedLineTypes, width, height)

                    // Draw parans if enabled
                    if (showParans) {
                        drawParans(astroData.parans, selectedPlanets, width, height)
                    }

                    // Mark birth location
                    drawBirthLocation(astroData.birthLatitude, astroData.birthLongitude, width, height)
                }
            }

            // Tap hint with M3 styling
            Row(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 8.dp, top = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    modifier = Modifier.size(14.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Tap anywhere to analyze location",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun DrawScope.drawPlanetaryLines(
    astroData: AstrocartographyResultExtended,
    selectedPlanets: Set<String>,
    selectedLineTypes: Set<AstroLineType>,
    width: Float,
    height: Float
) {
    astroData.planets.forEach { planetData ->
        if (planetData.planet in selectedPlanets) {
            val color = PlanetColors.getColor(planetData.planet)

            planetData.mcLine?.let { line ->
                if (AstroLineType.MC in selectedLineTypes) {
                    drawLineOnMap(line, width, height, color, isMeridian = true)
                }
            }
            planetData.icLine?.let { line ->
                if (AstroLineType.IC in selectedLineTypes) {
                    drawLineOnMap(line, width, height, color, isMeridian = true)
                }
            }
            planetData.acLine?.let { line ->
                if (AstroLineType.AC in selectedLineTypes) {
                    drawLineOnMap(line, width, height, color, isMeridian = false)
                }
            }
            planetData.dcLine?.let { line ->
                if (AstroLineType.DC in selectedLineTypes) {
                    drawLineOnMap(line, width, height, color, isMeridian = false)
                }
            }
        }
    }
}

private fun DrawScope.drawBirthLocation(
    birthLat: Double,
    birthLng: Double,
    width: Float,
    height: Float
) {
    val birthX = ((birthLng + 180) / 360 * width).toFloat()
    val birthY = ((90 - birthLat) / 180 * height).toFloat()

    drawCircle(
        color = Color.Yellow,
        radius = 8f,
        center = Offset(birthX, birthY)
    )
    drawCircle(
        color = Color.Black,
        radius = 4f,
        center = Offset(birthX, birthY)
    )
}

private fun DrawScope.drawContinents(width: Float, height: Float) {
    val continentColor = Color(0xFF2D5A3F)

    // North America
    drawRect(
        color = continentColor,
        topLeft = Offset(width * 0.05f, height * 0.15f),
        size = androidx.compose.ui.geometry.Size(width * 0.25f, height * 0.35f)
    )

    // South America
    drawRect(
        color = continentColor,
        topLeft = Offset(width * 0.22f, height * 0.5f),
        size = androidx.compose.ui.geometry.Size(width * 0.12f, height * 0.4f)
    )

    // Europe
    drawRect(
        color = continentColor,
        topLeft = Offset(width * 0.45f, height * 0.18f),
        size = androidx.compose.ui.geometry.Size(width * 0.15f, height * 0.2f)
    )

    // Africa
    drawRect(
        color = continentColor,
        topLeft = Offset(width * 0.47f, height * 0.4f),
        size = androidx.compose.ui.geometry.Size(width * 0.18f, height * 0.4f)
    )

    // Asia
    drawRect(
        color = continentColor,
        topLeft = Offset(width * 0.6f, height * 0.15f),
        size = androidx.compose.ui.geometry.Size(width * 0.3f, height * 0.4f)
    )

    // Australia
    drawRect(
        color = continentColor,
        topLeft = Offset(width * 0.75f, height * 0.65f),
        size = androidx.compose.ui.geometry.Size(width * 0.15f, height * 0.2f)
    )
}

private fun DrawScope.drawGridLines(width: Float, height: Float) {
    val gridColor = Color(0xFF3A5A7A)

    // Longitude lines every 60 degrees
    for (lng in -120..120 step 60) {
        val x = ((lng + 180) / 360f * width)
        drawLine(
            color = gridColor,
            start = Offset(x, 0f),
            end = Offset(x, height),
            strokeWidth = 0.5f
        )
    }

    // Latitude lines every 30 degrees
    for (lat in -60..60 step 30) {
        val y = ((90 - lat) / 180f * height)
        drawLine(
            color = gridColor,
            start = Offset(0f, y),
            end = Offset(width, y),
            strokeWidth = 0.5f
        )
    }
}

private fun DrawScope.drawLineOnMap(
    line: AstroLine,
    width: Float,
    height: Float,
    color: Color,
    isMeridian: Boolean
) {
    if (line.coordinates.isEmpty()) return

    val path = Path()
    var first = true

    line.coordinates.forEach { point ->
        val x = ((point.lng + 180) / 360 * width).toFloat()
        val y = ((90 - point.lat) / 180 * height).toFloat()

        if (first) {
            path.moveTo(x, y)
            first = false
        } else {
            path.lineTo(x, y)
        }
    }

    drawPath(
        path = path,
        color = color.copy(alpha = 0.8f),
        style = Stroke(
            width = if (isMeridian) 2.5f else 2f,
            cap = StrokeCap.Round
        )
    )
}

private fun DrawScope.drawParans(
    parans: List<Paran>,
    selectedPlanets: Set<String>,
    width: Float,
    height: Float
) {
    // Only show parans where both planets are selected
    val visibleParans = parans.filter { paran ->
        (paran.planet1 in selectedPlanets) && (paran.planet2 in selectedPlanets)
    }

    // Debug logging
    Log.d("AstroMap", "Total parans: ${parans.size}, Visible: ${visibleParans.size}")
    Log.d("AstroMap", "Selected planets: $selectedPlanets")
    visibleParans.take(3).forEach { paran ->
        Log.d("AstroMap", "Drawing paran: ${paran.planet1}-${paran.planet2} ${paran.crossingType} at (${paran.latitude}, ${paran.longitude})")
    }

    visibleParans.forEach { paran ->
        val x = paran.longitude?.let { ((it + 180) / 360 * width).toFloat() } ?: (width / 2)
        val y = ((90 - paran.latitude) / 180 * height).toFloat()

        // Draw star/cross shape for paran
        val color = when (paran.strength) {
            ParanStrength.MAJOR -> Color(0xFFFFD700)  // Gold
            ParanStrength.MINOR -> Color(0xFFC0C0C0)  // Silver
        }

        // Draw outer circle
        drawCircle(
            color = color.copy(alpha = 0.6f),
            radius = 10f,
            center = Offset(x, y)
        )

        // Draw inner dot
        drawCircle(
            color = Color.White,
            radius = 4f,
            center = Offset(x, y)
        )
    }
}
