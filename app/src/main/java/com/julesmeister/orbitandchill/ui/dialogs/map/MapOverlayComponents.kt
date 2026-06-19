package com.julesmeister.orbitandchill.ui.dialogs.map

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CornerMaskOverlay(cornerRadius: Float, surfaceColor: Color) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val r = cornerRadius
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
}

@Composable
fun BoxScope.MapCloseButton(onDismiss: () -> Unit) {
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
}

@Composable
fun CenterCrosshair() {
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
}

@Composable
fun BoxScope.MyLocationFab(onClick: () -> Unit) {
    FloatingActionButton(
        onClick = onClick,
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
}

@Composable
fun BoxScope.CoordinatesBar(
    latitude: Double,
    longitude: Double,
    onConfirm: () -> Unit
) {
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
                        latitude,
                        longitude
                    ),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Button(
                onClick = onConfirm,
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Confirm")
            }
        }
    }
}
