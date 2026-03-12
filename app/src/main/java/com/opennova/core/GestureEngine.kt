package com.opennova.core

object GestureEngine {

    var swipeUp: LauncherAction? = null
    var swipeDown: LauncherAction? = null
    var swipeLeft: LauncherAction? = null
    var swipeRight: LauncherAction? = null

    var doubleTapAction: LauncherAction? = null

    fun trigger(action: LauncherAction?) {
        action?.execute()
    }

}
