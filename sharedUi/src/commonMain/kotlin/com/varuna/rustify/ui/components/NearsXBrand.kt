package com.varuna.rustify.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varuna.rustify.ui.theme.AccentColor

/** NearsXMusic: doff-black glass pill, glossy animated shimmer sweeping across the wordmark. */
@Composable
fun NearsXTitle(modifier: Modifier = Modifier, fontSize: TextUnit = 27.sp) {
    val sweep by rememberInfiniteTransition(label = "nearsx-shimmer").animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2600, easing = LinearEasing), RepeatMode.Restart),
        label = "nearsx-sweep",
    )
    val accent = AccentColor
    val x = -420f + 840f * sweep
    val wordmark = Brush.linearGradient(
        colors = listOf(Color.White, Color(0xFF9A9AA3), Color.White, accent, Color.White),
        start = Offset(x, 0f), end = Offset(x + 420f, 90f),
    )
    val shape = RoundedCornerShape(20.dp)
    Row(
        modifier = modifier.shadow(18.dp, shape, ambientColor = Color.Black, spotColor = accent.copy(alpha = 0.35f))
            .clip(shape)
            .background(Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.13f), Color.White.copy(alpha = 0.03f), Color.Black.copy(alpha = 0.35f))))
            .border(1.dp, Brush.linearGradient(listOf(Color.White.copy(alpha = 0.45f), Color.White.copy(alpha = 0.08f), accent.copy(alpha = 0.55f))), shape)
            .padding(horizontal = 16.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(9.dp).clip(CircleShape).background(Brush.radialGradient(listOf(Color.White, accent))))
        Spacer(Modifier.width(10.dp))
        Text(
            "NearsXMusic",
            style = TextStyle(brush = wordmark, fontSize = fontSize, fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.6).sp),
            maxLines = 1,
        )
    }
}

/** Frosted doff-black glass surface: translucent gradient fill + hairline glossy edge. */
fun Modifier.nearsGlass(corner: Dp = 24.dp, alpha: Float = 0.10f): Modifier {
    val shape = RoundedCornerShape(corner)
    return this.clip(shape)
        .background(Brush.verticalGradient(listOf(Color.White.copy(alpha = alpha + 0.05f), Color.White.copy(alpha = alpha * 0.35f), Color.Black.copy(alpha = 0.28f))))
        .border(1.dp, Brush.linearGradient(listOf(Color.White.copy(alpha = 0.28f), Color.White.copy(alpha = 0.05f), Color.White.copy(alpha = 0.16f))), shape)
}
