package com.opennova.system

object GestureConflictFilter {

    fun allowGesture(x: Float): Boolean {
        if (x < 40) return false
        return true
    }
}
