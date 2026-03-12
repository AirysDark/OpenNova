package com.opennova.ui

import android.appwidget.AppWidgetHost
import android.appwidget.AppWidgetManager
import android.content.Context
import com.opennova.system.WidgetHostPersistence

object WidgetHostManager {

    private var host: AppWidgetHost? = null

    fun initialize(context: Context) {
        if (host == null) {
            host = AppWidgetHost(context.applicationContext, WidgetHostPersistence.HOST_ID)
        }
    }

    fun start() {
        host?.startListening()
    }

    fun stop() {
        host?.stopListening()
    }

    fun restoreWidgets(context: Context) {
        initialize(context)
        start()
    }
}
