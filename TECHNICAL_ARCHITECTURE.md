# Arquitectura técnica de Prisma

## Plataforma

Android nativo con Kotlin y Jetpack Compose.

## Compilación

- Android Gradle Plugin: 9.5.3.
- Gradle Wrapper: 9.6.0.
- JDK: 17.
- Kotlin integrado mediante Android Gradle Plugin, con plugin Compose 2.5.0.
- Compose BOM: 2026.06.01.
- compileSdk: 36.
- targetSdk: 36.
- minSdk provisional: 26.

## Estructura

- `core/model`: modelos y enumeraciones compartidos.
- `data/preferences`: preferencias locales.
- `data/security`: custodia cifrada de credenciales.
- `data/tmdb`: comunicación y validación TMDB.
- `ui/components`: componentes reutilizables.
- `ui/screens`: pantallas.
- `ui/theme`: temas Obsidiana y Cuarzo.

## Datos

- DataStore Preferences para preferencias y credenciales cifradas.
- Android Keystore para la clave AES.
- AES/GCM/NoPadding para proteger credenciales.
- Room se incorporará cuando exista persistencia estructurada de biblioteca e historial.

## Red

- OkHttp 4.12.1 para llamadas HTTPS a TMDB.
- Límites de tiempo de conexión, lectura y llamada.
- Sin interceptor de registro HTTP.
- El contenido de credenciales no se incorpora a mensajes de error.

## Interfaz

- Jetpack Compose y Material 3.
- Píldora inferior personalizada con tres destinos.
- Tema derivado de la preferencia local y del modo de Android.

## Navegación

La navegación de los tres destinos superiores se mantiene sencilla y explícita. No se añade una biblioteca de navegación hasta que los flujos reales lo justifiquen.

## Automatización

GitHub Actions ejecuta pruebas unitarias y genera un APK de depuración en development y en solicitudes de integración hacia main.
