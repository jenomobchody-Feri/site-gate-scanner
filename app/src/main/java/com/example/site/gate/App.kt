package com.example.site.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("site-gate-scanner", "engine ready=$ok ($message)") }
    }
}
