package com.julesmeister.orbitandchill.ui.screens.settings.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.RegionPricing
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.viewmodel.AppConfigViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionPricingScreen(
    onNavigateBack: () -> Unit,
    viewModel: AppConfigViewModel = viewModel()
) {
    val pricingList by viewModel.pricingList.collectAsState()
    val loading by viewModel.loading.collectAsState()

    var showFormDialog by remember { mutableStateOf(false) }
    var editingRegion by remember { mutableStateOf<RegionPricing?>(null) }

    Scaffold(
        containerColor = OrbitSurfaceBg,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Subscription Pricing",
                        color = OrbitOnSurface,
                        fontWeight = FontWeight.SemiBold
                    )
                },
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
                    IconButton(onClick = { viewModel.loadFromTurso() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh", tint = OrbitOnSurface)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = OrbitSurfaceBg)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    editingRegion = null
                    showFormDialog = true
                },
                containerColor = OrbitPrimary,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add region", tint = Color.White)
            }
        }
    ) { paddingValues ->
        if (loading) {
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = OrbitPrimary)
            }
        } else if (pricingList.isEmpty()) {
            EmptyRegionState(
                onAdd = {
                    editingRegion = null
                    showFormDialog = true
                },
                modifier = Modifier.padding(paddingValues)
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        text = "Pricing Tiers",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = OrbitPrimary,
                        modifier = Modifier.padding(top = 4.dp, bottom = 4.dp)
                    )
                }

                items(pricingList) { region ->
                    RegionPricingCard(
                        region = region,
                        onEdit = {
                            editingRegion = region
                            showFormDialog = true
                        },
                        onDelete = {
                            val updated = pricingList.filter { it.regionName != region.regionName }
                            viewModel.savePricingList(updated)
                        }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(80.dp))
                }
            }
        }
    }

    if (showFormDialog) {
        RegionPricingFormDialog(
            existing = editingRegion,
            onDismiss = { showFormDialog = false },
            onSave = { saved ->
                val updated = if (editingRegion != null) {
                    pricingList.map { if (it.regionName == editingRegion!!.regionName) saved else it }
                } else {
                    pricingList + saved
                }
                val withSingleDefault = if (saved.isDefault) {
                    updated.map { if (it.regionName != saved.regionName) it.copy(isDefault = false) else it }
                } else updated
                viewModel.savePricingList(withSingleDefault)
            },
            onDelete = editingRegion?.let {
                {
                    val updated = pricingList.filter { r -> r.regionName != it.regionName }
                    viewModel.savePricingList(updated)
                }
            }
        )
    }
}

@Composable
private fun RegionPricingCard(
    region: RegionPricing,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    OrbitDashboardCard(
        label = region.regionName,
        labelColor = OrbitPrimary,
        actions = {
            IconButton(onClick = onEdit, modifier = Modifier.size(36.dp)) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit",
                    tint = OrbitPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
            IconButton(onClick = onDelete, modifier = Modifier.size(36.dp)) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AttachMoney,
                        contentDescription = null,
                        tint = OrbitOnSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${region.basePrice} ${region.currency} base",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OrbitOnSurfaceVariant
                    )
                }
                Text(
                    text = "+${region.additionalPrice} ${region.currency} / person",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OrbitOnSurfaceVariant
                )
            }

            if (region.isDefault) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = OrbitPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Default fallback",
                        style = MaterialTheme.typography.bodySmall,
                        color = OrbitPrimary,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            WavyDivider(
                color = OrbitPrimary.copy(alpha = 0.15f),
                amplitude = 2.dp,
                wavelength = 15.dp
            )

            PreviewRow(personCount = 1, region = region)
            PreviewRow(personCount = 3, region = region)
            PreviewRow(personCount = 5, region = region)
        }
    }
}

@Composable
private fun PreviewRow(personCount: Int, region: RegionPricing) {
    val total = region.calculatePrice(personCount)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$personCount person${if (personCount > 1) "s" else ""}",
            style = MaterialTheme.typography.bodySmall,
            color = OrbitOnSurfaceVariant
        )
        Text(
            text = "$total ${region.currency}",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = OrbitOnSurface
        )
    }
}

@Composable
private fun EmptyRegionState(
    onAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.AttachMoney,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = OrbitPrimary.copy(alpha = 0.5f)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "No pricing tiers yet",
            style = MaterialTheme.typography.headlineSmall,
            color = OrbitOnSurface
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Add regions or continents to set local subscription prices",
            style = MaterialTheme.typography.bodyMedium,
            color = OrbitOnSurfaceVariant,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onAdd,
            colors = ButtonDefaults.buttonColors(containerColor = OrbitPrimary),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Add Region")
        }
    }
}
