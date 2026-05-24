package com.lexiora.app.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.math.sin
import kotlin.random.Random

data class ConfettiParticle(
    val x: Float,
    val y: Float,
    val color: Color,
    val size: Float,
    val speedY: Float,
    val speedX: Float,
    val rotation: Float,
    val rotationSpeed: Float
)

@Composable
fun ConfettiEffect(
    trigger: Boolean,
    modifier: Modifier = Modifier
) {
    if (!trigger) return

    val colors = listOf(
        Color(0xFF7C5CFF),
        Color(0xFFFF6B6B),
        Color(0xFF4CAF50),
        Color(0xFFFFD93D),
        Color(0xFF6BCB77),
        Color(0xFF4D96FF)
    )

    val particles = remember {
        List(60) {
            ConfettiParticle(
                x = Random.nextFloat(),
                y = Random.nextFloat() * -1f,
                color = colors[Random.nextInt(colors.size)],
                size = Random.nextFloat() * 8f + 4f,
                speedY = Random.nextFloat() * 3f + 2f,
                speedX = Random.nextFloat() * 2f - 1f,
                rotation = Random.nextFloat() * 360f,
                rotationSpeed = Random.nextFloat() * 8f - 4f
            )
        }
    }

    val progress by rememberInfiniteTransition(label = "confetti").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing)
        ),
        label = "confettiProgress"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        particles.forEach { particle ->
            val currentY = ((particle.y + progress * particle.speedY) % 1.3f) * size.height
            val currentX = (particle.x + sin(progress * 6.28 * particle.speedX).toFloat() * 0.05f) * size.width
            val currentRotation = particle.rotation + progress * particle.rotationSpeed * 360f

            rotate(currentRotation, pivot = Offset(currentX, currentY)) {
                drawRect(
                    color = particle.color,
                    topLeft = Offset(currentX - particle.size / 2, currentY - particle.size / 2),
                    size = Size(particle.size, particle.size * 0.6f)
                )
            }
        }
    }
}
