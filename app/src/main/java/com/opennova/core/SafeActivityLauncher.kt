package com.opennova.core

import android.content.Context
import android.content.Intent
import android.util.Log

object SafeActivityLauncher {

    fun launch(context: Context, intent: Intent) {
        try {
            context.startActivity(intent)
        } catch (e: Exception) {
            Log.e("SafeActivityLauncher", "Activity launch failed", e)
        }
    }
}
