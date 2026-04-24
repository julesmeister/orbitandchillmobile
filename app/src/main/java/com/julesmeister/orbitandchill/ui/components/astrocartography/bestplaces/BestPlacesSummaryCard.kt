package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import androidx.compose.animation.*
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.astrocartography.BestPlacesCalculator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Best Places Summary Card - M3 Style
 * No shadows, tonal badges for planetary influences
 */
@OptIn(ExperimentalLayoutApi::class)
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
    
    // Animation values
    val alpha = remember { Animatable(0f) }
    val translationY = remember { Animatable(24f) }
    
    LaunchedEffect(Unit) {
        alpha.animateTo(1f, tween(300))
        translationY.animateTo(0f, spring(stiffness = Spring.StiffnessMediumLow))
    }
    
    // M3 Card - No elevation, white background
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
            modifier = Modifier
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header with icon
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
                    
                    Text(
                        text = "Best Places For You",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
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
            
            // Category selector chips - M3 style
            if (!isLoading && bestPlaces != null) {
                CategorySelector(
                    selectedCategory = selectedCategory,
                    onCategorySelected = { selectedCategory = it }
                )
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
                        ExpandedCityList(
                            cities = citiesToShow,
                            category = selectedCategory,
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
    
    // M3 Segmented selector style - no elevation
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            categories.forEach { (category, icon) ->
                val isSelected = selectedCategory == category
                
                Surface(
                    onClick = { onCategorySelected(category) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(8.dp),
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        Color.Transparent
                    }
                ) {
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 8.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally)
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp),
                            tint = if (isSelected) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                        Text(
                            category.displayName(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                }
            }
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CompactCityItem(
    rank: Int,
    cityScore: CityScore,
    onClick: () -> Unit
) {
    val score = cityScore.overallScore.toDisplayScore()
    val scoreColor = getScoreColor(score.toDouble())
    
    // M3 Surface - no elevation
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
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
            
            // Planetary influence badges row
            if (cityScore.bestLine != null || cityScore.paranCount > 0) {
                Spacer(modifier = Modifier.height(8.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // Best line badge
                    cityScore.bestLine?.let { line ->
                        PlanetaryBadge(
                            planet = line.planet,
                            lineType = line.lineType,
                            isPositive = true
                        )
                    }
                    
                    // Paran badge
                    if (cityScore.paranCount > 0) {
                        ParanBadge(count = cityScore.paranCount)
                    }
                    
                    // Challenging line badge (if close)
                    cityScore.challengingLine?.let { line ->
                        if (line.distanceKm < 500) {
                            PlanetaryBadge(
                                planet = line.planet,
                                lineType = line.lineType,
                                isPositive = false
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Planetary Influence Badge - M3 Tonal Style
 */
@Composable
private fun PlanetaryBadge(
    planet: String,
    lineType: AstroLineType,
    isPositive: Boolean
) {
    val planetColor = PlanetColors.getColor(planet)
    val backgroundColor = if (isPositive) {
        planetColor.copy(alpha = 0.12f)
    } else {
        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f)
    }
    val textColor = if (isPositive) planetColor else MaterialTheme.colorScheme.error
    
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Small color dot
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(planetColor)
        )
        Text(
            text = "$planet ${lineType.name}",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = textColor,
            fontSize = 10.sp
        )
    }
}

/**
 * Paran Badge - M3 Tonal Style
 */
@Composable
private fun ParanBadge(count: Int) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFFFFD700).copy(alpha = 0.15f))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = null,
            modifier = Modifier.size(10.dp),
            tint = Color(0xFFB8860B)
        )
        Text(
            text = "$count crossing${if (count == 1) "" else "s"}",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = Color(0xFFB8860B),
            fontSize = 10.sp
        )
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
    
    // M3 Surface - no elevation
    Surface(
        onClick = { showDetails = !showDetails },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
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
            
            // Planetary influence badges
            Spacer(modifier = Modifier.height(8.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Best line badge
                cityScore.bestLine?.let { line ->
                    PlanetaryBadge(
                        planet = line.planet,
                        lineType = line.lineType,
                        isPositive = true
                    )
                }
                
                // Paran badge
                if (cityScore.paranCount > 0) {
                    ParanBadge(count = cityScore.paranCount)
                }
                
                // Challenging line badge (if close)
                cityScore.challengingLine?.let { line ->
                    if (line.distanceKm < 500) {
                        PlanetaryBadge(
                            planet = line.planet,
                            lineType = line.lineType,
                            isPositive = false
                        )
                    }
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
