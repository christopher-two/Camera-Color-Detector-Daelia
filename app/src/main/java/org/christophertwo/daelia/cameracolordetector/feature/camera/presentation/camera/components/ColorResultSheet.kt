package org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import java.util.Locale

@Composable
fun ColorResultSheet(
    dominantColor: Color,
    dominantColorHex: String,
    luminance: Double,
    isWide: Boolean,
    modifier: Modifier = Modifier
) {
    val shape = if (isWide) {
        RoundedCornerShape(28.dp)
    } else {
        RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    }
    val animatedBackground by animateColorAsState(
        targetValue = colorScheme.surfaceContainer,
        animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing),
        label = "resultSheetBackground"
    )
    val red = (dominantColor.red * 255).toInt()
    val green = (dominantColor.green * 255).toInt()
    val blue = (dominantColor.blue * 255).toInt()

    Box(
        modifier = modifier
            .shadow(
                elevation = if (isWide) 20.dp else 12.dp,
                shape = shape,
                clip = false
            )
            .clip(shape)
            .background(animatedBackground)
            .then(if (isWide) Modifier else Modifier.navigationBarsPadding())
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 14.dp, bottom = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .width(36.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(percent = 50))
                    .background(colorScheme.outline.copy(alpha = 0.55f))
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ColorSwatch(color = dominantColor)
                DetectedColorHeader(
                    hexValue = dominantColorHex,
                    isWide = isWide
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricChip(
                    label = "RGB",
                    value = "($red, $green, $blue)",
                    isWide = isWide,
                    modifier = Modifier.weight(1f)
                )
                MetricChip(
                    label = "LUM",
                    value = String.format(Locale.US, "%.2f", luminance),
                    isWide = isWide,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
