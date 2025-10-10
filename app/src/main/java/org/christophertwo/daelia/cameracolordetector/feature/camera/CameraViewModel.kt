package org.christophertwo.daelia.cameracolordetector.feature.camera

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

class CameraViewModel : ViewModel() {

    private var hasLoadedInitialData = false

    private val _state = MutableStateFlow(CameraState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = CameraState()
        )

    fun onAction(action: CameraAction) {
        when (action) {
            is CameraAction.SetLuminance -> {
                _state.value = _state.value.copy(luminance = action.luminance)
            }

            is CameraAction.SetDominantColor -> {
                _state.value = _state.value.copy(dominantColor = action.color)
            }

            is CameraAction.SetDominantColorHex -> {
                _state.value = _state.value.copy(dominantColorHex = action.hex)
            }
        }
    }

}