# Prisma

Prisma es una aplicación personal de descubrimiento y gestión audiovisual para películas y series. Su personalización aprende progresivamente de la actividad normal, recomienda contenido y ayuda a explorar el universo cinematográfico propio. El nombre interno del algoritmo es **Espectro**; no aparece en la interfaz de Prisma.

## Estado del proyecto

**Fase:** prototipo Android 0.1.0 compilable; evolución hacia una primera versión útil con persistencia y TMDB.  
**PRD central:** [docs/PRD.md](docs/PRD.md). Todo cambio debe consultarlo antes de empezar.  
**Desarrollo y entrega:** GitHub + GitHub Actions; APK para descargar y probar desde un teléfono Android, sin exigir PC al propietario.  
**Repositorio:** público; no debe contener datos personales ni secretos.

## Principios

- **Personal:** diseñada alrededor de una persona usuaria principal, sin complejidad multiusuario innecesaria.
- **Local-First:** los datos personales y las funciones esenciales se conservan y operan localmente.
- **Aprendizaje pasivo:** Espectro aprende de la actividad normal dentro de Prisma, sin exigir sesiones de entrenamiento o cuestionarios.
- **Privacidad:** cada instalación utiliza la clave API personal de TMDB que su propietario configura en Ajustes. Las claves nunca se versionan.
- **Resiliencia:** el catálogo ya guardado y la biblioteca personal deben seguir disponibles cuando TMDB no responda.
- **Evolución gradual:** las decisiones confirmadas se conservan; las decisiones todavía abiertas se registran como tales.

## Documentación

- [PRD — documento central del producto](docs/PRD.md)
- [Registro de descubrimiento: claro, por explorar y por decidir](docs/PRODUCT_DISCOVERY_REGISTER.md)
- [Flujo de desarrollo, APK y pruebas desde el teléfono](docs/GITHUB_MOBILE_WORKFLOW.md)
- [Sistema visual: paleta, iconografía e interacciones](docs/VISUAL_DESIGN_SYSTEM.md)
- [Rediseño de Calendario y Perfil](docs/CALENDAR_PROFILE_REDESIGN.md)
- [Registro de feedback de pruebas UX](docs/UX_FEEDBACK_LOG.md)
- [Visión y antecedentes del producto](docs/PRODUCT_BRIEF.md)
- [Propuesta de arquitectura inicial](docs/ARCHITECTURE_PROPOSAL.md)
- [Contexto maestro del proyecto](docs/PROJECT_CONTEXT.md)
- [Exploración visual y de experiencia](docs/VISUAL_EXPLORATION.md)
- [Nueva exploración y rediseño UI/UX](docs/UI_UX_REDESIGN_EXPLORATION.md)
- [Diseño de Personal y subsecciones](docs/PERSONAL_SECTION_DESIGN.md)
- [Diseño del Calendario, logros y Perfil](docs/CALENDAR_PROFILE_DESIGN.md)
- [Separación de contenido y evolución del perfil Espectro](docs/MEDIA_TYPE_AND_SPECTRE_PROFILE.md)
- [Especificación de Filtros, Biblioteca y Perfil](docs/FILTERS_LIBRARY_PROFILE_DESIGN.md)
- [Espectro v1: señales, recomendaciones y evaluación local](docs/SPECTRE_V1_DESIGN.md)
- [Propuesta de modelo de datos local](docs/DATA_MODEL_PROPOSAL.md)
- [Registro de decisiones y asuntos pendientes](docs/DECISIONS_AND_OPEN_ITEMS.md)
- [Experiencia principal: Inicio, Descubrir y ficha audiovisual](docs/CORE_DISCOVERY_AND_DETAIL_UX.md)
- [Estándar de maquetas visuales renderizadas](docs/VISUAL_MOCKUP_STANDARD.md)
- [Planes de visionado de sagas y franquicias](docs/FRANCHISE_WATCH_PLANS.md)
- [Proceso profesional de GitHub Releases](docs/RELEASE_PROCESS.md)
- [Prototipo Android v0.1.0 y estado de compilación](https://github.com/ElFast-dev/Prisma/blob/feature/android-prototype-v0.1/docs/ANDROID_PROTOTYPE_V0.1.md)
- [Changelog](CHANGELOG.md)

## Plataforma y tecnologías confirmadas

- **Plataforma:** Android nativo exclusivamente.
- **Dispositivos:** teléfonos Android exclusivamente; tablets fuera del alcance.
- **Lenguaje:** Kotlin.
- **Interfaz:** Jetpack Compose.
- **Persistencia local:** Room sobre SQLite.
- **Preferencias:** DataStore.
- **Integración audiovisual:** TMDB.
- **Entregas:** GitHub Actions genera APKs debug para evaluación; GitHub Releases queda reservado a versiones firmadas y aprobadas.
- **Modelo de uso:** exclusivamente personal y no comercial; no se desarrollará como producto para comercialización ni como servicio multiusuario.

La interfaz se diseñará exclusivamente para teléfonos Android, contemplando distintos tamaños de móvil, orientación y espacio real de ventana. No se desarrollarán layouts destinados a tablets.

## Seguridad del repositorio

Este repositorio es público. No incluir:
- claves API, tokens, contraseñas o credenciales;
- datos de visionados, calificaciones o listas personales;
- bases de datos locales, copias de seguridad o archivos privados;
- registros o capturas que identifiquen a la persona usuaria.

La clave personal de TMDB debe introducirse en la aplicación y protegerse en el dispositivo. No debe almacenarse en código fuente, archivos de configuración versionados ni registros.

## Licencia

La licencia de distribución del código está pendiente de decisión. La visibilidad pública del repositorio no implica por sí sola que el código pueda reutilizarse bajo una licencia concreta.
