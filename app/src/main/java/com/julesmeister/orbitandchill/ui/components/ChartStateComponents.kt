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
    strokeWidth: androidx.compose.ui.unit.Dp = 6.dp
) {
    val infiniteTransition = rememberInfiniteTransition(label = "wavy_loader")

    // Rotation animation
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    // Wave animation
    val wavePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave"
    )

    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.secondary
    val tertiaryColor = MaterialTheme.colorScheme.tertiary

    Canvas(
        modifier = modifier.size(size)
    ) {
        val radius = size.toPx() / 2f
        val center = Offset(radius, radius)
        val baseStrokeWidth = strokeWidth.toPx()

        // Draw three wavy circles with different phases
        for (i in 0..2) {
            val phaseOffset = i * 120f
            val color = when (i) {
                0 -> primaryColor
                1 -> secondaryColor
                else -> tertiaryColor
            }

            // Create wavy effect by varying the radius
            val segments = 60
            val angleStep = 360f / segments

            for (j in 0 until segments) {
                val startAngle = (rotation + j * angleStep + phaseOffset) % 360f
                val endAngle = (rotation + (j + 1) * angleStep + phaseOffset) % 360f

                // Calculate wave amplitude based on current position
                val waveAngle = (wavePhase + j * angleStep) % 360f
                val waveAmplitude = sin(Math.toRadians(waveAngle.toDouble())).toFloat() * 8f
                val currentRadius = radius - baseStrokeWidth / 2 + waveAmplitude

                // Calculate start and end points
                val startX = center.x + currentRadius * cos(Math.toRadians(startAngle.toDouble())).toFloat()
                val startY = center.y + currentRadius * sin(Math.toRadians(startAngle.toDouble())).toFloat()

                val nextWaveAngle = (wavePhase + (j + 1) * angleStep) % 360f
                val nextWaveAmplitude = sin(Math.toRadians(nextWaveAngle.toDouble())).toFloat() * 8f
                val nextRadius = radius - baseStrokeWidth / 2 + nextWaveAmplitude

                val endX = center.x + nextRadius * cos(Math.toRadians(endAngle.toDouble())).toFloat()
                val endY = center.y + nextRadius * sin(Math.toRadians(endAngle.toDouble())).toFloat()

                // Draw line segment
                drawLine(
                    color = color.copy(alpha = 0.7f - i * 0.15f),
                    start = Offset(startX, startY),
                    end = Offset(endX, endY),
                    strokeWidth = baseStrokeWidth,
                    cap = StrokeCap.Round
                )
            }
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
