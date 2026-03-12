package com.opennova.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit
) {
    val settingsSections = listOf(
        SettingsItem("Desktop", Icons.Default.Home),
        SettingsItem("Dock", Icons.Default.Call),
        SettingsItem("App Drawer", Icons.Default.Menu),
        SettingsItem("Gestures", Icons.Default.Notifications),
        SettingsItem("Icons", Icons.Default.Face),
        SettingsItem("Backup", Icons.Default.Share)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("OpenNova Settings") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(settingsSections) { item ->
                ListItem(
                    headlineContent = { Text(item.title) },
                    leadingContent = { Icon(item.icon, contentDescription = null) },
                    modifier = Modifier.clickable { /* Handle navigation to sub-settings */ }
                )
                HorizontalDivider()
            }
        }
    }
}

data class SettingsItem(val title: String, val icon: ImageVector)
