package com.example.pratham_chikitse

import android.app.Application
import com.example.pratham_chikitse.utils.TtsManager

class PrathamApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        TtsManager.initialize(this)
    }
}
