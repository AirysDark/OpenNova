package com.opennova.core

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.ContactsContract
import android.provider.Settings
import com.opennova.system.AppInfo
import com.opennova.system.AppScanner

sealed class SearchResult {
    abstract val label: String
    abstract val icon: Any?
    abstract val intent: Intent

    data class AppResult(
        override val label: String,
        override val icon: Any?,
        override val intent: Intent
    ) : SearchResult()

    data class ContactResult(
        override val label: String,
        override val icon: Any?,
        override val intent: Intent
    ) : SearchResult()

    data class SettingsResult(
        override val label: String,
        override val icon: Any?,
        override val intent: Intent
    ) : SearchResult()
}

object SearchEngine {

    suspend fun search(context: Context, query: String): List<SearchResult> {
        val results = mutableListOf<SearchResult>()
        
        // Apps
        val apps = AppScanner.getInstalledApps(context)
        apps.filter { it.label.contains(query, ignoreCase = true) }.forEach { app ->
            val launchIntent = context.packageManager.getLaunchIntentForPackage(app.packageName)
            if (launchIntent != null) {
                results.add(SearchResult.AppResult(app.label, app.icon, launchIntent))
            }
        }

        // Contacts - Permission required: android.permission.READ_CONTACTS
        // This is only triggered when user types in search.
        results.addAll(searchContacts(context, query))

        // Settings
        results.addAll(searchSettings(context, query))

        return results
    }

    private fun searchContacts(context: Context, query: String): List<SearchResult> {
        val results = mutableListOf<SearchResult>()
        // Verification: Ensure permission is granted before querying
        if (context.checkSelfPermission(android.Manifest.permission.READ_CONTACTS) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            return results
        }

        val uri = ContactsContract.Contacts.CONTENT_URI
        val projection = arrayOf(ContactsContract.Contacts._ID, ContactsContract.Contacts.DISPLAY_NAME)
        val selection = "${ContactsContract.Contacts.DISPLAY_NAME} LIKE ?"
        val selectionArgs = arrayOf("%$query%")

        context.contentResolver.query(uri, projection, selection, selectionArgs, null)?.use { cursor ->
            val nameIndex = cursor.getColumnIndex(ContactsContract.Contacts.DISPLAY_NAME)
            val idIndex = cursor.getColumnIndex(ContactsContract.Contacts._ID)
            while (cursor.moveToNext()) {
                val name = cursor.getString(nameIndex)
                val id = cursor.getString(idIndex)
                val contactUri = Uri.withAppendedPath(uri, id)
                val intent = Intent(Intent.ACTION_VIEW, contactUri)
                results.add(SearchResult.ContactResult(name, null, intent))
            }
        }
        return results
    }

    private fun searchSettings(context: Context, query: String): List<SearchResult> {
        val settingsList = listOf(
            "Wi-Fi" to Settings.ACTION_WIFI_SETTINGS,
            "Bluetooth" to Settings.ACTION_BLUETOOTH_SETTINGS,
            "Display" to Settings.ACTION_DISPLAY_SETTINGS,
            "Battery" to Settings.ACTION_BATTERY_SAVER_SETTINGS,
            "Apps" to Settings.ACTION_APPLICATION_SETTINGS
        )
        return settingsList.filter { it.first.contains(query, ignoreCase = true) }.map {
            SearchResult.SettingsResult(it.first, null, Intent(it.second))
        }
    }

    fun searchWeb(context: Context, query: String) {
        val uri = Uri.parse("https://www.google.com/search?q=$query")
        val intent = Intent(Intent.ACTION_VIEW, uri)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
        SafeActivityLauncher.launch(context, intent)
    }
}
