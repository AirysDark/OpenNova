package com.opennova.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GestureSettingsScreen(
    onBack: () -> Unit
) {
    val gestures = listOf(
        "Swipe up" to "App Drawer",
        "Swipe down" to "Expand Notifications",
        "Double tap" to "Screen Lock",
        "Pinch in" to "Desktop Edit Mode"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestures") },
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
            items(gestures) { gesture ->
                ListItem(
                    headlineContent = { Text(gesture.first) },
                    supportingContent = { Text(gesture.second) },
                    modifier = Modifier.clickable { /* Configure gesture action */ }
                )
                HorizontalDivider()
            }
        }
    }
}
