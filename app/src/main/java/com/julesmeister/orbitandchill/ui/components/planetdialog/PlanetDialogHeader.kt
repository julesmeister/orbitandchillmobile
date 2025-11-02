package com.julesmeister.orbitandchill.ui.components.planetdialog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.utils.PlanetInfoData

/**
 * Cosmic header component for planet dialogs
 * Features gradient background, decorative stars, planet symbol with glow,
 * and planet name/position overlay
 */
@Composable
internal fun PlanetDialogCosmicHeader(
    planetInfo: PlanetInfoData,
    planetColors: List<Color>,
    displayName: String,
    positionText: String,
    showRetrograde: Boolean,
    modifier: Modifier = Modifier,
    headerHeight: Int = 200,
    symbolSize: Int = 72
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(headerHeight.dp)
    ) {
        // Gradient background - planet-specific colors
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = planetColors
                    )
                )
        )

        // Decorative stars/dots
        DecorativeStars()

        // Large planet symbol with glow effect
        PlanetSymbolWithGlow(
            symbol = planetInfo.symbol,
            modifier = Modifier
                .align(Alignment.Center)
                .offset(y = (-10).dp),
            symbolSize = symbolSize
        )

        // Planet name and position overlay at bottom
        PlanetInfoOverlay(
            displayName = displayName,
            positionText = positionText,
            showRetrograde = showRetrograde,
            planetColors = planetColors,
            modifier = Modifier.align(Alignment.BottomStart)
        )
    }
}

/**
 * Decorative stars scattered across the header
 */
@Composable
private fun DecorativeStars() {
    Box(
        modifier = Modifier
            .offset(x = 40.dp, y = 30.dp)
            .size(4.dp)
            .background(Color.White.copy(alpha = 0.8f), CircleShape)
    )
    Box(
        modifier = Modifier
            .offset(x = 120.dp, y = 50.dp)
            .size(3.dp)
            .background(Color.White.copy(alpha = 0.6f), CircleShape)
    )
    Box(
        modifier = Modifier
            .offset(x = 200.dp, y = 35.dp)
            .size(2.dp)
            .background(Color.White.copy(alpha = 0.7f), CircleShape)
    )
    Box(
        modifier = Modifier
            .offset(x = 280.dp, y = 60.dp)
            .size(4.dp)
            .background(Color.White.copy(alpha = 0.5f), CircleShape)
    )
    Box(
        modifier = Modifier
            .offset(x = 60.dp, y = 100.dp)
            .size(2.dp)
            .background(Color.White.copy(alpha = 0.6f), CircleShape)
    )
    Box(
        modifier = Modifier
            .offset(x = 250.dp, y = 120.dp)
            .size(3.dp)
            .background(Color.White.copy(alpha = 0.8f), CircleShape)
    )
}

/**
 * Planet symbol with subtle glow effect
 */
@Composable
private fun PlanetSymbolWithGlow(
    symbol: String,
    modifier: Modifier = Modifier,
    symbolSize: Int = 72
) {
    Box(modifier = modifier) {
        // Glow effect
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    Color.White.copy(alpha = 0.1f),
                    CircleShape
                )
        )
        Text(
            text = symbol,
            style = MaterialTheme.typography.displayLarge,
            fontSize = symbolSize.sp,
            color = Color.White,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

/**
 * Planet name and position information overlay
 */
@Composable
private fun PlanetInfoOverlay(
    displayName: String,
    positionText: String,
    showRetrograde: Boolean,
    planetColors: List<Color>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.Transparent,
                        planetColors.last().copy(alpha = 0.9f)
                    )
                )
            )
            .padding(16.dp)
    ) {
        Text(
            text = displayName,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = positionText,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.9f)
            )
            if (showRetrograde) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFFF6B6B).copy(alpha = 0.3f)
                ) {
                    Text(
                        text = "℞ Retrograde",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}
