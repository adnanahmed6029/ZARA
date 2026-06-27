package com.adnan.zara.ui.navigation

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Book
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.QueryStats
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.adnan.zara.ui.components.neuShadow
import com.adnan.zara.ui.screens.HomeScreen
import com.adnan.zara.ui.screens.SettingsSheet
import com.adnan.zara.ui.theme.DarkBackground
import com.adnan.zara.ui.theme.Indigo
import com.adnan.zara.ui.theme.IndigoLight
import com.adnan.zara.ui.theme.LightBackground
import com.adnan.zara.ui.theme.LocalZaraColors
import com.adnan.zara.viewmodel.SettingsViewModel

data class NavItem(
    val icon: ImageVector,
    val label: String
)

@Composable
fun AppNavigation(
    isDark: Boolean,
    settingsViewModel: SettingsViewModel = viewModel()
) {
    val colors = LocalZaraColors.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var settingsOpen by remember { mutableStateOf(false) }
    val settingsState by settingsViewModel.uiState.collectAsStateWithLifecycle()

    val navItems = listOf(
        NavItem(Icons.Rounded.Home, "Home"),
        NavItem(Icons.Rounded.Book, "Journal"),
        NavItem(Icons.Rounded.QueryStats, "Stats"),
        NavItem(Icons.Rounded.Settings, "Settings")
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top app bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.headerBackground)
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Glowing dot
                        Box(
                            modifier = Modifier
                                .size(22.dp)
                                .drawBehind {
                                    drawIntoCanvas { canvas ->
                                        val paint = Paint().also { p ->
                                            val fp = p.asFrameworkPaint()
                                            fp.color = Color.Transparent.toArgb()
                                            fp.setShadowLayer(
                                                8.dp.toPx(), 0f, 0f,
                                                (if (isDark) IndigoLight else Indigo)
                                                    .copy(alpha = 0.5f).toArgb()
                                            )
                                        }
                                        canvas.drawCircle(
                                            center = center,
                                            radius = 5.dp.toPx(),
                                            paint = paint
                                        )
                                    }
                                }
                                .clip(RoundedCornerShape(9999.dp))
                                .background(if (isDark) IndigoLight else Indigo)
                        )
                        Box(modifier = Modifier.size(12.dp))
                        Text(
                            text = "Azarath Metrion Zinthos",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isDark) IndigoLight else Indigo
                        )
                    }
                    // Profile avatar
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(9999.dp))
                            .background(
                                if (isDark) colors.accentIndigo.copy(alpha = 0.2f)
                                else colors.accentIndigo.copy(alpha = 0.1f)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = settingsState.editName.take(1).uppercase(),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) IndigoLight else Indigo
                        )
                    }
                }
            }

            // Content area
            Box(modifier = Modifier.weight(1f)) {
                when (selectedTab) {
                    0 -> HomeScreen(isDark = isDark)
                    else -> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(if (isDark) DarkBackground else LightBackground),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Coming soon",
                                color = colors.textSecondary,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }

            // Bottom nav bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .neuShadow(
                        cornerRadius = 0.dp,
                        shadowDark = colors.shadowDark,
                        shadowLight = colors.shadowLight,
                        elevation = 8.dp
                    )
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                    .background(colors.navBarBackground)
                    .height(80.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    navItems.forEachIndexed { index, item ->
                        val isSelected = selectedTab == index
                        val iconColor by animateColorAsState(
                            if (isSelected) colors.navActive else colors.navInactive,
                            label = "nav_color"
                        )

                        Box(
                            modifier = Modifier
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null
                                ) {
                                    if (index == 3) {
                                        settingsOpen = true
                                    } else {
                                        selectedTab = index
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            if (isSelected && index != 3) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(colors.cardBackground)
                                        .drawBehind {
                                            drawIntoCanvas { canvas ->
                                                val paint = Paint().also { p ->
                                                    val fp = p.asFrameworkPaint()
                                                    fp.color = Color.Transparent.toArgb()
                                                    fp.setShadowLayer(
                                                        4.dp.toPx(),
                                                        2.dp.toPx(),
                                                        2.dp.toPx(),
                                                        colors.shadowDark.toArgb()
                                                    )
                                                }
                                                canvas.drawRoundRect(
                                                    0f, 0f, size.width, size.height,
                                                    16.dp.toPx(), 16.dp.toPx(),
                                                    paint
                                                )
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = item.icon,
                                        contentDescription = item.label,
                                        tint = iconColor,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            } else {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.label,
                                    tint = iconColor,
                                    modifier = Modifier
                                        .padding(12.dp)
                                        .size(22.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Settings overlay
        SettingsSheet(
            isVisible = settingsOpen,
            isDark = isDark,
            uiState = settingsState,
            onDismiss = { settingsOpen = false },
            onToggleDarkMode = { settingsViewModel.toggleDarkMode() },
            onToggleWaterReminder = { settingsViewModel.toggleWaterReminder() },
            onToggleMedicationReminder = { settingsViewModel.toggleMedicationReminder() },
            onNameChange = { settingsViewModel.updateName(it) },
            onMedicationChange = { settingsViewModel.updateMedication(it) },
            onSave = { settingsViewModel.saveSettings() }
        )
    }
}
