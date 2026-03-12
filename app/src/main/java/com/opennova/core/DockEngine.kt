package com.opennova.core

import com.opennova.system.AppInfo

object DockEngine {

    val dockApps = mutableListOf<AppInfo>()

    fun add(app: AppInfo) {

        if (!dockApps.contains(app)) {

            dockApps.add(app)

        }

    }

    fun remove(app: AppInfo) {

        dockApps.remove(app)

    }

}
