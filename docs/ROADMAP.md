# Plan de desarrollo de Prisma

El plan es incremental. Una fase se considera completada cuando su entregable existe y cumple criterios de aceptación, no cuando termina una lista de tareas.

## M0 — Fundamentos del repositorio

**Estado:** completado.

- Configuración Gradle y catálogo centralizado.
- Identidad de aplicación, tema y navegación de tres destinos.
- Documentación de alcance, arquitectura, seguridad y Espectro.
- Gradle Wrapper verificado.
- Integración continua para build, lint y pruebas unitarias.

**Aceptación:** CI compila el APK debug, ejecuta lint y pruebas; la navegación principal existe y el repositorio no contiene credenciales.

## M1 — Sistema visual y experiencia de navegación

**Estado:** en progreso.

- Refinar Inicio, Descubrir y Personal.
- Píldora inferior flotante y botón Inicio central.
- Componentes reutilizables de búsqueda, filtros, carátulas, tarjetas y estados vacíos.
- Adaptación a diferentes densidades, tamaños y orientación compatible.

**Aceptación:** flujos principales navegables, consistencia visual, accesibilidad básica y estados vacíos claros.

## M2 — Datos locales y biblioteca

**Estado:** primera implementación en desarrollo.

- [x] Esquema Room v1 y JSON exportado versionado.
- [x] Separación de metadatos y datos personales.
- [x] Estados Pendiente y Vista.
- [x] Valoraciones enteras de 1 a 10.
- [x] Eventos de visionado repetido.
- [x] CI con pruebas instrumentadas de Room en emulador.
- [x] Prueba de ejecución del SQL del esquema v1 en SQLite.
- [ ] Migraciones Room verificadas con datos existentes a versiones posteriores.
- [ ] Búsqueda y selección TMDB desde Descubrir.
- [ ] Listas personales y orden manual.
- [ ] Exportación e importación de respaldo.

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

M2. Mantener el snapshot del esquema de Room versionado y añadir pruebas de migración de datos reales al introducir una nueva versión, antes de ampliar el catálogo TMDB.
