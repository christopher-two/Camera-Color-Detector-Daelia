# Guía de Contribución

¡Gracias por tu interés en Camera Color Detector (Daelia)!

## Código de conducta

Al participar aceptas cumplir el [Código de Conducta](CODE_OF_CONDUCT.md).

## Antes de empezar

1. Revisa los issues existentes para evitar duplicados.
2. Para cambios grandes, abre primero un issue describiendo la propuesta.
3. Mantén el alcance enfocado y evita cambios de formato no relacionados.

## Requisitos de desarrollo

- JDK 17+
- Android SDK Platform 37.2 y Build Tools 37.0.0
- Android Studio compatible con AGP 9.5.3

## Arquitectura y convenciones

El proyecto sigue **Clean Architecture** y **MVI** organizado por features:

```text
feature/<nombre>/
├── data/          # repositorios, fuentes de datos
├── domain/        # modelos, interfaces de repositorio, casos de uso
└── presentation/  # screen, ViewModel, state, intent, effect, components
```

Reglas importantes:

- Los `ViewModel` dependen de **casos de uso**, nunca directamente de repositorios.
- Las interfaces de repositorio viven en `domain`; las implementaciones en `data`.
- Un archivo por clase, interfaz u objeto.
- Un componente Compose por archivo dentro de `components/`.
- Los estados de UI, intents y effects deben ser inmutables y explícitos.
- No añadir dependencias sin justificar su necesidad.
- Mantener el soporte de modo claro/oscuro y la accesibilidad.

## Flujo de trabajo

```bash
git checkout -b feat/mi-cambio
# realizar cambios
./gradlew testDebugUnitTest lintDebug
git commit -m "feat: descripción breve"
git push origin feat/mi-cambio
```

Abre un Pull Request describiendo el cambio y completa la checklist de la
plantilla.

## Commits

Se recomienda seguir [Conventional Commits](https://www.conventionalcommits.org/):

- `feat:` nueva funcionalidad
- `fix:` corrección de errores
- `docs:` documentación
- `refactor:` cambios internos sin cambiar comportamiento
- `chore:` tareas de mantenimiento

## Licencia

Al contribuir aceptas que tus aportes se publiquen bajo la [Licencia MIT](LICENSE).
