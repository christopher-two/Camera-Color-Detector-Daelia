package org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ColorSwatch(
    color: Color,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(
        topStart = 17.dp,
        topEnd = 20.dp,
        bottomEnd = 18.dp,
        bottomStart = 19.dp
    )
    val animatedColor by animateColorAsState(
        targetValue = color,
        animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing),
        label = "colorSwatch"
    )

    Box(
        modifier = modifier
            .size(56.dp)
            .clip(shape)
            .background(animatedColor)
            .border(1.dp, Color.Black.copy(alpha = 0.08f), shape)
    )
}
