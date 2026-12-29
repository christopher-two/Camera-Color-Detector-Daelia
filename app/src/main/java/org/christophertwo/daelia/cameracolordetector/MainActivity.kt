package org.christophertwo.daelia.cameracolordetector

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.CameraRoute
import org.koin.compose.viewmodel.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CameraRoute(viewModel = koinViewModel())
        }
    }
}
