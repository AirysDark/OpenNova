package com.opennova.core

interface LauncherAction {
    fun execute()
}

class OpenAppDrawerAction(
    val callback: () -> Unit
) : LauncherAction {
    override fun execute() {
        callback()
    }
}
