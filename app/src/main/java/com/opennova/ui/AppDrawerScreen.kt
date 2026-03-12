package com.opennova.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.opennova.system.AppInfo
import com.opennova.storage.HiddenAppsStore

@Composable
fun AppDrawerScreen(
    apps: List<AppInfo>,
    onClose: () -> Unit
) {
    var query by remember { mutableStateOf("") }

    val filtered = apps.filter {
        it.label.contains(query, true) && !HiddenAppsStore.isHidden(it.packageName)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.95f))
            .padding(16.dp)
    ) {
        SearchBar(
            query = query,
            onQueryChange = { query = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(filtered) { app ->
                IconView(
                    app = app,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
