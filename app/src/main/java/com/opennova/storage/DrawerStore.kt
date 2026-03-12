package com.opennova.storage

import com.opennova.system.AppInfo

data class DrawerTab(
    val name: String,
    val apps: MutableList<AppInfo>
)

object DrawerStore {
    val tabs = mutableListOf<DrawerTab>()
}
