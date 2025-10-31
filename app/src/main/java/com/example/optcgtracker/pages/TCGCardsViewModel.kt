package com.example.optcgtracker.pages

import android.util.Log

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import java.io.IOException
import com.example.optcgtracker.data.NetworkCardsRepository
import com.example.optcgtracker.data.UpdateDate



class TCGCardsViewModel(private val cardsRepository: NetworkCardsRepository) : ViewModel() {


    init {
        fetchandsave()
    }

    private fun fetchandsave(){
        viewModelScope.launch {
            try {
                if (has24HoursPassed()){
                    Log.d("SyncCheck", "⚠️ More than 25 hours have passed since last update.")
                    val Result1 = cardsRepository.getSet01()
                    cardsRepository.insertAll(Result1)
                    Log.d("SyncCheck", "⚠️ Update 1")
                    val Result2 = cardsRepository.getSet02()
                    cardsRepository.insertAll(Result2)
                    Log.d("SyncCheck", "⚠️ Update 2")
                    val Result3 = cardsRepository.getSet03()
                    cardsRepository.insertAll(Result3)
                    Log.d("SyncCheck", "⚠️ Update 3")
                    val Result4 = cardsRepository.getSet04()
                    cardsRepository.insertAll(Result4)
                    Log.d("SyncCheck", "⚠️ Update 4")
                    val Result5 = cardsRepository.getSet05()
                    cardsRepository.insertAll(Result5)
                    Log.d("SyncCheck", "⚠️ Update 5")
                    val Result6 = cardsRepository.getSet06()
                    cardsRepository.insertAll(Result6)
                    Log.d("SyncCheck", "⚠️ Update 6")
                    val Result7 = cardsRepository.getSet07()
                    cardsRepository.insertAll(Result7)
                    Log.d("SyncCheck", "⚠️ Update 7")
                    val ResultE1 = cardsRepository.getSetE01()
                    cardsRepository.insertAll(ResultE1)
                    Log.d("SyncCheck", "⚠️ Update 8")
                    val Result8 = cardsRepository.getSet08()
                    cardsRepository.insertAll(Result8)
                    Log.d("SyncCheck", "⚠️ Update 9")
                    val Result9 = cardsRepository.getSet09()
                    cardsRepository.insertAll(Result9)
                    Log.d("SyncCheck", "⚠️ Update 10")
                    val Result10 = cardsRepository.getSet10()
                    cardsRepository.insertAll(Result10)
                    Log.d("SyncCheck", "⚠️ Update 11")
                    val Result11 = cardsRepository.getSet11()
                    cardsRepository.insertAll(Result11)
                    Log.d("SyncCheck", "⚠️ Update 12")
                    val ResultE2 = cardsRepository.getSetE02()
                    cardsRepository.insertAll(ResultE2)
                    Log.d("SyncCheck", "⚠️ Update 13")
                    val Result12 = cardsRepository.getSet12()
                    cardsRepository.insertAll(Result12)
                    Log.d("SyncCheck", "⚠️ Update 14")
                    val ResultP1 = cardsRepository.getSetPRB01()
                  //  Log.d("SyncCheck", "⚠️ Update 15" + ResultP1)
                   // cardsRepository.insertAll(ResultP1)
                    cardsRepository.updateDate(UpdateDate(lastUpdated = System.currentTimeMillis()))
                    Log.d("SyncCheck", "⚠️ All cards updated.")
                }else{
                    val ResultP1 = cardsRepository.getSetPRB01()
                    Log.d("SyncCheck", ResultP1.first().cardName)
                }


            } catch (e: IOException) {
                Log.d("SyncCheck", "⚠️ Error attrieving cards")
            }
        }
    }

    suspend fun has24HoursPassed(): Boolean {
        val metadata = cardsRepository.getDate()
        if (metadata==null){
            cardsRepository.updateDate(UpdateDate(lastUpdated = 0))
            return true
        }
        val lastUpdated = metadata.lastUpdated
        val now = System.currentTimeMillis()

        val elapsed = now - lastUpdated
        val twentyFourHours = 24 * 60 * 60 * 1000 // millis in 24h

        return elapsed >= twentyFourHours
    }

}

