package com.chotkiy.shop

import android.app.Application

class ChotkiyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        UserManager.init(this)
    }
}