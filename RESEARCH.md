# Investigación técnica de Prisma

Fecha de revisión: 18 de diciembre de 2026.

## Android y compilación

- Android Gradle Plugin 9.5.3: documentación oficial de compatibilidad y API máxima 37. La API 37 pertenece al SDK Preview de Android 17; Prisma usa la plataforma estable Android 16 / API 36.
  https://developer.android.com/about/versions/17/setup-sdk
  https://developer.android.com/build/releases/agp-9-5-0-release-notes
- Gradle 9.6.0: versión estable de corrección y seguridad.
  https://docs.gradle.org/9.6.0/release-notes.html
- Integración de Kotlin con AGP 9+: documentación de migración del compilador Compose.
  https://kotlinlang.org/docs/compose-compiler-migration-guide.html
- Compose BOM 2026.06.01: alinea Compose UI 1.11.4 con la plataforma Android 16 / API 36. Compose 1.12.0 o posterior requiere API 37, que corresponde al SDK Preview de Android 17; se conserva la última línea estable compatible con API 36.
  https://developer.android.com/develop/ui/compose/bom/bom-mapping
  https://developer.android.com/jetpack/androidx/releases/compose-ui
  https://developer.android.com/develop/ui/compose/setup-compose-dependencies-and-compiler
- Compose UI 1.11.4: última línea estable compatible con API 36 antes de la exigencia de compileSdk 37 de Compose 1.12.
  https://developer.android.com/jetpack/androidx/releases/compose-ui
- Requisito actual de Google Play: desde el 31 de agosto de 2026, nuevas aplicaciones y actualizaciones deben orientar API 36 o superior. La plataforma estable elegida es API 36.
  https://developer.android.com/google/play/requirements/target-sdk
- Android 16: la plataforma estable que se utiliza para compilar es API 36.
  https://developer.android.com/about/versions/16/setup-sdk
  https://developer.android.com/google/play/requirements/target-sdk

## Persistencia y seguridad

- DataStore: versión estable 1.3.0.
  https://developer.android.com/jetpack/androidx/releases/datastore
- AndroidX Security Crypto: sus API fueron declaradas obsoletas en favor de API de plataforma y Android Keystore.
  https://developer.android.com/jetpack/androidx/releases/security
- Android Keystore: claves protegidas por el sistema.
  https://developer.android.com/privacy-and-security/keystore
- Criptografía Android: recomendaciones de algoritmos y modos.
  https://developer.android.com/privacy-and-security/cryptography

## Red y catálogo

- OkHttp 4.12.1: parche de seguridad de octubre de 2026 para certificados intermedios comprometidos; se evita OkHttp 5.5.1 porque requiere compileSdk 37.
  https://github.com/square/okhttp/blob/master/CHANGELOG.md/blob/master/CHANGELOG.md
  https://github.com/square/okhttp
- API oficial de TMDB.
  https://developer.themoviedb.org/docs
- Autenticación de TMDB.
  https://developer.themoviedb.org/docs/authentication-application

## Criterio de selección

Se seleccionaron versiones estables y una arquitectura pequeña para el primer hito. No se incorporaron dependencias de persistencia estructurada, paginación o navegación avanzada antes de que sus funcionalidades estén implementadas.
