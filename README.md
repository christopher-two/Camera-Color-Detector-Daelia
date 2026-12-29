# 📸 Camera Color Detector - Detector de Colores con Cámara

![Version](https://img.shields.io/badge/version-1.0-blue.svg)
![API](https://img.shields.io/badge/API-29%2B-brightgreen.svg)
![Kotlin](https://img.shields.io/badge/Kotlin-2.5+-purple.svg)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-✓-green.svg)

Una aplicación Android moderna que utiliza la cámara del dispositivo para detectar y analizar colores en tiempo real, aplicando conceptos de **matemáticas discretas** en el procesamiento de imágenes digitales.

---

## 📋 Tabla de Contenidos

- [Características](#-características)
- [Relación con Matemáticas Discretas](#-relación-con-matemáticas-discretas)
- [Arquitectura](#️-arquitectura)
- [Tecnologías Utilizadas](#-tecnologías-utilizadas)
- [Instalación](#-instalación)
- [Uso](#-uso)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Análisis Matemático Detallado](#-análisis-matemático-detallado)

---

## ✨ Características

- 📷 **Captura de colores en tiempo real** usando CameraX
- 🎨 **Detección del color dominante** en la escena capturada
- 📊 **Cálculo de luminosidad** con fórmula estándar perceptual
- 🔢 **Conversión de formatos**: RGB ↔ HEX
- 🎯 **Modo de captura manual** - presiona el botón para analizar un frame específico
- 📱 **Interfaz moderna** con Jetpack Compose y Material Design 3
- ⚡ **Arquitectura MVVM** con inyección de dependencias

---

## 🔢 Relación con Matemáticas Discretas

Esta aplicación es un ejemplo práctico de cómo las **matemáticas discretas** se aplican en el procesamiento de imágenes digitales. A continuación se detallan los conceptos matemáticos discretos utilizados:

### 1. **Representación Discreta de Imágenes**

#### 1.1 Matrices de Píxeles
Una imagen digital es una **matriz bidimensional discreta** de píxeles:

```
I: ℤ × ℤ → ℤ³
I(x, y) = (R, G, B)
```

Donde:
- `I` es la función que mapea coordenadas discretas a valores de color
- `(x, y) ∈ ℤ × ℤ` son las coordenadas enteras del píxel
- `(R, G, B) ∈ [0, 255]³` son valores discretos de color en el espacio RGB

**Implementación en el código:**
```kotlin
// ColorAnalyzer.kt - líneas 54-63
for (y in 0 until bitmap.height step 10) {
    for (x in 0 until bitmap.width step 10) {
        val pixel = bitmap[x, y]  // Acceso a elemento de matriz discreta
        val r = red(pixel)
        val g = green(pixel)
        val b = blue(pixel)
    }
}
```

#### 1.2 Cuantización de Color
Los colores se representan como **enteros discretos** en el rango [0, 255], no como valores continuos:

- **Espacio de colores discreto**: 256³ = 16,777,216 colores posibles
- **Cada canal**: 256 valores discretos (0-255)
- **Función de cuantización**: ℝ → ℤ ∩ [0, 255]

### 2. **Funciones Sobre Conjuntos Discretos**

#### 2.1 Cálculo de Luminosidad
La luminosidad se calcula mediante una **función lineal sobre valores discretos**:

```
L: ℤ³ → ℝ
L(R, G, B) = 0.299R + 0.587G + 0.114B
```

**Propiedades matemáticas:**
- **Función definida sobre dominio discreto**: ℤ³ ∩ [0, 255]³
- **Combinación lineal**: suma ponderada de componentes
- **Coeficientes basados en percepción humana** (estándar ITU-R BT.601)

**Implementación:**
```kotlin
// ColorAnalyzer.kt - líneas 60-61
val luminance = (0.299 * r + 0.587 * g + 0.114 * b)
totalLuminance += luminance
```

#### 2.2 Promedio Aritmético Discreto
El promedio de luminosidad es una **operación de agregación sobre conjuntos finitos**:

```
L_avg = (1/n) × Σ(i=1 to n) L(x_i, y_i)
```

Donde `n` es el número de píxeles muestreados (conjunto finito).

**Implementación:**
```kotlin
// ColorAnalyzer.kt - líneas 22-23
val averageLuminance = totalLuminance / ((bitmap.width / 10) * (bitmap.height / 10))
```

### 3. **Teoría de Grafos y Clustering**

#### 3.1 Detección de Color Dominante
La biblioteca **Palette** utiliza algoritmos de clustering (como k-means) que operan sobre:

- **Conjunto finito de píxeles**: S = {p₁, p₂, ..., pₙ}
- **Función de distancia discreta** en espacio RGB:
  ```
  d(p₁, p₂) = √[(R₁-R₂)² + (G₁-G₂)² + (B₁-B₂)²]
  ```
- **Partición de conjuntos**: dividir S en k subconjuntos disjuntos (clusters)

**Propiedades de conjuntos:**
- **Unión disjunta**: S = C₁ ∪ C₂ ∪ ... ∪ Cₖ
- **Intersección vacía**: Cᵢ ∩ Cⱼ = ∅ para i ≠ j
- **Centroide del cluster**: color dominante del grupo más grande

### 4. **Muestreo y Optimización**

#### 4.1 Muestreo Sistemático
Para optimizar el procesamiento, se usa **muestreo discreto** con paso fijo:

```
S = {(x, y) | x ≡ 0 (mod 10), y ≡ 0 (mod 10)}
```

**Concepto matemático:**
- **Relación de congruencia**: selección de elementos cada 10 posiciones
- **Reducción del conjunto**: de n² píxeles a (n/10)² píxeles
- **Factor de reducción**: 1/100 del total de píxeles

**Implementación:**
```kotlin
// ColorAnalyzer.kt - línea 54
for (y in 0 until bitmap.height step 10) {
    for (x in 0 until bitmap.width step 10) {
```

**Justificación matemática:**
- **Teorema del muestreo**: si los píxeles adyacentes tienen alta correlación, el muestreo representa bien el conjunto total
- **Complejidad temporal**: O(n²/100) vs O(n²)

### 5. **Conversión entre Sistemas Numéricos**

#### 5.1 RGB a Hexadecimal
Conversión entre **base 10 y base 16** (sistema hexadecimal):

```
HEX = #RRGGBB
Donde cada componente: base₁₀ → base₁₆
```

**Proceso matemático:**
1. **Representación en base 10**: R, G, B ∈ [0, 255]
2. **Conversión a base 16**: cada componente → dos dígitos hexadecimales
3. **Concatenación**: formar string de 6 caracteres

**Ejemplo:**
```
RGB(255, 128, 64) → #FF8040
255₁₀ = FF₁₆
128₁₀ = 80₁₆
64₁₀  = 40₁₆
```

**Implementación:**
```kotlin
// ColorAnalyzer.kt - línea 73
val hex = String.format("#%06X", (0xFFFFFF and it.rgb))
```

**Operación binaria:**
- `0xFFFFFF and it.rgb`: operación AND bit a bit (álgebra booleana)
- Máscara para extraer solo los 24 bits de color (ignorar alfa)

### 6. **Teoría de Relaciones**

#### 6.1 Función de Mapeo Color
La detección de color establece una **relación funcional**:

```
f: Imágenes → Colores
f(I) = color_dominante(I)
```

**Propiedades:**
- **Función total**: definida para todas las imágenes de entrada
- **Determinista**: misma imagen → mismo resultado
- **Sobreyectiva**: cualquier color puede ser dominante de alguna imagen

### 7. **Lógica Proposicional**

#### 7.1 Condiciones Booleanas
El sistema usa **expresiones lógicas** para control de flujo:

```kotlin
// CameraColorDetectorComponent.kt - línea 51
val isScreenOff = luminance > 200
```

**Análisis lógico:**
- **Proposición**: P = "la luminancia es mayor a 200"
- **Valor de verdad**: P ∈ {true, false}
- **Implicación**: P → "mostrar advertencia de luz excesiva"

### 8. **Operaciones con Conjuntos**

#### 8.1 Espacio de Color RGB
Definición del conjunto de colores válidos:

```
C = {(r, g, b) | r, g, b ∈ ℤ ∧ 0 ≤ r, g, b ≤ 255}
```

**Propiedades del conjunto:**
- **Cardinalidad**: |C| = 256³ = 16,777,216
- **Conjunto finito y discreto**
- **Producto cartesiano**: C = [0,255] × [0,255] × [0,255]

### 9. **Análisis de Complejidad Algorítmica**

#### 9.1 Complejidad Temporal
Análisis de la función de análisis de imagen:

```
T(n, m) = O((n/10) × (m/10))
        = O(nm/100)
        = O(nm)
```

Donde:
- `n` = ancho de la imagen
- `m` = alto de la imagen
- Muestreo cada 10 píxeles reduce constante, no orden de complejidad

#### 9.2 Complejidad Espacial
```
S(n, m) = O(nm)  // Para almacenar el bitmap completo
```

### 10. **Sucesiones y Actualización de Estado**

#### 10.1 Flujo de Estados
El estado de la aplicación forma una **sucesión discreta**:

```
S₀ → S₁ → S₂ → ... → Sₙ
```

Donde cada Sᵢ es un estado inmutable con valores discretos:
```kotlin
data class CameraState(
    val dominantColor: Color,      // ∈ C (conjunto de colores)
    val dominantColorHex: String,  // ∈ Σ* (strings sobre alfabeto hex)
    val luminance: Double          // ∈ ℝ⁺
)
```

**Función de transición:**
```
δ: Estado × Acción → Estado
δ(Sᵢ, a) = Sᵢ₊₁
```

---

## 🏗️ Arquitectura

La aplicación sigue el patrón **MVVM (Model-View-ViewModel)** con arquitectura limpia:

```
┌─────────────────────────────────────────┐
│              Presentation               │
│  ┌─────────────────────────────────┐   │
│  │   CameraColorDetectorComponent  │   │
│  │      (Jetpack Compose UI)       │   │
│  └──────────────┬──────────────────┘   │
│                 │                       │
│  ┌──────────────▼──────────────────┐   │
│  │       CameraViewModel           │   │
│  │  (Estado y Lógica de Negocio)   │   │
│  └──────────────┬──────────────────┘   │
└─────────────────┼───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│              Domain                      │
│  ┌─────────────────────────────────┐   │
│  │       CameraState               │   │
│  │       CameraAction              │   │
│  └─────────────────────────────────┘   │
└──────────────────────────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│              Data/Core                   │
│  ┌─────────────────────────────────┐   │
│  │       CameraView                │   │
│  │       (CameraX Integration)     │   │
│  └──────────────┬──────────────────┘   │
│                 │                       │
│  ┌──────────────▼──────────────────┐   │
│  │       ColorAnalyzer             │   │
│  │  (Análisis de Color y Luz)      │   │
│  └─────────────────────────────────┘   │
└──────────────────────────────────────────┘
```

### Flujo de Datos

1. **Usuario** → Presiona botón de captura
2. **UI** → Emite acción `shouldCapture = true`
3. **CameraView** → Captura frame de la cámara
4. **ColorAnalyzer** → Procesa imagen y calcula:
   - Color dominante (usando Palette)
   - Luminosidad promedio (fórmula perceptual)
5. **Callbacks** → Envían resultados de vuelta
6. **ViewModel** → Actualiza estado
7. **UI** → Se recompone y muestra resultados

---

## 🛠 Tecnologías Utilizadas

### Core
- **Kotlin 2.5+** - Lenguaje de programación
- **Jetpack Compose** - UI declarativa moderna
- **Material Design 3** - Sistema de diseño

### Arquitectura
- **MVVM** - Patrón de arquitectura
- **StateFlow** - Gestión reactiva de estado
- **Koin** - Inyección de dependencias

### Cámara y Procesamiento de Imagen
- **CameraX** - API moderna de cámara de Android
- **Palette API** - Extracción de colores dominantes
- **Bitmap Processing** - Manipulación de imágenes

### Utilidades
- **Accompanist Permissions** - Gestión de permisos
- **Font Awesome Icons** - Iconografía
- **Material Kolor** - Utilidades de color

---

## 📥 Instalación

### Requisitos
- Android Studio Hedgehog | 2023.1.1 o superior
- JDK 11 o superior
- Android SDK 29 (Android 10) o superior
- Dispositivo/Emulador con cámara trasera

### Pasos

1. **Clonar el repositorio**
```bash
git clone <repository-url>
cd ColorSelector
```

2. **Abrir en Android Studio**
```
File > Open > Seleccionar carpeta del proyecto
```

3. **Sincronizar Gradle**
```
Android Studio sincronizará automáticamente las dependencias
```

4. **Ejecutar la aplicación**
```
Run > Run 'app' (o presiona Shift + F10)
```

---

## 📱 Uso

### Interfaz de Usuario

1. **Al iniciar la app**:
   - Se solicita permiso de cámara
   - Concede el permiso para continuar

2. **Vista principal**:
   - **Vista de cámara**: Ocupa toda la pantalla (puedes ver lo que la cámara capta)
   - **Botón flotante blanco**: En el centro inferior para capturar
   - **Card informativa**: En la parte inferior con datos del color

3. **Capturar un color**:
   - Apunta la cámara al objeto del color deseado
   - Presiona el botón flotante blanco
   - El color se analiza y muestra en la card

4. **Información mostrada**:
   - **Muestra visual**: Cuadro de 80x80 dp con el color detectado
   - **Código HEX**: Formato hexadecimal (#RRGGBB)
   - **Valores RGB**: Valores decimales (0-255) para cada canal
   - **Luminosidad**: Valor calculado con fórmula perceptual

5. **Condiciones especiales**:
   - Si hay demasiada luz (luminosidad > 200), aparece un overlay oscuro con advertencia

---

## 📂 Estructura del Proyecto

```
app/src/main/java/org/christophertwo/daelia/cameracolordetector/
│
├── MainActivity.kt                          # Actividad principal
│
├── core/                                    # Componentes core reutilizables
│   ├── common/
│   │   └── ColorAnalyzer.kt                # Analizador de color (lógica matemática)
│   │
│   └── ui/
│       ├── components/
│       │   ├── CameraColorDetectorComponent.kt  # Componente principal UI
│       │   ├── CameraView.kt                    # Integración CameraX
│       │   └── PermissionComponent.kt           # Gestión de permisos
│       │
│       └── theme/                          # Tema de la aplicación
│
└── feature/                                # Características/Módulos
    └── camera/
        ├── CameraScreen.kt                 # Pantalla de cámara
        ├── CameraViewModel.kt              # ViewModel (lógica de negocio)
        ├── CameraState.kt                  # Estado de la pantalla
        └── CameraAction.kt                 # Acciones posibles
```

---

## 🔬 Análisis Matemático Detallado

### Algoritmo de Procesamiento de Imagen

```
Entrada: Bitmap I de dimensiones n × m
Salida: (Color_dominante, HEX, Luminosidad_promedio)

1. Inicializar: suma_luminosidad ← 0, contador ← 0

2. Para cada y desde 0 hasta m con paso 10:
     Para cada x desde 0 hasta n con paso 10:
         pixel ← I[x, y]
         (R, G, B) ← extraer_componentes(pixel)
         
         // Cálculo de luminosidad perceptual
         L ← 0.299 × R + 0.587 × G + 0.114 × B
         suma_luminosidad ← suma_luminosidad + L
         contador ← contador + 1

3. Luminosidad_promedio ← suma_luminosidad / contador

4. Color_dominante ← detectar_cluster_principal(I)
   // Usa algoritmo de clustering k-means sobre espacio RGB

5. (R_d, G_d, B_d) ← componentes(Color_dominante)

6. HEX ← "#" + dec_to_hex(R_d) + dec_to_hex(G_d) + dec_to_hex(B_d)

7. Retornar (Color_dominante, HEX, Luminosidad_promedio)
```

### Fórmulas Clave

#### Luminosidad Perceptual (ITU-R BT.601)
```
L = 0.299R + 0.587G + 0.114B
```
**Razón**: El ojo humano es más sensible al verde, seguido del rojo, y menos al azul.

#### Distancia Euclidiana en Espacio RGB
```
d(C₁, C₂) = √[(R₁-R₂)² + (G₁-G₂)² + (B₁-B₂)²]
```
**Uso**: Clustering de colores similares.

#### Conversión Decimal a Hexadecimal
```
n₁₀ = qₓ · 16 + rₓ
Donde: qₓ es el cociente, rₓ es el residuo
HEX = dígito(qₓ) + dígito(rₓ)
```

### Ejemplo Práctico

**Entrada**: Frame de cámara 1920×1080 píxeles apuntando a una manzana roja

**Proceso**:
1. **Muestreo**: 192 × 108 = 20,736 píxeles analizados (1/100 del total)
2. **Cálculo de luminosidad**:
   - Pixel ejemplo: RGB(220, 45, 30)
   - L = 0.299×220 + 0.587×45 + 0.114×30 = 65.78 + 26.415 + 3.42 = 95.615
3. **Promedio**: L_avg = Σ(L_i) / 20,736
4. **Color dominante**: RGB(220, 35, 28) → #DC231C
5. **Salida**:
   ```
   Color: Rojo intenso
   HEX: #DC231C
   RGB: (220, 35, 28)
   Luminosidad: 95.62
   ```

---

## 📊 Conceptos de Matemáticas Discretas Aplicados

| Concepto Matemático | Aplicación en la App |
|---------------------|---------------------|
| **Matrices Discretas** | Representación de imagen como matriz de píxeles |
| **Conjuntos Finitos** | Espacio de colores RGB (16.7M colores) |
| **Funciones sobre Dominios Discretos** | Cálculo de luminosidad por píxel |
| **Relaciones de Equivalencia** | Clustering de colores similares |
| **Teoría de Grafos** | Agrupación de píxeles por similitud |
| **Lógica Proposicional** | Condiciones booleanas (ej: luminosidad alta) |
| **Sistemas Numéricos** | Conversión decimal ↔ hexadecimal |
| **Sucesiones** | Flujo de estados en el tiempo |
| **Álgebra Booleana** | Operaciones bit a bit (AND, OR, máscaras) |
| **Complejidad Algorítmica** | Análisis de eficiencia O(n) |
| **Muestreo Sistemático** | Reducción de datos con paso fijo |
| **Combinación Lineal** | Fórmula de luminosidad ponderada |

---

## 🎓 Valor Educativo

Esta aplicación demuestra que las **matemáticas discretas** no son solo teoría abstracta, sino herramientas fundamentales en:

- **Procesamiento de imágenes digitales**
- **Visión por computadora**
- **Gráficos por computadora**
- **Desarrollo de aplicaciones móviles**
- **Inteligencia artificial**

Cada píxel, cada operación, cada decisión del programa se basa en conceptos matemáticos discretos sólidos y bien fundamentados.

---

## 📄 Licencia

Este proyecto está desarrollado con fines educativos.

---

## 👨‍💻 Autor

Desarrollado como proyecto de demostración de aplicación de Matemáticas Discretas en desarrollo de software real.

---

## 🔗 Referencias

- [CameraX Documentation](https://developer.android.com/training/camerax)
- [Palette API](https://developer.android.com/training/material/palette-colors)
- [ITU-R BT.601 - Luminance Formula](https://en.wikipedia.org/wiki/Rec._601)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Discrete Mathematics and Its Applications - Kenneth H. Rosen](https://www.mheducation.com/)
- [Digital Image Processing - Rafael C. Gonzalez](https://www.pearson.com/)

---

**¿Preguntas o sugerencias?** Abre un issue en el repositorio.

