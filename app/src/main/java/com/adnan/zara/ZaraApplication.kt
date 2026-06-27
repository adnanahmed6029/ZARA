package com.adnan.zara

import android.app.Application
import com.adnan.zara.notification.NotificationHelper

class ZaraApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        NotificationHelper.createChannels(this)
    }
}
