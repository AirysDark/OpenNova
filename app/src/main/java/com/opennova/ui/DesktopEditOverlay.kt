package com.opennova.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.opennova.core.DesktopEditMode
import com.opennova.core.DesktopItem

@Composable
fun DesktopEditOverlay(
    item: DesktopItem,
    onDismiss: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.4f))
            .padding(16.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp
        ) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {
                    DesktopEditMode.deleteItem(item)
                    onDismiss()
                }) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete")
                }

                IconButton(onClick = {
                    // Logic for editing (e.g., rename)
                    onDismiss()
                }) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit")
                }

                Button(onClick = onDismiss) {
                    Text("Done")
                }
            }
        }
    }
}
