@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.love

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Helper components for Love cards
 * These are shared components used across multiple love card files
 */

@Composable
internal fun LoveCategoryHeader(category: FactorCategory) {
    val title = when (category) {
        FactorCategory.CORE -> "Core Love Nature"
        FactorCategory.PARTNERSHIP -> "Partnership Style"
        FactorCategory.ROMANCE -> "Romance & Dating"
        FactorCategory.DEPTH -> "Deep Intimacy"
        FactorCategory.TIMING -> "Timing & Cycles"
        FactorCategory.COMPATIBILITY -> "Compatibility"
    }

    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = getLoveColor(),
        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
    )
}

/**
 * FactorCategory enum for love category headers
 */
enum class FactorCategory {
    CORE,
    PARTNERSHIP,
    ROMANCE,
    DEPTH,
    TIMING,
    COMPATIBILITY
}
