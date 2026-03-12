package com.opennova.ui

import androidx.compose.foundation.lazy.*
import androidx.compose.runtime.*
import com.opennova.storage.HiddenAppsStore
import com.opennova.system.AppInfo

@Composable
fun HiddenAppsScreen(
    apps: List<AppInfo>
) {
    LazyColumn {
        items(apps) {
            IconView(it)
        }
    }
}
