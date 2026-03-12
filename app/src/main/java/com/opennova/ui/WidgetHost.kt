package com.opennova.ui

import android.appwidget.AppWidgetHost
import android.appwidget.AppWidgetManager
import android.content.Context

class WidgetHost(
    context: Context
) {

    private val host = AppWidgetHost(context.applicationContext, 1024)

    private val manager = AppWidgetManager.getInstance(context.applicationContext)

    fun start() {
        try {
            host.startListening()
        } catch (_: Exception) {}
    }

    fun stop() {
        try {
            host.stopListening()
        } catch (_: Exception) {}
    }

}
