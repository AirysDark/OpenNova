package com.opennova.core

object DesktopLockEngine {
    var locked: Boolean = false

    fun toggle() {
        locked = !locked
    }
}
