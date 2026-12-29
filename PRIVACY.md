# Política de Privacidad — Camera Color Detector (Daelia)

**Última actualización:** 28 de diciembre de 2026  
**Vigente desde:** 28 de diciembre de 2026

## Resumen

Camera Color Detector (Daelia) es una aplicación Android que analiza colores en
tiempo real usando la cámara del dispositivo. **Todo el procesamiento se realiza
localmente en el dispositivo.** La aplicación no recopila, transmite ni vende
datos personales.

## Permisos solicitados

### Cámara (`android.permission.CAMERA`)

Se utiliza únicamente para mostrar la vista previa de la cámara y analizar
cuadros de imagen en busca del color dominante y la luminancia promedio. Los
fotogramas se procesan en memoria y se descartan inmediatamente después del
análisis.

- No se graban videos ni se guardan fotografías.
- No se accede a la galería ni al almacenamiento del dispositivo.
- No se envía ninguna imagen fuera del dispositivo.

## Recopilación y uso de datos

La aplicación **no recopila datos personales** ni datos de uso. En particular:

- No hay cuentas de usuario ni inicio de sesión.
- No se utilizan herramientas de analítica, publicidad, rastreo o crash reporting.
- No se solicita el permiso de Internet; la app no tiene conexión de red.
- No se almacenan preferencias, imágenes ni historiales de colores detectados.

## Servicios de terceros

La aplicación utiliza bibliotecas de código abierto de Android y Jetpack
(CameraX, Palette, Material Kolor, Koin, entre otras) que se ejecutan localmente.
Ninguna de ellas envía datos a servidores desde esta aplicación.

## Privacidad de menores

La aplicación no recopila información de ningún usuario, incluidos menores de
edad.

## Cambios en esta política

Cualquier cambio se publicará en este archivo y se reflejará en el historial de
commits del repositorio.

## Contacto

Para preguntas sobre privacidad, abre un issue en:
<https://github.com/christopher-two/Camera-Color-Detector-Daelia/issues>

---

# Privacy Policy — English Summary

Camera Color Detector (Daelia) processes all camera frames **on-device only**.
The app does not collect, store, transmit, or sell personal data. The camera
permission is used exclusively for live preview and in-memory color/luminance
analysis; frames are discarded immediately. The app requests no Internet
permission and includes no analytics, ads, accounts, or third-party tracking.
