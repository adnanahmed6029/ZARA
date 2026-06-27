package com.adnan.zara.notification

import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.adnan.zara.MainActivity
import com.adnan.zara.R

object NotificationHelper {

    const val CHANNEL_WATER = "water_reminders"
    const val CHANNEL_MEDICATION = "medication_reminders"
    const val WATER_NOTIFICATION_ID = 1001
    const val MEDICATION_NOTIFICATION_ID = 1002
    const val WATER_REQUEST_CODE = 2001
    const val MEDICATION_REQUEST_CODE = 2002
    private const val WATER_INTERVAL_MS = 60 * 60 * 1000L       // 1 hour
    private const val MEDICATION_INTERVAL_MS = 15 * 60 * 1000L   // 15 minutes

    fun createChannels(context: Context) {
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val waterChannel = NotificationChannel(
            CHANNEL_WATER,
            "Water Reminders",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Reminds you to drink water"
            enableVibration(true)
        }

        val medChannel = NotificationChannel(
            CHANNEL_MEDICATION,
            "Medication Reminders",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Reminds you to take your medication"
            enableVibration(true)
        }

        notificationManager.createNotificationChannel(waterChannel)
        notificationManager.createNotificationChannel(medChannel)
    }

    fun showWaterNotification(context: Context) {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(
            context, 0, intent, PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_WATER)
            .setSmallIcon(R.drawable.ic_water_drop)
            .setContentTitle("Time to Hydrate 💧")
            .setContentText("Stay centered — drink a glass of water.")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        val manager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(WATER_NOTIFICATION_ID, notification)
    }

    fun showMedicationNotification(context: Context, medicationName: String) {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(
            context, 1, intent, PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_MEDICATION)
            .setSmallIcon(R.drawable.ic_medication)
            .setContentTitle("Medication Reminder 💊")
            .setContentText("Time to take your $medicationName.")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        val manager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(MEDICATION_NOTIFICATION_ID, notification)
    }

    fun scheduleWaterReminder(context: Context) {
        scheduleRepeating(context, WATER_REQUEST_CODE, "water", WATER_INTERVAL_MS)
    }

    fun scheduleMedicationReminder(context: Context) {
        scheduleRepeating(context, MEDICATION_REQUEST_CODE, "medication", MEDICATION_INTERVAL_MS)
    }

    fun cancelWaterReminder(context: Context) {
        cancelAlarm(context, WATER_REQUEST_CODE, "water")
    }

    fun cancelMedicationReminder(context: Context) {
        cancelAlarm(context, MEDICATION_REQUEST_CODE, "medication")
    }

    private fun scheduleRepeating(
        context: Context,
        requestCode: Int,
        type: String,
        intervalMs: Long
    ) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra("type", type)
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context, requestCode, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        alarmManager.setRepeating(
            AlarmManager.RTC_WAKEUP,
            System.currentTimeMillis() + intervalMs,
            intervalMs,
            pendingIntent
        )
    }

    private fun cancelAlarm(context: Context, requestCode: Int, type: String) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra("type", type)
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context, requestCode, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
    }
}
