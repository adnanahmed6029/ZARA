package com.adnan.zara.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.adnan.zara.data.local.AppDatabase
import com.adnan.zara.data.repository.AppRepository
import com.adnan.zara.model.UserSettings
import com.adnan.zara.notification.NotificationHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class SettingsUiState(
    val editName: String = "Raven",
    val editMedication: String = "Lexapro",
    val isDarkMode: Boolean = false,
    val waterReminderEnabled: Boolean = true,
    val medicationReminderEnabled: Boolean = true
)

class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AppRepository
    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    private var currentSettings: UserSettings = UserSettings()

    init {
        val dao = AppDatabase.getDatabase(application).userSettingsDao()
        repository = AppRepository(dao)

        viewModelScope.launch {
            repository.settings.collect { settings ->
                val s = settings ?: UserSettings()
                currentSettings = s
                _uiState.value = SettingsUiState(
                    editName = s.userName,
                    editMedication = s.medicationName,
                    isDarkMode = s.isDarkMode,
                    waterReminderEnabled = s.waterReminderEnabled,
                    medicationReminderEnabled = s.medicationReminderEnabled
                )
            }
        }
    }

    fun updateName(name: String) {
        _uiState.value = _uiState.value.copy(editName = name)
    }

    fun updateMedication(medication: String) {
        _uiState.value = _uiState.value.copy(editMedication = medication)
    }

    fun toggleDarkMode() {
        val newValue = !_uiState.value.isDarkMode
        _uiState.value = _uiState.value.copy(isDarkMode = newValue)
        viewModelScope.launch {
            repository.saveSettings(currentSettings.copy(isDarkMode = newValue))
        }
    }

    fun toggleWaterReminder() {
        val newValue = !_uiState.value.waterReminderEnabled
        _uiState.value = _uiState.value.copy(waterReminderEnabled = newValue)
        val context = getApplication<Application>()
        if (newValue) {
            NotificationHelper.scheduleWaterReminder(context)
        } else {
            NotificationHelper.cancelWaterReminder(context)
        }
        viewModelScope.launch {
            repository.saveSettings(currentSettings.copy(waterReminderEnabled = newValue))
        }
    }

    fun toggleMedicationReminder() {
        val newValue = !_uiState.value.medicationReminderEnabled
        _uiState.value = _uiState.value.copy(medicationReminderEnabled = newValue)
        val context = getApplication<Application>()
        if (newValue) {
            NotificationHelper.scheduleMedicationReminder(context)
        } else {
            NotificationHelper.cancelMedicationReminder(context)
        }
        viewModelScope.launch {
            repository.saveSettings(currentSettings.copy(medicationReminderEnabled = newValue))
        }
    }

    fun saveSettings() {
        viewModelScope.launch {
            val name = _uiState.value.editName.trim().ifEmpty { "Raven" }
            val med = _uiState.value.editMedication.trim().ifEmpty { "Medication" }
            repository.saveSettings(
                currentSettings.copy(
                    userName = name,
                    medicationName = med,
                    isDarkMode = _uiState.value.isDarkMode,
                    waterReminderEnabled = _uiState.value.waterReminderEnabled,
                    medicationReminderEnabled = _uiState.value.medicationReminderEnabled
                )
            )
        }
    }
}
