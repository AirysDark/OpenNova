package com.opennova.system

import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Resources
import android.graphics.drawable.Drawable
import org.xmlpull.v1.XmlPullParser

object IconPackParser {

    fun parse(context: Context, packageName: String): Map<String, String> {
        val iconMap = mutableMapOf<String, String>()
        try {
            val resources = context.packageManager.getResourcesForApplication(packageName)
            val resId = resources.getIdentifier("appfilter", "xml", packageName)
            if (resId != 0) {
                val xpp = resources.getXml(resId)
                var eventType = xpp.eventType
                while (eventType != XmlPullParser.END_DOCUMENT) {
                    if (eventType == XmlPullParser.START_TAG && xpp.name == "item") {
                        val component = xpp.getAttributeValue(null, "component")
                        val drawable = xpp.getAttributeValue(null, "drawable")
                        if (component != null && drawable != null) {
                            iconMap[component] = drawable
                        }
                    }
                    eventType = xpp.next()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return iconMap
    }

    fun loadIcon(context: Context, iconPackPackage: String, drawableName: String): Drawable? {
        return try {
            val resources = context.packageManager.getResourcesForApplication(iconPackPackage)
            val resId = resources.getIdentifier(drawableName, "drawable", iconPackPackage)
            if (resId != 0) resources.getDrawable(resId, null) else null
        } catch (e: Exception) {
            null
        }
    }
}
