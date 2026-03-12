package com.opennova.system

import androidx.compose.ui.graphics.ImageBitmap

object IconCache {

    private const val MAX_CACHE = 200
    private val cache = mutableMapOf<String, ImageBitmap>()
    private val accessOrder = mutableListOf<String>()

    fun get(packageName: String): ImageBitmap? {
        val icon = cache[packageName]
        if (icon != null) {
            // Move to end for LRU-like behavior
            accessOrder.remove(packageName)
            accessOrder.add(packageName)
        }
        return icon
    }

    fun put(packageName: String, icon: ImageBitmap) {
        if (cache.size >= MAX_CACHE) {
            val oldest = accessOrder.removeAt(0)
            cache.remove(oldest)
        }
        cache[packageName] = icon
        accessOrder.remove(packageName)
        accessOrder.add(packageName)
    }

}
