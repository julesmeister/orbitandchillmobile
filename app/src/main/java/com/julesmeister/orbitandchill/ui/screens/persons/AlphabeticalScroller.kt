package com.julesmeister.orbitandchill.ui.screens.persons

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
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
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.Person

/**
 * Alphabetical fast scroller component
 * Subtle, refined A-Z vertical scroller with gentle tonal indicators
 */
@Composable
fun AlphabeticalFastScroller(
    persons: List<Person>,
    listState: androidx.compose.foundation.lazy.LazyListState,
    onLetterSelected: (Char) -> Unit,
    modifier: Modifier = Modifier
) {
    val groupedPersons = remember(persons) {
        persons.groupBy { it.name.first().uppercaseChar() }.toSortedMap()
    }

    val availableLetters = remember(groupedPersons) {
        groupedPersons.keys.toList()
    }

    // Derive the currently visible section letter from scroll position
    val currentVisibleLetter by remember {
        derivedStateOf {
            val firstVisibleIndex = listState.firstVisibleItemIndex
            var itemCount = 1 // spacer
            for ((letter, personsInSection) in groupedPersons) {
                itemCount++ // header
                if (firstVisibleIndex < itemCount + personsInSection.size) {
                    return@derivedStateOf letter
                }
                itemCount += personsInSection.size
            }
            null
        }
    }

    val allLetters = remember { ('A'..'Z').toList() }

    var isDragging by remember { mutableStateOf(false) }
    var selectedLetter by remember { mutableStateOf<Char?>(null) }

    val accentColor = Color(0xFF4F46E5) // Indigo-600 accent (6.3:1 on white)

    Box(
        modifier = modifier.fillMaxHeight()
    ) {
        // Magnifying bubble
        AnimatedVisibility(
            visible = isDragging && selectedLetter != null,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut(),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(x = (-72).dp)
        ) {
            val bubbleShape = RoundedCornerShape(
                topStart = 28.dp,
                topEnd = 28.dp,
                bottomStart = 28.dp,
                bottomEnd = 4.dp,
            )

            Box(
                modifier = Modifier
                    .size(56.dp)
                    .shadow(
                        elevation = 12.dp,
                        shape = bubbleShape,
                        ambientColor = accentColor.copy(alpha = 0.15f),
                        spotColor = accentColor.copy(alpha = 0.25f),
                    )
                    .background(
                        color = accentColor,
                        shape = bubbleShape,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = selectedLetter?.toString() ?: "",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
            }
        }

        // Scroller rail
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .width(32.dp)
                .padding(vertical = 40.dp, horizontal = 2.dp)
                .background(
                    color = Color(0x03000000), // Near-transparent bg
                    shape = RoundedCornerShape(14.dp),
                )
                .padding(vertical = 8.dp)
                // Touch-only index; TalkBack users navigate by the letter headings instead.
                .clearAndSetSemantics {}
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            isDragging = true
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
                        },
                    )
                },
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .align(Alignment.Center),
                contentAlignment = Alignment.Center,
            ) {
                // Spine — whisper-thin
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight()
                        .background(
                            color = Color(0x0A000000), // Ghost spine
                            shape = RoundedCornerShape(0.5.dp),
                        )
                )

                // Letter marks
                Column(
                    modifier = Modifier.fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Top,
                ) {
                    allLetters.forEach { letter ->
                        val isAvailable = letter in availableLetters
                        val isSelected = letter == selectedLetter && isDragging
                        val isCurrent = letter == currentVisibleLetter && !isDragging
                        val interactionSource = remember(letter) { MutableInteractionSource() }

                        if (isAvailable) {
                            // Slot fills the full rail width and an equal share of its height,
                            // so the tap area is as large as the layout allows; the circle is visual only.
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth()
                                    .clickable(
                                        onClick = { onLetterSelected(letter) },
                                        interactionSource = interactionSource,
                                        indication = androidx.compose.material3.ripple(),
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(
                                            when {
                                                isSelected -> 24.dp
                                                isCurrent -> 20.dp
                                                else -> 18.dp
                                            }
                                        )
                                        .background(
                                            color = when {
                                                isSelected -> accentColor
                                                isCurrent -> accentColor.copy(alpha = 0.12f)
                                                else -> Color.Transparent
                                            },
                                            shape = CircleShape,
                                        ),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        text = letter.toString(),
                                        fontSize = when {
                                            isSelected -> 12.sp
                                            isCurrent -> 11.sp
                                            else -> 10.sp
                                        },
                                        fontWeight = when {
                                            isSelected -> FontWeight.Bold
                                            isCurrent -> FontWeight.SemiBold
                                            else -> FontWeight.Medium
                                        },
                                        color = when {
                                            isSelected -> Color.White
                                            isCurrent -> accentColor
                                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            lineHeight = when {
                                                isSelected -> 12.sp
                                                isCurrent -> 11.sp
                                                else -> 10.sp
                                            },
                                            platformStyle = PlatformTextStyle(
                                                includeFontPadding = false,
                                            ),
                                        ),
                                    )
                                }
                            }
                        } else {
                            // Unavailable — barely-there dot
                            Box(
                                modifier = Modifier.weight(1f).fillMaxWidth(),
                                contentAlignment = Alignment.Center,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(3.dp)
                                        .background(
                                            color = Color(0x0D000000),
                                            shape = CircleShape,
                                        )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
