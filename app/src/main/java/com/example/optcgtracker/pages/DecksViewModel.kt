package com.example.optcgtracker.pages

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.optcgtracker.data.Deck
import com.example.optcgtracker.data.NetworkCardsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DecksViewModel(
    private val cardsRepository: NetworkCardsRepository,
) :ViewModel(){
    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }


     fun findCardPrice(deckTemp:Deck, onResult: (Double) -> Unit){
         viewModelScope.launch {
             var sum = 0.0
             sum += deckTemp.leader?.marketPrice?:0.0
             for (entry in deckTemp.cardEntries) {
                 val card = cardsRepository.getCardFromID(entry.imgID)
                 sum += entry.amount * card.marketPrice
             }
             onResult(sum)

         }
    }

    val deckUiState: StateFlow<DeckUiState> =
        cardsRepository.getAllDecks().map { DeckUiState(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = DeckUiState()
            )



}

data class DeckUiState(val deckList: List<Deck> = listOf())