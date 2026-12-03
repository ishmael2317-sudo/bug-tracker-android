package com.pratt.bugtracker

import android.app.Application
import com.pratt.bugtracker.data.AppContainer

class BugTrackerApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Turn on the toolbox when the app starts!
        AppContainer.init(this)
    }
}