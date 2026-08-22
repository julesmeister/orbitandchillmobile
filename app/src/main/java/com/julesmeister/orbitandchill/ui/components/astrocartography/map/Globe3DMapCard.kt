package com.julesmeister.orbitandchill.ui.components.astrocartography.map

import android.view.MotionEvent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapLibreMap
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
    showParans: Boolean = true,
    fullScreen: Boolean = false,
    onMapReady: (MapLibreMap) -> Unit = {},
    onMapReadyForLocation: ((Double, Double) -> Unit) -> Unit = {}
) {
    var mapView by remember { mutableStateOf<MapView?>(null) }
    var mapInstance by remember { mutableStateOf<MapLibreMap?>(null) }
    var style by remember { mutableStateOf<Style?>(null) }

    // Card-wrapped globe container with polished styling
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(if (fullScreen) 500.dp else 350.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.10f))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.fillMaxSize()) {
            Globe3DView(
                modifier = Modifier.fillMaxSize(),
                onMapTap = { lat, lng ->
                    onMapTap(lat, lng)
                },
                onMapReady = { mv ->
                    mapView = mv
                    mv.setOnTouchListener { view, event ->
                        when (event.action) {
                            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE -> {
                                view.parent?.requestDisallowInterceptTouchEvent(true)
                            }
                            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                                view.parent?.requestDisallowInterceptTouchEvent(false)
                            }
                        }
                        false
                    }
                    mv.getMapAsync { map ->
                        mapInstance = map
                        onMapReady(map)
                        map.getStyle { s ->
                            style = s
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
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(12.dp)
        ) {
            Text(
                text = "🌍",
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier
                    .background(
                        MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                        RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }

        FloatingActionButton(
            onClick = {
                onMapReadyForLocation { lat, lng ->
                    mapInstance?.animateCamera(
                        CameraUpdateFactory.newLatLngZoom(
                            LatLng(lat, lng),
                            8.0
                        ),
                        1000
                    )
                }
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ) {
            Icon(
                imageVector = Icons.Default.MyLocation,
                contentDescription = "Go to my location"
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 16.dp, bottom = 16.dp, end = 80.dp)
                .background(
                    MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                    RoundedCornerShape(8.dp)
                )
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Text(
                text = "Pinch to zoom • Drag to rotate • Tap to analyze",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
    } // Close outer Box

    LaunchedEffect(selectedPlanets, selectedLineTypes, showParans, style) {
        style?.let { s ->
            updatePlanetaryLines(s, astroData, selectedPlanets, selectedLineTypes, showParans)
        }
    }
}
