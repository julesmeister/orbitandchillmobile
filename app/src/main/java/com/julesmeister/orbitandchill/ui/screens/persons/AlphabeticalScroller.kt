package com.julesmeister.orbitandchill.ui.screens.persons

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.Person

/**
 * Alphabetical fast scroller component
 * Displays an A-Z vertical scroller with colored letter indicators
 */
@Composable
fun AlphabeticalFastScroller(
    persons: List<Person>,
    listState: androidx.compose.foundation.lazy.LazyListState,
    onLetterSelected: (Char) -> Unit,
    modifier: Modifier = Modifier
) {
    // Get available letters from persons list - use derivedStateOf to prevent recalculation
    val availableLetters = remember {
        derivedStateOf {
            persons
                .map { it.name.first().uppercaseChar() }
                .distinct()
                .sorted()
        }
    }.value

    val allLetters = remember { ('A'..'Z').toList() }

    // Pre-calculate all letter colors ONCE instead of in loop
    val letterColors = remember {
        allLetters.associateWith { letter ->
            val letterIndex = letter.minus('A')
            val hue = (letterIndex * 14f) % 360f
            Color.hsv(hue, 0.5f, 0.9f)
        }
    }

    // Track drag state for showing magnifier and active letter
    var isDragging by remember { mutableStateOf(false) }
    var selectedLetter by remember { mutableStateOf<Char?>(null) }

    // Outer container for both scroller and bubble
    Box(
        modifier = modifier.fillMaxHeight()
    ) {
        // Magnifying bubble - positioned outside scroller, shows to the left when dragging
        AnimatedVisibility(
            visible = isDragging && selectedLetter != null,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut(),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(x = (-92).dp) // Position to the left of scroller (80dp bubble + 12dp gap)
        ) {
            // Use pre-calculated color from map
            val bubbleColor = selectedLetter?.let { letterColors[it] } ?: Color.Gray

            val bubbleShape = RoundedCornerShape(
                topStart = 36.dp,
                topEnd = 36.dp,
                bottomStart = 36.dp,
                bottomEnd = 5.dp  // One corner with small radius
            )

            Box(
                modifier = Modifier
                    .size(80.dp)
                    .shadow(
                        elevation = 8.dp,
                        shape = bubbleShape,
                        ambientColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                    )
                    .background(
                        color = bubbleColor,
                        shape = bubbleShape
                    )
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = selectedLetter?.toString() ?: "",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Vertical slider-inspired scroller
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .width(36.dp)
                .padding(vertical = 40.dp, horizontal = 3.dp)
                .background(
                    color = Color(0x1A4169E1), // Translucent royal blue (10% opacity)
                    shape = RoundedCornerShape(18.dp)
                )
                .padding(vertical = 12.dp)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            isDragging = true
                            // Calculate which letter based on Y position
                            val fraction = (offset.y / size.height).coerceIn(0f, 1f)
                            val letterIndex = (fraction * allLetters.size).toInt().coerceIn(0, allLetters.lastIndex)
                            val letter = allLetters[letterIndex]
                            if (letter in availableLetters) {
                                selectedLetter = letter
                                onLetterSelected(letter)
                            }
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            // Calculate which letter based on Y position
                            val fraction = (change.position.y / size.height).coerceIn(0f, 1f)
                            val letterIndex = (fraction * allLetters.size).toInt().coerceIn(0, allLetters.lastIndex)
                            val letter = allLetters[letterIndex]
                            if (letter in availableLetters && letter != selectedLetter) {
                                selectedLetter = letter
                                onLetterSelected(letter)
                            }
                        },
                        onDragEnd = {
                            isDragging = false
                            selectedLetter = null
                        },
                        onDragCancel = {
                            isDragging = false
                            selectedLetter = null
                        }
                    )
                },
            contentAlignment = Alignment.Center
        ) {

        // Vertical track (like slider) - darker for better contrast, centered
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .align(Alignment.Center),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(2.dp)
                    )
            )

            // Letter tick marks along the track - perfectly centered
            Column(
                modifier = Modifier.fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
            allLetters.forEach { letter ->
                val isAvailable = letter in availableLetters
                val isSelected = letter == selectedLetter && isDragging

                // Use pre-calculated color from map
                val letterColor = letterColors[letter]!!

                // Remember interaction source per letter to avoid recreation
                val interactionSource = remember(letter) { MutableInteractionSource() }

                Box(
                    modifier = Modifier
                        .size(if (isSelected) 28.dp else if (isAvailable) 22.dp else 8.dp)
                        .clip(CircleShape) // Clip the ripple to circle shape
                        .clickable(
                            enabled = isAvailable,
                            onClick = { onLetterSelected(letter) },
                            interactionSource = interactionSource,
                            indication = androidx.compose.material3.ripple()
                        )
                        .background(
                            color = when {
                                isSelected -> MaterialTheme.colorScheme.primary
                                isAvailable -> letterColor
                                else -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f) // Darker dots for unavailable letters
                            },
                            shape = CircleShape
                        )
                        .then(
                            if (isSelected) {
                                Modifier.border(
                                    width = 2.dp,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    shape = CircleShape
                                )
                            } else {
                                Modifier
                            }
                        )
                        .wrapContentSize(Alignment.Center)
                ) {
                    if (isAvailable) {
                        Text(
                            text = letter.toString(),
                            fontSize = if (isSelected) 11.sp else 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                Color(0xFF1A1A1A) // Darker text for better contrast against pastel
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                lineHeight = if (isSelected) 11.sp else 9.sp,
                                platformStyle = PlatformTextStyle(
                                    includeFontPadding = false
                                )
                            ),
                            modifier = Modifier
                                .wrapContentSize(Alignment.Center)
                                .padding(0.dp)
                        )
                    }
                }
            }
            }
        }
        }
    }
}
