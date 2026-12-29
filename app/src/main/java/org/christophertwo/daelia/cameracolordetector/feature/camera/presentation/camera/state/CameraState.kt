package org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.state

import androidx.compose.ui.graphics.Color

data class CameraState(
    val dominantColor: Color = Color(0xff000000),
    val dominantColorHex: String = "#000000",
    val luminance: Double = 0.0
)
