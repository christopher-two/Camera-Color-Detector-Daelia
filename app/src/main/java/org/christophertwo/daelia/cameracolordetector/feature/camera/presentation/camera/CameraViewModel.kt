package org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.model.ColorSample
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.usecase.ObserveCameraStateUseCase
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.usecase.UpdateDetectedColorUseCase
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.usecase.UpdateLuminanceUseCase
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.intent.CameraIntent
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.intent.OnColorDetected
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.intent.OnLuminanceDetected
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.state.CameraState

class CameraViewModel(
    private val observeCameraState: ObserveCameraStateUseCase,
    private val updateDetectedColor: UpdateDetectedColorUseCase,
    private val updateLuminance: UpdateLuminanceUseCase
) : ViewModel() {

    val state: StateFlow<CameraState> = observeCameraState()
        .map { detection ->
            CameraState(
                dominantColor = Color(detection.color.argb),
                dominantColorHex = detection.color.hex,
                luminance = detection.luminance
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = CameraState()
        )

    fun onIntent(intent: CameraIntent) {
        when (intent) {
            is OnColorDetected -> updateDetectedColor(
                ColorSample(
                    argb = intent.color.toArgb(),
                    hex = intent.hex
                )
            )

            is OnLuminanceDetected -> updateLuminance(intent.luminance)
        }
    }
}
