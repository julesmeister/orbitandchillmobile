package com.julesmeister.orbitandchill.ui.screens.chart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.PersonSelector
import com.julesmeister.orbitandchill.ui.components.AppBarSplitButton
import com.julesmeister.orbitandchill.viewmodel.ChartUiState

/**
 * Chart app bar actions for tablet - shows all buttons inline
 */
@Composable
fun ChartAppBarActionsTablet(
    chartUiState: ChartUiState,
    persons: List<com.julesmeister.orbitandchill.data.Person>,
    selectedPerson: com.julesmeister.orbitandchill.data.Person?,
    expanded: Boolean,
    onExpandChange: (Boolean) -> Unit,
    onPersonSelected: (com.julesmeister.orbitandchill.data.Person) -> Unit,
    onRefreshChart: () -> Unit,
    onExportPdf: () -> Unit,
    onExportCareerPdf: () -> Unit = {},
    onExportCareerImage: () -> Unit = {}
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // PDF export button - only show when chart is loaded
        if (chartUiState is ChartUiState.Success) {
            IconButton(onClick = onExportPdf) {
                Icon(
                    imageVector = Icons.Default.PictureAsPdf,
                    contentDescription = "Export to PDF",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Refresh button - only show when chart is loaded
        if (chartUiState is ChartUiState.Success) {
            IconButton(onClick = onRefreshChart) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Refresh chart",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Person selector dropdown
        PersonSelector(
            persons = persons,
            selectedPerson = selectedPerson,
            expanded = expanded,
            onExpandChange = onExpandChange,
            onPersonSelected = onPersonSelected
        )
    }
}

/**
 * Chart app bar actions for mobile - shows person selector + custom overflow menu as split button
 */
@Composable
fun ChartAppBarActionsMobile(
    chartUiState: ChartUiState,
    persons: List<com.julesmeister.orbitandchill.data.Person>,
    selectedPerson: com.julesmeister.orbitandchill.data.Person?,
    personSelectorExpanded: Boolean,
    onPersonSelectorExpandChange: (Boolean) -> Unit,
    onPersonSelected: (com.julesmeister.orbitandchill.data.Person) -> Unit,
    moreMenuExpanded: Boolean,
    onMoreMenuExpandChange: (Boolean) -> Unit,
    onRefreshChart: () -> Unit,
    onExportPdf: () -> Unit,
    onExportCareerPdf: () -> Unit = {},
    onExportCareerImage: () -> Unit = {},
    onDisabledMenuTap: () -> Unit = {},
    isCurrentDayChartMode: Boolean = false,
    onToggleCurrentDayChart: () -> Unit = {},
    onShowSubscription: () -> Unit = {},
    onShowPrivacyPolicy: () -> Unit = {},
    onShowSettings: () -> Unit = {}
) {
    AppBarSplitButton(
        persons = persons,
        selectedPerson = selectedPerson,
        personSelectorExpanded = personSelectorExpanded,
        onPersonSelectorExpandChange = onPersonSelectorExpandChange,
        onPersonSelected = onPersonSelected,
        moreMenuExpanded = moreMenuExpanded,
        onMoreMenuExpandChange = onMoreMenuExpandChange,
        onExportPdf = onExportPdf,
        onExportCareerPdf = onExportCareerPdf,
        onExportCareerImage = onExportCareerImage,
        onRefreshChart = onRefreshChart,
        isCurrentDayChartMode = isCurrentDayChartMode,
        onToggleCurrentDayChart = onToggleCurrentDayChart,
        onShowSubscription = onShowSubscription,
        onShowPrivacyPolicy = onShowPrivacyPolicy,
        onShowSettings = onShowSettings,
        showMoreMenu = true,
        moreMenuEnabled = chartUiState is ChartUiState.Success,
        onDisabledMenuTap = onDisabledMenuTap,
        modifier = Modifier.padding(end = 16.dp)
    )
}
