package com.opennova.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DesktopEditMode(
    onExit: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Edit Mode", style = MaterialTheme.typography.titleLarge)
            Button(onClick = onExit) {
                Text("Exit")
            }
        }
    }
}
