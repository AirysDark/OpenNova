package com.opennova.storage

import com.opennova.core.DesktopState

object LayoutRestoreManager {

    fun restore(): DesktopState {
        return LayoutStore.state
    }
}
