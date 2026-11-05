package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import com.julesmeister.orbitandchill.ui.components.OrbitPrimarySoftBg
import com.julesmeister.orbitandchill.ui.components.OrbitPrimary
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg
import androidx.compose.animation.*
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.astrocartography.BestPlacesCalculator
import com.julesmeister.orbitandchill.ui.components.HangingLabelCard
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun BestPlacesSummaryCard(
    astroData: AstrocartographyResultExtended,
    selectedPlanets: Set<String>,
    selectedLineTypes: Set<AstroLineType>,
    onCityClick: (WorldCity) -> Unit = {}
) {
    val coroutineScope = rememberCoroutineScope()
    var bestPlaces by remember { mutableStateOf<BestPlacesResult?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var isExpanded by remember { mutableStateOf(false) }

    LaunchedEffect(astroData, selectedPlanets, selectedLineTypes) {
        coroutineScope.launch {
            isLoading = true
            val result = withContext(Dispatchers.Default) {
                BestPlacesCalculator.calculateBestPlaces(
                    astroData,
                    selectedPlanets,
                    selectedLineTypes
                )
            }
            bestPlaces = result
            isLoading = false
        }
    }

    val alpha = remember { Animatable(0f) }
    val translationY = remember { Animatable(24f) }

    LaunchedEffect(Unit) {
        alpha.animateTo(1f, tween(300))
        translationY.animateTo(0f, spring(stiffness = Spring.StiffnessMediumLow))
    }

    HangingLabelCard(
        label = "Best Places",
        containerColor = OrbitWhite,
        labelColor = OrbitPrimary,
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .graphicsLayer {
                this.alpha = alpha.value
                this.translationY = translationY.value
            }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (selectedPlanets.isNotEmpty()) {
                Text(
                    text = "Based on ${selectedPlanets.size} planet${if (selectedPlanets.size == 1) "" else "s"}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Spacer(Modifier)
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (!isLoading && bestPlaces != null) {
                    IconButton(
                        onClick = { isExpanded = !isExpanded },
                        modifier = Modifier.size(32.dp),
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = OrbitPrimarySoftBg
                        )
                    ) {
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = if (isExpanded) "Show Less" else "Show All Rankings",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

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

        AnimatedVisibility(
            visible = !isLoading && bestPlaces != null,
            enter = fadeIn() + expandVertically()
        ) {
            bestPlaces?.let { result ->
                val citiesToShow = result.cities
                val planetsKey = selectedPlanets.sorted().joinToString(",")

                key(planetsKey) {
                    Column {
                        if (isExpanded) {
                            ExpandedCityList(cities = citiesToShow, onCityClick = onCityClick)
                        } else {
                            CompactCityList(cities = citiesToShow.take(3), onCityClick = onCityClick)
                        }
                    }
                }
            }
        }
    }
}
