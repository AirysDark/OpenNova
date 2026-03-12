package com.opennova.system

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.compose.ui.graphics.asImageBitmap
import android.graphics.drawable.BitmapDrawable
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.Drawable
import com.opennova.storage.HiddenAppsStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object AppScanner {

    suspend fun getInstalledApps(context: Context): List<AppInfo> = withContext(Dispatchers.IO) {
        val pm = context.packageManager
        val intent = Intent(Intent.ACTION_MAIN, null).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        val resolveInfos = pm.queryIntentActivities(intent, 0)

        resolveInfos.mapNotNull { resolveInfo ->
            val packageName = resolveInfo.activityInfo.packageName
            
            if (HiddenAppsStore.isHidden(packageName)) {
                return@mapNotNull null
            }

            val label = resolveInfo.loadLabel(pm).toString()
            
            val cachedIcon = IconCacheManager.get(packageName)
            val icon = if (cachedIcon != null) {
                cachedIcon
            } else {
                val iconDrawable = resolveInfo.loadIcon(pm)
                val bitmap = drawableToBitmap(iconDrawable)
                val imageBitmap = bitmap.asImageBitmap()
                IconCacheManager.put(packageName, imageBitmap)
                imageBitmap
            }

            AppInfo(
                label,
                packageName,
                icon
            )
        }.sortedBy { it.label }
    }

    private fun drawableToBitmap(drawable: Drawable): Bitmap {
        if (drawable is BitmapDrawable) {
            return drawable.bitmap
        }

        val bitmap = Bitmap.createBitmap(
            drawable.intrinsicWidth.coerceAtLeast(1),
            drawable.intrinsicHeight.coerceAtLeast(1),
            Bitmap.Config.ARGB_8888
        )
        val canvas = Canvas(bitmap)
        drawable.setBounds(0, 0, canvas.width, canvas.height)
        drawable.draw(canvas)
        return bitmap
    }
}
