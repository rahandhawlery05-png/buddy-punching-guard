package com.example.site.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("buddy-punching-guard", "engine ready=$ok ($message)") }
    }
}
