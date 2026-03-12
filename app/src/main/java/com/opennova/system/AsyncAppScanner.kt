package com.opennova.system

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object AsyncAppScanner {

    suspend fun scan(context: Context): List<AppInfo> {
        return withContext(Dispatchers.IO) {
            AppScanner.getInstalledApps(context)
        }
    }
}
