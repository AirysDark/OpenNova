package com.opennova.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.opennova.core.PageManager
import com.opennova.core.WallpaperEngine
import com.opennova.system.AppInfo

@Composable
fun DesktopPager(
    apps: List<AppInfo>
) {
    val context = LocalContext.current
    val pagerState = rememberPagerState(
        pageCount = { PageManager.PAGE_COUNT }
    )

    LaunchedEffect(pagerState.currentPage, pagerState.currentPageOffsetFraction) {
        val windowToken = (context as? android.app.Activity)?.window?.decorView?.windowToken
        if (windowToken != null) {
            val totalOffset = (pagerState.currentPage + pagerState.currentPageOffsetFraction) / (PageManager.PAGE_COUNT - 1).coerceAtLeast(1)
            WallpaperEngine.updateWallpaperOffset(
                context,
                windowToken,
                pagerState.currentPage, // Still passing for compatibility if needed, but parallax uses fractional
                PageManager.PAGE_COUNT
            )
            // Assuming updateWallpaperOffset is updated to handle parallax, otherwise we use a specialized call
            val wm = android.app.WallpaperManager.getInstance(context)
            wm.setWallpaperOffsets(windowToken, totalOffset, 0f)
        }
    }

    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize()
    ) { page ->
        DesktopPage(page, apps)
    }
}
