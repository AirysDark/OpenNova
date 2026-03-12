package com.opennova.storage

import androidx.room.*

@Dao
interface DesktopDao {

    @Query("SELECT * FROM DesktopEntity")
    suspend fun getAll(): List<DesktopEntity>

    @Insert
    suspend fun insert(entity: DesktopEntity)

    @Update
    suspend fun update(entity: DesktopEntity)

    @Delete
    suspend fun delete(entity: DesktopEntity)

}
