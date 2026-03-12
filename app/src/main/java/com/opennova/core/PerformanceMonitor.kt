package com.opennova.core

import android.util.Log
import com.opennova.BuildConfig

object PerformanceMonitor {

    private var startTime: Long = 0

    fun start() {
        if (BuildConfig.DEBUG) {
            startTime = System.currentTimeMillis()
        }
    }

    fun stop(tag: String) {
        if (BuildConfig.DEBUG) {
            val duration = System.currentTimeMillis() - startTime
            Log.d("PerformanceMonitor", "$tag took ${duration}ms")
        }
    }

}
