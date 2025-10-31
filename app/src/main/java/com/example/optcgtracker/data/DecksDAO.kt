package com.example.optcgtracker.data
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DecksDAO {
     @Insert(onConflict = OnConflictStrategy.REPLACE)
     suspend fun insertDeck(item: Deck)

     @Delete
     suspend fun delete(item:Deck)

    @Query("SELECT * FROM deckList WHERE id = :Id")
    suspend fun getDeckByID(Id: Int): Deck

    @Query("SELECT * from deckList ORDER BY id ASC")
    fun getAllDecks(): Flow<List<Deck>>


}