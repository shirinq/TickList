package com.example.todo

import android.app.Application
import com.example.todo.di.AppContainer

class TodoApplication: Application() {

    lateinit var appContainer: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()

        appContainer = AppContainer(applicationContext)
    }
}