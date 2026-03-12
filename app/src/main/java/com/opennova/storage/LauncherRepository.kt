package com.opennova.storage

import com.opennova.core.DesktopState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object LauncherRepository {

    suspend fun saveLayout(state: DesktopState) {
        withContext(Dispatchers.IO) {
            LayoutStore.state = state
        }
    }

    suspend fun loadLayout(): DesktopState {
        return withContext(Dispatchers.IO) {
            LayoutStore.state
        }
    }

}
