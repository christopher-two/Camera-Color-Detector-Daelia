package org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.intent

import androidx.compose.ui.graphics.Color

data class OnColorDetected(
    val color: Color,
    val hex: String
) : CameraIntent
