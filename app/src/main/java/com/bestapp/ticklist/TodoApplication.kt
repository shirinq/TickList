package com.bestapp.ticklist

import android.app.Application
import com.bestapp.ticklist.di.AppContainer

class TodoApplication: Application() {

    lateinit var appContainer: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()

        appContainer = AppContainer(applicationContext)
    }
}