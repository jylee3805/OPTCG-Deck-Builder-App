package com.example.optcgtracker.data

import android.content.Context
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface AppContainer {
    val cardsRepository: NetworkCardsRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {

    private val BASE_URL =
        "https://optcgapi.com/"


    private val retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(BASE_URL)
        .build()

    private val retrofitService : TCGApiService by lazy {
        retrofit.create(TCGApiService::class.java)
    }

    override val cardsRepository: NetworkCardsRepository by lazy {
        NetworkCardsRepository(retrofitService,TCGDatabase.getDatabase(context).cardsDao(),TCGDatabase.getDatabase(context).updateDateDao(), TCGDatabase.getDatabase(context).decksDao())
    }



}