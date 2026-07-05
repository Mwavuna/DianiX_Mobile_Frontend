package com.networkX.dianix.core.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import com.networkX.dianix.core.utils.states.FloatingParticle
import kotlin.random.Random

@Composable
fun FloatingParticlesBackground(
    modifier: Modifier = Modifier,
    particleCount: Int = 20
) {

    val particleColor= MaterialTheme.colorScheme.primary



    val particles = remember {
        List(particleCount) {
            FloatingParticle(
                x = Random.nextFloat(),
                y = Random.nextFloat(),
                radius =Random.nextFloat() * 4f + 2f,
                speed = Random.nextFloat() * 0.002f + 0.0005f,
                alpha = Random.nextFloat() * 0.5f + 0.2f
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "particles")

    val progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(16_000, easing = LinearEasing)
        ),
        label = "progress"
    )

    val sizeTransition=rememberInfiniteTransition(label="resizing")

    val sizeProgress by sizeTransition.animateFloat(
        initialValue = 0f,
        targetValue =1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1_000, easing =LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label="resizing"
    )

    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height


        particles.forEachIndexed { index, p ->
            val ySpeed=p.speed
            val xSpeed=p.speed*.3f

            val yOffset = (p.y + progress * ySpeed * 1000f) % 1f
            val xOffset = (p.x + progress * xSpeed * 1000f) % 1f
            val radius = p.radius + sizeProgress * p.radius * 0.5f

            val x =xOffset* width
            val y = yOffset * height

            drawCircle(
                color = particleColor.copy(p.alpha),
                radius = radius,
                center = Offset(x, y)
            )
        }
    }
}