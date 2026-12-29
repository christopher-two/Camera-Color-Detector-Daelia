package org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.components.CameraColorDetectorComponent
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.components.DesignRationaleDialog
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.components.PermissionComponent
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.intent.CameraIntent
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.intent.OnColorDetected
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.intent.OnLuminanceDetected
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.state.CameraState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CameraScreen(
    state: CameraState,
    onIntent: (CameraIntent) -> Unit
) {
    val cameraPermissionState = rememberPermissionState(permission = Manifest.permission.CAMERA)
    var showRationale by remember { mutableStateOf(false) }
    val isCameraVisible = cameraPermissionState.status.isGranted

    CameraSystemBarEffect(isCameraVisible = isCameraVisible)

    if (!isCameraVisible) {
        PermissionComponent(
            cameraPermissionState = cameraPermissionState,
            onShowRationale = { showRationale = true }
        )
    } else {
        CameraColorDetectorComponent(
            dominantColor = state.dominantColor,
            dominantColorHex = state.dominantColorHex,
            luminance = state.luminance,
            onColorDetected = { color, hex ->
                onIntent(OnColorDetected(color = color, hex = hex))
            },
            onLuminanceDetected = { luminance ->
                onIntent(OnLuminanceDetected(luminance = luminance))
            },
            onShowRationale = { showRationale = true }
        )
    }

    if (showRationale) {
        DesignRationaleDialog(onDismissRequest = { showRationale = false })
    }
}

@Composable
private fun CameraSystemBarEffect(isCameraVisible: Boolean) {
    val view = LocalView.current
    val context = LocalContext.current
    val darkTheme = isSystemInDarkTheme()

    DisposableEffect(isCameraVisible, darkTheme) {
        val activity = context.findActivity()
        if (activity != null) {
            val controller = WindowCompat.getInsetsController(activity.window, view)
            controller.isAppearanceLightStatusBars = if (isCameraVisible) false else !darkTheme
            controller.isAppearanceLightNavigationBars = !darkTheme
        }
        onDispose {}
    }
}

private fun Context.findActivity(): Activity? {
    var current = this
    while (current is ContextWrapper) {
        if (current is Activity) return current
        current = current.baseContext
    }
    return null
}
