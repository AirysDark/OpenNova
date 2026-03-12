package com.opennova.system

import android.service.notification.StatusBarNotification
import com.opennova.core.BadgeEngine

object NotificationCounter {

    private val notificationCounts = mutableMapOf<String, Int>()

    fun updateCount(sbn: StatusBarNotification, isAdded: Boolean) {
        val packageName = sbn.packageName
        val current = notificationCounts[packageName] ?: 0
        if (isAdded) {
            notificationCounts[packageName] = current + 1
        } else {
            notificationCounts[packageName] = (current - 1).coerceAtLeast(0)
        }
        
        val total = notificationCounts[packageName] ?: 0
        BadgeEngine.setBadge(packageName, total)
    }

    fun getCount(packageName: String): Int {
        return notificationCounts[packageName] ?: 0
    }
}
