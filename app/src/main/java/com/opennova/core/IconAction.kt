package com.opennova.core

import com.opennova.system.AppInfo

data class IconAction(
    val tapAction: (AppInfo) -> Unit,
    val swipeAction: ((AppInfo) -> Unit)? = null
)
