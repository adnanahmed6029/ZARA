package com.adnan.zara.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adnan.zara.model.Mantra
import com.adnan.zara.ui.theme.LocalZaraColors

@Composable
fun NeuCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    content: @Composable () -> Unit
) {
    val colors = LocalZaraColors.current
    Box(
        modifier = modifier
            .neuShadow(
                cornerRadius = cornerRadius,
                shadowDark = colors.shadowDark,
                shadowLight = colors.shadowLight
            )
            .clip(RoundedCornerShape(cornerRadius))
            .background(colors.cardBackground)
    ) {
        content()
    }
}

@Composable
fun NeuInsetCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    content: @Composable () -> Unit
) {
    val colors = LocalZaraColors.current
    Box(
        modifier = modifier
            .neuInsetShadow(
                cornerRadius = cornerRadius,
                shadowDark = colors.shadowDark,
                shadowLight = colors.shadowLight
            )
            .clip(RoundedCornerShape(cornerRadius))
            .background(colors.cardBackground)
    ) {
        content()
    }
}

@Composable
fun QuoteCard(quote: String, isDark: Boolean) {
    val colors = LocalZaraColors.current
    NeuCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Quote icon
            Text(
                text = "“",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = if (isDark) colors.accentIndigo else colors.accentViolet,
                lineHeight = 24.sp
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = quote.replace("\"", ""),
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                fontStyle = FontStyle.Italic,
                color = colors.textPrimary,
                textAlign = TextAlign.Center,
                lineHeight = 32.sp
            )
            Spacer(Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .width(48.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(9999.dp))
                    .background(
                        if (isDark) colors.accentIndigo.copy(alpha = 0.3f)
                        else colors.accentViolet.copy(alpha = 0.2f)
                    )
            )
        }
    }
}

@Composable
fun TrackerButton(
    icon: ImageVector,
    title: String,
    subtitle: String,
    iconColor: Color,
    isDark: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalZaraColors.current
    NeuCard(
        modifier = modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
            onClick = onClick
        )
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Icon circle with inset shadow
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .neuInsetShadow(
                        cornerRadius = 9999.dp,
                        shadowDark = colors.shadowDark,
                        shadowLight = colors.shadowLight
                    )
                    .clip(CircleShape)
                    .background(Color.Transparent),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconColor,
                    modifier = Modifier.size(25.dp)
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = subtitle,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = colors.textSecondary
            )
        }
    }
}

@Composable
fun MantraSection(mantras: List<Mantra>, isDark: Boolean) {
    val colors = LocalZaraColors.current
    Column {
        Text(
            text = "ACTIVE MANTRAS",
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (isDark) colors.accentIndigo else colors.textSecondary,
            letterSpacing = 2.4.sp,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
        Spacer(Modifier.height(16.dp))
        NeuInsetCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                mantras.forEachIndexed { index, mantra ->
                    MantraItem(mantra = mantra, isDark = isDark)
                    if (index < mantras.lastIndex) {
                        Spacer(Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun MantraItem(mantra: Mantra, isDark: Boolean) {
    val colors = LocalZaraColors.current
    val itemBg = if (mantra.isCompleted) colors.insetCardBackground else Color.Transparent

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(itemBg)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = if (mantra.isCompleted) Icons.Rounded.CheckCircle
            else Icons.Rounded.RadioButtonUnchecked,
            contentDescription = null,
            tint = if (mantra.isCompleted) colors.accentIndigo
            else colors.textSecondary.copy(alpha = 0.6f),
            modifier = Modifier.size(20.dp)
        )
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = mantra.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary
            )
            Text(
                text = mantra.subtitle,
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                color = colors.textSecondary
            )
        }
        if (!mantra.isCompleted) {
            Icon(
                imageVector = Icons.Rounded.MoreVert,
                contentDescription = "More",
                tint = colors.textSecondary,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

// Neumorphic shadow modifier (raised effect)
fun Modifier.neuShadow(
    cornerRadius: Dp = 24.dp,
    shadowDark: Color,
    shadowLight: Color,
    elevation: Dp = 6.dp,
    spread: Dp = 0.dp
): Modifier = this.drawBehind {
    drawIntoCanvas { canvas ->
        val darkPaint = Paint().also { p ->
            val frameworkPaint = p.asFrameworkPaint()
            frameworkPaint.color = Color.Transparent.toArgb()
            frameworkPaint.setShadowLayer(
                elevation.toPx(),
                elevation.toPx(),
                elevation.toPx(),
                shadowDark.toArgb()
            )
        }
        canvas.drawRoundRect(
            left = spread.toPx(),
            top = spread.toPx(),
            right = size.width - spread.toPx(),
            bottom = size.height - spread.toPx(),
            radiusX = cornerRadius.toPx(),
            radiusY = cornerRadius.toPx(),
            paint = darkPaint
        )

        val lightPaint = Paint().also { p ->
            val frameworkPaint = p.asFrameworkPaint()
            frameworkPaint.color = Color.Transparent.toArgb()
            frameworkPaint.setShadowLayer(
                elevation.toPx(),
                -elevation.toPx(),
                -elevation.toPx(),
                shadowLight.toArgb()
            )
        }
        canvas.drawRoundRect(
            left = spread.toPx(),
            top = spread.toPx(),
            right = size.width - spread.toPx(),
            bottom = size.height - spread.toPx(),
            radiusX = cornerRadius.toPx(),
            radiusY = cornerRadius.toPx(),
            paint = lightPaint
        )
    }
}

// Neumorphic inset shadow modifier (pressed/inset effect)
fun Modifier.neuInsetShadow(
    cornerRadius: Dp = 24.dp,
    shadowDark: Color,
    shadowLight: Color,
    blurRadius: Dp = 4.dp
): Modifier = this.drawBehind {
    drawIntoCanvas { canvas ->
        val darkPaint = Paint().also { p ->
            val frameworkPaint = p.asFrameworkPaint()
            frameworkPaint.color = Color.Transparent.toArgb()
            frameworkPaint.setShadowLayer(
                blurRadius.toPx(),
                blurRadius.toPx(),
                blurRadius.toPx(),
                shadowDark.toArgb()
            )
        }
        canvas.drawRoundRect(
            left = -blurRadius.toPx(),
            top = -blurRadius.toPx(),
            right = size.width + blurRadius.toPx(),
            bottom = size.height + blurRadius.toPx(),
            radiusX = cornerRadius.toPx(),
            radiusY = cornerRadius.toPx(),
            paint = darkPaint
        )

        val lightPaint = Paint().also { p ->
            val frameworkPaint = p.asFrameworkPaint()
            frameworkPaint.color = Color.Transparent.toArgb()
            frameworkPaint.setShadowLayer(
                blurRadius.toPx(),
                -blurRadius.toPx(),
                -blurRadius.toPx(),
                shadowLight.toArgb()
            )
        }
        canvas.drawRoundRect(
            left = -blurRadius.toPx(),
            top = -blurRadius.toPx(),
            right = size.width + blurRadius.toPx(),
            bottom = size.height + blurRadius.toPx(),
            radiusX = cornerRadius.toPx(),
            radiusY = cornerRadius.toPx(),
            paint = lightPaint
        )
    }
}
