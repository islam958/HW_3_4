package com.example.myapplication

import SharedPreference
import android.app.Application

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        val sharedPreferences = SharedPreference()
        sharedPreferences.init(this)
    }
}