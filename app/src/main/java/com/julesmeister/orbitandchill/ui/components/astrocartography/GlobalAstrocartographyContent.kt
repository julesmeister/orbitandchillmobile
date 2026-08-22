package com.julesmeister.orbitandchill.ui.components.astrocartography

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces.BestPlacesSummaryCard
import com.julesmeister.orbitandchill.ui.components.astrocartography.filters.FilterSection
import com.julesmeister.orbitandchill.ui.components.astrocartography.legend.LegendSection
import com.julesmeister.orbitandchill.ui.components.astrocartography.map.Globe3DMapCard
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapLibreMap

/**
 * Global Astrocartography Content - World map view with planetary lines
 */
@Composable
fun GlobalAstrocartographyContent(
    astroData: AstrocartographyResultExtended,
    selectedPlanets: Set<String>,
    selectedLineTypes: Set<AstroLineType>,
    showParans: Boolean,
    onPlanetToggle: (String) -> Unit,
    onLineTypeToggle: (AstroLineType) -> Unit,
    onShowParansToggle: () -> Unit,
    onMapTap: (Double, Double) -> Unit,
    onCityClick: (WorldCity) -> Unit,
    onMapReadyForLocation: ((Double, Double) -> Unit) -> Unit
) {
    var mapInstance by remember { mutableStateOf<MapLibreMap?>(null) }

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Best Places Summary - Energy-based city ranking
        BestPlacesSummaryCard(
            astroData = astroData,
            selectedPlanets = selectedPlanets,
            selectedLineTypes = selectedLineTypes,
            onCityClick = { city ->
                mapInstance?.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(
                        LatLng(city.latitude, city.longitude),
                        8.0
                    ),
                    1000
                )
                onCityClick(city)
            }
        )

        // Filters
        Box(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            FilterSection(
                selectedPlanets = selectedPlanets,
                onPlanetToggle = onPlanetToggle,
                selectedLineTypes = selectedLineTypes,
                onLineTypeToggle = onLineTypeToggle,
                showParans = showParans,
                onShowParansToggle = onShowParansToggle,
                paransCount = astroData.parans.count { 
                    it.planet1 in selectedPlanets && it.planet2 in selectedPlanets 
                }
            )
        }

        // Full Screen 3D Globe Map with planetary lines
        Box(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Globe3DMapCard(
                astroData = astroData,
                selectedPlanets = selectedPlanets,
                selectedLineTypes = selectedLineTypes,
                onMapTap = onMapTap,
                modifier = Modifier.fillMaxWidth(),
                showParans = showParans,
                fullScreen = true,
                onMapReady = { map -> mapInstance = map },
                onMapReadyForLocation = onMapReadyForLocation
            )
        }

        // Wavy divider before legend
        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            WavyDivider(
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
            )
        }

        // Legend
        Box(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            LegendSection(astroData.planets, selectedPlanets)
        }

        // Planetary Line Meanings reference
        Box(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            PlanetaryLineMeaningsSection()
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
