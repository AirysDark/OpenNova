package com.opennova.ui

import android.appwidget.AppWidgetHost
import android.appwidget.AppWidgetManager
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.opennova.system.WidgetHostPersistence

@Composable
fun WidgetView(
    widgetId: Int,
    modifier: Modifier = Modifier
) {
    AndroidView(
        factory = { context ->
            val host = AppWidgetHost(context, WidgetHostPersistence.HOST_ID)
            val manager = AppWidgetManager.getInstance(context)
            val widgetInfo = manager.getAppWidgetInfo(widgetId)
            
            host.createView(context, widgetId, widgetInfo).apply {
                setAppWidget(widgetId, widgetInfo)
            }
        },
        modifier = modifier
    )
}
