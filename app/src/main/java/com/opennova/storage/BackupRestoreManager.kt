package com.opennova.storage

import android.content.Context
import com.google.gson.Gson
import com.opennova.core.DesktopEngine
import java.io.File

object BackupRestoreManager {
    private val gson = Gson()

    fun exportBackup(context: Context): File {
        val backupModel = LauncherBackupModel(
            version = 1,
            items = DesktopEngine.state.items,
            settings = SettingsStore.settings
        )
        val json = gson.toJson(backupModel)
        val backupFile = File(context.cacheDir, "backup.opennova-backup")
        backupFile.writeText(json)
        return backupFile
    }

    fun restoreBackup(context: Context, backupFile: File) {
        val json = backupFile.readText()
        val backupModel = gson.fromJson(json, LauncherBackupModel::class.java)
        DesktopEngine.state.items.clear()
        DesktopEngine.state.items.addAll(backupModel.items)
        SettingsStore.settings = backupModel.settings
    }
}
