package com.opennova.core

import android.content.ComponentCallbacks2
import android.content.Context
import android.util.Log
import com.opennova.BuildConfig
import com.opennova.system.IconCacheManager

object MemoryManager {

    fun checkMemory(context: Context) {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as android.app.ActivityManager
        val memoryInfo = android.app.ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memoryInfo)
        
        if (memoryInfo.lowMemory) {
            if (BuildConfig.DEBUG) {
                Log.d("MemoryManager", "Low memory detected, trimming caches")
            }
            trim(ComponentCallbacks2.TRIM_MEMORY_COMPLETE)
        }
    }

    fun trim(level: Int) {
        when (level) {
            ComponentCallbacks2.TRIM_MEMORY_UI_HIDDEN -> {
                // Launcher in background, can clear some non-critical caches
            }
            ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL,
            ComponentCallbacks2.TRIM_MEMORY_COMPLETE -> {
                // Critical memory pressure
                IconCacheManager.clear()
                System.gc()
            }
        }
    }
}
