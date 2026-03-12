package com.opennova.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.opennova.system.AppInfo

@Composable
fun DesktopScreen(
    apps: List<AppInfo>
) {
    Box(modifier = Modifier.fillMaxSize()) {
        DesktopPager(apps = apps)
    }
}
