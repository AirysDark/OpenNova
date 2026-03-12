package com.opennova.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.opennova.core.BadgeEngine
import com.opennova.core.SafeActivityLauncher
import com.opennova.system.AppInfo
import com.opennova.system.ShortcutManagerBridge
import android.content.pm.LauncherApps
import android.os.Process

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun IconView(
    app: AppInfo,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val badgeCount = BadgeEngine.getBadge(app.packageName)
    var showMenu by remember { mutableStateOf(false) }
    val shortcuts = remember { ShortcutManagerBridge.getShortcuts(context, app.packageName) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .combinedClickable(
                onClick = {
                    val intent = context.packageManager.getLaunchIntentForPackage(app.packageName)
                    if (intent != null) {
                        SafeActivityLauncher.launch(context, intent)
                    }
                },
                onLongClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    if (shortcuts.isNotEmpty()) {
                        showMenu = true
                    }
                }
            )
            .padding(4.dp)
    ) {
        Box {
            Image(
                bitmap = app.icon,
                contentDescription = app.label,
                modifier = Modifier.size(56.dp)
            )

            if (badgeCount > 0) {
                Box(
                    modifier = Modifier.align(Alignment.TopEnd)
                ) {
                    BadgeView(count = badgeCount)
                }
            }

            DropdownMenu(
                expanded = showMenu,
                onDismissRequest = { showMenu = false }
            ) {
                shortcuts.forEach { shortcut ->
                    DropdownMenuItem(
                        text = { Text(shortcut.shortLabel?.toString() ?: "Shortcut") },
                        onClick = {
                            val launcherApps = context.getSystemService(android.content.Context.LAUNCHER_APPS_SERVICE) as LauncherApps
                            launcherApps.startShortcut(app.packageName, shortcut.id, null, null, Process.myUserHandle())
                            showMenu = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = app.label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
