package com.opennova.core

import com.opennova.system.AppInfo

data class Folder(
    val name: String,
    val apps: MutableList<AppInfo>
)

object FolderEngine {
    val folders = mutableListOf<Folder>()

    fun createFolder(app1: AppInfo, app2: AppInfo) {
        val folder = Folder(
            name = "Folder",
            apps = mutableListOf(app1, app2)
        )
        folders.add(folder)
    }
}
