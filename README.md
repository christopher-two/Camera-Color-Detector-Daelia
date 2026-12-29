# 📸 Camera Color Detector — Daelia

![Status](https://img.shields.io/badge/estado-terminado-success.svg)
![Version](https://img.shields.io/badge/version-1.0.0-blue.svg)
![API](https://img.shields.io/badge/API-29%2B-brightgreen.svg)
![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-purple.svg)
![Material 3 Expressive](https://img.shields.io/badge/Material%203-Expressive-6750A4.svg)
![License](https://img.shields.io/badge/licencia-MIT-green.svg)

Aplicación Android que utiliza la cámara del dispositivo para **detectar y analizar colores en tiempo real**, con una interfaz **Material 3 Expressive** cuyo tema se adapta dinámicamente al color detectado.

> **Estado del proyecto: TERMINADO ✅**  
> Versión estable **1.0.0**. El desarrollo de funcionalidades está cerrado; el repositorio queda documentado, licenciado y listo para descargar/instalar desde **Releases**.

---

## 📥 Descarga

Descarga la APK firmada desde la sección de releases:

- **[GitHub Releases — v1.0.0](https://github.com/christopher-two/Camera-Color-Detector-Daelia/releases/tag/v1.0.0)**
- **[Descargar APK directamente](https://github.com/christopher-two/Camera-Color-Detector-Daelia/releases/download/v1.0.0/CameraColorDetector-Daelia-v1.0.0.apk)**

Instalación por ADB:

```bash
adb install -r CameraColorDetector-Daelia-v1.0.0.apk
```

Requisitos: Android 10 (API 29) o superior y cámara trasera.

---

## 📱 Capturas

Capturas tomadas ejecutando la app en un emulador Android con API 37:

| Pantalla de permiso | Detección en vivo |
|:---:|:---:|
| <img src="docs/screenshots/permission.png" width="300" alt="Pantalla de permiso Material 3 Expressive" /> | <img src="docs/screenshots/live-detection.png" width="300" alt="Vista de cámara con detección de color en vivo" /> |

---

## ✨ Características

- 📷 **Detección en vivo continua**: analiza la imagen de la cámara automáticamente cada **800 ms** (sin botón de captura).
- 🎨 **Color dominante**: extrae el color principal del encuadre con **Palette API**.
- 📊 **Luminancia perceptual**: calcula la luminosidad promedio con la fórmula ITU-R BT.601.
- 🔢 **HEX y RGB**: conversión y presentación en tiempo real del color detectado.
- ☀️ **Alerta de demasiada luz**: muestra el banner animado **“Demasiada luz”** cuando la luminancia supera 200.
- 🎭 **Tema dinámico Material You**: el esquema tonal completo (primario, contenedores, superficies, contraste) se recalcula a partir del color detectado, con transiciones animadas.
- 💎 **Material 3 Expressive**: tipografía expresiva, formas squircle/pill, superficies tonales apiladas, movimiento con física de resorte y componentes táctiles grandes.
- 🖥️ **Adaptable a móvil y tablet**: hoja inferior en móvil y tarjeta centrada de hasta 560 dp en pantallas anchas.
- 🔒 **Privacidad por diseño**: todo el procesamiento ocurre en el dispositivo; no se guardan imágenes ni se envía información a servidores. La app no solicita permiso de Internet.
- 🧩 **Clean Architecture + MVI**: separación estricta por features y capas `data` / `domain` / `presentation`.
- ⚡ **Kotlin moderno**: Kotlin 2.5.0, Jetpack Compose, StateFlow y Koin 4.2.2.
- 🧪 **Calidad**: tests unitarios, lint y build de release firmado.

---

## 🛠️ Stack tecnológico

| Componente | Versión |
|---|---|
| Android Gradle Plugin | 9.5.3 |
| Gradle Wrapper | 9.9.4 |
| Kotlin | 2.5.0 |
| compileSdk | 37.2 (Android 17 QPR2) |
| targetSdk | 37 |
| minSdk | 29 (Android 10) |
| Java / JVM target | 17 |
| Jetpack Compose BOM | 2026.12.00 |
| Material 3 | 1.5.0 |
| Material Kolor | 5.0.1 |
| CameraX | 1.7.0 |
| Palette KTX | 1.1.0 |
| Koin | 4.2.2 |
| Accompanist Permissions | 0.37.3 |
| Kotlinx Serialization | 1.13.0 |
| Kotlinx DateTime | 0.9.1 |

---

## 🏗️ Arquitectura

El proyecto aplica **Clean Architecture** y **MVI** en la capa de presentación, organizado por feature:

```text
feature/camera/
├── data/
│   ├── analyzer/ColorAnalyzer.kt          # Fuente de datos: cámara + Palette + luminancia
│   └── repository/CameraRepositoryImpl.kt # Estado reactivo con StateFlow
├── domain/
│   ├── model/
│   │   ├── ColorSample.kt
│   │   └── ColorDetectionState.kt
│   ├── repository/CameraRepository.kt     # Interfaz de repositorio
│   └── usecase/
│       ├── ObserveCameraStateUseCase.kt
│       ├── UpdateDetectedColorUseCase.kt
│       └── UpdateLuminanceUseCase.kt
└── presentation/
    └── camera/
        ├── CameraRoute.kt                 # Entrada Compose + tema dinámico
        ├── CameraScreen.kt                # Pantalla stateless + permisos
        ├── CameraViewModel.kt             # MVI: estado + intents
        ├── state/CameraState.kt
        ├── intent/
        │   ├── CameraIntent.kt
        │   ├── OnColorDetected.kt
        │   └── OnLuminanceDetected.kt
        ├── effect/CameraEffect.kt
        └── components/                    # Un componente visual por archivo
```

### Flujo de datos

1. **Usuario** concede el permiso de cámara.
2. **CameraView** enlaza CameraX (`Preview` + `ImageAnalysis`) con `ColorAnalyzer`.
3. **ColorAnalyzer** muestrea el frame cada 800 ms y calcula color dominante + luminancia.
4. **CameraView** emite los callbacks a la pantalla.
5. **CameraScreen** envía `OnColorDetected` / `OnLuminanceDetected` al `CameraViewModel`.
6. **CameraViewModel** ejecuta los casos de uso; nunca conoce repositorios concretos.
7. **CameraRepositoryImpl** actualiza el estado reactivo.
8. **CameraViewModel** expone `StateFlow<CameraState>`; la UI se recompone.
9. **CameraRoute** usa el color detectado como semilla del tema Material 3 Expressive.

Separación por capas:

- **data**: implementación del repositorio y analizador de cámara/color.
- **domain**: modelos, interfaz de repositorio y casos de uso (sin dependencias de UI).
- **presentation**: UI Compose, estado, intents, effects, ViewModel y componentes.
- **di/CameraModule.kt**: inyección de dependencias con Koin.

---

## 🎨 Diseño Material 3 Expressive

- **Color dinámico**: `Material Kolor` genera el esquema tonal desde el color detectado y anima la transición entre lecturas.
- **Tipografía y jerarquía**: titulares bold, HEX destacado, etiquetas en mayúsculas con tracking amplio.
- **Formas**: contenedores squircle/orgánicos, pills, chips y botones táctiles de gran tamaño.
- **Superficies tonales**: resultado en hoja tonal apilada, sin sombras duras ni glassmorphism excesivo.
- **Movimiento**: springs en botones, banner de luz y pulso en indicadores “EN VIVO” / detección.
- **Accesibilidad**: contraste calculado por el esquema Material, soporte de modo claro/oscuro y áreas táctiles amplias.
- **Notas de diseño**: botón “Por qué este diseño” / icono de información con diálogo explicativo.

---

## 🔢 Fundamentos de Matemáticas Discretas

La aplicación es un ejemplo práctico de matemáticas discretas aplicadas al procesamiento digital de imágenes:

### Representación discreta de imagen

Una imagen es una matriz bidimensional de píxeles:

```text
I: ℤ × ℤ → ℤ³
I(x, y) = (R, G, B), con R, G, B ∈ [0, 255]
```

El espacio de color RGB es un conjunto finito de `256³ = 16,777,216` colores.

### Muestreo sistemático

Para reducir el costo de procesamiento se muestrea cada 10 píxeles en ambos ejes:

```text
S = {(x, y) | x ≡ 0 (mod 10), y ≡ 0 (mod 10)}
```

Reduce el trabajo a ~1/100 del total y mantiene una aproximación representativa.

### Luminancia perceptual

Fórmula ITU-R BT.601 aplicada a valores discretos:

```text
L(R, G, B) = 0.299R + 0.587G + 0.114B
L_avg = (1/n) · Σ L(x_i, y_i)
```

La advertencia de luz se activa con la proposición booleana `L_avg > 200`.

### Clustering de color dominante

**Palette API** agrupa los píxeles en clústeres por similitud en el espacio RGB; el color dominante es el representante del grupo más relevante.

### Conversión decimal → hexadecimal

Cada canal `0..255` se convierte a dos dígitos hexadecimales y se concatena:

```text
HEX = "#" + hex(R) + hex(G) + hex(B)
```

Implementación principal: `feature/camera/data/analyzer/ColorAnalyzer.kt`.

---

## 🚀 Compilación y desarrollo

### Requisitos

- JDK 17 o superior
- Android Studio compatible con AGP 9.5
- Android SDK Platform **37.2** y Build Tools **37.0.0**

### Clonar y compilar

```bash
git clone https://github.com/christopher-two/Camera-Color-Detector-Daelia.git
cd Camera-Color-Detector-Daelia
./gradlew assembleDebug
```

### Ejecutar pruebas y lint

```bash
./gradlew testDebugUnitTest lintDebug
```

### Release firmado

El build de release usa `keystore.properties` (ignorado por Git) si existe; en caso contrario usa la firma de depuración para permitir instalaciones locales:

```properties
storeFile=/ruta/a/tu-release.keystore
storePassword=...
keyAlias=...
keyPassword=...
```

```bash
./gradlew assembleRelease
```

Salida: `app/build/outputs/apk/release/app-release.apk`.

---

## 📌 Uso

1. Abre la app y concede el permiso de cámara.
2. Apunta la cámara al objeto o superficie que quieras analizar.
3. La detección se actualiza automáticamente cada 800 ms.
4. Consulta en la hoja inferior:
   - Muestra del color dominante
   - Código **HEX**
   - Valores **RGB**
   - **LUM** (luminancia promedio)
5. Si la escena es demasiado brillante (`LUM > 200`), aparece el banner **“Demasiada luz”**.

---

## 🤝 Contribuir y soporte

- [Guía de contribución](CONTRIBUTING.md)
- [Código de conducta](CODE_OF_CONDUCT.md)
- [Política de seguridad](SECURITY.md)
- [Política de privacidad](PRIVACY.md)
- [Changelog](CHANGELOG.md)
- [Licencia MIT](LICENSE)

¿Encontraste un problema? Abre un [issue](https://github.com/christopher-two/Camera-Color-Detector-Daelia/issues).

---

## 📄 Licencia

Este proyecto está bajo la **Licencia MIT**. Consulta [LICENSE](LICENSE) para más detalles.

Copyright © 2026 Christopher Two.

---

## 👨‍💻 Autor

**Christopher Two** — [@christopher-two](https://github.com/christopher-two)

Proyecto desarrollado como demostración de Matemáticas Discretas aplicadas al desarrollo de software real con Android, Clean Architecture y Material 3 Expressive.

---

## 🔗 Referencias

- [CameraX Documentation](https://developer.android.com/training/camerax)
- [Palette API](https://developer.android.com/training/material/palette-colors)
- [Material 3 Expressive](https://m3.material.io/expressive)
- [Material Kolor](https://github.com/jordond/materialkolor)
- [ITU-R BT.601 — Luminance Formula](https://en.wikipedia.org/wiki/Rec._601)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Discrete Mathematics and Its Applications — Kenneth H. Rosen](https://www.mheducation.com/)
- [Digital Image Processing — Rafael C. Gonzalez](https://www.pearson.com/)
