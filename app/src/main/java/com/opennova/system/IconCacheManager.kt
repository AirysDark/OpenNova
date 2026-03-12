package com.opennova.system

import androidx.compose.ui.graphics.ImageBitmap

object IconCacheManager {

    private val cache = mutableMapOf<String, ImageBitmap>()

    fun get(packageName: String): ImageBitmap? {
        return cache[packageName]
    }

    fun put(packageName: String, icon: ImageBitmap) {
        cache[packageName] = icon
    }

    fun clear() {
        cache.clear()
    }
}
