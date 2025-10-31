package com.example.optcgtracker.pages

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.optcgtracker.data.Cards
import com.example.optcgtracker.data.Deck
import com.example.optcgtracker.data.DeckCards
import com.example.optcgtracker.data.NetworkCardsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DeckCreationViewModel(
    private val cardsRepository: NetworkCardsRepository,
): ViewModel(){



    var deckTemp by mutableStateOf(Deck())
        private set

    var saved by mutableStateOf(true)
        private set

    fun updateDeckName(name:String){
        deckTemp = deckTemp.copy(name = name)
        saved = false
    }
    fun updateDeckLeader(leader:Cards){
        deckTemp = deckTemp.copy(leader = leader)
        saved = false
    }

     fun uploadDeck(){
        viewModelScope.launch {
            cardsRepository.insertDeck(deckTemp)
        }
    }

    private val _totalPrice = MutableStateFlow(0.0)
    val totalPrice: StateFlow<Double> = _totalPrice

    fun findCardPrice(){
        viewModelScope.launch {
            var sum = 0.0
            sum += deckTemp.leader?.marketPrice?:0.0
            for (entry in deckTemp.cardEntries) {
                val card = cardsRepository.getCardFromID(entry.imgID)
                sum += entry.amount * card.marketPrice
            }
            _totalPrice.value = sum
        }
    }

    fun updateDeckCards(cardCompare:Cards){
        val existingCard = deckTemp.cardEntries.find { it.imgID == cardCompare.cardImageId }

        val updatedList = if (existingCard != null) {
            deckTemp.cardEntries.map { entry ->
                if (entry.imgID == cardCompare.cardImageId) {
                    entry.copy(amount = entry.amount + 1)
                } else {
                    entry
                }
            }
        } else {
            // Add a new entry if none exist
            deckTemp.cardEntries + DeckCards(
                name = cardCompare.cardName,
                id = cardCompare.cardSetId,
                imgID = cardCompare.cardImageId,
                img = cardCompare.cardImage?:"",
                amount = 1
            )
        }
        deckTemp = deckTemp.copy(cardEntries = updatedList)
        saved = false
    }
    fun updateDeck(newDeck:Deck){
        deckTemp = newDeck
        saved = true
    }


    fun updateDeckI(deckId: Int){
        viewModelScope.launch {
            if (deckId != -1){
                deckTemp = cardsRepository.getDeckByID(deckId)
            }else{
                deckTemp = Deck()
            }
            saved = true

        }

    }

    fun deleteCard(cardID: String){
        deckTemp = deckTemp.copy(
            cardEntries = deckTemp.cardEntries.mapNotNull {
                if (it.imgID == cardID) {
                    if (it.amount > 1) {
                        it.copy(amount = it.amount - 1) // decrement
                    } else {
                        null // remove if amount == 1
                    }
                } else {
                    it
                }
            }
        )
        saved = false

    }

    fun deleteDeck(){
        viewModelScope.launch {
            cardsRepository.deleteDeck(deckTemp)


        }
    }

}
