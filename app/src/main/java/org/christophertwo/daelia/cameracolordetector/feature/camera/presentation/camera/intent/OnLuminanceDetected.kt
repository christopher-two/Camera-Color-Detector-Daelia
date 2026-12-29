package org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.intent

data class OnLuminanceDetected(
    val luminance: Double
) : CameraIntent
