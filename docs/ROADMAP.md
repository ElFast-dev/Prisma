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

- [x] Esquema Room v1 con catálogo, entrada personal y eventos de visionado.
- [x] Separación de metadatos y datos personales.
- [x] Estados Pendiente y Vista.
- [x] Valoraciones enteras de 1 a 10.
- [x] Eventos de visionado repetido.
- [x] Pruebas instrumentadas de persistencia y estructura SQL.
- [ ] Migraciones Room con datos reales entre versiones.
- [ ] Búsqueda y selección TMDB desde Descubrir.
- [ ] Listas personales y orden manual.
- [ ] Exportación e importación de respaldo.

## M3 — TMDB

- [x] Pantalla Ajustes para API Key v3 o API Read Access Token.
- [x] Almacenamiento cifrado local con AES-GCM y Android Keystore.
- [x] Pruebas instrumentadas de guardar, leer, reemplazar y borrar credenciales.
- [ ] Cliente HTTP, autenticación y errores (implementación inicial en revisión).
- [ ] Conectar búsqueda y títulos populares de películas y series a Descubrir.
- [ ] Guardar resultados del catálogo en Room sin sobrescribir datos personales.
- [ ] Detalles, créditos, géneros, imágenes y filtros.
- [ ] Caché persistente de metadatos e imágenes y gestión de errores / límites.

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

Cerrar las pruebas del almacenamiento seguro y el flujo de Ajustes; después conectar el cliente TMDB y la búsqueda a la base de datos local.
