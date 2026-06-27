package com.adnan.zara

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.adnan.zara.ui.navigation.AppNavigation
import com.adnan.zara.ui.theme.ZaraTheme
import com.adnan.zara.viewmodel.SettingsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingsViewModel: SettingsViewModel = viewModel()
            val settingsState by settingsViewModel.uiState.collectAsStateWithLifecycle()

            ZaraTheme(darkTheme = settingsState.isDarkMode) {
                AppNavigation(
                    isDark = settingsState.isDarkMode,
                    settingsViewModel = settingsViewModel
                )
            }
        }
    }
}
