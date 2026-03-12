package com.opennova.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.opennova.system.AsyncAppScanner
import com.opennova.system.AppInfo

@Composable
fun LauncherRoot() {
    val context = LocalContext.current
    var apps by remember { mutableStateOf<List<AppInfo>>(emptyList()) }
    var showDrawer by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        apps = AsyncAppScanner.scan(context)
    }

    if (showSettings) {
        SettingsScreen(onBack = { showSettings = false })
    } else {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                DockPager()
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                DesktopScreen(apps)
                
                // For simplicity in this structure, we could use a gesture to show the drawer
                // but the hierarchy requires it to be present.
                if (showDrawer) {
                    AppDrawerScreen(
                        apps = apps,
                        onClose = { showDrawer = false }
                    )
                }
            }
        }
    }
}
