package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.astrocartography.BestPlacesCalculator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Best Places Summary Card - Shows top ranked cities by category
 * Mathematical scoring visualization with color-coded recommendations
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BestPlacesSummaryCard(
    astroData: AstrocartographyResultExtended,
    onCityClick: (WorldCity) -> Unit = {}
) {
    val coroutineScope = rememberCoroutineScope()
    var bestPlaces by remember { mutableStateOf<BestPlacesResult?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var selectedCategory by remember { mutableStateOf(PlaceCategory.OVERALL) }
    var isExpanded by remember { mutableStateOf(false) }
    
    // Calculate best places on first composition (background thread)
    LaunchedEffect(astroData) {
        coroutineScope.launch {
            isLoading = true
            val result = withContext(Dispatchers.Default) {
                BestPlacesCalculator.calculateBestPlaces(astroData)
            }
            bestPlaces = result
            isLoading = false
        }
    }
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = "Best Places For You",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                
                // Loading indicator
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )
                }
            }
            
            // Category selector chips
            if (!isLoading && bestPlaces != null) {
                CategorySelector(
                    selectedCategory = selectedCategory,
                    onCategorySelected = { selectedCategory = it }
                )
            }
            
            // Expand/Collapse button
            if (!isLoading && bestPlaces != null) {
                OutlinedButton(
                    onClick = { isExpanded = !isExpanded },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        if (isExpanded) "Show Less" else "Show All Rankings",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
            
            // Results section
            AnimatedVisibility(
                visible = !isLoading && bestPlaces != null,
                enter = fadeIn() + expandVertically()
            ) {
                bestPlaces?.let { result ->
                    val citiesToShow = when (selectedCategory) {
                        PlaceCategory.CAREER -> result.career
                        PlaceCategory.LOVE -> result.love
                        PlaceCategory.HOME -> result.home
                        PlaceCategory.GROWTH -> result.growth
                        PlaceCategory.OVERALL -> result.overall
                    }
                    
                    if (isExpanded) {
                        // Expanded view with all cities
                        ExpandedCityList(
                            cities = citiesToShow,
                            category = selectedCategory,
                            onCityClick = onCityClick
                        )
                    } else {
                        // Compact view - top 3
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

@Composable
private fun CategorySelector(
    selectedCategory: PlaceCategory,
    onCategorySelected: (PlaceCategory) -> Unit
) {
    val categories = listOf(
        PlaceCategory.OVERALL to Icons.Default.Star,
        PlaceCategory.CAREER to Icons.Default.Work,
        PlaceCategory.LOVE to Icons.Default.Favorite,
        PlaceCategory.HOME to Icons.Default.Home,
        PlaceCategory.GROWTH to Icons.Default.TrendingUp
    )
    
    ScrollableTabRow(
        selectedTabIndex = categories.indexOfFirst { it.first == selectedCategory },
        modifier = Modifier.fillMaxWidth(),
        edgePadding = 0.dp,
        indicator = { tabPositions ->
            val selectedIndex = categories.indexOfFirst { it.first == selectedCategory }
            if (selectedIndex < tabPositions.size) {
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.fillMaxWidth()
                        .wrapContentWidth()
                        .padding(horizontal = tabPositions[selectedIndex].left),
                    height = 3.dp,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    ) {
        categories.forEach { (category, icon) ->
            Tab(
                selected = selectedCategory == category,
                onClick = { onCategorySelected(category) },
                text = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            category.displayName(),
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                },
                selectedContentColor = MaterialTheme.colorScheme.primary,
                unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun CompactCityList(
    cities: List<CityScore>,
    onCityClick: (WorldCity) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        cities.forEachIndexed { index, cityScore ->
            CompactCityItem(
                rank = index + 1,
                cityScore = cityScore,
                onClick = { onCityClick(cityScore.city) }
            )
        }
    }
}

@Composable
private fun CompactCityItem(
    rank: Int,
    cityScore: CityScore,
    onClick: () -> Unit
) {
    val score = cityScore.overallScore.toDisplayScore()
    val scoreColor = getScoreColor(score.toDouble())
    
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Rank badge
            RankBadge(rank = rank)
            
            // City info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = cityScore.city.name,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = cityScore.city.country,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            // Score with color
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "$score",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = scoreColor
                )
                Text(
                    text = "Score",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ExpandedCityList(
    cities: List<CityScore>,
    category: PlaceCategory,
    onCityClick: (WorldCity) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Category description
        Text(
            text = category.description(),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        
        cities.forEachIndexed { index, cityScore ->
            ExpandedCityCard(
                rank = index + 1,
                cityScore = cityScore,
                category = category,
                onClick = { onCityClick(cityScore.city) }
            )
        }
    }
}

@Composable
private fun ExpandedCityCard(
    rank: Int,
    cityScore: CityScore,
    category: PlaceCategory,
    onClick: () -> Unit
) {
    val categoryScore = cityScore.categoryScores[category]?.toDisplayScore() ?: 0
    val overallScore = cityScore.overallScore.toDisplayScore()
    val scoreColor = getScoreColor(categoryScore.toDouble())
    
    var showDetails by remember { mutableStateOf(false) }
    
    Card(
        onClick = { showDetails = !showDetails },
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Main row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Rank badge
                RankBadge(rank = rank)
                
                // City info
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "${cityScore.city.name}, ${cityScore.city.country}",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = cityScore.city.region,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                // Score column
                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = "$categoryScore",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = scoreColor
                    )
                    Text(
                        text = "Overall: $overallScore",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            // Paran indicator
            if (cityScore.paranCount > 0) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFD700),
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "${cityScore.paranCount} planetary crossing${if (cityScore.paranCount == 1) "" else "s"}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFB8860B)
                    )
                }
            }
            
            // Expandable details
            AnimatedVisibility(
                visible = showDetails,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier.padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    HorizontalDivider()
                    
                    // Best line info
                    cityScore.bestLine?.let { bestLine ->
                        DetailRow(
                            icon = Icons.Default.TrendingUp,
                            iconColor = Color(0xFF4CAF50),
                            label = "Best Influence",
                            value = "${bestLine.planet} ${bestLine.lineType} - ${bestLine.interpretation}"
                        )
                    }
                    
                    // Challenging line warning
                    cityScore.challengingLine?.let { challenging ->
                        if (challenging.distanceKm < 400) { // Only show if reasonably close
                            DetailRow(
                                icon = Icons.Default.Warning,
                                iconColor = Color(0xFFFF9800),
                                label = "Watch Out For",
                                value = challenging.warning
                            )
                        }
                    }
                    
                    // Distance from birth
                    if (cityScore.distanceToBirthPlaceKm > 100) {
                        val distanceText = when {
                            cityScore.distanceToBirthPlaceKm > 10000 ->
                                "${(cityScore.distanceToBirthPlaceKm / 1000).toInt()}K km from birthplace"
                            else ->
                                "${cityScore.distanceToBirthPlaceKm.toInt()} km from birthplace"
                        }
                        DetailRow(
                            icon = Icons.Default.Place,
                            iconColor = MaterialTheme.colorScheme.primary,
                            label = "Distance",
                            value = distanceText
                        )
                    }
                    
                    // Tap hint
                    Text(
                        text = "Tap city on map to analyze",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun RankBadge(rank: Int) {
    val backgroundColor = when (rank) {
        1 -> Color(0xFFFFD700) // Gold
        2 -> Color(0xFFC0C0C0) // Silver
        3 -> Color(0xFFCD7F32) // Bronze
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    
    val textColor = when (rank) {
        1, 2, 3 -> Color.Black
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "#$rank",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }
}

@Composable
private fun DetailRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(18.dp)
        )
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
