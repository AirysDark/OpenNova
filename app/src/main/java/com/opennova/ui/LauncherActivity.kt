package com.opennova.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ProcessLifecycleOwner
import com.opennova.core.*
import com.opennova.ui.theme.OpenNovaTheme

class LauncherActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Thread.setDefaultUncaughtExceptionHandler(LauncherCrashHandler)
        LauncherInitializer.initialize(this.applicationContext)
        ProcessLifecycleOwner.get().lifecycle.addObserver(LifecycleManager)

        LauncherLifecycleManager.checkDefaultLauncher(this)

        setContent {
            OpenNovaTheme {
                LauncherRoot()
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (intent.action == Intent.ACTION_MAIN && intent.hasCategory(Intent.CATEGORY_HOME)) {
            LauncherLifecycleManager.handleHomeIntent {
                // Return to desktop logic
            }
        }
    }

    override fun onResume() {
        super.onResume()
        MemoryManager.checkMemory(this)
    }

    override fun onPause() {
        super.onPause()
    }

    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        MemoryManager.trim(level)
    }
}
