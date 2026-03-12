package com.opennova.storage

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class DesktopEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val packageName: String,
    val label: String,
    val page: Int,
    val x: Float,
    val y: Float
)
