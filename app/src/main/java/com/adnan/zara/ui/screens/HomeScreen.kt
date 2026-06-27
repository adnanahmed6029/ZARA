package com.adnan.zara.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LocalDrink
import androidx.compose.material.icons.rounded.Medication
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.adnan.zara.ui.components.MantraSection
import com.adnan.zara.ui.components.QuoteCard
import com.adnan.zara.ui.components.TrackerButton
import com.adnan.zara.ui.theme.Indigo
import com.adnan.zara.ui.theme.IndigoLight
import com.adnan.zara.ui.theme.LocalZaraColors
import com.adnan.zara.ui.theme.Violet
import com.adnan.zara.ui.theme.VioletLight
import com.adnan.zara.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    isDark: Boolean,
    viewModel: HomeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val colors = LocalZaraColors.current
    val scrollState = rememberScrollState()

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) viewModel.initReminders()
    }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            viewModel.initReminders()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme_background(isDark))
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp)
            .padding(top = 96.dp, bottom = 112.dp)
    ) {
        // Welcome section
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Column {
                Text(
                    text = "Greetings, ${uiState.settings.userName}.",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = colors.textSecondary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Stay centered.",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary,
                    letterSpacing = (-0.6).sp
                )
            }
            // Avatar placeholder
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(
                        if (isDark) colors.accentIndigo.copy(alpha = 0.2f)
                        else colors.accentViolet.copy(alpha = 0.15f)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = uiState.settings.userName.take(1).uppercase(),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isDark) colors.accentIndigo else colors.accentViolet
                )
            }
        }

        Spacer(Modifier.height(40.dp))

        // Quote card
        QuoteCard(
            quote = uiState.quote,
            isDark = isDark
        )

        Spacer(Modifier.height(40.dp))

        // Tracker buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            TrackerButton(
                icon = Icons.Rounded.LocalDrink,
                title = "Hydrate",
                subtitle = "${uiState.settings.waterCurrent}/${uiState.settings.waterGoal} cups",
                iconColor = if (isDark) IndigoLight else Indigo,
                isDark = isDark,
                onClick = { viewModel.drinkWater() },
                modifier = Modifier.weight(1f)
            )
            TrackerButton(
                icon = Icons.Rounded.Medication,
                title = uiState.settings.medicationName,
                subtitle = "Every 15 min",
                iconColor = if (isDark) VioletLight else Violet,
                isDark = isDark,
                onClick = { },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(40.dp))

        // Mantras section
        MantraSection(
            mantras = uiState.mantras,
            isDark = isDark
        )
    }
}

@Composable
private fun MaterialTheme_background(isDark: Boolean) =
    if (isDark) com.adnan.zara.ui.theme.DarkBackground
    else com.adnan.zara.ui.theme.LightBackground
