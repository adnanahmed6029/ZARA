package com.adnan.zara.viewmodel

import android.app.Application
import android.media.MediaPlayer
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.adnan.zara.R
import com.adnan.zara.data.local.AppDatabase
import com.adnan.zara.data.repository.AppRepository
import com.adnan.zara.model.Mantra
import com.adnan.zara.model.UserSettings
import com.adnan.zara.notification.NotificationHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.ZoneId

data class HomeUiState(
    val settings: UserSettings = UserSettings(),
    val mantras: List<Mantra> = listOf(
        Mantra("Morning Meditation", "Completed at 06:30 AM", isCompleted = true),
        Mantra("Avoid Mirror World", "Ongoing vigilance", isCompleted = false)
    ),
    // ──────────────────────────────────────────────────────────────────────
    // AFFIRMATION QUOTES LIST
    // To add your own quotes, simply append new strings to the list below.
    // Each quote is displayed randomly on the home screen's QuoteCard.
    // ──────────────────────────────────────────────────────────────────────
    val quotes: List<String> = listOf(
        "I control my emotions,\nthey do not control me.",
        "Peace comes from within.\nDo not seek it without.",
        "I am stronger than\nmy darkest thoughts.",
        "Today I choose calm\nover chaos.",
        "My mind is clear,\nmy heart is steady.",
        "I release what I\ncannot change.",
        "Every breath brings me\ncloser to balance.",
        "I am worthy of\npeace and healing."
        // ADD YOUR OWN QUOTES HERE — just add a new line like:
        // "Your custom quote text here."
    ),
    val quote: String = "I control my emotions,\nthey do not control me."
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AppRepository
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    private var mediaPlayer: MediaPlayer? = null

    init {
        val dao = AppDatabase.getDatabase(application).userSettingsDao()
        repository = AppRepository(dao)

        val randomQuote = _uiState.value.quotes.random()
        _uiState.value = _uiState.value.copy(quote = randomQuote)

        viewModelScope.launch {
            repository.settings.collect { settings ->
                val s = settings ?: UserSettings()
                val todayStart = LocalDate.now()
                    .atStartOfDay(ZoneId.systemDefault())
                    .toInstant().toEpochMilli()

                if (s.lastWaterReset < todayStart && s.waterCurrent > 0) {
                    repository.resetWater(System.currentTimeMillis())
                    _uiState.value = _uiState.value.copy(settings = s.copy(waterCurrent = 0))
                } else {
                    _uiState.value = _uiState.value.copy(settings = s)
                }
            }
        }

        viewModelScope.launch {
            val dao2 = AppDatabase.getDatabase(application).userSettingsDao()
            val repo = AppRepository(dao2)
            repo.settings.collect { s ->
                if (s == null) {
                    repo.saveSettings(UserSettings())
                }
            }
        }
    }

    private fun playChime() {
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(getApplication(), R.raw.success_chime)
        mediaPlayer?.setOnCompletionListener { it.release() }
        mediaPlayer?.start()
    }

    fun drinkWater() {
        val current = _uiState.value.settings
        if (current.waterCurrent < current.waterGoal) {
            playChime()
            viewModelScope.launch {
                repository.updateWaterCount(current.waterCurrent + 1)
            }
        }
    }

    fun resetWater() {
        viewModelScope.launch {
            repository.resetWater(System.currentTimeMillis())
        }
    }

    fun takeMedication() {
        val current = _uiState.value.settings
        playChime()
        viewModelScope.launch {
            repository.updateMedicationCount(current.medicationCount + 1)
        }
    }

    fun resetMedication() {
        viewModelScope.launch {
            repository.resetMedication(System.currentTimeMillis())
        }
    }

    fun initReminders() {
        val context = getApplication<Application>()
        val settings = _uiState.value.settings
        if (settings.waterReminderEnabled) {
            NotificationHelper.scheduleWaterReminder(context)
        }
        if (settings.medicationReminderEnabled) {
            NotificationHelper.scheduleMedicationReminder(context)
        }
    }

    override fun onCleared() {
        super.onCleared()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
