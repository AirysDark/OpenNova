package com.opennova.system

import android.view.View
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

object AccessibilityHelper {

    fun setupIconAccessibility(view: View, label: String) {
        view.contentDescription = label
        view.accessibilityDelegate = object : View.AccessibilityDelegate() {
            override fun onInitializeAccessibilityNodeInfo(host: View, info: AccessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(host, info)
                info.className = "android.widget.Button"
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK)
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK)
            }
        }
    }

    fun announceForAccessibility(view: View, text: String) {
        view.announceForAccessibility(text)
    }
}
