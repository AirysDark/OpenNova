package com.opennova.core

import com.opennova.system.AppInfo

data class DesktopItem(
    val app: AppInfo? = null,
    val folder: Folder? = null,
    val widgetId: Int? = null,
    val position: GridPosition,
    val spanX: Int = 1,
    val spanY: Int = 1
)

data class DesktopState(
    val items: MutableList<DesktopItem> = mutableListOf()
)
