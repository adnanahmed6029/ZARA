package com.adnan.zara.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.adnan.zara.model.UserSettings
import kotlinx.coroutines.flow.Flow

@Dao
interface UserSettingsDao {
    @Query("SELECT * FROM user_settings WHERE id = 1")
    fun getSettings(): Flow<UserSettings?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(settings: UserSettings)

    @Query("UPDATE user_settings SET waterCurrent = :count WHERE id = 1")
    suspend fun updateWaterCount(count: Int)

    @Query("UPDATE user_settings SET waterCurrent = 0, lastWaterReset = :timestamp WHERE id = 1")
    suspend fun resetWater(timestamp: Long)

    @Query("UPDATE user_settings SET medicationCount = :count WHERE id = 1")
    suspend fun updateMedicationCount(count: Int)

    @Query("UPDATE user_settings SET medicationCount = 0, lastMedicationReset = :timestamp WHERE id = 1")
    suspend fun resetMedication(timestamp: Long)
}
