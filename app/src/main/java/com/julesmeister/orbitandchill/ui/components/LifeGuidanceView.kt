package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.ui.components.lifeguidance.BusinessCategoryView
import com.julesmeister.orbitandchill.ui.components.lifeguidance.LoveCategoryView
import com.julesmeister.orbitandchill.ui.components.lifeguidance.MoneyCategoryView
import com.julesmeister.orbitandchill.ui.components.lifeguidance.HobbiesCategoryView
import com.julesmeister.orbitandchill.ui.components.lifeguidance.HealthCategoryView

/**
 * Life Guidance View - Shows practical applications across life areas
 * Organized by CATEGORY tabs (Business, Love, Hobbies, etc.) with planets listed inside each
 */
@Composable
fun LifeGuidanceView(
    planets: List<PlanetPosition>
) {
    var selectedCategoryTab by remember { mutableStateOf(0) }
    val categoryTabs = listOf("Business", "Love", "Money", "Hobbies", "Health")

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Category tabs (split button style)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .height(48.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            categoryTabs.forEachIndexed { index, title ->
                Surface(
                    onClick = { selectedCategoryTab = index },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(
                        topStart = if (index == 0) 16.dp else 4.dp,
                        bottomStart = if (index == 0) 16.dp else 4.dp,
                        topEnd = if (index == categoryTabs.size - 1) 16.dp else 4.dp,
                        bottomEnd = if (index == categoryTabs.size - 1) 16.dp else 4.dp
                    ),
                    color = if (selectedCategoryTab == index)
                        MaterialTheme.colorScheme.secondaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceContainerHigh
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (selectedCategoryTab == index) FontWeight.Bold else FontWeight.Normal,
                            color = if (selectedCategoryTab == index)
                                MaterialTheme.colorScheme.onSecondaryContainer
                            else
                                MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Content for selected category
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            when (selectedCategoryTab) {
                0 -> BusinessCategoryView(planets)
                1 -> LoveCategoryView(planets)
                2 -> MoneyCategoryView(planets)
                3 -> HobbiesCategoryView(planets)
                4 -> HealthCategoryView(planets)
            }
        }
    }
}
