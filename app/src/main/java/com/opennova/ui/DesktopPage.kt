package com.opennova.ui

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.opennova.core.DesktopEngine
import com.opennova.storage.SettingsStore
import com.opennova.system.AppInfo

@Composable
fun DesktopPage(
    page: Int,
    apps: List<AppInfo>
) {
    val items = DesktopEngine.getItemsForPage(page)
    val columns = SettingsStore.settings.gridColumns
    val rows = SettingsStore.settings.gridRows

    DesktopWorkspaceLayout(
        items = items,
        columns = columns,
        rows = rows,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) { item ->
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            if (item.widgetId != null) {
                WidgetView(widgetId = item.widgetId)
            } else if (item.folder != null) {
                FolderView(folder = item.folder)
            } else if (item.app != null) {
                IconView(app = item.app)
            }
        }
    }
}
