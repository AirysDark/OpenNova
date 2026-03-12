package com.opennova.core

import android.content.Context
import android.content.res.Configuration
import com.opennova.storage.SettingsStore

object OrientationManager {

    fun getGridSize(context: Context): Pair<Int, Int> {
        val config = context.resources.configuration
        return if (config.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            // Swap columns and rows or use specific landscape settings
            Pair(SettingsStore.settings.gridRows, SettingsStore.settings.gridColumns)
        } else {
            Pair(SettingsStore.settings.gridColumns, SettingsStore.settings.gridRows)
        }
    }
}
