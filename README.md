# Prisma

> Tu memoria cinematográfica personal, con descubrimiento inteligente y un perfil de gustos que aprende contigo.

Prisma es una aplicación **nativa para Android**, diseñada con un enfoque **Local-First**, para organizar películas y series, registrar visionados, crear listas, descubrir títulos y aprender de las valoraciones de su usuario mediante **Espectro**.

## Estado

**Etapa actual: biblioteca Local-First integrada y configuración segura de TMDB.** `main` incluye navegación, Biblioteca persistente con Room y Ajustes para guardar la credencial personal cifrada. El cliente TMDB usa OkHttp y conecta búsquedas y listados populares con una caché de catálogo en Room. Descubrir muestra una cuadrícula de carteles con caché de imágenes en disco; las altas a Biblioteca conservan el historial y las valoraciones existentes. Espectro, calendario, listas, perfil y distribución Release siguen pendientes. Prisma todavía no es un producto completo ni una versión de producción.

## Objetivos del producto

- Mantener una biblioteca personal de películas y series.
- Gestionar estados como **Pendiente** y **Vista**, con valoraciones personales de 1 a 10.
- Registrar visionados individuales, incluyendo revisiones de una misma obra.
- Descubrir obras mediante un catálogo visual.
- Construir un perfil cinematográfico personal.
- Utilizar **Espectro**, un motor local de preferencias, recomendaciones y predicción de valoraciones.
- Seguir siendo útil sin conexión para las funciones basadas en datos locales.

## Principios no negociables

1. **Local-First:** la base de datos del dispositivo es la fuente de verdad de los datos personales.
2. **Privacidad:** valoraciones, listas, historial y perfil de gustos no necesitan una cuenta ni un servidor propio.
3. **Resiliencia:** TMDB es una fuente externa de catálogo, no una dependencia para consultar la biblioteca guardada.
4. **Transparencia:** Espectro debe distinguir predicciones, confianza e incertidumbre; no debe fingir precisión.
5. **Mantenibilidad:** arquitectura proporcional, límites claros entre capas y dependencias justificadas.
6. **Calidad verificable:** una función no se declara terminada hasta comprobar sus criterios de aceptación.

## Plataforma y tecnologías

| Área | Elección |
| --- | --- |
| Plataforma | Android nativo |
| Lenguaje | Kotlin integrado en AGP |
| UI | Jetpack Compose + Material 3 |
| Persistencia principal | Room / SQLite |
| Preferencias | DataStore |
| Procesamiento de anotaciones | KSP |
| Catálogo externo | TMDB API |
| Distribución | APK mediante GitHub Releases |
| Automatización | GitHub Actions |
| JDK | 17 |
| Android SDK | Compile 37.1 / Target 37 |
| Gradle | Wrapper 9.5.0 con verificación SHA-256 |

Las versiones están centralizadas en `gradle/libs.versions.toml`. La compatibilidad entre Android Gradle Plugin, Gradle, Kotlin y KSP se registra en [Decisiones técnicas](docs/DECISIONS.md).

## Local-First: regla arquitectónica

- La UI lee desde repositorios locales.
- Room conserva biblioteca, estados, puntuaciones, listas y eventos de visionado.
- Los esquemas Room v1 y v2 están exportados y versionados; la migración 1→2 conserva estados, valoraciones e historial.
- Las respuestas de TMDB se validan, mapean y almacenan en Room junto con un índice de resultados por consulta, separado de los datos personales.
- Las operaciones personales se confirman primero en local.
- La red actualiza el catálogo cuando está disponible; no bloquea la biblioteca.
- Las credenciales TMDB se introducen en Ajustes, se cifran con Android Keystore y no se guardan en código, recursos, repositorio o CI.

Consulta [la arquitectura](docs/ARCHITECTURE.md).

## Espectro

Espectro modela preferencias individuales y estima cómo podría valorar el usuario una obra no valorada.

La primera versión será incremental y explicable: perfil de preferencias, afinidad por atributos, similitud entre títulos valorados, predictor ligero y evaluación retrospectiva. Los títulos pendientes no se tratarán como gustos positivos o negativos; las valoraciones reales serán la señal principal.

Consulta [la especificación de Espectro](docs/SPECTRUM.md).

## Estructura del repositorio

```text
.
├── app/                       # Aplicación Android
├── docs/                      # Definición, arquitectura y decisiones
├── gradle/
│   └── wrapper/               # Gradle Wrapper y checksum
├── .github/workflows/         # Integración continua
├── gradlew
├── gradlew.bat
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

La primera implementación utiliza un módulo de aplicación con paquetes por funcionalidad y responsabilidad. Los módulos Gradle se extraerán cuando aporten aislamiento, reutilización o beneficios medibles.

## Construcción

Requisitos: Android Studio Quail 4 (2026.1.4) o posterior, JDK 17 y Android SDK Platform 37.1.

El repositorio incluye Gradle Wrapper 9.5.0. El ZIP de Gradle se verifica con el SHA-256 publicado oficialmente antes de utilizarse.

En macOS/Linux:

```bash
./gradlew :app:lintDebug :app:testDebugUnitTest :app:assembleDebug
```

En Windows:

```powershell
.\gradlew.bat :app:lintDebug :app:testDebugUnitTest :app:assembleDebug
```

La integración continua ejecuta las mismas tareas con el Wrapper y valida el JAR del Wrapper en cada ejecución. También ejecuta las pruebas instrumentadas de persistencia y seguridad en un emulador Android.

## Configuración de TMDB

Cada instalación utiliza la credencial propia del usuario, introducida desde Ajustes. Prisma admite API Read Access Token (recomendado) y API Key v3. El secreto se cifra localmente con AES-GCM y una clave protegida por Android Keystore.

Nunca añadas claves reales a `.env`, `local.properties`, archivos de Gradle, recursos, ejemplos o commits. La configuración segura de credenciales y el cliente de catálogo se mantienen separados, de modo que la biblioteca funciona aunque TMDB no responda. El cliente no registra URLs ni cabeceras autenticadas y desactiva redirecciones.

La comunicación particular de autorización de TMDB facilitada al propietario del proyecto es privada y no se replica en este repositorio público. Los términos y credenciales no se infieren a partir de este README.

Documentación oficial: [Autenticación de aplicación de TMDB](https://developer.themoviedb.org/docs/authentication-application).

## Distribución

Las versiones instalables se publicarán gratuitamente en [GitHub Releases](https://github.com/ElFast-dev/Prisma/releases), después de verificar el build, los artefactos y las notas de versión.

## Documentación

- [Resumen y alcance](docs/PROJECT_BRIEF.md)
- [Arquitectura](docs/ARCHITECTURE.md)
- [Espectro](docs/SPECTRUM.md)
- [Plan de desarrollo](docs/ROADMAP.md)
- [Decisiones técnicas](docs/DECISIONS.md)
- [Seguridad](SECURITY.md)
- [Contribución](CONTRIBUTING.md)

## Licencia

La licencia del código todavía no está elegida. Hasta que se publique una licencia explícita, la visibilidad pública del repositorio no debe interpretarse como autorización general para reutilizar, modificar o redistribuir el código.
