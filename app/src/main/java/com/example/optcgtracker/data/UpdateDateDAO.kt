package com.example.optcgtracker.data


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface UpdateDateDAO {
    @Query("SELECT * FROM updateDate WHERE ID = 0 LIMIT 1")
    suspend fun getLastUpdated(): UpdateDate

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun update(updateDate: UpdateDate)
}