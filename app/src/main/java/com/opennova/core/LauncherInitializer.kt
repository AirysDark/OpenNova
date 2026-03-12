package com.opennova.core

import android.content.Context
import com.opennova.storage.LauncherDatabase
import com.opennova.storage.LauncherRepository
import com.opennova.storage.SettingsStore
import com.opennova.system.AppScanner
import com.opennova.ui.WidgetHostManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object LauncherInitializer {

    fun initialize(context: Context) {
        DatabaseMigrationManager.migrate(1)
        
        val scope = CoroutineScope(Dispatchers.Main)
        scope.launch {
            // Restore layout
            val layout = LauncherRepository.loadLayout()
            DesktopEngine.restore(layout)

            // Restore widgets
            WidgetHostManager.restoreWidgets(context)

            // Scan apps
            AppScanner.getInstalledApps(context)
        }
    }
}
