package com.dragony.sutakibi

import android.app.Application
import com.dragony.sutakibi.alarm.SuNotifier
import com.dragony.sutakibi.alarm.SuReminders
import com.dragony.sutakibi.data.AppPrefs

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        AppPrefs.applyNightMode(this)
        AppPrefs.applyLanguage(this)
        SuNotifier.createChannel(this)
        SuReminders.schedule(this)
    }
}
