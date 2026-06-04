package com.julesmeister.orbitandchill.ui.components.splitbutton

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DropdownText = Color(0xFFE6E1E5)
private val DropdownIcon = Color(0xFF938F99)
private val ActiveColor = Color(0xFF9CCC65)

@Composable
internal fun ExportPdfMenuItem(
    onClick: () -> Unit,
    onExpandChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownMenuItem(
        text = { MenuItemText("Export Chart to PDF") },
        leadingIcon = { MenuItemIcon(Icons.Default.PictureAsPdf) },
        onClick = {
            onExpandChange(false)
            onClick()
        },
        colors = MenuDefaults.itemColors(textColor = DropdownText),
        modifier = modifier.menuItemModifier(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
    )
}

@Composable
internal fun ExportCareerPdfMenuItem(
    onClick: () -> Unit,
    onExpandChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownMenuItem(
        text = { MenuItemText("Export Career to PDF") },
        leadingIcon = { MenuItemIcon(Icons.Default.PictureAsPdf) },
        onClick = {
            onExpandChange(false)
            onClick()
        },
        colors = MenuDefaults.itemColors(textColor = DropdownText),
        modifier = modifier.menuItemModifier(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
    )
}

@Composable
internal fun ExportCareerImageMenuItem(
    onClick: () -> Unit,
    onExpandChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownMenuItem(
        text = { MenuItemText("Export Career as Image") },
        leadingIcon = { MenuItemIcon(Icons.Default.Image) },
        onClick = {
            onExpandChange(false)
            onClick()
        },
        colors = MenuDefaults.itemColors(textColor = DropdownText),
        modifier = modifier.menuItemModifier(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
    )
}

@Composable
internal fun RefreshChartMenuItem(
    onClick: () -> Unit,
    onExpandChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownMenuItem(
        text = { MenuItemText("Refresh Chart") },
        leadingIcon = { MenuItemIcon(Icons.Default.Refresh) },
        onClick = {
            onExpandChange(false)
            onClick()
        },
        colors = MenuDefaults.itemColors(textColor = DropdownText),
        modifier = modifier.menuItemModifier(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
    )
}

@Composable
internal fun CurrentDayChartMenuItem(
    isActive: Boolean,
    onClick: () -> Unit,
    onExpandChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownMenuItem(
        text = {
            Text(
                text = if (isActive) "Disable Current Day Chart" else "Show Current Day Chart",
                fontWeight = FontWeight.Medium,
                color = if (isActive) ActiveColor else DropdownText
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Today,
                contentDescription = null,
                tint = if (isActive) ActiveColor else DropdownIcon,
                modifier = Modifier.size(22.dp)
            )
        },
        onClick = {
            onExpandChange(false)
            onClick()
        },
        colors = MenuDefaults.itemColors(textColor = if (isActive) ActiveColor else DropdownText),
        modifier = modifier.menuItemModifier(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
    )
}

@Composable
internal fun SubscriptionMenuItem(
    isPremium: Boolean,
    subtitle: String?,
    onClick: () -> Unit,
    onExpandChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownMenuItem(
        text = {
            Column {
                Text(
                    text = if (isPremium) "Premium Active" else "Remove Ads",
                    fontWeight = FontWeight.Medium,
                    color = ActiveColor,
                    fontSize = 14.sp
                )
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        fontWeight = FontWeight.Normal,
                        color = ActiveColor.copy(alpha = 0.7f),
                        fontSize = 11.sp
                    )
                }
            }
        },
        leadingIcon = {
            Icon(
                imageVector = if (isPremium) Icons.Default.CheckCircle else Icons.Default.Star,
                contentDescription = null,
                tint = ActiveColor,
                modifier = Modifier.size(22.dp)
            )
        },
        onClick = {
            onExpandChange(false)
            onClick()
        },
        colors = MenuDefaults.itemColors(textColor = ActiveColor),
        modifier = modifier.menuItemModifier(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
    )
}

@Composable
internal fun PrivacyPolicyMenuItem(
    onClick: () -> Unit,
    onExpandChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownMenuItem(
        text = { MenuItemText("Privacy Policy") },
        leadingIcon = { MenuItemIcon(Icons.Default.Security) },
        onClick = {
            onExpandChange(false)
            onClick()
        },
        colors = MenuDefaults.itemColors(textColor = DropdownText),
        modifier = modifier.menuItemModifier(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
    )
}

@Composable
internal fun SettingsMenuItem(
    onClick: () -> Unit,
    onExpandChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownMenuItem(
        text = { MenuItemText("Settings") },
        leadingIcon = { MenuItemIcon(Icons.Default.Settings) },
        onClick = {
            onExpandChange(false)
            onClick()
        },
        colors = MenuDefaults.itemColors(textColor = DropdownText),
        modifier = modifier.menuItemModifier(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
    )
}
