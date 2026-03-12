package com.opennova.system

import android.content.Context
import android.content.pm.LauncherApps
import android.content.pm.ShortcutInfo
import android.os.Process

object ShortcutManagerBridge {

    fun getShortcuts(context: Context, packageName: String): List<ShortcutInfo> {
        val launcherApps = context.getSystemService(Context.LAUNCHER_APPS_SERVICE) as LauncherApps
        val query = LauncherApps.ShortcutQuery().apply {
            setPackage(packageName)
            setQueryFlags(LauncherApps.ShortcutQuery.FLAG_MATCH_DYNAMIC or 
                          LauncherApps.ShortcutQuery.FLAG_MATCH_MANIFEST or 
                          LauncherApps.ShortcutQuery.FLAG_MATCH_PINNED)
        }
        return try {
            launcherApps.getShortcuts(query, Process.myUserHandle()) ?: emptyList()
        } catch (e: SecurityException) {
            emptyList()
        }
    }
}
