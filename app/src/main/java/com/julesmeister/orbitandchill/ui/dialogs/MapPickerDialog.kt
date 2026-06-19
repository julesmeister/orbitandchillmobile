package com.julesmeister.orbitandchill.ui.dialogs

import android.Manifest
import android.content.pm.PackageManager
import android.view.ViewGroup
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.Style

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
    var mapView by remember { mutableStateOf<MapView?>(null) }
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
                                        map.cameraPosition = CameraPosition.Builder()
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
                            mapView = mv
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

                Canvas(modifier = Modifier.fillMaxSize()) {
                    val r = 20.dp.toPx()
                    val w = size.width
                    val h = size.height

                    // Top-left corner mask
                    drawPath(
                        Path().apply {
                            moveTo(0f, 0f)
                            lineTo(r, 0f)
                            arcTo(Rect(0f, 0f, r * 2, r * 2), 270f, -90f, false)
                            close()
                        },
                        surfaceColor
                    )
                    // Top-right corner mask
                    drawPath(
                        Path().apply {
                            moveTo(w, 0f)
                            lineTo(w - r, 0f)
                            arcTo(Rect(w - r * 2, 0f, w, r * 2), 270f, 90f, false)
                            close()
                        },
                        surfaceColor
                    )
                    // Bottom-left corner mask
                    drawPath(
                        Path().apply {
                            moveTo(0f, h)
                            lineTo(0f, h - r)
                            arcTo(Rect(0f, h - r * 2, r * 2, h), 180f, -90f, false)
                            close()
                        },
                        surfaceColor
                    )
                    // Bottom-right corner mask
                    drawPath(
                        Path().apply {
                            moveTo(w, h)
                            lineTo(w, h - r)
                            arcTo(Rect(w - r * 2, h - r * 2, w, h), 90f, 90f, false)
                            close()
                        },
                        surfaceColor
                    )
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f))
                ) {
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Color.Red.copy(alpha = 0.5f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                        )
                    }
                }

                FloatingActionButton(
                    onClick = { goToMyLocation() },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 16.dp, bottom = 80.dp),
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ) {
                    Icon(
                        imageVector = Icons.Default.MyLocation,
                        contentDescription = "Go to my location"
                    )
                }

                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                    shadowElevation = 4.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Center coordinates",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = String.format(
                                    "%.6f, %.6f",
                                    centerLatLng.latitude,
                                    centerLatLng.longitude
                                ),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Button(
                            onClick = {
                                onLocationPicked(centerLatLng.latitude, centerLatLng.longitude)
                            },
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Confirm")
                        }
                    }
                }
            }
        }
    }
}
