# Plan de desarrollo de Prisma

El plan es incremental. Una fase se considera completada cuando su entregable existe y cumple criterios de aceptación, no cuando termina una lista de tareas.

## M0 — Fundamentos del repositorio

**Estado:** completado.

- Configuración Gradle y catálogo centralizado.
- Identidad de aplicación, tema y navegación de tres destinos.
- Documentación de alcance, arquitectura, seguridad y Espectro.
- Gradle Wrapper verificado.
- Integración continua para build, lint y pruebas unitarias e instrumentadas.

## M1 — Sistema visual y experiencia de navegación

**Estado:** en progreso.

- Refinar Inicio, Descubrir y Personal.
- Píldora inferior flotante y botón Inicio central.
- Componentes reutilizables de búsqueda, filtros, carátulas, tarjetas y estados vacíos.
- Adaptación a diferentes densidades, tamaños y orientación compatible.

## M2 — Datos locales y biblioteca

**Estado:** primera implementación integrada.

- [x] Esquemas Room v1 y v2 versionados: catálogo, entrada personal, eventos de visionado e índice de resultados por consulta.
- [x] Separación de metadatos y datos personales.
- [x] Estados Pendiente y Vista.
- [x] Valoraciones enteras de 1 a 10.
- [x] Eventos de visionado repetido.
- [x] Snapshot JSON Room v1 exportado y versionado.
- [x] CI con prueba instrumentada de ejecución del snapshot SQL en SQLite.
- [x] Migración incremental Room 1→2 validada con estado, valoración y visionados existentes.
- [x] Búsqueda y selección TMDB desde Descubrir.
- [ ] Listas personales y orden manual.
- [ ] Exportación e importación de respaldo.

## M3 — TMDB

- [x] Pantalla Ajustes para API Key v3 o API Read Access Token.
- [x] Almacenamiento cifrado local con AES-GCM y Android Keystore.
- [x] Pruebas instrumentadas de guardar, leer, reemplazar y borrar credenciales.
- [x] Cliente HTTP inicial con OkHttp, autenticación y errores sanitizados.
- [x] Métodos del cliente para búsqueda de películas y series.
- [x] Conectar búsqueda y resultados de catálogo a Room y Descubrir.
- [x] Configuración de imágenes, pósteres y fondos en el cliente.
- [ ] Detalles, créditos, géneros y filtros.
- [x] Caché persistente inicial del catálogo y caché de imágenes en disco.
- [x] Estados de carga, resultados vacíos, credenciales ausentes y conectividad.
- [ ] Política de actualización avanzada, paginación y limpieza de caché.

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

## M6 — Distribución

- Configuración de firma sin secretos en Git.
- Build release reproducible.
- Automatización de GitHub Releases.
- Notas de versión, APK y suma SHA-256.
- Procedimiento de instalación y actualización.

## Prioridad actual

Completar la experiencia de detalle y filtros del catálogo, después avanzar Espectro con datos locales y evaluación honesta. Mantener las migraciones incrementales y nunca permitir que una actualización de metadatos altere estados, valoraciones, notas o visionados personales.
