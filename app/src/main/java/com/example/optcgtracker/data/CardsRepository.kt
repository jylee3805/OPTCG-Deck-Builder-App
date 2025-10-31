package com.example.optcgtracker.data

import kotlinx.coroutines.flow.Flow

interface CardsRepository {
    suspend fun getSet01(): List<Cards>
    suspend fun getSet02(): List<Cards>
    suspend fun getSet03(): List<Cards>
    suspend fun getSet04(): List<Cards>
    suspend fun getSet05(): List<Cards>
    suspend fun getSet06(): List<Cards>
    suspend fun getSet07(): List<Cards>
    suspend fun getSetE01(): List<Cards>
    suspend fun getSet08(): List<Cards>
    suspend fun getSet09(): List<Cards>
    suspend fun getSet10(): List<Cards>
    suspend fun getSet11(): List<Cards>
    suspend fun getSetE02(): List<Cards>
    suspend fun getSet12(): List<Cards>
    suspend fun getSetPRB01(): List<Cards>
}

class NetworkCardsRepository(
    private val tcgApiService: TCGApiService,
    private val cardsDao: CardsDao,
    private val dateDao: UpdateDateDAO,
    private val deckDao: DecksDAO
): CardsRepository, CardsRepositoryInt {
    override suspend fun getSet01(): List<Cards> = tcgApiService.getSet01()
    override suspend fun getSet02(): List<Cards> = tcgApiService.getSet02()
    override suspend fun getSet03(): List<Cards> = tcgApiService.getSet03()
    override suspend fun getSet04(): List<Cards> = tcgApiService.getSet04()
    override suspend fun getSet05(): List<Cards> = tcgApiService.getSet05()
    override suspend fun getSet06(): List<Cards> = tcgApiService.getSet06()
    override suspend fun getSet07(): List<Cards> = tcgApiService.getSet07()
    override suspend fun getSetE01(): List<Cards> = tcgApiService.getSetE01()
    override suspend fun getSet08(): List<Cards> = tcgApiService.getSet08()
    override suspend fun getSet09(): List<Cards> = tcgApiService.getSet09()
    override suspend fun getSet10(): List<Cards> = tcgApiService.getSet10()
    override suspend fun getSet11(): List<Cards> = tcgApiService.getSet11()
    override suspend fun getSetE02(): List<Cards> = tcgApiService.getSetE02()
    override suspend fun getSet12(): List<Cards> = tcgApiService.getSet12()
    override suspend fun getSetPRB01(): List<Cards> = tcgApiService.getSetPRB01()

    override suspend fun getDate(): UpdateDate = dateDao.getLastUpdated()

    override suspend fun updateDate(date: UpdateDate) = dateDao.update(date)

    override fun getAllItems(): Flow<List<Cards>> = cardsDao.getAllItems()

    override suspend fun insertItem(item: Cards) = cardsDao.insert(item)

    override suspend fun getCardFromID(id: String): Cards = cardsDao.getCardByID(id)

    /**
     * Delete item from the data source
     */
    override suspend fun deleteItem(item: Cards) = cardsDao.delete(item)

    /**
     * Update item in the data source
     */
    override suspend fun updateItem(item: Cards) = cardsDao.update(item)

    suspend fun insertAll(items:List<Cards>)= cardsDao.insertAll(items)

    suspend fun clearAll() = cardsDao.clearAll()

    override suspend fun insertDeck(item: Deck) = deckDao.insertDeck(item)

    override suspend fun deleteDeck(item: Deck) = deckDao.delete(item)

    override suspend fun getDeckByID(Id: Int): Deck = deckDao.getDeckByID(Id)

    override fun getAllDecks(): Flow<List<Deck>> = deckDao.getAllDecks()


}