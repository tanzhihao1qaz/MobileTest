package com.example.mobiletest

import android.app.Application
import com.example.mobiletest.common.Global

class App: Application () {
    override fun onCreate() {
        super.onCreate()
        Global.context = this
    }
}