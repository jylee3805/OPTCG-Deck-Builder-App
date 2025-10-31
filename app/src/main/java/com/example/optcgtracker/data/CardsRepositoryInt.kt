package com.example.optcgtracker.data

import kotlinx.coroutines.flow.Flow

/**
 * Repository that provides insert, update, delete, and retrieve of [Item] from a given data source.
 */
interface CardsRepositoryInt {
    /**
     * Retrieve all the items from the the given data source.
     */
    fun getAllItems(): Flow<List<Cards>>

    suspend fun getCardFromID(id:String):Cards

    /**
     * Insert item in the data source
     */
    suspend fun insertItem(item: Cards)

    /**
     * Delete item from the data source
     */
    suspend fun deleteItem(item: Cards)

    /**
     * Update item in the data source
     */
    suspend fun updateItem(item: Cards)

    suspend fun getDate():UpdateDate

    suspend fun updateDate(date: UpdateDate)

    suspend fun insertDeck(item: Deck)

    suspend fun deleteDeck(item:Deck)

    suspend fun getDeckByID(Id: Int): Deck

    fun getAllDecks(): Flow<List<Deck>>
}