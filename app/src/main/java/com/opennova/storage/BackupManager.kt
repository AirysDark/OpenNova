package com.opennova.storage

import org.json.JSONObject

object BackupManager {

    fun export(): String {

        val json = JSONObject()

        json.put("settings", SettingsStore.settings.iconSize)

        return json.toString()

    }

}
