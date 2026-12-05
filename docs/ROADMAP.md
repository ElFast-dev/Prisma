# Plan de desarrollo de Prisma

El plan es incremental. Una fase se considera completada cuando su entregable existe y cumple criterios de aceptación, no cuando termina una lista de tareas.

## M0 — Fundamentos del repositorio

**Objetivo:** disponer de una base Android reproducible y documentada.

- Configuración Gradle y catálogo centralizado.
- Identidad de aplicación, tema y navegación de tres destinos.
- Documentación de alcance, arquitectura, seguridad y Espectro.
- Integración continua para build, lint y pruebas unitarias.

**Aceptación:** CI compila el APK debug, ejecuta lint y pruebas. La navegación principal funciona y el proyecto no contiene credenciales.

## M1 — Sistema visual y experiencia de navegación

- Refinar Inicio, Descubrir y Personal.
- Píldora inferior flotante y botón Inicio central.
- Componentes reutilizables de búsqueda, filtros, carátulas, tarjetas y estados vacíos.
- Adaptación a diferentes densidades, tamaños y orientación compatible.

**Aceptación:** flujos principales navegables, consistencia visual, accesibilidad básica y estados vacíos claros.

## M2 — Datos locales y biblioteca

- Esquema Room y migraciones.
- Catálogo local y entidades personales separadas.
- Estados Pendiente y Vista.
- Valoraciones de 1 a 10.
- Eventos de visionado y repetición.
- Listas y exportación/importación.

**Aceptación:** todas las operaciones de biblioteca persisten offline y sobreviven a reinicios y migraciones verificadas.

## M3 — TMDB

- Ajustes para credencial individual.
- Cliente HTTP y autenticación.
- Búsqueda de películas y series.
- Detalles, créditos, géneros, imágenes y filtros.
- Caché persistente y gestión de fallos / límites.

**Aceptación:** descubrimiento conectado y caché útil, sin hacer que la biblioteca dependa de la disponibilidad del servicio.

## M4 — Perfil cinematográfico y Espectro

- Características normalizadas.
- Perfil inicial interpretable.
- Recomendaciones por similitud.
- Predicción de puntuación.
- Confianza, explicación y evaluación retrospectiva.

**Aceptación:** el motor supera baselines simples en pruebas con datos separados o declara honestamente que aún no tiene evidencia suficiente.

## M5 — Calendario, estadísticas y acabado

- Calendario e historial.
- Estadísticas útiles, no decorativas.
- Accesibilidad, rendimiento, pruebas de persistencia y restauración.
- Pulido visual y estados de error.

**Aceptación:** experiencia coherente y comprobada en dispositivos o emuladores representativos.

## M6 — Distribución

- Configuración de firma sin secretos en Git.
- Build release reproducible.
- Automatización de GitHub Releases.
- Notas de versión, APK y suma SHA-256.
- Procedimiento de instalación y actualización.

**Aceptación:** una versión instalable se publica tras completar validaciones, con artefactos verificables y sin claves de firma expuestas.

## Prioridad actual

M0. El objetivo inmediato es validar la configuración del proyecto mediante la integración continua y corregir cualquier fallo antes de ampliar funcionalidades.
