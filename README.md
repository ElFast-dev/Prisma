# Prisma

Prisma es una aplicación cinematográfica para Android, diseñada bajo un enfoque local-first.

## Estado

El proyecto se encuentra en desarrollo. La única etapa activa es **Etapa 1 — Primera experiencia cinematográfica inteligente**.

## Requisitos de desarrollo

- JDK 17.
- Android SDK Platform 37.
- Android SDK Build-Tools 37.0.0.
- Gradle Wrapper incluido en el repositorio.

## Abrir y compilar

Abre el proyecto en Android Studio y espera la sincronización de Gradle.

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

El APK de depuración se genera en `app/build/outputs/apk/debug/app-debug.apk`.

## Conexión con TMDB

Cada instalación utiliza una credencial TMDB proporcionada por su usuario. Prisma permite introducir un API Read Access Token o una API Key v3, valida la credencial contra TMDB y la almacena cifrada en el dispositivo. No se necesita una clave compartida dentro del código fuente.

## Perfil de evaluación de Espectro

El archivo `tools/espectro/evaluation-profile.json` contiene un perfil cinematográfico personal real autorizado expresamente para permanecer en este repositorio público y ayudar al desarrollo y evaluación de Espectro. Es un recurso de desarrollo: no debe incluirse en los APK/AAB de producción ni utilizarse como perfil predeterminado de otros usuarios.

## Estructura

- `app/`: aplicación Android.
- `docs/`: documentación del producto, arquitectura, investigación y estado.
- `tools/espectro/`: perfil y recursos de evaluación de Espectro.
- `.github/workflows/`: automatización de compilación y pruebas.

El trabajo activo se realiza en `development`. La rama `main` no debe modificarse directamente.
