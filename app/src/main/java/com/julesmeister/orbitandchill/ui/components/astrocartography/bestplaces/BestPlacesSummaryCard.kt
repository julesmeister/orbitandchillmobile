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
    
    // M3 Card - No elevation
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                this.alpha = alpha.value
                this.translationY = translationY.value
            },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header with icon and planet count
            Row(
                modifier = Modifier.fillMaxWidth(),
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
                
                // Loading indicator
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
            
            // Expand/Collapse button - tonal style
            if (!isLoading && bestPlaces != null) {
                Surface(
                    onClick = { isExpanded = !isExpanded },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            if (isExpanded) "Show Less" else "Show All Rankings",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
            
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

// Private components moved to separate files:
// - BestPlacesBadges.kt: PlanetaryBadge, ParanBadge, RankBadge, EnergyBar
// - BestPlacesCityItems.kt: CompactCityItem, ExpandedCityCard, DetailRow  
// - BestPlacesUtils.kt: CompactCityList, ExpandedCityList
