# Estado

## Fase 0 — completada
- WakeNudge fijado en `9205902de2c28d948995ec753a99eff08b02ef99`; última etiqueta estable visible: `v1.0.140`.
- Confirmados `LICENSE` Apache-2.0 y `NOTICE`; se conservan atribuciones y dependencias declaradas.
- Baseline `./gradlew test lint assembleDebug` correcto con JDK 17 y SDK Android local.

## Fase 1 — Kalarm parcial
- Proyecto raíz renombrado a Kalarm, nombre visible Kalarm y `applicationId` provisional `com.kalarm.app`.
- Añadidos temas persistentes Minimalista, E-girl y Kawaii con variantes claro/oscuro.
- Añadido acento independiente HEX persistente, aplicado a la UI principal y pantallas de alarma.
- Se conserva el motor WakeNudge y la navegación/funciones existentes; migración completa de paquetes Kotlin, iconografía y arte propios quedan pendientes.

## Validación
- `./gradlew testDebugUnitTest lintDebug assembleDebug --no-daemon --stacktrace`: OK; 1.167 tests, lint OK.
- APK debug: `base/upstream/app/build/outputs/apk/debug/app-debug.apk`.
- Pruebas manuales, emulador y ADB: no ejecutados por instrucción; quedan para el usuario.
- Repositorio público creado y subido: `https://github.com/KoalaSan/Kalarm`.
- Release preliminar pública: `https://github.com/KoalaSan/Kalarm/releases/tag/v0.1.0-preview` con `app-debug.apk` y SHA-256 `7c791602d738090cb02c7751f5e5f9f8460ab17bc2fba15988bc35e2e75dcb99`.
- Es una APK debug para pruebas del usuario, no una release estable firmada ni una publicación de Google Play.
- La misma APK queda versionada en `artifacts/kalarm-debug-v0.1.0-preview.apk` dentro de `main`, además del adjunto de la release.

## Siguiente paso Hermes
Confirmar `applicationId` y repositorio GitHub Kalarm; completar migración de paquetes, icono adaptativo e ilustraciones originales, ampliar widgets/alarma activa por tema, crear tests de temas/acento y preparar release firmada con clave autorizada.

## Build KUI y adjunto debug · 2026-12-09

- `:app:assembleDebug` correcto con KUI 0.2.0; 1.167 tests JVM y lint OK (previos). APK 32,731,435 B, SHA-256 `7db97b5598c9e3a213533d9999e47334fd2326bce3960417f8f70fa4cf17a512`.
- Adjunto `kalarm-kui.apk` + `.sha256` en `v0.1.0-preview`. Paquete `com.kalarm.app.debug` (`-debug`), no actualiza la release previa; es para pruebas manuales.
