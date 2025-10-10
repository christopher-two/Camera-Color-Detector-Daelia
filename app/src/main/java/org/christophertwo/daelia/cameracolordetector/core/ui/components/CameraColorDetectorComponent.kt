package org.christophertwo.daelia.cameracolordetector.core.ui.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.accompanist.permissions.ExperimentalPermissionsApi

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CameraColorDetectorComponent(
    dominantColor: Color = mutableStateOf(Color.Black).value,
    dominantColorHex: String = mutableStateOf("#000000").value,
    luminance: Double = mutableDoubleStateOf(0.0).doubleValue,
    setDominantColor: (Color) -> Unit = {},
    setDominantColorHex: (String) -> Unit = {},
    setLuminance: (Double) -> Unit = {}
) {
    val screenBrightness = (luminance / 255.0).toFloat().coerceIn(0f, 1f)
    val textColor = if (screenBrightness > 0.5) Color.Black else Color.White
    val isScreenOff = luminance > 200

    Box(modifier = Modifier.fillMaxSize()) {
        CameraView(
            onColorDetected = { color, hex ->
                setDominantColor(color)
                setDominantColorHex(hex)
            },
            onLuminanceDetected = { lum -> setLuminance(lum) }
        )

        if (isScreenOff) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Demasiada luz",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(dominantColor)
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Color Dominante",
                    color = textColor,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "RGB: (${(dominantColor.red * 255).toInt()}, ${(dominantColor.green * 255).toInt()}, ${(dominantColor.blue * 255).toInt()})",
                    color = textColor,
                    fontSize = 16.sp
                )
                Text(
                    text = "HEX: $dominantColorHex",
                    color = textColor,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Luminosidad: ${"%.2f".format(luminance)}",
                    color = textColor,
                    fontSize = 16.sp
                )
            }
        }
    }
}