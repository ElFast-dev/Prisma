# Prisma

> Tu memoria cinematográfica personal, con descubrimiento inteligente y un perfil de gustos que aprende contigo.

Prisma es una aplicación **nativa para Android**, diseñada con un enfoque **Local-First**, para organizar películas y series, registrar visionados, crear listas, descubrir títulos y aprender de las valoraciones de su usuario mediante **Espectro**.

## Estado

**Etapa actual: fundamentos del proyecto.** El repositorio se está preparando; la aplicación todavía no está publicada ni se considera funcional como producto.

## Objetivos del producto

- Mantener una biblioteca personal de películas y series.
- Gestionar estados como **Pendiente** y **Vista**, con valoraciones personales de 1 a 10.
- Registrar visionados individuales, incluyendo revisiones de una misma obra.
- Descubrir películas y series a través de un catálogo visual.
- Construir un perfil cinematográfico personal.
- Utilizar **Espectro**, un motor local de preferencias, recomendaciones y predicción de valoraciones.
- Seguir siendo útil sin conexión a Internet para todas las funciones basadas en datos locales.

## Principios no negociables

1. **Local-First:** la base de datos del dispositivo es la fuente de verdad de los datos personales.
2. **Privacidad:** las valoraciones, listas, historial y perfil de gustos no necesitan una cuenta ni un servidor propio.
3. **Resiliencia:** TMDB es una fuente externa de catálogo, no una dependencia para consultar la biblioteca guardada.
4. **Transparencia:** Espectro debe distinguir predicciones, confianza e incertidumbre; no debe fingir precisión.
5. **Mantenibilidad:** arquitectura proporcional, límites claros entre capas y dependencias justificadas.
6. **Calidad verificable:** no se declarará una función terminada hasta comprobar sus criterios de aceptación.

## Plataforma y tecnologías previstas

| Área | Elección |
| --- | --- |
| Plataforma | Android nativo |
| Lenguaje | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Persistencia principal | Room / SQLite |
| Preferencias | DataStore |
| Procesamiento de anotaciones | KSP |
| Catálogo externo | TMDB API |
| Distribución | APK mediante GitHub Releases |
| Automatización | GitHub Actions |
| Java de compilación | 17 |

Las versiones exactas están centralizadas en `gradle/libs.versions.toml`. La compatibilidad entre el Android Gradle Plugin, Kotlin, Gradle y KSP se documenta en [Decisiones técnicas](docs/DECISIONS.md).

## Local-First: regla arquitectónica

La aplicación debe seguir este flujo:

- La UI lee datos desde repositorios locales.
- Room conserva la biblioteca, estados, puntuaciones, listas y eventos de visionado.
- Las respuestas de TMDB se convierten en datos de catálogo y se guardan localmente.
- Las operaciones personales se confirman primero en local.
- La red actualiza el catálogo cuando está disponible; nunca bloquea la lectura de la biblioteca.
- Las credenciales TMDB se introducen en Ajustes y no se guardan en el código, recursos, repositorio ni configuración de CI.

Consulta [la arquitectura](docs/ARCHITECTURE.md) para conocer las responsabilidades y límites previstos.

## Espectro

Espectro no es un recomendador de popularidad. Su objetivo es modelar las preferencias individuales y estimar cómo podría valorar el usuario una obra que todavía no ha visto.

La primera versión se desarrollará de forma incremental:

1. Perfil de preferencias interpretable.
2. Señales derivadas de metadatos y valoraciones explícitas.
3. Similitud entre obras y afinidad por atributos.
4. Predicción de puntuación con calibración y confianza.
5. Evaluación retrospectiva con datos no usados durante el ajuste.

Los títulos pendientes no se tratarán como gustos positivos o negativos. Las valoraciones reales serán la señal de aprendizaje principal. Más detalles: [Espectro](docs/SPECTRUM.md).

## Estructura del repositorio

```text
.
├── app/                       # Aplicación Android
├── docs/                      # Definición, arquitectura y decisiones
├── gradle/                    # Catálogo y configuración de Gradle
├── .github/workflows/         # Integración continua
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

La implementación empezará con un módulo de aplicación. Los paquetes internos separarán navegación, funcionalidades, datos, diseño y Espectro. La extracción a módulos Gradle se hará cuando aporte aislamiento, reutilización o una mejora medible.

## Construcción

Requisitos previstos: Android Studio compatible con AGP 8.13, JDK 17 y Android SDK 36.

En esta primera configuración, la integración continua provisiona Gradle 8.13 mediante GitHub Actions. El Gradle Wrapper se incorporará cuando pueda generarse y verificarse con una distribución oficial; no se añadirá un JAR binario sin comprobar su integridad.

Comandos de CI:

```bash
gradle --no-daemon :app:lintDebug :app:testDebugUnitTest :app:assembleDebug
```

## Configuración de TMDB

Cada instalación utilizará las credenciales propias del usuario, introducidas en Ajustes. Nunca se deben añadir claves reales a `.env`, `local.properties`, archivos de Gradle, recursos, ejemplos o commits.

La política particular de uso de TMDB comunicada al propietario del proyecto se conservará como documentación privada fuera de este repositorio público. Los términos y credenciales no se inferirán a partir de este README.

Documentación oficial: [Autenticación de aplicación de TMDB](https://developer.themoviedb.org/docs/authentication-application).

## Distribución

Las versiones instalables se publicarán gratuitamente en [GitHub Releases](https://github.com/ElFast-dev/Prisma/releases). La publicación se hará después de verificar el build, los artefactos y las notas de versión.

## Documentación del proyecto

- [Resumen y alcance](docs/PROJECT_BRIEF.md)
- [Arquitectura](docs/ARCHITECTURE.md)
- [Espectro](docs/SPECTRUM.md)
- [Plan de desarrollo](docs/ROADMAP.md)
- [Decisiones técnicas](docs/DECISIONS.md)
- [Seguridad](SECURITY.md)
- [Contribución](CONTRIBUTING.md)

## Licencia

La licencia del código todavía no está elegida. Hasta que se publique una licencia explícita, la visibilidad pública del repositorio no debe interpretarse como autorización general para reutilizar, modificar o redistribuir el código.
