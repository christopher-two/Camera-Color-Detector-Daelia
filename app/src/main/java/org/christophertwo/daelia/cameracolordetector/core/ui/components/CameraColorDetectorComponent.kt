package org.christophertwo.daelia.cameracolordetector.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import compose.icons.FontAwesomeIcons
import compose.icons.fontawesomeicons.Solid
import compose.icons.fontawesomeicons.solid.Camera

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
    val isScreenOff = luminance > 200
    var shouldCapture by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        // Cámara visible de fondo
        CameraView(
            onColorDetected = { color, hex ->
                setDominantColor(color)
                setDominantColorHex(hex)
                if (shouldCapture) {
                    shouldCapture = false // Reset después de capturar
                }
            },
            onLuminanceDetected = { lum -> setLuminance(lum) },
            captureMode = true,
            shouldCapture = { shouldCapture }
        )

        // Overlay de advertencia si hay demasiada luz
        if (isScreenOff) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.7f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Demasiada luz",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Botón de captura
        FloatingActionButton(
            onClick = { shouldCapture = true },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 200.dp)
                .size(72.dp),
            containerColor = Color.White,
            shape = CircleShape
        ) {
            Icon(
                imageVector = FontAwesomeIcons.Solid.Camera,
                contentDescription = "Capturar",
                tint = Color.Black,
                modifier = Modifier.size(36.dp)
            )
        }

        // Card flotante con la información del color
        Card(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.95f)
            ),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Color Detectado",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Muestra del color
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(dominantColor)
                            .border(2.dp, Color.Gray, RoundedCornerShape(12.dp))
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = "HEX: $dominantColorHex",
                            color = Color.Black,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "RGB: (${(dominantColor.red * 255).toInt()}, ${(dominantColor.green * 255).toInt()}, ${(dominantColor.blue * 255).toInt()})",
                            color = Color.DarkGray,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Lum: ${"%.2f".format(luminance)}",
                            color = Color.DarkGray,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}