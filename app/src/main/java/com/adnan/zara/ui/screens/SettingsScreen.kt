package com.adnan.zara.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Medication
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adnan.zara.ui.theme.Indigo
import com.adnan.zara.ui.theme.IndigoLight
import com.adnan.zara.ui.theme.LocalZaraColors
import com.adnan.zara.ui.theme.Violet
import com.adnan.zara.viewmodel.SettingsUiState

@Composable
fun SettingsSheet(
    isVisible: Boolean,
    isDark: Boolean,
    uiState: SettingsUiState,
    onDismiss: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onToggleWaterReminder: () -> Unit,
    onToggleMedicationReminder: () -> Unit,
    onNameChange: (String) -> Unit,
    onMedicationChange: (String) -> Unit,
    onSave: () -> Unit
) {
    val colors = LocalZaraColors.current

    if (isVisible) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.5f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss
                ),
            contentAlignment = Alignment.BottomCenter
        ) {
            AnimatedVisibility(
                visible = isVisible,
                enter = slideInVertically(initialOffsetY = { it }),
                exit = slideOutVertically(targetOffsetY = { it })
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                        .background(colors.settingsCard)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { }
                        )
                        .verticalScroll(rememberScrollState())
                        .padding(bottom = 32.dp)
                ) {
                    // Handle bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp, bottom = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .width(36.dp)
                                .height(4.dp)
                                .clip(RoundedCornerShape(9999.dp))
                                .background(colors.textSecondary.copy(alpha = 0.2f))
                        )
                    }

                    // Header
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Settings,
                                contentDescription = null,
                                tint = if (isDark) IndigoLight else Indigo,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = "Settings",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.textPrimary,
                                letterSpacing = (-0.02).sp
                            )
                        }
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(colors.textSecondary.copy(alpha = 0.1f))
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Close",
                                tint = colors.textSecondary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    // Divider
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .height(1.dp)
                            .background(colors.divider)
                    )

                    Spacer(Modifier.height(20.dp))

                    // Appearance section
                    SectionLabel("Appearance", colors.textSecondary)
                    Spacer(Modifier.height(8.dp))
                    SettingsCard(isDark) {
                        SettingsToggleRow(
                            icon = if (isDark) Icons.Rounded.DarkMode else Icons.Rounded.LightMode,
                            title = "Appearance",
                            subtitle = if (isDark) "Dark mode" else "Light mode",
                            isEnabled = isDark,
                            isDark = isDark,
                            onToggle = onToggleDarkMode
                        )
                    }

                    Spacer(Modifier.height(20.dp))

                    // Notifications section
                    SectionLabel("Notifications", colors.textSecondary)
                    Spacer(Modifier.height(8.dp))
                    SettingsCard(isDark) {
                        SettingsToggleRow(
                            icon = Icons.Rounded.WaterDrop,
                            title = "Water Reminders",
                            subtitle = "Every 1 hour",
                            isEnabled = uiState.waterReminderEnabled,
                            isDark = isDark,
                            onToggle = onToggleWaterReminder
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                                .height(1.dp)
                                .background(colors.divider)
                        )
                        SettingsToggleRow(
                            icon = Icons.Rounded.Medication,
                            title = "Medication Reminders",
                            subtitle = "Every 15 minutes",
                            isEnabled = uiState.medicationReminderEnabled,
                            isDark = isDark,
                            onToggle = onToggleMedicationReminder
                        )
                    }

                    Spacer(Modifier.height(20.dp))

                    // Profile section
                    SectionLabel("Profile", colors.textSecondary)
                    Spacer(Modifier.height(8.dp))
                    SettingsCard(isDark) {
                        SettingsInputRow(
                            icon = Icons.Rounded.Person,
                            label = "Your Name",
                            value = uiState.editName,
                            onValueChange = onNameChange,
                            isDark = isDark,
                            placeholder = "Enter your name"
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                                .height(1.dp)
                                .background(colors.divider)
                        )
                        SettingsInputRow(
                            icon = Icons.Rounded.Medication,
                            label = "Medication Name",
                            value = uiState.editMedication,
                            onValueChange = onMedicationChange,
                            isDark = isDark,
                            placeholder = "Enter medication name",
                            isAccent = true
                        )
                    }

                    Spacer(Modifier.height(24.dp))

                    // Save button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                brush = androidx.compose.ui.graphics.Brush.linearGradient(
                                    colors = listOf(Indigo, Violet)
                                )
                            )
                            .clickable {
                                onSave()
                                onDismiss()
                            }
                            .padding(vertical = 14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Save Changes",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            letterSpacing = 0.01.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionLabel(label: String, color: Color) {
    Text(
        text = label.uppercase(),
        fontSize = 11.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 1.sp,
        color = color.copy(alpha = 0.7f),
        modifier = Modifier.padding(horizontal = 24.dp)
    )
}

@Composable
private fun SettingsCard(isDark: Boolean, content: @Composable () -> Unit) {
    val colors = LocalZaraColors.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(
                if (isDark) colors.inputBackground
                else colors.settingsCard
            )
    ) {
        Column {
            content()
        }
    }
}

@Composable
private fun SettingsToggleRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    isEnabled: Boolean,
    isDark: Boolean,
    onToggle: () -> Unit
) {
    val colors = LocalZaraColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBadge(icon = icon, isDark = isDark)
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = colors.textSecondary,
                modifier = Modifier.padding(top = 1.dp)
            )
        }
        // Toggle switch
        Box(
            modifier = Modifier
                .width(50.dp)
                .height(28.dp)
                .clip(RoundedCornerShape(9999.dp))
                .background(
                    if (isEnabled) {
                        androidx.compose.ui.graphics.Brush.linearGradient(
                            colors = listOf(Indigo, Violet)
                        )
                    } else {
                        androidx.compose.ui.graphics.Brush.linearGradient(
                            colors = listOf(
                                colors.textSecondary.copy(alpha = 0.2f),
                                colors.textSecondary.copy(alpha = 0.2f)
                            )
                        )
                    }
                )
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onToggle
                ),
            contentAlignment = if (isEnabled) Alignment.CenterEnd else Alignment.CenterStart
        ) {
            Box(
                modifier = Modifier
                    .padding(3.dp)
                    .size(22.dp)
                    .clip(CircleShape)
                    .background(if (isEnabled && isDark) IndigoLight.copy(alpha = 0.9f) else Color.White)
            )
        }
    }
}

@Composable
private fun SettingsInputRow(
    icon: ImageVector,
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    isDark: Boolean,
    placeholder: String,
    isAccent: Boolean = false
) {
    val colors = LocalZaraColors.current
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconBadge(icon = icon, isDark = isDark, isAccent = isAccent)
            Spacer(Modifier.width(12.dp))
            Text(
                text = label,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary
            )
        }
        Spacer(Modifier.height(10.dp))
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            textStyle = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = colors.textPrimary
            ),
            cursorBrush = SolidColor(if (isDark) IndigoLight else Indigo),
            singleLine = true,
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (isDark) Color(0xFF0F1828)
                            else Color(0xFFD8DAE6)
                        )
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                ) {
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            fontSize = 14.sp,
                            color = colors.textSecondary.copy(alpha = 0.5f)
                        )
                    }
                    innerTextField()
                }
            }
        )
    }
}

@Composable
private fun IconBadge(
    icon: ImageVector,
    isDark: Boolean,
    isAccent: Boolean = false
) {
    val bgColor = if (isAccent) {
        if (isDark) Violet.copy(alpha = 0.25f) else Violet.copy(alpha = 0.12f)
    } else {
        if (isDark) Indigo.copy(alpha = 0.25f) else Indigo.copy(alpha = 0.12f)
    }
    val iconColor = if (isAccent) Violet else if (isDark) IndigoLight else Indigo

    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(RoundedCornerShape(9.dp))
            .background(bgColor),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(15.dp)
        )
    }
}
