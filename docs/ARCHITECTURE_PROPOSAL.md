# Prisma — propuesta de arquitectura inicial

**Estado:** propuesta técnica para evolucionar el prototipo Android ya existente; no todas sus capas están implementadas. El qué y el porqué del producto se rigen por `PRD.md`.  
**Restricciones principales:** aplicación Android nativa para teléfonos exclusivamente, de uso personal y no comercial, Local-First y con un repositorio de código público.

## 1. Plataforma confirmada

La plataforma está decidida: **Android nativo exclusivamente para teléfonos**. Las tablets no forman parte del alcance.

La implementación utilizará Kotlin y Jetpack Compose. No se incorporarán Kotlin Multiplatform, Compose Multiplatform ni objetivos iOS: no responden al alcance personal acordado y añadirían complejidad sin aportar valor al uso previsto.

La adaptación se centrará en distintos tamaños y orientaciones de teléfonos Android. No se crearán layouts ni navegación específicos para tablets.

## 2. Arquitectura de aplicación propuesta para Android

- **UI:** Jetpack Compose, con estado observable y flujo unidireccional de datos.
- **Navegación:** tres destinos raíz (Personal, Inicio y Descubrir) mediante una píldora flotante inferior de ancho ajustado a su contenido; la píldora solo se representa en esos destinos y se oculta en destinos secundarios. Se implementará como componente propio de Compose, no como una barra de ancho completo, para respetar su forma y comportamiento.
- **Elementos de navegación:** Personal y Descubrir muestran sus nombres; Inicio se representa solo con el icono de casa. Los tres destinos conservan objetivos táctiles accesibles y una descripción semántica para lectores de pantalla.
- **Tipo de contenido:** preferencia única `activeMediaType` (MOVIE/TV), propuesta como estado persistente compartido entre Filtros, Inicio, Descubrir, Biblioteca, Listas y Perfil. Los selectores visibles de las áreas personales deben modificar esa misma preferencia, no mantener copias independientes. Calendario conserva una ampliación local «Todo» explícita. Esta extensión global está pendiente de aprobación y se especifica en `FILTERS_LIBRARY_PROFILE_DESIGN.md`. Los repositorios y consultas TMDB siguen separados por endpoint y tipo.
- **Biblioteca:** separada por tipo (Películas o Series) y después por estado (Todo, Vistas o Pendientes); «Todo» solo afecta al tipo actualmente elegido.
- **Cuadrícula Descubrir:** cuadrícula vertical perezosa con número de columnas adaptable al ancho disponible; se evaluará `LazyVerticalGrid` con `GridCells.Adaptive` manteniendo proporción de póster y tamaño mínimo legible. Un ancho mínimo inicial cercano a 104 dp puede servir para probar la referencia de tres pósteres en teléfonos con márgenes compactos, pero no es una medida aprobada y debe validarse en varios anchos reales.
- **Adaptación móvil:** layouts que se ajusten al ancho y alto reales de la ventana del teléfono, incluyendo orientación y ventanas redimensionadas, sin introducir navegación ni paneles diseñados para tablets.
- **Barras e insets:** barra superior y píldora inferior deben respetar los insets del sistema y reservar espacio de contenido para evitar solapamientos.
- **Presentación:** ViewModels por pantalla o área funcional.
- **Dominio:** reglas de biblioteca, visionados, listas, recomendaciones y predicciones de Espectro.
- **Datos:** repositorios que separan la interfaz de las fuentes de datos.
- **Persistencia:** Room sobre SQLite como fuente local de verdad.
- **Preferencias duraderas:** DataStore para `activeMediaType`, filtros aplicados, idioma y preferencias no secretas; el borrador temporal de Filtros y el estado de navegación se restauran mediante el mecanismo adecuado de estado de UI.
- **Clave API:** cifrado local con una clave protegida por Android Keystore; guardar únicamente el texto cifrado en almacenamiento privado.
- **Concurrencia:** Kotlin Coroutines y Flow.
- **Trabajo diferido:** WorkManager solo para tareas que deban sobrevivir al cierre de la app o al reinicio del dispositivo.

La UI no debe consultar directamente TMDB ni acceder directamente a DAOs. Debe consumir estado publicado por la capa de presentación, que a su vez utiliza repositorios.

La navegación debe distinguir destinos raíz y destinos secundarios. El estado de selección de la píldora pertenece al nivel raíz; al navegar a una ficha o subsección se oculta la píldora sin perder el destino al que debe regresar la acción Atrás. La visibilidad de la píldora debe derivarse del destino actual, no gestionarse con estados visuales independientes que puedan desincronizarse.

La cuadrícula Descubrir debe virtualizar los elementos para catálogos grandes y no componer todos los pósteres a la vez. Debe conservar la posición de desplazamiento y los filtros al entrar en una ficha y regresar, cuando corresponda al flujo de navegación.

Para listas de catálogo paginadas, evaluar Paging + RemoteMediator: la red introduce páginas en Room y la UI consume el origen local. La clave de caché debe distinguir tipo, filtros, ordenación, idioma/región y página para evitar mezclar resultados de consultas diferentes.

Las subsecciones de Personal se organizan como destinos secundarios: Biblioteca (Vistas y Pendientes como estados del catálogo), Calendario (WatchEvent agrupados por fecha y estrenos futuros de películas Pendientes), Listas (solo listas personalizadas) y Perfil (logros, agregados de actividad y TasteProfile). El diseño está detallado en `PERSONAL_SECTION_DESIGN.md` y `CALENDAR_PROFILE_DESIGN.md`. La fecha de un WatchEvent debe preservarse como fecha de calendario local cuando no se ha capturado una hora exacta; no tratarla como un instante UTC que pueda cambiar de día por conversión de zona horaria.

## 3. Principio Local-First

Para las entidades gestionadas por el usuario, la operación local debe ser inmediata:
- guardar o modificar listas;
- registrar o corregir visionados;
- clasificar;
- consultar historial;
- modificar preferencias;
- actualizar el perfil local de Espectro.

Para metadatos remotos:
1. consultar lo ya guardado localmente;
2. mostrar los datos disponibles;
3. solicitar actualización a TMDB cuando exista conexión y sea conveniente;
4. persistir la respuesta;
5. publicar la actualización desde el repositorio local.

Una caída de TMDB no debe borrar ni invalidar el contenido ya almacenado.

## 4. Integración TMDB

Encapsular la API en una fuente remota independiente del resto de la aplicación.

Responsabilidades:
- autenticación con la clave configurada por el usuario;
- selección del idioma de metadatos;
- consulta de películas, series, personas, créditos, colecciones e imágenes;
- consulta de proveedores de disponibilidad;
- interpretación de respuestas incompletas y errores HTTP;
- respeto a límites de consultas y reintentos prudentes;
- persistencia local de los resultados.

Los modelos de respuesta de TMDB no deben convertirse directamente en modelos de dominio. Una capa de mapeo evita que cambios en la API contaminen la lógica personal o la base de datos.

La disponibilidad de streaming es información regional y temporal: debe conservarse su fecha de consulta y refrescarse cuando haya conexión, sin tratarla como verdad permanente.

## 5. Diseño de datos inicial

Entidades conceptuales a considerar:
- MediaItem: identidad interna, tipo (película/serie) y vínculo con TMDB.
- MovieDetails / SeriesDetails: atributos específicos.
- Person: persona del reparto o equipo.
- MediaCredit: relación entre contenido y persona, con rol y orden.
- Collection: saga o colección.
- PendingEntry: estado Pendiente de un título en Biblioteca; no es una lista personalizada.
- WatchEvent: un evento por cada visionado, con fecha local preservada; varios eventos pueden pertenecer al mismo título.
- Rating: calificación personal y fecha de modificación.
- PersonalList y PersonalListItem: listas creadas por el propietario, independientes de Vistas/Pendientes; la presentación respeta el filtro de Películas/Series.
- MovieReleaseDate: fechas de lanzamiento por región y tipo, con fecha de última actualización.
- Franchise y FranchiseEntry: saga/continuidad y elementos con orden de estreno, orden narrativo verificado y procedencia del dato.
- ViewingPlan y ViewingPlanItem: plan de visionado creado por el propietario, con título, secuencia, fecha local y estado.
- AchievementProgress: progreso de logros calculado localmente a partir de eventos y metadatos.
- TasteProfile / TasteInsight / ProfileKnowledge: preferencias diferenciadas para películas y series, explicaciones y dimensiones de conocimiento de Espectro.
- InteractionEvent: señales de actividad relevantes para Espectro.
- UserPreference: preferencias e idioma de la aplicación.
- CachedImage: referencia local y metadatos de imágenes descargadas.

Este es un mapa conceptual. El modelo detallado de entidades, relaciones, restricciones, transacciones y migraciones se documenta en `DATA_MODEL_PROPOSAL.md`. El esquema final debe normalizarse y revisarse antes de implementar migraciones.

## 6. Espectro como módulo desacoplado

Espectro debe depender de interfaces y modelos propios, no de pantallas ni de clases de red de TMDB.

Flujo propuesto:
1. La aplicación registra eventos relevantes de uso.
2. Un normalizador convierte esos eventos en señales con significado.
3. Un extractor combina señales del usuario y características del catálogo.
4. Un modelo local estima afinidades y calificaciones probables.
5. Un ranker genera recomendaciones considerando relevancia, diversidad y contenido ya visto.
6. El resultado se evalúa frente a calificaciones reales posteriores.

Separar:
- señales observadas;
- preferencias inferidas;
- predicciones;
- decisiones de ranking.

No se debe entrenar con cualquier interacción indiscriminadamente. Una apertura de ficha, por ejemplo, es una señal débil de interés, no una calificación positiva.

La primera versión de Espectro debe ser explicable, evaluable y suficientemente simple para constituir una línea base. No se seleccionará un modelo avanzado antes de definir los eventos y los criterios de evaluación.

Espectro mantendrá perfiles diferenciados para Películas y Series. El Perfil mostrará un indicador de conocimiento útil (amplitud, profundidad de señales, consistencia y evolución temporal), sin afirmar que un gusto no explorado sea un gusto negativo ni exigir tareas de entrenamiento. El diseño está documentado en `MEDIA_TYPE_AND_SPECTRE_PROFILE.md`; la propuesta de señales, línea base, ranking y evaluación local se detalla en `SPECTRE_V1_DESIGN.md`.

Las conclusiones del perfil deben distinguir datos observados, patrones calculados, inferencias de gusto y predicciones. «Más visto» no equivale a «favorito». Una apertura de ficha es una señal débil y no debe incrementar por sí sola una afinidad positiva.

## 7. Protección de datos y repositorio público

- La clave personal de TMDB nunca entra en Git.
- No guardar claves en BuildConfig, recursos, ejemplos reales o archivos de entorno versionados.
- No registrar la clave en logs, errores ni analítica.
- Excluir bases de datos, respaldos, exportaciones personales y archivos privados mediante `.gitignore`.
- Utilizar un mecanismo cifrado respaldado por Android Keystore para secretos locales.
- DataStore puede guardar ajustes no secretos; no debe suponerse que por sí solo cifra un token.
- No incorporar telemetría por defecto.
- Mantener la documentación pública libre de datos de usuario y de comunicaciones privadas de autorización.

## 8. Resiliencia y almacenamiento

- Room es la fuente de verdad para la biblioteca y los datos locales.
- Las respuestas remotas se actualizan en transacciones apropiadas.
- Los errores remotos no deben sobrescribir datos válidos con valores vacíos.
- Distinguir explícitamente entre dato desconocido, no disponible y valor vacío.
- Las imágenes deben almacenarse en caché local, con gestión de espacio en disco separada de la política de retención autorizada.
- Las actualizaciones diferidas deben ser cancelables, reintentables y respetar las condiciones de conectividad.

## 9. Organización inicial sugerida

Mantener un proyecto sencillo al principio; separar módulos Gradle solo cuando el tamaño o los límites de dominio lo justifiquen.

Posible organización lógica:
- app
- core/model
- core/database
- core/network
- core/designsystem
- feature/feed
- feature/details
- feature/library
- feature/lists
- feature/settings
- feature/search
- feature/spectre

No es necesario crear todos estos módulos en la primera iteración. La estructura final dependerá del alcance confirmado y del prototipo visual aprobado.

## 10. Secuencia técnica recomendada

1. Consultar `PRD.md` y confirmar los requisitos que gobiernan cada incremento.
2. Mantener el prototipo Android existente como base; no recrear el proyecto ni su navegación desde cero.
3. Implementar Room, DataStore, repositorios y ViewModels sobre el proyecto actual.
4. Priorizar los datos personales: Biblioteca, WatchEvent, Rating, Listas y persistencia tras reiniciar.
5. Conectar TMDB mediante la clave personal protegida y una caché local resistente a fallos.
6. Sustituir progresivamente el catálogo y arte de demostración por datos e imágenes reales.
7. Completar Biblioteca, Calendario, planes, Perfil y ficha con datos persistentes.
8. Añadir Espectro por etapas y evaluarlo cuando exista historial suficiente.
9. Mantener GitHub Actions como mecanismo de compilación y pruebas; entregar APKs debug en hitos funcionales para prueba desde el teléfono.
10. Configurar firma estable y GitHub Releases cuando la persistencia y el proceso de actualización estén listos y el propietario lo apruebe.

## 11. Referencias técnicas oficiales

- Android: recomendaciones de arquitectura — https://developer.android.com/topic/architecture/recommendations
- Android: arquitectura offline-first — https://developer.android.com/topic/architecture/data-layer/offline-first
- Android: paginación combinada de red y Room — https://developer.android.com/topic/libraries/architecture/paging/v3-network-db
- Android: guardar estado de UI en Compose — https://developer.android.com/develop/ui/compose/state-saving
- Android: Room — https://developer.android.com/jetpack/androidx/releases/room
- Android: relaciones Room — https://developer.android.com/training/data-storage/room/relationships
- Android: migraciones Room — https://developer.android.com/training/data-storage/room/migrating-db-versions
- Android: DataStore — https://developer.android.com/topic/libraries/architecture/datastore
- Android: trabajo persistente con WorkManager — https://developer.android.com/develop/background-work/background-tasks/persistent
- Android: ejemplo de cifrado de valores de DataStore con Tink y Android Keystore — https://developer.android.com/agents/skills/migration/ios-to-android/references/preferences-datastore
- TMDB: autenticación de aplicación — https://developer.themoviedb.org/docs/authentication-application
- TMDB: introducción a la API — https://developer.themoviedb.org/docs/getting-started
- Patrones de lista-detalle y comportamiento en ventanas compactas: https://developer.android.com/develop/adaptive-apps/guides/list-detail
- Fechas de lanzamiento por película en TMDB: https://developer.themoviedb.org/reference/movie-release-dates
- Soporte regional de fechas TMDB: https://developer.themoviedb.org/docs/region-support
- Permiso de notificaciones Android 13+: https://developer.android.com/develop/ui/compose/notifications/notification-permission
- Fechas y tipos de lanzamiento por región: https://developer.themoviedb.org/docs/region-support
- Colecciones de películas: https://developer.themoviedb.org/reference/collection-details
- GitHub Releases y notas de versión: https://docs.github.com/en/repositories/releasing-projects-on-github/about-releases
- Firma de APK: https://developer.android.com/studio/publish/app-signing
- Verificación de APK: https://developer.android.com/tools/apksigner
- Navigation bar en Jetpack Compose: https://developer.android.com/develop/ui/compose/components/navigation-bar
- Lazy lists y lazy grids en Compose: https://developer.android.com/develop/ui/compose/lists
- Window insets en Compose: https://developer.android.com/develop/ui/compose/system/insets-ui
