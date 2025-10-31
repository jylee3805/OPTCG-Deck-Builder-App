package com.example.optcgtracker

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.optcgtracker.pages.CardInfo
import com.example.optcgtracker.pages.CardInfoViewModel
import com.example.optcgtracker.pages.DeckCreationViewModel
import com.example.optcgtracker.pages.DecksViewModel
import com.example.optcgtracker.pages.SearchScreenViewModel
import com.example.optcgtracker.pages.TCGCardsViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            val application = (this[APPLICATION_KEY] as TCGApplication)
            val cardsRepository = application.container.cardsRepository
            TCGCardsViewModel(cardsRepository = cardsRepository)
        }

        initializer {
            val application = (this[APPLICATION_KEY] as TCGApplication)
            SearchScreenViewModel(application.container.cardsRepository)
        }

        initializer {
            val application = (this[APPLICATION_KEY] as TCGApplication)
            CardInfoViewModel(application.container.cardsRepository)
        }

        initializer {
            val application = (this[APPLICATION_KEY] as TCGApplication)
            DeckCreationViewModel(application.container.cardsRepository)
        }

        initializer {
            val application = (this[APPLICATION_KEY] as TCGApplication)
            DecksViewModel(application.container.cardsRepository)
        }




    }
}