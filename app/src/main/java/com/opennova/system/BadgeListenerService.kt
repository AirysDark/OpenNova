package com.opennova.system

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class BadgeListenerService : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        NotificationCounter.updateCount(sbn, true)
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification) {
        NotificationCounter.updateCount(sbn, false)
    }
}
