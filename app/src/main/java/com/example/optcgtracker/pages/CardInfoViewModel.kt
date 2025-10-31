package com.example.optcgtracker.pages


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.optcgtracker.data.Cards
import com.example.optcgtracker.data.NetworkCardsRepository
import kotlinx.coroutines.launch

class CardInfoViewModel constructor(
    private val repository: NetworkCardsRepository,
):ViewModel(){



    var cardI by mutableStateOf(Cards("","","","","","","","","","","",0,"","",0.0,0.0,"","",""))
        private set

    fun updateCardI(cardId: String){
        viewModelScope.launch {
            cardI = repository.getCardFromID(cardId)
        }

    }

}