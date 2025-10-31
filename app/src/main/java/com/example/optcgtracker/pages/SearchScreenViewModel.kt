package com.example.optcgtracker.pages

import androidx.lifecycle.ViewModel
import com.example.optcgtracker.data.Cards
import com.example.optcgtracker.data.NetworkCardsRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine


class SearchScreenViewModel (cardsRepository: NetworkCardsRepository) : ViewModel(){
    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
    enum class SortType { NAME, APRICE, DPRICE }

    private val _sortType = MutableStateFlow(SortType.NAME)
    val sortType: StateFlow<SortType> = _sortType
    fun onSortSelected(sort: SortType) {
        _sortType.value = sort
    }

    private val _cardR = MutableStateFlow("")
    val cardR: StateFlow<String> = _cardR

    private val _cardS = MutableStateFlow("")
    val cardS: StateFlow<String> = _cardS

    private val _cardT = MutableStateFlow("")
    val cardT: StateFlow<String> = _cardT

    private val _cardC = MutableStateFlow("")
    val cardC: StateFlow<String> = _cardC

    fun toggleColor(color: String) {
        val currentColors = _cardC.value.split(" ")
            .filter { it.isNotBlank() }
            .toMutableSet()

        if (currentColors.contains(color)) {
            currentColors.remove(color) // deselect
        } else {
            currentColors.add(color)    // select
        }

        // Join back into a space-separated string and update state
        _cardC.value = currentColors.joinToString(" ")
    }

    fun toggleType(type: String) {
        val currentTypes = _cardT.value.split(" ")
            .filter { it.isNotBlank() }
            .toMutableSet()

        if (currentTypes.contains(type)) {
            currentTypes.remove(type) // deselect
        } else {
            currentTypes.add(type)    // select
        }

        // Join back into a space-separated string and update state
        _cardT.value = currentTypes.joinToString(" ")
    }

    fun toggleRarity(rarity: String) {
        val currentRarities = _cardR.value.split(" ")
            .filter { it.isNotBlank() }
            .toMutableSet()

        if (currentRarities.contains(rarity)) {
            currentRarities.remove(rarity) // deselect
        } else {
            currentRarities.add(rarity)    // select
        }

        // Join back into a space-separated string and update state
        _cardR.value = currentRarities.joinToString(" ")
    }

    fun toggleSet(set: String) {
        val currentSets = _cardS.value.split(" ")
            .filter { it.isNotBlank() }
            .toMutableSet()

        if (currentSets.contains(set)) {
            currentSets.remove(set) // deselect
        } else {
            currentSets.add(set)    // select
        }

        // Join back into a space-separated string and update state
        _cardS.value = currentSets.joinToString(" ")
    }

    private val _search = MutableStateFlow("")
    val search: StateFlow<String> = _search.asStateFlow()


    val searchUiState: StateFlow<SearchUiState> =
        cardsRepository.getAllItems().map { SearchUiState(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = SearchUiState()
            )
    fun updateSearchQuery(newQuery: String) {
        _search.value = newQuery
    }
    fun updateSpecifics(pageS:String, cardColor:String = ""){
        _cardT.value = pageS
        _cardC.value = cardColor
    }

    val baseFilterCards = combine(
        searchUiState.map { it.cardList }, // <-- map to Flow<List<Cards>>
        _search,
        _cardT,
        _cardC,
        _sortType
    ) { cards:List<Cards>, query:String, type:String, color:String, sort:SortType ->
        val filtered= cards.filter {card ->
            val checkName = query.isBlank() || card.cardName.contains(query, ignoreCase = true)
            val typeFilters = type.split(" ")
            val typeCheck =  type.isBlank() || typeFilters.any { filter ->
                card.cardType.contains(filter, ignoreCase = true)
            }
            val colorFilters = color.split(" ")
            val colorCheck =  color.isBlank() || colorFilters.any { filter ->
                card.cardColor?.contains(filter, ignoreCase = true)?:false
            }

            checkName && typeCheck && colorCheck
        }
        when (sort) {
            SortType.NAME -> filtered.sortedBy { it.cardName }
            SortType.DPRICE -> filtered.sortedByDescending { it.marketPrice }
            SortType.APRICE -> filtered.sortedBy { it.marketPrice }
        }
    }

    val filteredCards: StateFlow<List<Cards>> = combine(
        baseFilterCards,
        _cardR,
        _cardS
    ) { filtered, rarity, sets ->
        filtered.filter { card ->
            val rarityFilters = rarity.split(" ")
            val rarityCheck =  rarity.isBlank() || rarityFilters.any { filter ->
                card.rarity?.equals(filter, ignoreCase = true)?:false
            }
            val setFilters = sets.split(" ")
            val setCheck =  sets.isBlank() || setFilters.any { filter ->
                card.setId.equals(filter, ignoreCase = true)
            }
            rarityCheck && setCheck
        }
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )
}
data class SearchUiState(val cardList: List<Cards> = listOf())

