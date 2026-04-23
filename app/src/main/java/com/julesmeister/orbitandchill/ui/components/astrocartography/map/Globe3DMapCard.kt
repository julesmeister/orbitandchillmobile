package com.julesmeister.orbitandchill.ui.components.astrocartography.map

import androidx.compose.foundation.layout.*
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style

/**
 * 3D Globe Map Card for Astrocartography
 * Inspired by three-globe: interactive 3D sphere with glowing planetary lines
 */
@Composable
fun Globe3DMapCard(
    astroData: AstrocartographyResultExtended,
    selectedPlanets: Set<String>,
    selectedLineTypes: Set<AstroLineType>,
    onMapTap: (Double, Double) -> Unit,
    modifier: Modifier = Modifier,
    showParans: Boolean = true
) {
    var mapView by remember { mutableStateOf<MapView?>(null) }
    var style by remember { mutableStateOf<Style?>(null) }
    
    // Track which lines are currently displayed
    val displayedLines = remember { mutableStateMapOf<String, Boolean>() }
    
    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.0f) // Square for globe view
                    .padding(12.dp)
            ) {
                // 3D Globe
                Globe3DView(
                    modifier = Modifier.fillMaxSize(),
                    onMapTap = { lat, lng ->
                        onMapTap(lat, lng)
                    },
                    onMapReady = { mv ->
                        mapView = mv
                        mv.getMapAsync { map ->
                            map.getStyle { s ->
                                style = s
                                // Initial line draw
                                updatePlanetaryLines(
                                    s,
                                    astroData,
                                    selectedPlanets,
                                    selectedLineTypes,
                                    showParans
                                )
                            }
                        }
                    }
                )
                
                // Overlay: Globe indicator
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                ) {
                    Text(
                        text = "3D GLOBE",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
            
            // Tap hint
            Row(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 8.dp, top = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Pinch to zoom, drag to rotate, tap to analyze",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
    
    // Update lines when selections change
    LaunchedEffect(selectedPlanets, selectedLineTypes, showParans, style) {
        style?.let { s ->
            updatePlanetaryLines(s, astroData, selectedPlanets, selectedLineTypes, showParans)
        }
    }
}

/**
 * Update planetary lines on the 3D globe
 */
private fun updatePlanetaryLines(
    style: Style,
    astroData: AstrocartographyResultExtended,
    selectedPlanets: Set<String>,
    selectedLineTypes: Set<AstroLineType>,
    showParans: Boolean
) {
    // Clear existing lines
    val sourcesToRemove = style.sources
        .filter { it.id.startsWith("planet_line_") || it.id.startsWith("paran_") }
        .map { it.id }
    
    sourcesToRemove.forEach { sourceId ->
        removePlanetaryLine(style, sourceId)
    }
    
    // Add MC/IC lines (meridians)
    astroData.planets.filter { it.planet in selectedPlanets }.forEach { planet ->
        val color = PlanetColors.getHexColor(planet.planet)
        
        if (AstroLineType.MC in selectedLineTypes && planet.mcLine != null) {
            // Extract longitude from first coordinate point
            val mcLng = planet.mcLine.coordinates.firstOrNull()?.lng ?: return@forEach
            val mcPoints = generateMeridianPoints(mcLng)
            addPlanetaryLine(
                style = style,
                sourceId = "planet_line_${planet.planet}_mc",
                lineCoordinates = mcPoints,
                color = color,
                width = 3f
            )
        }
        
        if (AstroLineType.IC in selectedLineTypes && planet.icLine != null) {
            // Extract longitude from first coordinate point
            val icLng = planet.icLine.coordinates.firstOrNull()?.lng ?: return@forEach
            val icPoints = generateMeridianPoints(icLng)
            addPlanetaryLine(
                style = style,
                sourceId = "planet_line_${planet.planet}_ic",
                lineCoordinates = icPoints,
                color = color,
                width = 2f
            )
        }
    }
    
    // Add parans as glowing dots
    if (showParans) {
        val majorParans = astroData.parans.filter { 
            it.strength == ParanStrength.MAJOR && 
            (it.planet1 in selectedPlanets || it.planet2 in selectedPlanets)
        }.take(10) // Limit to avoid clutter
        
        majorParans.forEachIndexed { index, paran ->
            addParanMarker(style, paran, index)
        }
    }
}

/**
 * Generate points for a meridian line (MC/IC)
 * Creates a great circle line from North to South pole at given longitude
 */
private fun generateMeridianPoints(longitude: Double): List<Pair<Double, Double>> {
    val points = mutableListOf<Pair<Double, Double>>()
    // Sample points from North pole to South pole
    for (lat in 90 downTo -90 step 5) {
        points.add(lat.toDouble() to longitude)
    }
    return points
}

/**
 * Add a paran marker as a glowing point on the globe
 */
private fun addParanMarker(style: Style, paran: Paran, index: Int) {
    // Create a small circle around the paran location
    val radius = 2.0 // degrees
    val circlePoints = mutableListOf<Pair<Double, Double>>()
    
    val paranLat = paran.latitude
    val paranLng = paran.longitude ?: return // Skip if longitude is null
    
    for (angle in 0..360 step 30) {
        val rad = Math.toRadians(angle.toDouble())
        val lat = paranLat + radius * kotlin.math.cos(rad)
        val lng = paranLng + radius * kotlin.math.sin(rad) / kotlin.math.cos(
            Math.toRadians(paranLat)
        )
        circlePoints.add(lat to lng)
    }
    
    // Close the circle
    circlePoints.add(circlePoints.first())
    
    addPlanetaryLine(
        style = style,
        sourceId = "paran_${index}_${paran.planet1}_${paran.planet2}",
        lineCoordinates = circlePoints,
        color = "#FFD700", // Gold color for parans
        width = 2f
    )
}

/**
 * Helper to get hex color from PlanetColors
 */
private fun PlanetColors.getHexColor(planet: String): String {
    return when (planet) {
        "Sun" -> "#FFA500"     // Orange
        "Moon" -> "#C0C0C0"   // Silver
        "Mercury" -> "#00CED1" // DarkTurquoise
        "Venus" -> "#FF69B4"   // HotPink
        "Mars" -> "#FF0000"    // Red
        "Jupiter" -> "#FFD700" // Gold
        "Saturn" -> "#808080"  // Gray
        "Uranus" -> "#00FFFF"  // Cyan
        "Neptune" -> "#0000FF" // Blue
        "Pluto" -> "#800080"   // Purple
        else -> "#FFFFFF"      // White
    }
}
