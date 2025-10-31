package com.example.optcgtracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "cardList")
data class Cards(
    @SerialName("card_name") val cardName: String,
    @SerialName("set_name") val setName: String?,
    @SerialName("card_text") val cardText: String? = null,
    @SerialName("set_id") val setId: String,
    @SerialName("rarity") val rarity: String? = null,
    @SerialName("card_set_id") val cardSetId: String,
    @SerialName("card_color") val cardColor: String? = null,
    @SerialName("card_type") val cardType: String,
    @SerialName("card_cost") val cardCost: String? = null,
    @SerialName("card_power") val cardPower: String? = null,
    @SerialName("sub_types") val subTypes: String? = null,
    @SerialName("counter_amount") val counterAmount: Int? = null,
    @SerialName("attribute") val attribute: String? = null,
    @PrimaryKey(autoGenerate = false)
    @SerialName("card_image_id") val cardImageId: String,
    @SerialName("inventory_price") val inventoryPrice: Double,
    @SerialName("market_price") val marketPrice: Double,
    @SerialName("life") val life: String? = null,
    @SerialName("date_scraped") val dateScraped: String,
    @SerialName("card_image") val cardImage: String?,
)


