package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.MatrixCalculation
import kotlinx.coroutines.delay

/**
 * Displays Matrix of Destiny interpretations in card format
 * Styled similarly to synastry compatibility cards with progressive loading
 */
@Composable
fun MatrixInterpretationList(
    matrix: MatrixCalculation,
    modifier: Modifier = Modifier,
    birthDate: java.time.LocalDate? = null,
    scrollState: androidx.compose.foundation.ScrollState? = null,
    coroutineScope: kotlinx.coroutines.CoroutineScope? = null,
    scrollToPosition: String? = null,
    onScrollComplete: () -> Unit = {},
    showHeader: Boolean = true,
    cardPadding: Boolean = true
) {
    // Track Y position of the MatrixInterpretationList container itself
    var listStartY by remember { mutableStateOf(0f) }

    // Track card positions relative to list start
    val cardOffsets = remember { mutableStateMapOf<String, Float>() }

    // Get all interpretation sections (includes current age energy if birthDate provided)
    // Use derivedStateOf to avoid unnecessary recompositions when dependencies haven't changed
    val interpretations by remember(matrix, birthDate) {
        derivedStateOf {
            getMatrixInterpretations(matrix, birthDate)
        }
    }

    // Progressive loading DISABLED for accurate scroll positioning
    // All cards render immediately to ensure positions are measurable

    // Handle scroll-to-position when a circle is clicked
    LaunchedEffect(scrollToPosition, listStartY, cardOffsets.size) {
        val position = scrollToPosition
        val state = scrollState

        if (position != null && state != null && listStartY > 0f) {
            // Wait for layout to complete
            delay(200)

            // Find the section that contains this position
            val sectionKey = interpretations.find {
                it.positions.contains(position)
            }?.positions?.joinToString("-")

            cardOffsets[sectionKey]?.let { cardOffset ->
                // Calculate absolute scroll position with padding
                val scrollTo = (listStartY + cardOffset - 200f).coerceAtLeast(0f)
                state.animateScrollTo(scrollTo.toInt())
                delay(100)
                onScrollComplete()
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 80.dp)
            .onGloballyPositioned { coordinates ->
                // Track where this list starts in the scroll container
                listStartY = coordinates.positionInParent().y
            },
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header — GradientBox matching Astrocartography/Bazi pattern
        if (showHeader) {
            Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                GradientBox {
                    Column {
                        Text(
                            text = "Matrix Interpretations",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Discover the cosmic blueprint of your life through each position in your Matrix of Destiny",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        )
                    }
                }
            }
        }

        // Display all interpretations (no animation for accurate positioning)
        interpretations.forEach { section ->
            val sectionKey = section.positions.joinToString("-")
            key(sectionKey) {
                MatrixSectionCard(
                    section = section,
                    cardPadding = cardPadding,
                    modifier = Modifier.onGloballyPositioned { coordinates ->
                        // Track card position relative to list start
                        cardOffsets[sectionKey] = coordinates.positionInParent().y
                    }
                )
            }
        }
    }
}
