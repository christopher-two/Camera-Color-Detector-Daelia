package org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CameraColorDetectorComponent(
    dominantColor: Color = Color.Black,
    dominantColorHex: String = "#000000",
    luminance: Double = 0.0,
    onColorDetected: (Color, String) -> Unit = { _, _ -> },
    onLuminanceDetected: (Double) -> Unit = {},
    onShowRationale: () -> Unit = {}
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 480.dp
        val reticleOffsetY = maxHeight * 0.38f - 95.dp

        CameraView(
            onColorDetected = onColorDetected,
            onLuminanceDetected = onLuminanceDetected
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .align(Alignment.TopCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.42f),
                            Color.Transparent
                        )
                    )
                )
        )

        CameraTopBar(
            onInfoClick = onShowRationale,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(start = 16.dp, end = 16.dp, bottom = 10.dp)
        )

        ViewfinderReticle(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = reticleOffsetY)
        )

        TooBrightBanner(
            visible = luminance > 200,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(start = 16.dp, end = 16.dp, top = 58.dp)
        )

        val sheetModifier = if (isWide) {
            Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(start = 16.dp, end = 16.dp, bottom = 14.dp)
                .widthIn(max = 560.dp)
                .fillMaxWidth()
        } else {
            Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        }

        ColorResultSheet(
            dominantColor = dominantColor,
            dominantColorHex = dominantColorHex,
            luminance = luminance,
            isWide = isWide,
            modifier = sheetModifier
        )
    }
}
