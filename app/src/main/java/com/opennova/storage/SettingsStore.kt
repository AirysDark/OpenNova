package com.opennova.storage

data class LauncherSettings(
    var iconSize: Float = 1f,
    var gridColumns: Int = 4,
    var gridRows: Int = 5
)

object SettingsStore {
    var settings = LauncherSettings()
}
