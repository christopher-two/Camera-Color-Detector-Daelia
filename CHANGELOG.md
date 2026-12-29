# Changelog

Todos los cambios relevantes de este proyecto se documentan en este archivo.

El formato está basado en [Keep a Changelog](https://keepachangelog.com/es-ES/1.1.0/)
y el proyecto sigue [Semantic Versioning](https://semver.org/lang/es/).

## [1.0.0] — 2026-12-28

### Añadido

- Detección de color en vivo continua cada 800 ms, sin captura manual.
- Diseño **Material 3 Expressive** con tema dinámico derivado del color detectado.
- Pantalla de permiso de cámara rediseñada con formas orgánicas y copy en español.
- Visor a pantalla completa con indicador **EN VIVO**, retícula de enfoque y barra superior.
- Banner animado **“Demasiada luz”** cuando la luminancia supera 200.
- Hoja de resultado adaptativa con muestra del color, HEX, RGB y luminancia.
- Layout responsive para móvil y tablet (tarjeta centrada de hasta 560 dp).
- Diálogo **“Notas de diseño”** con la justificación del sistema visual.
- Capturas de la app en emulador en `docs/screenshots/`.
- Documentación legal y de comunidad: `LICENSE`, `PRIVACY.md`, `SECURITY.md`,
  `CONTRIBUTING.md`, `CODE_OF_CONDUCT.md`, `CHANGELOG.md`.
- Workflow de CI en GitHub Actions, plantillas de issues/PR y Dependabot.
- Firma de release configurable mediante `keystore.properties` (ignorado por Git).

### Cambiado

- Migración a **Clean Architecture + MVI** por feature (`data` / `domain` / `presentation`).
- `CameraViewModel` ahora depende únicamente de casos de uso.
- Repositorio definido como interfaz en `domain` e implementado en `data`.
- Separación de componentes Compose en archivos independientes.
- Migración a **AGP 9.5.3** con Kotlin integrado y **Gradle 9.9.4**.
- Actualización a **Kotlin 2.5.0**, **Compose BOM 2026.12.00**, **CameraX 1.7.0**,
  **Koin 4.2.2**, **Material Kolor 5.0.1**, entre otras dependencias.
- `compileSdk 37.2`, `targetSdk 37`, JVM target 17.
- README reescrito para reflejar el estado final del proyecto.

### Corregido

- Eliminada la llamada deprecada asíncrona de Palette (`generate` con listener);
  ahora se usa generación síncrona en el hilo del analizador.
- Eliminados los warnings de compilación y lint.

### Seguridad

- La app no solicita permiso de Internet ni recopila datos; todo el análisis de
  cámara ocurre en memoria y en el dispositivo.
