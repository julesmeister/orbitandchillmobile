package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.QimenChart

@Composable
fun NinePalacesChart(chart: QimenChart) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Text(text = "Nine Palaces placeholder", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(16.dp))
    }
}
