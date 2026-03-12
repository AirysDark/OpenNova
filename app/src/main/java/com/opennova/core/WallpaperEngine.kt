package com.opennova.core

import android.app.WallpaperManager
import android.content.Context
import android.graphics.Bitmap
import android.graphics.drawable.Drawable
import android.os.IBinder

object WallpaperEngine {

    fun getWallpaper(context: Context): Drawable? {
        val wm = WallpaperManager.getInstance(context)
        return try {
            wm.drawable
        } catch (e: Exception) {
            null
        }
    }

    fun setWallpaper(context: Context, bitmap: Bitmap) {
        val wm = WallpaperManager.getInstance(context)
        try {
            wm.setBitmap(bitmap)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun updateWallpaperOffset(context: Context, windowToken: IBinder, offset: Float) {
        val wm = WallpaperManager.getInstance(context)
        try {
            wm.setWallpaperOffsets(windowToken, offset.coerceIn(0f, 1f), 0f)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    @Deprecated("Use float offset version for parallax support", ReplaceWith("updateWallpaperOffset(context, windowToken, pageIndex.toFloat() / (pageCount - 1))"))
    fun updateWallpaperOffset(context: Context, windowToken: IBinder, pageIndex: Int, pageCount: Int) {
        if (pageCount <= 1) return
        val offset = pageIndex.toFloat() / (pageCount - 1).toFloat()
        updateWallpaperOffset(context, windowToken, offset)
    }
}
