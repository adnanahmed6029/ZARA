package com.adnan.zara.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.adnan.zara.data.local.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return

        CoroutineScope(Dispatchers.IO).launch {
            val db = AppDatabase.getDatabase(context)
            val settings = db.userSettingsDao().getSettings().firstOrNull() ?: return@launch

            if (settings.waterReminderEnabled) {
                NotificationHelper.scheduleWaterReminder(context)
            }
            if (settings.medicationReminderEnabled) {
                NotificationHelper.scheduleMedicationReminder(context)
            }
        }
    }
}
