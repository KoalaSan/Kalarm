# Kalarm

Alarma Android con misiones para empezar el día de verdad.

Kalarm conserva un motor de alarmas probado y lo está convirtiendo en una experiencia propia: navegación clara, alarmas exigentes pero accesibles, reloj mundial, temporizadores, cronómetro, widgets y tres identidades visuales completas.

> **Estado:** preview pública. La APK todavía no es una release estable firmada.

## Descargar

- [Kalarm 0.1.0 Preview — APK](https://github.com/KoalaSan/Kalarm/releases/download/v0.1.0-preview/app-debug.apk)
- [Notas de la release](https://github.com/KoalaSan/Kalarm/releases/tag/v0.1.0-preview)
- SHA-256: `7c791602d738090cb02c7751f5e5f9f8460ab17bc2fba15988bc35e2e75dcb99`

## Qué incluye esta preview

- Alarmas repetibles con sonido, vibración, posponer y misiones de despertar.
- Reloj mundial, temporizadores, cronómetro y panel de mañana.
- Widgets de próxima alarma, reloj y lista de alarmas.
- Temas **Minimalista**, **E-girl** y **Kawaii**, además de claro/oscuro/AMOLED.
- Acento independiente por color HEX.
- Diagnóstico de permisos, backup y recuperación de alarmas.
- Sin cuentas ni telemetría; la red se reserva para la comprobación opcional de actualizaciones.

## Compilar

```bash
cd base/upstream
./gradlew testDebugUnitTest lintDebug assembleDebug
```

Requisitos: JDK 17 y Android SDK con API 37. Las pruebas manuales de la APK corresponden al usuario; este proyecto no usa emulador ni ADB para validación manual.

## Licencias y atribuciones

Kalarm parte de [WakeNudge](https://github.com/riyadmondol2006/WakeNudge), fijado en el commit `9205902de2c28d948995ec753a99eff08b02ef99`. Se conservan Apache-2.0, `NOTICE` y las atribuciones de AndroidX, Compose, Hilt, Kotlin, ZXing y demás dependencias. Consulta [LICENSE](base/upstream/LICENSE), [NOTICE](base/upstream/NOTICE) y [BASE](docs/BASE.md).

Kalarm no reclama autoría del código upstream. Las partes nuevas de identidad y UI están documentadas en [IDENTIDAD](docs/IDENTIDAD.md) y [DESIGN_SYSTEM](docs/DESIGN_SYSTEM.md).

## Próximos pasos

Migración completa de paquetes, icono adaptativo e ilustraciones originales, ampliación de widgets y pantalla de alarma por tema, tests específicos de accesibilidad y una release firmada con una clave autorizada.

No se publica en Google Play sin autorización expresa.
