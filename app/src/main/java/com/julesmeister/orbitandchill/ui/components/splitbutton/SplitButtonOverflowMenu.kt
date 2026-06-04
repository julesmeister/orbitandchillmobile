package com.julesmeister.orbitandchill.ui.components.splitbutton

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.util.UserPreferences
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val DropdownBg = Color(0xFF1C1B1F)
private val DividerColor = Color(0xFF49454F)

@Composable
internal fun SplitButtonOverflowMenu(
    expanded: Boolean,
    onExpandChange: (Boolean) -> Unit,
    onExportPdf: () -> Unit,
    onExportCareerPdf: () -> Unit,
    onExportCareerImage: () -> Unit,
    onRefreshChart: () -> Unit,
    isCurrentDayChartMode: Boolean,
    onToggleCurrentDayChart: () -> Unit,
    onShowSubscription: () -> Unit = {},
    onShowPrivacyPolicy: () -> Unit = {},
    onShowSettings: () -> Unit = {}
) {
    val context = LocalContext.current
    val hideExportPdf = UserPreferences.getHideExportPdf(context)
    val hideExportCareerPdf = UserPreferences.getHideExportCareerPdf(context)
    val hideExportCareerImage = UserPreferences.getHideExportCareerImage(context)
    val isPremium = UserPreferences.isSubscriptionActive(context)
    val expiryMillis = UserPreferences.getSubscriptionExpiry(context)
    val subscriptionSubtitle = computeSubscriptionSubtitle(isPremium, expiryMillis)

    Box {
        IconButton(
            onClick = { onExpandChange(true) },
            modifier = Modifier
                .height(40.dp)
                .width(44.dp),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = Color.Transparent,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        ) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "More options",
                modifier = Modifier.size(20.dp)
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandChange(false) },
            offset = DpOffset(x = (-8).dp, y = 4.dp),
            modifier = Modifier
                .widthIn(min = 160.dp, max = 220.dp)
                .background(color = DropdownBg, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp)
        ) {
            if (!hideExportPdf) {
                ExportPdfMenuItem(
                    onClick = onExportPdf,
                    onExpandChange = onExpandChange
                )
            }
            if (!hideExportCareerPdf) {
                ExportCareerPdfMenuItem(
                    onClick = onExportCareerPdf,
                    onExpandChange = onExpandChange
                )
            }
            if (!hideExportCareerImage) {
                ExportCareerImageMenuItem(
                    onClick = onExportCareerImage,
                    onExpandChange = onExpandChange
                )
            }

            RefreshChartMenuItem(
                onClick = onRefreshChart,
                onExpandChange = onExpandChange
            )

            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                color = DividerColor
            )

            CurrentDayChartMenuItem(
                isActive = isCurrentDayChartMode,
                onClick = onToggleCurrentDayChart,
                onExpandChange = onExpandChange
            )

            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                color = DividerColor
            )

            SubscriptionMenuItem(
                isPremium = isPremium,
                subtitle = subscriptionSubtitle,
                onClick = onShowSubscription,
                onExpandChange = onExpandChange
            )

            PrivacyPolicyMenuItem(
                onClick = onShowPrivacyPolicy,
                onExpandChange = onExpandChange
            )

            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                color = DividerColor
            )

            SettingsMenuItem(
                onClick = onShowSettings,
                onExpandChange = onExpandChange
            )
        }
    }
}

private fun computeSubscriptionSubtitle(isPremium: Boolean, expiryMillis: Long): String? {
    if (!isPremium || expiryMillis <= 0L) return null
    val daysLeft = ((expiryMillis - System.currentTimeMillis()) / (24L * 60 * 60 * 1000))
        .coerceAtLeast(0L)
    val dateStr = SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(expiryMillis))
    return if (daysLeft <= 7) "Renews in $daysLeft day${if (daysLeft == 1L) "" else "s"} · $dateStr"
    else "Renews $dateStr"
}
