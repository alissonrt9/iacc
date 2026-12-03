package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.IndigoSecondary
import com.example.ui.theme.MasteryGreen
import com.example.ui.theme.ReviewAmber
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class ConfettiParticle(
    val angle: Float,
    val speed: Float,
    val radius: Float,
    val color: Color,
    val startXFraction: Float
)

@Composable
fun CelebrationParticlesOverlay(
    triggerCount: Int,
    modifier: Modifier = Modifier
) {
    if (triggerCount <= 0) return

    val progress = remember(triggerCount) { Animatable(0f) }
    val particles = remember(triggerCount) {
        val palette = listOf(MasteryGreen, EmeraldPrimary, ReviewAmber, IndigoSecondary)
        List(36) { index ->
            ConfettiParticle(
                angle = Random.nextFloat() * 360f,
                speed = 240f + Random.nextFloat() * 420f,
                radius = 5f + Random.nextFloat() * 6f,
                color = palette[index % palette.size],
                startXFraction = 0.2f + Random.nextFloat() * 0.6f
            )
        }
    }

    LaunchedEffect(triggerCount) {
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1200, easing = LinearEasing)
        )
    }

    val p = progress.value
    if (p < 1f) {
        Canvas(modifier = modifier.fillMaxSize()) {
            val originY = size.height * 0.25f
            val alpha = (1f - p).coerceIn(0f, 1f)
            particles.forEach { pt ->
                val rad = Math.toRadians(pt.angle.toDouble())
                val dx = (cos(rad) * pt.speed * p).toFloat()
                val dy = (sin(rad) * pt.speed * p + 380f * p * p).toFloat()
                drawCircle(
                    color = pt.color.copy(alpha = alpha),
                    radius = pt.radius * (1f - 0.35f * p),
                    center = Offset(size.width * pt.startXFraction + dx, originY + dy)
                )
            }
        }
    }
}
