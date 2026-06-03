package com.julesmeister.orbitandchill.ui.screens.settings.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.viewmodel.UserStats

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserStatsScreen(
    stats: UserStats,
    onNavigateBack: () -> Unit,
    onRefresh: () -> Unit
) {
    Scaffold(
        containerColor = OrbitSurfaceBg,
        topBar = {
            TopAppBar(
                title = { Text("User Stats", color = OrbitOnSurface, fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = OrbitOnSurface
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onRefresh) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh", tint = OrbitOnSurface)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = OrbitSurfaceBg)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatsOverviewSection(stats)
            ActivitySection(stats)
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun StatsOverviewSection(stats: UserStats) {
    Text(
        "Overview",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        color = OrbitPrimary
    )
    OrbitDashboardCard(modifier = Modifier.fillMaxWidth()) {
        Column {
            StatsRow(Icons.Default.People, "Total Users", stats.total, OrbitPrimary)
            OrbitListDivider()
            StatsRow(Icons.Default.CheckCircle, "Active", stats.active, Color(0xFF10B981))
            OrbitListDivider()
            StatsRow(Icons.Default.Block, "Banned", stats.banned, Color.Red)
            OrbitListDivider()
            StatsRow(Icons.Default.Star, "Premium", stats.premium, Color(0xFFF59E0B))
            OrbitListDivider()
            StatsRow(Icons.Default.AdminPanelSettings, "Admins", stats.admins, OrbitPrimary)
        }
    }
}

@Composable
private fun ActivitySection(stats: UserStats) {
    Text(
        "Activity",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        color = OrbitPrimary
    )
    OrbitDashboardCard(modifier = Modifier.fillMaxWidth()) {
        Column {
            StatsRow(Icons.Default.DateRange, "Active in last 7 days", stats.last7Days, OrbitPrimary)
            OrbitListDivider()
            StatsRow(Icons.Default.CalendarMonth, "Active in last 30 days", stats.last30Days, OrbitPrimary)
        }
    }
}

@Composable
private fun StatsRow(
    icon: ImageVector,
    label: String,
    value: Int,
    color: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(color.copy(alpha = 0.12f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(label, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = OrbitOnSurface)
        }
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(color.copy(alpha = 0.12f))
                .padding(horizontal = 10.dp, vertical = 2.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "$value",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }
    }
}
