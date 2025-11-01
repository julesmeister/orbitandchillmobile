package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import kotlin.math.sin

/**
 * PDF Export Modal States
 */
sealed class PdfExportState {
    object Hidden : PdfExportState()
    object Exporting : PdfExportState()
    data class Success(val filePath: String) : PdfExportState()
    data class Error(val message: String) : PdfExportState()
}

/**
 * Callback for actions in the PDF export modal
 */
data class PdfExportActions(
    val onDismiss: () -> Unit,
    val onOpenPdf: ((String) -> Unit)? = null
)

/**
 * Custom wavy modal for PDF export with adaptive tablet/phone layouts
 */
@Composable
fun PdfExportModal(
    state: PdfExportState,
    onDismiss: () -> Unit,
    onOpenPdf: ((String) -> Unit)? = null
) {
    if (state !is PdfExportState.Hidden) {
        Dialog(
            onDismissRequest = {
                // Only allow dismiss on success or error
                if (state is PdfExportState.Success || state is PdfExportState.Error) {
                    onDismiss()
                }
            },
            properties = DialogProperties(
                dismissOnBackPress = state !is PdfExportState.Exporting,
                dismissOnClickOutside = false
            )
        ) {
            val windowAdaptiveInfo = currentWindowAdaptiveInfo()
            val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

            Surface(
                modifier = Modifier
                    .fillMaxWidth(if (isTablet) 0.5f else 0.9f)
                    .wrapContentHeight(),
                shape = RoundedCornerShape(24.dp),
                color = Color.Transparent
            ) {
                // Content with background
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .drawBehind {
                            // Wavy gradient background drawn behind content
                            drawWavyBackground()
                        }
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    when (state) {
                        is PdfExportState.Exporting -> ExportingContent()
                        is PdfExportState.Success -> SuccessContent(state.filePath, onDismiss, onOpenPdf)
                        is PdfExportState.Error -> ErrorContent(state.message, onDismiss)
                        else -> Unit
                    }
                }
            }
        }
    }
}

/**
 * Draw wavy gradient background (static version for drawBehind)
 */
private fun DrawScope.drawWavyBackground() {
    // Background gradient
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(
                Color(0xFF1A1A2E),
                Color(0xFF16213E),
                Color(0xFF0F3460)
            )
        )
    )

    // Wavy layers (static)
    drawWavyLayer(
        color = Color(0xFF533483).copy(alpha = 0.3f),
        amplitude = 40f,
        frequency = 2f,
        phase = 0f,
        yOffset = size.height * 0.3f
    )

    drawWavyLayer(
        color = Color(0xFF7B2CBF).copy(alpha = 0.2f),
        amplitude = 30f,
        frequency = 3f,
        phase = 60f,
        yOffset = size.height * 0.5f
    )

    drawWavyLayer(
        color = Color(0xFF9D4EDD).copy(alpha = 0.15f),
        amplitude = 25f,
        frequency = 4f,
        phase = 120f,
        yOffset = size.height * 0.7f
    )
}

/**
 * Draw a single wavy layer
 */
private fun DrawScope.drawWavyLayer(
    color: Color,
    amplitude: Float,
    frequency: Float,
    phase: Float,
    yOffset: Float
) {
    val path = Path().apply {
        moveTo(0f, yOffset)

        val width = size.width
        val step = 5f
        var x = 0f

        while (x <= width) {
            val y = yOffset + amplitude * sin((x / width * frequency + phase / 60f) * Math.PI * 2).toFloat()
            lineTo(x, y)
            x += step
        }

        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }

    drawPath(path, color)
}

/**
 * Exporting content with spinner
 */
@Composable
private fun ExportingContent() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // PDF icon with pulse animation
        val infiniteTransition = rememberInfiniteTransition(label = "pulse")
        val scale by infiniteTransition.animateFloat(
            initialValue = 1f,
            targetValue = 1.15f,
            animationSpec = infiniteRepeatable(
                animation = tween(800, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "iconScale"
        )

        Icon(
            imageVector = Icons.Default.PictureAsPdf,
            contentDescription = null,
            modifier = Modifier
                .size(80.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                },
            tint = Color.White
        )

        Text(
            text = "Exporting to PDF",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center
        )

        Text(
            text = "Capturing your natal chart...",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.8f),
            textAlign = TextAlign.Center
        )

        CircularProgressIndicator(
            modifier = Modifier.size(48.dp),
            color = Color(0xFFE0AAFF),
            strokeWidth = 4.dp
        )
    }
}

/**
 * Success content with checkmark animation
 */
@Composable
private fun SuccessContent(
    filePath: String,
    onDismiss: () -> Unit,
    onOpenPdf: ((String) -> Unit)? = null
) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(initialScale = 0.8f)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Success icon
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = Color(0xFF4CAF50)
            )

            Text(
                text = "Export Successful!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = Color.White.copy(alpha = 0.1f)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Saved to:",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                    Text(
                        text = filePath,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Action buttons row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Open PDF button
                if (onOpenPdf != null) {
                    Button(
                        onClick = {
                            onOpenPdf(filePath)
                            onDismiss()
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF7B2CBF)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Open",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                // OK button
                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE0AAFF)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "OK",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1A2E)
                    )
                }
            }
        }
    }
}

/**
 * Error content
 */
@Composable
private fun ErrorContent(message: String, onDismiss: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = "❌",
            style = MaterialTheme.typography.displayLarge
        )

        Text(
            text = "Export Failed",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = Color(0xFFEF5350).copy(alpha = 0.2f)
        ) {
            Text(
                text = message,
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )
        }

        Button(
            onClick = onDismiss,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFEF5350)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Close",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
