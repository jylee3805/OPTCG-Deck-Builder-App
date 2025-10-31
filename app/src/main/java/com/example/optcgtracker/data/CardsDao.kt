package com.example.optcgtracker.data


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CardsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: Cards)

    @Query("SELECT * FROM cardList WHERE cardImageId = :id")
    suspend fun getCardByID(id: String): Cards

    @Update
    suspend fun update(item: Cards)

    @Delete
    suspend fun delete(item: Cards)

    @Query("SELECT * from cardList ORDER BY cardName ASC")
    fun getAllItems(): Flow<List<Cards>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<Cards>)

    @Query("DELETE FROM cardList")
    suspend fun clearAll()
}