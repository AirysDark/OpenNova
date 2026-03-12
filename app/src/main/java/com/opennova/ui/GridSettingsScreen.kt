package com.opennova.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.opennova.storage.SettingsStore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GridSettingsScreen(
    onBack: () -> Unit
) {
    var columns by remember { mutableFloatStateOf(SettingsStore.settings.gridColumns.toFloat()) }
    var rows by remember { mutableFloatStateOf(SettingsStore.settings.gridRows.toFloat()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Grid Settings") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Columns: ${columns.toInt()}")
            Slider(
                value = columns,
                onValueChange = { 
                    columns = it
                    SettingsStore.settings.gridColumns = it.toInt()
                },
                valueRange = 3f..12f,
                steps = 8
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Rows: ${rows.toInt()}")
            Slider(
                value = rows,
                onValueChange = { 
                    rows = it
                    SettingsStore.settings.gridRows = it.toInt()
                },
                valueRange = 3f..12f,
                steps = 8
            )
        }
    }
}
