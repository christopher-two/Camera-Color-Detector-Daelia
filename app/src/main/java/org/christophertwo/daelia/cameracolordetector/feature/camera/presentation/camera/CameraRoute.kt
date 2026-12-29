package org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.christophertwo.daelia.cameracolordetector.core.ui.theme.CameraColorDetectorTheme

@Composable
fun CameraRoute(viewModel: CameraViewModel) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val themeSeedColor = if (state.dominantColorHex == "#000000" && state.luminance == 0.0) {
        Color(0xFF102820)
    } else {
        state.dominantColor
    }

    CameraColorDetectorTheme(seedColor = themeSeedColor) {
        CameraScreen(
            state = state,
            onIntent = viewModel::onIntent
        )
    }
}
