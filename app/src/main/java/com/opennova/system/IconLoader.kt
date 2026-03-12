package com.opennova.system

import androidx.compose.ui.graphics.ImageBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object IconLoader {

    suspend fun load(
        packageName: String,
        loader: () -> ImageBitmap
    ): ImageBitmap {

        val cached = IconCacheManager.get(packageName)
        if (cached != null) {
            return cached
        }

        val icon = withContext(Dispatchers.IO) {
            loader()
        }

        IconCacheManager.put(packageName, icon)
        return icon
    }
}
