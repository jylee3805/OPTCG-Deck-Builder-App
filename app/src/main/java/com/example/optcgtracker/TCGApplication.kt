package com.example.optcgtracker

import android.app.Application
import com.example.optcgtracker.data.AppContainer
import com.example.optcgtracker.data.DefaultAppContainer

class TCGApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}
