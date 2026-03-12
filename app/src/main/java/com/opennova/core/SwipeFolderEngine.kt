package com.opennova.core

import com.opennova.system.AppInfo

data class SwipeFolder(
    val primaryApp: AppInfo,
    val folderApps: MutableList<AppInfo>
)

object SwipeFolderEngine {
    val folders = mutableListOf<SwipeFolder>()

    fun create(
        primary: AppInfo,
        second: AppInfo
    ) {
        folders.add(
            SwipeFolder(
                primary,
                mutableListOf(second)
            )
        )
    }
}
