package com.example.optcgtracker.data

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    private val gson = Gson()

    // Single Card
    @TypeConverter
    fun fromCard(card: Cards?): String? {
        return card?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toCard(json: String?): Cards? {
        return json?.let { gson.fromJson(it, Cards::class.java) }
    }

    // List of Cards
    @TypeConverter
    fun fromDeckCardList(cards: List<DeckCards>?): String? {
        return cards?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toDeckCardList(json: String?): List<DeckCards>? {
        return json?.let { gson.fromJson(json, object : TypeToken<List<DeckCards>>() {}.type) }
    }
}