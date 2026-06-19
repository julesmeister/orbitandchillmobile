package com.julesmeister.orbitandchill.ui.dialogs

import android.Manifest
import android.content.pm.PackageManager
import android.view.ViewGroup
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.julesmeister.orbitandchill.ui.dialogs.map.*
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView

private fun safeMapLifecycle(mapView: MapView, block: () -> Unit) {
    try { block() } catch (_: Exception) { }
}

@Composable
fun MapPickerDialog(
    onDismiss: () -> Unit,
    onLocationPicked: (latitude: Double, longitude: Double) -> Unit,
    initialLatitude: Double = 0.0,
    initialLongitude: Double = 0.0
) {
    val context = LocalContext.current
    var mapInstance by remember { mutableStateOf<MapLibreMap?>(null) }
    val hasInitialCoords = initialLatitude != 0.0 || initialLongitude != 0.0
    val startLatLng = if (hasInitialCoords) LatLng(initialLatitude, initialLongitude) else LatLng(20.0, 0.0)
    var centerLatLng by remember { mutableStateOf(startLatLng) }

    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            try {
                fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                    if (location != null) {
                        mapInstance?.animateCamera(
                            CameraUpdateFactory.newLatLngZoom(
                                LatLng(location.latitude, location.longitude), 12.0
                            ), 1000
                        )
                    }
                }
            } catch (_: Exception) { }
        }
    }

    fun goToMyLocation() {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED
        ) {
            try {
                fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                    if (location != null) {
                        mapInstance?.animateCamera(
                            CameraUpdateFactory.newLatLngZoom(
                                LatLng(location.latitude, location.longitude), 12.0
                            ), 1000
                        )
                    }
                }
            } catch (_: Exception) { }
        } else {
            locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    val dialogShape = RoundedCornerShape(20.dp)
    val surfaceColor = MaterialTheme.colorScheme.surface
    val cornerRadius = with(LocalDensity.current) { 20.dp.toPx() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.32f))
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onDismiss() },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .fillMaxHeight(0.68f)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { /* consume clicks */ }
                .shadow(12.dp, dialogShape)
                .background(surfaceColor, dialogShape)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = { ctx ->
                        MapView(ctx).apply {
                            layoutParams = ViewGroup.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.MATCH_PARENT
                            )
                        }.also { mv ->
                            safeMapLifecycle(mv) { mv.onCreate(null) }
                            safeMapLifecycle(mv) { mv.onStart() }
                            safeMapLifecycle(mv) { mv.onResume() }

                            try {
                                mv.getMapAsync { map ->
                                    mapInstance = map
                                    map.setStyle(
                                        "https://basemaps.cartocdn.com/gl/voyager-gl-style/style.json"
                                    ) {
                                        map.cameraPosition = org.maplibre.android.camera.CameraPosition.Builder()
                                            .target(startLatLng)
                                            .zoom(if (hasInitialCoords) 10.0 else 1.5)
                                            .bearing(0.0)
                                            .tilt(0.0)
                                            .build()

                                        map.uiSettings.isCompassEnabled = false
                                        map.uiSettings.isRotateGesturesEnabled = true
                                        map.uiSettings.isTiltGesturesEnabled = false
                                        map.uiSettings.isZoomGesturesEnabled = true
                                        map.uiSettings.isScrollGesturesEnabled = true

                                        map.addOnCameraIdleListener {
                                            map.cameraPosition.target?.let { centerLatLng = it }
                                        }
                                    }
                                }
                            } catch (_: Exception) { }
                        }
                    },
                    update = { },
                    onReset = { mv ->
                        safeMapLifecycle(mv) { mv.onPause() }
                        safeMapLifecycle(mv) { mv.onStop() }
                    },
                    onRelease = { mv ->
                        safeMapLifecycle(mv) { mv.onPause() }
                        safeMapLifecycle(mv) { mv.onStop() }
                        safeMapLifecycle(mv) { mv.onDestroy() }
                    }
                )

                CornerMaskOverlay(cornerRadius, surfaceColor)

                MapCloseButton(onDismiss = onDismiss)

                CenterCrosshair()

                MyLocationFab(onClick = { goToMyLocation() })

                CoordinatesBar(
                    latitude = centerLatLng.latitude,
                    longitude = centerLatLng.longitude,
                    onConfirm = {
                        onLocationPicked(centerLatLng.latitude, centerLatLng.longitude)
                    }
                )
            }
        }
    }
}
