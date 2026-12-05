# Registro de decisiones técnicas

Este documento registra decisiones que afectan a la arquitectura o al mantenimiento. Las decisiones pueden revisarse, pero no cambiarse silenciosamente.

## ADR-001 — Android nativo con Kotlin y Compose

**Estado:** aceptada.

**Decisión:** Kotlin integrado en Android Gradle Plugin y Jetpack Compose como tecnologías principales de Android.

**Motivo:** la plataforma objetivo es Android. AGP 9 incorpora Kotlin integrado; aplicar además el antiguo plugin `org.jetbrains.kotlin.android` provoca una configuración duplicada. El plugin de Compose se mantiene para el compilador de Compose.

## ADR-002 — Local-First

**Estado:** aceptada.

**Decisión:** Room es la fuente de verdad local para biblioteca e historial personal. Las pantallas leen desde repositorios locales; el catálogo remoto se incorpora y actualiza en segundo plano.

**Motivo:** Prisma debe conservar utilidad, historial y valoraciones cuando TMDB o Internet no estén disponibles.

## ADR-003 — Un módulo Gradle al inicio

**Estado:** aceptada.

**Decisión:** un módulo `:app` con paquetes por funcionalidad y responsabilidad. No se crean módulos separados sin un beneficio demostrado.

**Motivo:** reduce configuración y fricción inicial; permite extraer módulos cuando los límites de dominio sean estables.

## ADR-004 — Versiones de construcción

**Estado:** aceptada para el arranque; revisar en actualizaciones coordinadas.

| Componente | Versión |
| --- | --- |
| Android Gradle Plugin | 9.3.1 |
| Gradle | 9.5.0 |
| Kotlin Gradle Plugin alineado por Compose | 2.4.20 |
| Kotlin Compose Compiler plugin | 2.4.20 |
| KSP | 2.3.15 |
| Java | 17 |
| Compile SDK | 37.1 (API menor 1) |
| Target SDK | 37 |
| Compose BOM | 2026.11.01 |
| Activity Compose | 1.13.0 |
| Lifecycle | 2.11.1 |
| Navigation Compose | 2.10.2 |
| Room | 2.8.5 |
| DataStore | 1.3.0 |

**Motivo:** las dependencias AndroidX resueltas por Compose UI 1.13.0 requieren compilar contra API 37.1. AGP 9.3.1 admite ese nivel y requiere Gradle 9.5.0; Kotlin 2.4.20 declara compatibilidad completa con AGP hasta 9.3.1 y Gradle hasta 9.7.0. KSP 2.3.15 requiere como mínimo Gradle 8.13 y KGP 2.2.10.

**Política:** Dependabot propone actualizaciones; CI debe validarlas. Las actualizaciones de AGP, Gradle, Kotlin, KSP y Compose se revisan como conjunto.

## ADR-005 — Separación del catálogo y los datos personales

**Estado:** aceptada.

**Decisión:** metadatos de catálogo y estado personal se guardan en entidades distintas.

**Motivo:** una actualización remota nunca debe sobrescribir valoraciones, notas, listas ni fechas de visionado.

## ADR-006 — Espectro local, incremental y evaluable

**Estado:** aceptada.

**Decisión:** comenzar con un motor interpretable y ligero, y evaluar contra baselines. No se incorporan redes neuronales complejas ni servicios de inferencia remota sin evidencia de necesidad.

**Motivo:** con pocos datos una arquitectura compleja puede producir una falsa impresión de precisión. La calidad se medirá con valoraciones reales no utilizadas durante el entrenamiento.

## ADR-007 — Sin servidor propio en la primera versión

**Estado:** aceptada.

**Decisión:** no desplegar backend, autenticación de usuarios ni sincronización cloud en el alcance inicial.

**Motivo:** el caso de uso es personal y Local-First; un backend añadiría coste, operación y exposición de datos sin necesidad actual.

## ADR-008 — Identificador de paquete

**Estado:** provisional.

**Decisión:** `dev.elfast.prisma`.

**Motivo:** identificador inicial derivado del espacio del proyecto. Debe confirmarse antes de la primera publicación de Release, ya que cambiar el applicationId después rompe la continuidad de instalación/actualización.

## ADR-009 — Licencia de código

**Estado:** pendiente.

**Decisión:** no se añade una licencia hasta que el propietario seleccione expresamente sus condiciones de reutilización y redistribución.

**Motivo:** un repositorio público no equivale a una licencia abierta.


## ADR-010 — Cliente HTTP de catálogo con OkHttp

**Estado:** propuesta implementada en rama de desarrollo, pendiente de validación CI.

**Decisión:** utilizar OkHttp 5.5.1 y el parser JSON integrado en Android para las primeras operaciones REST de TMDB. No añadir Retrofit ni un segundo framework de serialización en esta etapa.

**Motivo:** el alcance inicial requiere pocas operaciones GET y un control explícito de autenticación, errores y redirecciones. OkHttp ofrece timeouts, pooling y soporte HTTP moderno sin introducir otra abstracción extensa. Usar `org.json` evita generar modelos de serialización hasta que el contrato de catálogo esté estable.

**Seguridad:** no instalar un interceptor de logging; no incluir URLs ni cuerpos de respuesta en excepciones; desactivar redirecciones; enviar Bearer en cabecera y API Key v3 como query param solo para ese tipo de credencial.

**Pruebas:** MockWebServer comprueba encabezados, query params, mapeo de resultados, credencial ausente/rechazada y límites HTTP.
