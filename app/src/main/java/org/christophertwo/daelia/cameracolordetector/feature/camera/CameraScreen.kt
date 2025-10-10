package org.christophertwo.daelia.cameracolordetector.feature.camera

import android.Manifest
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import org.christophertwo.daelia.cameracolordetector.core.ui.components.CameraColorDetectorComponent
import org.christophertwo.daelia.cameracolordetector.core.ui.components.PermissionComponent
import org.christophertwo.daelia.cameracolordetector.core.ui.theme.CameraColorDetectorTheme

@Composable
fun CameraRoot(
    viewModel: CameraViewModel
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    CameraScreen(
        state = state,
        onAction = viewModel::onAction
    )
}

@OptIn(ExperimentalPermissionsApi::class)
@Composable
private fun CameraScreen(
    state: CameraState,
    onAction: (CameraAction) -> Unit,
) {
    val cameraPermissionState = rememberPermissionState(permission = Manifest.permission.CAMERA)

    if (!cameraPermissionState.status.isGranted)
        PermissionComponent(cameraPermissionState)
    else
        CameraColorDetectorComponent(
            dominantColor = state.dominantColor,
            dominantColorHex = state.dominantColorHex,
            luminance = state.luminance,
            setDominantColor = { onAction(CameraAction.SetDominantColor(it)) },
            setDominantColorHex = { onAction(CameraAction.SetDominantColorHex(it)) },
            setLuminance = { onAction(CameraAction.SetLuminance(it)) }
        )
}

@Preview
@Composable
private fun Preview() {
    CameraColorDetectorTheme {
        CameraScreen(
            state = CameraState(),
            onAction = {}
        )
    }
}