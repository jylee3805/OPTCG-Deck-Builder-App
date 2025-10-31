package com.example.optcgtracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "deckList")
data class Deck (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    var name: String? = null,
    val leader: Cards? = null,
    val cardEntries: List<DeckCards> = emptyList()
)

data class DeckCards (
    val name: String,
    val id: String,
    val imgID: String,
    val img:String,
    val amount: Int,
)