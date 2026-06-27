package com.adnan.zara.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_settings")
data class UserSettings(
    @PrimaryKey val id: Int = 1,
    val userName: String = "Raven",
    val medicationName: String = "Lexapro",
    val isDarkMode: Boolean = false,
    val waterGoal: Int = 8,
    val waterCurrent: Int = 0,
    val waterReminderEnabled: Boolean = true,
    val medicationReminderEnabled: Boolean = true,
    val lastWaterReset: Long = 0L,
    val medicationCount: Int = 0,
    val lastMedicationReset: Long = 0L
)
