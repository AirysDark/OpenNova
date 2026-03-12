package com.opennova.core

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner

object LifecycleManager : DefaultLifecycleObserver {

    override fun onStart(owner: LifecycleOwner) {
        // Launcher active
    }

    override fun onStop(owner: LifecycleOwner) {
        // Launcher background
    }
}
