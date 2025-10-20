package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun EmptyChartState(onNavigateToPersons: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "No Person Selected",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Select or add a person to view their natal chart",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onNavigateToPersons,
            modifier = Modifier.fillMaxWidth(0.6f)
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Add Person")
        }
    }
}

@Composable
fun EmptySelectionState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "No Person Selected",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Select a person from the dropdown above",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun LoadingState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        WavyCircularProgressIndicator()
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Calculating natal chart...",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun WavyCircularProgressIndicator(
    modifier: Modifier = Modifier,
    size: androidx.compose.ui.unit.Dp = 80.dp,
    strokeWidth: androidx.compose.ui.unit.Dp = 6.dp,
    progressColor: Color = Color(0xFF9C88FF), // Soft purple default
    trackColor: Color = Color(0xFFE8E0FF), // Light lavender default
    rotationDuration: Int = 3000, // ms for one rotation
    waveDuration: Int = 4000, // ms for wave animation
    waveLength: Float = 30f, // degrees per wave cycle
    waveAmplitude: Float = 4f // pixels of wave height
) {
    val infiniteTransition = rememberInfiniteTransition(label = "wavy_loader")

    // Rotation animation for progress arc
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(rotationDuration, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    // Wave animation moving along the track
    val wavePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(waveDuration, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave"
    )

    // Store colors in local variables to avoid scope issues
    val localProgressColor = progressColor
    val localTrackColor = trackColor

    Canvas(
        modifier = modifier.size(size)
    ) {
        val radius = size.toPx() / 2f
        val center = Offset(radius, radius)
        val baseStrokeWidth = strokeWidth.toPx()

        // Draw background track with waves
        val trackSegments = 120
        val trackAngleStep = 360f / trackSegments

        for (j in 0 until trackSegments) {
            val startAngle = j * trackAngleStep
            val endAngle = (j + 1) * trackAngleStep

            // Calculate wave displacement for track
            val waveAngle1 = (startAngle * (360f / waveLength)) % 360f
            val waveOffset1 = sin(Math.toRadians(waveAngle1.toDouble())).toFloat() * waveAmplitude

            val waveAngle2 = (endAngle * (360f / waveLength)) % 360f
            val waveOffset2 = sin(Math.toRadians(waveAngle2.toDouble())).toFloat() * waveAmplitude

            // Apply wave to radius
            val trackRadius1 = radius - baseStrokeWidth / 2 + waveOffset1
            val trackRadius2 = radius - baseStrokeWidth / 2 + waveOffset2

            val startX = center.x + trackRadius1 * cos(Math.toRadians(startAngle.toDouble())).toFloat()
            val startY = center.y + trackRadius1 * sin(Math.toRadians(startAngle.toDouble())).toFloat()

            val endX = center.x + trackRadius2 * cos(Math.toRadians(endAngle.toDouble())).toFloat()
            val endY = center.y + trackRadius2 * sin(Math.toRadians(endAngle.toDouble())).toFloat()

            drawLine(
                color = localTrackColor,
                start = Offset(startX, startY),
                end = Offset(endX, endY),
                strokeWidth = baseStrokeWidth,
                cap = StrokeCap.Round
            )
        }

        // Draw animated progress arc with waves
        val progressSegments = 90
        val progressAngleStep = 270f / progressSegments // 270 degree arc

        for (j in 0 until progressSegments) {
            val angle = rotation + j * progressAngleStep
            val nextAngle = rotation + (j + 1) * progressAngleStep

            // Calculate animated wave displacement
            val animWaveAngle1 = ((angle + wavePhase) * (360f / waveLength)) % 360f
            val animWaveOffset1 = sin(Math.toRadians(animWaveAngle1.toDouble())).toFloat() * waveAmplitude

            val animWaveAngle2 = ((nextAngle + wavePhase) * (360f / waveLength)) % 360f
            val animWaveOffset2 = sin(Math.toRadians(animWaveAngle2.toDouble())).toFloat() * waveAmplitude

            val progRadius1 = radius - baseStrokeWidth / 2 + animWaveOffset1
            val progRadius2 = radius - baseStrokeWidth / 2 + animWaveOffset2

            val startX = center.x + progRadius1 * cos(Math.toRadians(angle.toDouble())).toFloat()
            val startY = center.y + progRadius1 * sin(Math.toRadians(angle.toDouble())).toFloat()

            val endX = center.x + progRadius2 * cos(Math.toRadians(nextAngle.toDouble())).toFloat()
            val endY = center.y + progRadius2 * sin(Math.toRadians(nextAngle.toDouble())).toFloat()

            drawLine(
                color = localProgressColor,
                start = Offset(startX, startY),
                end = Offset(endX, endY),
                strokeWidth = baseStrokeWidth + 1.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
    }
}

@Composable
fun ErrorState(message: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Error",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.error
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}
