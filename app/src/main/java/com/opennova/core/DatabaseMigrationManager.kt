package com.opennova.core

import android.util.Log

object DatabaseMigrationManager {

    const val CURRENT_VERSION = 1

    fun migrate(oldVersion: Int) {
        if (oldVersion < CURRENT_VERSION) {
            Log.i("DatabaseMigration", "Migrating launcher database from $oldVersion to $CURRENT_VERSION")
        }
    }

}
