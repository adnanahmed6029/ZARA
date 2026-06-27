package com.adnan.zara.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.adnan.zara.data.local.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val type = intent.getStringExtra("type") ?: return

        when (type) {
            "water" -> NotificationHelper.showWaterNotification(context)
            "medication" -> {
                CoroutineScope(Dispatchers.IO).launch {
                    val db = AppDatabase.getDatabase(context)
                    val settings = db.userSettingsDao().getSettings().firstOrNull()
                    val medName = settings?.medicationName ?: "medication"
                    NotificationHelper.showMedicationNotification(context, medName)
                }
            }
        }
    }
}
