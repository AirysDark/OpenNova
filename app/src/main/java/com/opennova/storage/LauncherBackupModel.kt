package com.opennova.storage

import com.opennova.core.DesktopItem
import com.opennova.storage.LauncherSettings

data class LauncherBackupModel(
    val version: Int,
    val items: List<DesktopItem>,
    val settings: LauncherSettings
)
