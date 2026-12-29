package org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.christophertwo.daelia.cameracolordetector.core.ui.theme.CameraColorDetectorTheme
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.CameraScreen
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.state.CameraState

@Preview
@Composable
private fun CameraScreenPreview() {
    CameraColorDetectorTheme {
        CameraScreen(
            state = CameraState(),
            onIntent = {}
        )
    }
}
