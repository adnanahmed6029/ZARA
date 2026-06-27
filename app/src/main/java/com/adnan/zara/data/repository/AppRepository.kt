package com.adnan.zara.data.repository

import com.adnan.zara.data.local.UserSettingsDao
import com.adnan.zara.model.UserSettings
import kotlinx.coroutines.flow.Flow

class AppRepository(private val settingsDao: UserSettingsDao) {

    val settings: Flow<UserSettings?> = settingsDao.getSettings()

    suspend fun saveSettings(settings: UserSettings) {
        settingsDao.upsert(settings)
    }

    suspend fun updateWaterCount(count: Int) {
        settingsDao.updateWaterCount(count)
    }

    suspend fun resetWater(timestamp: Long) {
        settingsDao.resetWater(timestamp)
    }

    suspend fun updateMedicationCount(count: Int) {
        settingsDao.updateMedicationCount(count)
    }

    suspend fun resetMedication(timestamp: Long) {
        settingsDao.resetMedication(timestamp)
    }
}
