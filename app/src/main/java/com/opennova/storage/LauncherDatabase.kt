package com.opennova.storage

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [DesktopEntity::class],
    version = 1
)
abstract class LauncherDatabase : RoomDatabase() {

    abstract fun desktopDao(): DesktopDao

    companion object {
        @Volatile
        private var INSTANCE: LauncherDatabase? = null

        fun get(context: Context): LauncherDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    LauncherDatabase::class.java,
                    "launcher_db"
                ).build().also {
                    INSTANCE = it
                }
            }
        }
    }
}
