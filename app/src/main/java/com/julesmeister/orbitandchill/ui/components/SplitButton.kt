package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.splitbutton.SplitButtonOverflowMenu
import com.julesmeister.orbitandchill.ui.components.splitbutton.SplitButtonPersonSelector

/**
 * Split Button Component
 *
 * A unified button split into two parts with a subtle divider:
 * - Left side: Person selector dropdown
 * - Right side: Overflow menu (PDF export, refresh, Current Day toggle)
 *
 * Visual design:
 * ┌──────────────────┬───┐
 * │ 👤 Person Name ▼ │ ⋮ │
 * └──────────────────┴───┘
 *
 * Modular components extracted to splitbutton/ subdirectory:
 * - SplitButtonPersonSelector.kt
 * - SplitButtonOverflowMenu.kt
 */
@Composable
fun AppBarSplitButton(
    persons: List<Person>,
    selectedPerson: Person?,
    personSelectorExpanded: Boolean,
    onPersonSelectorExpandChange: (Boolean) -> Unit,
    onPersonSelected: (Person) -> Unit,
    moreMenuExpanded: Boolean,
    onMoreMenuExpandChange: (Boolean) -> Unit,
    onExportPdf: () -> Unit,
    onExportCareerPdf: () -> Unit = {},
    onExportCareerImage: () -> Unit = {},
    onRefreshChart: () -> Unit,
    isCurrentDayChartMode: Boolean = false,
    onToggleCurrentDayChart: () -> Unit = {},
    showMoreMenu: Boolean = true,
    moreMenuEnabled: Boolean = true,
    onDisabledMenuTap: () -> Unit = {},
    onShowSubscription: () -> Unit = {},
    onShowPrivacyPolicy: () -> Unit = {},
    onShowSettings: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    // Calculate max width for person selector so it + overflow menu + padding
    // take exactly half the app bar, leaving the other half for title/subtitle.
    // 70dp = overflow icon (44) + spacers (2) + end padding (16) + internal TopAppBar padding (~8)
    val screenWidth = LocalConfiguration.current.screenWidthDp
    val personSelectorMaxWidth = ((screenWidth / 2) - 70).coerceAtLeast(100).dp

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left side: Person selector
        Surface(
            modifier = Modifier.widthIn(max = personSelectorMaxWidth),
            shape = RoundedCornerShape(
                topStart = 20.dp,
                topEnd = 5.dp,
                bottomEnd = 5.dp,
                bottomStart = 20.dp
            ),
            color = MaterialTheme.colorScheme.primaryContainer,
            tonalElevation = 2.dp
        ) {
            SplitButtonPersonSelector(
                persons = persons,
                selectedPerson = selectedPerson,
                isCurrentDayChartMode = isCurrentDayChartMode,
                expanded = personSelectorExpanded,
                onExpandChange = onPersonSelectorExpandChange,
                onPersonSelected = onPersonSelected
            )
        }

        // Right side: Overflow menu
        if (showMoreMenu) {
            Surface(
                shape = RoundedCornerShape(
                    topStart = 5.dp,
                    topEnd = 20.dp,
                    bottomEnd = 20.dp,
                    bottomStart = 5.dp
                ),
                color = if (moreMenuEnabled)
                    MaterialTheme.colorScheme.primaryContainer
                else
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                tonalElevation = 2.dp
            ) {
                if (moreMenuEnabled) {
                    SplitButtonOverflowMenu(
                        expanded = moreMenuExpanded,
                        onExpandChange = onMoreMenuExpandChange,
                        onExportPdf = onExportPdf,
                        onExportCareerPdf = onExportCareerPdf,
                        onExportCareerImage = onExportCareerImage,
onRefreshChart = onRefreshChart,
                    isCurrentDayChartMode = isCurrentDayChartMode,
                    onToggleCurrentDayChart = onToggleCurrentDayChart,
                    onShowSubscription = onShowSubscription,
                    onShowPrivacyPolicy = onShowPrivacyPolicy,
                    onShowSettings = onShowSettings
                )
            } else {
                    DisabledMenuButton(onDisabledMenuTap)
                }
            }
        }
    }
}

@Composable
private fun DisabledMenuButton(onClick: () -> Unit) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .height(40.dp)
            .width(44.dp),
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.4f)
        )
    ) {
        Icon(
            imageVector = Icons.Default.MoreVert,
            contentDescription = "More options",
            modifier = Modifier.size(20.dp)
        )
    }
}
