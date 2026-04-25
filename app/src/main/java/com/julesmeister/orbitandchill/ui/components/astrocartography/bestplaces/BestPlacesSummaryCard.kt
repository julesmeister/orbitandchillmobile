package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import androidx.compose.animation.*
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.astrocartography.BestPlacesCalculator
import com.julesmeister.orbitandchill.ui.components.FilterSpacing
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Best Places Summary Card - Energy-based visualization
 * Shows cities ranked by planetary energy (filtered by selected planets)
 * No categories - just pure energy levels
 */
@Composable
fun BestPlacesSummaryCard(
    astroData: AstrocartographyResultExtended,
    selectedPlanets: Set<String>,
    onCityClick: (WorldCity) -> Unit = {}
) {
    val coroutineScope = rememberCoroutineScope()
    var bestPlaces by remember { mutableStateOf<BestPlacesResult?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var isExpanded by remember { mutableStateOf(false) }
    
    // Recalculate when selected planets change
    LaunchedEffect(astroData, selectedPlanets) {
        coroutineScope.launch {
            isLoading = true
            val result = withContext(Dispatchers.Default) {
                BestPlacesCalculator.calculateBestPlaces(astroData, selectedPlanets)
            }
            bestPlaces = result
            isLoading = false
        }
    }
    
    // Animation values
    val alpha = remember { Animatable(0f) }
    val translationY = remember { Animatable(24f) }
    
    LaunchedEffect(Unit) {
        alpha.animateTo(1f, tween(300))
        translationY.animateTo(0f, spring(stiffness = Spring.StiffnessMediumLow))
    }

    // Column instead of Card to eliminate any Card-related spacing
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                this.alpha = alpha.value
                this.translationY = translationY.value
            }
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 0.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            // Header with icon and planet count
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 0.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Tonal badge icon container
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .padding(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.EmojiEvents,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Column {
                        Text(
                            text = "Best Places For You",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        // Show which planets are active
                        if (selectedPlanets.isNotEmpty()) {
                            Text(
                                text = "Based on ${selectedPlanets.size} planet${if (selectedPlanets.size == 1) "" else "s"}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Expand/Collapse icon button
                    if (!isLoading && bestPlaces != null) {
                        IconButton(
                            onClick = { isExpanded = !isExpanded },
                            modifier = Modifier.size(32.dp),
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f)
                            )
                        ) {
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = if (isExpanded) "Show Less" else "Show All Rankings",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    // Loading indicator
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Results section - Energy bars!
            AnimatedVisibility(
                visible = !isLoading && bestPlaces != null,
                enter = fadeIn() + expandVertically()
            ) {
                bestPlaces?.let { result ->
                    val citiesToShow = result.cities
                    // Key by selected planets to force recomposition when filters change
                    val planetsKey = selectedPlanets.sorted().joinToString(",")

                    androidx.compose.runtime.key(planetsKey) {
                        Column(
                            modifier = Modifier.padding(horizontal = 0.dp)
                        ) {
                            if (isExpanded) {
                                ExpandedCityList(
                                    cities = citiesToShow,
                                    onCityClick = onCityClick
                                )
                            } else {
                                CompactCityList(
                                    cities = citiesToShow.take(3),
                                    onCityClick = onCityClick
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Private components moved to separate files:
// - BestPlacesBadges.kt: PlanetaryBadge, ParanBadge, RankBadge, EnergyBar
// - BestPlacesCityItems.kt: CompactCityItem, ExpandedCityCard, DetailRow
// - BestPlacesUtils.kt: CompactCityList, ExpandedCityList
