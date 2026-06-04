package com.julesmeister.orbitandchill.ui.components.splitbutton

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.util.UserPreferences
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Overflow menu for split button - transparent background, integrated into parent surface
 */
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
    val context = androidx.compose.ui.platform.LocalContext.current
    val hideExportPdf = UserPreferences.getHideExportPdf(context)
    val hideExportCareerPdf = UserPreferences.getHideExportCareerPdf(context)
    val hideExportCareerImage = UserPreferences.getHideExportCareerImage(context)
    val isPremium = UserPreferences.isSubscriptionActive(context)
    val expiryMillis = UserPreferences.getSubscriptionExpiry(context)
    val subscriptionSubtitle: String? = if (isPremium && expiryMillis > 0L) {
        val daysLeft = ((expiryMillis - System.currentTimeMillis()) / (24L * 60 * 60 * 1000)).coerceAtLeast(0L)
        val dateStr = SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(expiryMillis))
        if (daysLeft <= 7) "Renews in $daysLeft day${if (daysLeft == 1L) "" else "s"} · $dateStr"
        else "Renews $dateStr"
    } else null
    val dropdownBg = Color(0xFF1C1B1F)
    val dropdownText = Color(0xFFE6E1E5)
    val dropdownIcon = Color(0xFF938F99)
    val activeColor = Color(0xFF9CCC65)

    Box {
        // Transparent icon button - background provided by parent Surface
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

        // Dropdown menu - compact for mobile
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandChange(false) },
            offset = DpOffset(x = (-8).dp, y = 4.dp),
            modifier = Modifier
                .widthIn(min = 160.dp, max = 220.dp)
                .background(color = dropdownBg, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp)
        ) {
            // Export to PDF option
            if (!hideExportPdf) {
                DropdownMenuItem(
                    text = { MenuItemText("Export Chart to PDF") },
                    leadingIcon = { MenuItemIcon(Icons.Default.PictureAsPdf) },
                    onClick = {
                        onExpandChange(false)
                        onExportPdf()
                    },
                    colors = MenuDefaults.itemColors(textColor = dropdownText),
                    modifier = Modifier.menuItemModifier(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
                )
            }

            // Export Career to PDF option
            if (!hideExportCareerPdf) {
                DropdownMenuItem(
                    text = { MenuItemText("Export Career to PDF") },
                    leadingIcon = { MenuItemIcon(Icons.Default.PictureAsPdf) },
                    onClick = {
                        onExpandChange(false)
                        onExportCareerPdf()
                    },
                    colors = MenuDefaults.itemColors(textColor = dropdownText),
                    modifier = Modifier.menuItemModifier(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
                )
            }

            // Export Career as Image option
            if (!hideExportCareerImage) {
                DropdownMenuItem(
                    text = { MenuItemText("Export Career as Image") },
                    leadingIcon = { MenuItemIcon(Icons.Default.Image) },
                    onClick = {
                        onExpandChange(false)
                        onExportCareerImage()
                    },
                    colors = MenuDefaults.itemColors(textColor = dropdownText),
                    modifier = Modifier.menuItemModifier(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
                )
            }

            // Refresh Chart option
            DropdownMenuItem(
                text = { MenuItemText("Refresh Chart") },
                leadingIcon = { MenuItemIcon(Icons.Default.Refresh) },
                onClick = {
                    onExpandChange(false)
                    onRefreshChart()
                },
                colors = MenuDefaults.itemColors(textColor = dropdownText),
                modifier = Modifier.menuItemModifier(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
            )

            // Divider before Current Day option
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                color = Color(0xFF49454F)
            )

            // Current Day Chart toggle option
            val isActive = isCurrentDayChartMode
            DropdownMenuItem(
                text = {
                    Text(
                        text = if (isActive) "Disable Current Day Chart" else "Show Current Day Chart",
                        fontWeight = FontWeight.Medium,
                        color = if (isActive) activeColor else dropdownText
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Today,
                        contentDescription = null,
                        tint = if (isActive) activeColor else dropdownIcon,
                        modifier = Modifier.size(22.dp)
                    )
                },
                onClick = {
                    onExpandChange(false)
                    onToggleCurrentDayChart()
                },
                colors = MenuDefaults.itemColors(
                    textColor = if (isActive) activeColor else dropdownText
                ),
                modifier = Modifier.menuItemModifier(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
            )

            // Divider before Subscription option
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                color = Color(0xFF49454F)
            )

            // Subscription option
            DropdownMenuItem(
                text = {
                    Column {
                        Text(
                            text = if (isPremium) "Premium Active" else "Remove Ads",
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF9CCC65),
                            fontSize = 14.sp
                        )
                        if (subscriptionSubtitle != null) {
                            Text(
                                text = subscriptionSubtitle,
                                fontWeight = FontWeight.Normal,
                                color = Color(0xFF9CCC65).copy(alpha = 0.7f),
                                fontSize = 11.sp
                            )
                        }
                    }
                },
                leadingIcon = {
                    Icon(
                        imageVector = if (isPremium) Icons.Default.CheckCircle else Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFF9CCC65),
                        modifier = Modifier.size(22.dp)
                    )
                },
                onClick = {
                    onExpandChange(false)
                    onShowSubscription()
                },
                colors = MenuDefaults.itemColors(textColor = Color(0xFF9CCC65)),
                modifier = Modifier.menuItemModifier(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
            )

            // Privacy Policy option
            DropdownMenuItem(
                text = { MenuItemText("Privacy Policy") },
                leadingIcon = { MenuItemIcon(Icons.Default.Security) },
                onClick = {
                    onExpandChange(false)
                    onShowPrivacyPolicy()
                },
                colors = MenuDefaults.itemColors(textColor = dropdownText),
                modifier = Modifier.menuItemModifier(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
            )

            // Divider before Settings option
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                color = Color(0xFF49454F)
            )

            // Settings option
            DropdownMenuItem(
                text = { MenuItemText("Settings") },
                leadingIcon = { MenuItemIcon(Icons.Default.Settings) },
                onClick = {
                    onExpandChange(false)
                    onShowSettings()
                },
                colors = MenuDefaults.itemColors(textColor = dropdownText),
                modifier = Modifier.menuItemModifier(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
            )
        }
    }
}

@Composable
private fun MenuItemText(text: String) {
    Text(
        text = text,
        fontWeight = FontWeight.Medium,
        color = Color(0xFFE6E1E5)
    )
}

@Composable
private fun MenuItemIcon(imageVector: androidx.compose.ui.graphics.vector.ImageVector) {
    Icon(
        imageVector = imageVector,
        contentDescription = null,
        tint = Color(0xFF938F99),
        modifier = Modifier.size(22.dp)
    )
}

private fun Modifier.menuItemModifier(): Modifier {
    return this
        .padding(horizontal = 6.dp, vertical = 2.dp)
        .clip(RoundedCornerShape(12.dp))
}
