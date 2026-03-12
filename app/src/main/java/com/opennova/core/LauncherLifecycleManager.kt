package com.opennova.core

import android.content.Context
import android.content.Intent
import android.provider.Settings

object LauncherLifecycleManager {

    fun checkDefaultLauncher(context: Context) {
        if (!LauncherVerifier.isDefaultLauncher(context)) {
            val intent = Intent(Settings.ACTION_HOME_SETTINGS)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            SafeActivityLauncher.launch(context, intent)
        }
    }

    fun handleHomeIntent(onHomePressed: () -> Unit) {
        onHomePressed()
    }
}
