# Prisma — propuesta de arquitectura inicial

**Estado:** propuesta técnica; no es todavía una decisión de implementación.  
**Restricciones principales:** aplicación Android nativa para teléfonos exclusivamente, de uso personal y no comercial, Local-First y con un repositorio de código público.

## 1. Plataforma confirmada

La plataforma está decidida: **Android nativo exclusivamente para teléfonos**. Las tablets no forman parte del alcance.

La implementación utilizará Kotlin y Jetpack Compose. No se incorporarán Kotlin Multiplatform, Compose Multiplatform ni objetivos iOS: no responden al alcance personal acordado y añadirían complejidad sin aportar valor al uso previsto.

La adaptación se centrará en distintos tamaños y orientaciones de teléfonos Android. No se crearán layouts ni navegación específicos para tablets.

## 2. Arquitectura de aplicación propuesta para Android

- **UI:** Jetpack Compose, con estado observable y flujo unidireccional de datos.
- **Navegación:** tres destinos raíz (Personal, Inicio y Descubrir) mediante una píldora flotante inferior de ancho ajustado a su contenido; la píldora solo se representa en esos destinos y se oculta en destinos secundarios. Se implementará como componente propio de Compose, no como una barra de ancho completo, para respetar su forma y comportamiento.
- **Elementos de navegación:** Personal y Descubrir muestran sus nombres; Inicio se representa solo con el icono de casa. Los tres destinos conservan objetivos táctiles accesibles y una descripción semántica para lectores de pantalla.
- **Tipo de contenido:** preferencias `MediaType` independientes por destino: Inicio, Descubrir, Biblioteca, Calendario y Perfil conservan su propia selección Películas/Series, conforme a FIL-06. Cada valor se persiste/restaura sin propagarse a otros destinos. La búsqueda de Inicio y Descubrir es una excepción: consulta ambos tipos y presenta resultados identificados por tipo, conforme a NAV-03. Las listas muestran todos los títulos añadidos, películas y series, conforme a LIST-04. Calendario puede ofrecer «Todo» como ampliación local explícita de su agenda; no se comparte con otros destinos. Los repositorios y consultas TMDB siguen separados por endpoint y tipo.
- **Biblioteca:** separada por tipo (Películas o Series) y después por estado (Todo, Vistas o Pendientes); «Todo» solo afecta al tipo actualmente elegido.
- **Cuadrícula Descubrir:** cuadrícula vertical perezosa con número de columnas adaptable al ancho disponible; se evaluará `LazyVerticalGrid` con `GridCells.Adaptive` manteniendo proporción de póster y tamaño mínimo legible. Un ancho mínimo inicial cercano a 104 dp puede servir para probar la referencia de tres pósteres en teléfonos con márgenes compactos, pero no es una medida aprobada y debe validarse en varios anchos reales.
- **Adaptación móvil:** layouts que se ajusten al ancho y alto reales de la ventana del teléfono, incluyendo orientación y ventanas redimensionadas, sin introducir navegación ni paneles diseñados para tablets.
- **Barras e insets:** barra superior y píldora inferior deben respetar los insets del sistema y reservar espacio de contenido para evitar solapamientos.
- **Presentación:** ViewModels por pantalla o área funcional.
- **Dominio:** reglas de biblioteca, visionados, listas, recomendaciones y predicciones de Espectro.
- **Datos:** repositorios que separan la interfaz de las fuentes de datos.
- **Persistencia:** Room sobre SQLite como fuente local de verdad.
- **Preferencias duraderas:** DataStore para las selecciones independientes por destino (por ejemplo, `homeMediaType`, `discoverMediaType`, `libraryMediaType`, `calendarMediaType` y `profileMediaType`), filtros aplicados, idioma y preferencias no secretas. El borrador temporal de Filtros y el estado de navegación se restauran mediante el mecanismo adecuado de estado de UI.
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

1. Completar y aprobar el diseño visual detallado para teléfonos Android, respetando la dirección y navegación ya confirmadas.
2. Definir eventos de usuario, modelo de datos y límites de Espectro v1.
3. Crear el proyecto Android nativo en Kotlin, configuración reproducible y CI básico.
4. Implementar la estructura de navegación raíz, la píldora contextual y el esqueleto adaptable de Inicio y Descubrir.
5. Implementar base de datos local y pruebas de persistencia.
6. Implementar configuración protegida de TMDB y cliente remoto.
7. Entregar una primera versión navegable y probarla.
8. Desarrollar Feed de Inicio, cuadrícula Descubrir y ficha audiovisual por iteraciones.
9. Incorporar Biblioteca, Calendario, Listas, Perfil, visionados, clasificación y disponibilidad.
10. Añadir Espectro por etapas, midiendo predicciones y calidad de recomendaciones.
11. Automatizar la compilación Release, firma, verificación, checksum y borrador de GitHub Release cuando exista un proyecto compilable, según `RELEASE_PROCESS.md`.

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

## 12. Evaluación técnica actualizada — 8 de diciembre de 2026

Esta sección registra versiones y decisiones técnicas candidatas observadas en documentación oficial a la fecha indicada. **Es una evaluación técnica, no una aprobación de producto ni una orden de actualizar todas las dependencias a la vez.** Antes de incorporar cada biblioteca, se verificará su compatibilidad con AGP 9.5.3, Kotlin 2.5.0, Compose y compileSdk 37, y se ejecutará CI.

### Navegación: evaluar Navigation 3

La candidata para evaluar es **Navigation 3 1.2.2**, versión estable publicada el 18 de noviembre de 2026. La versión 1.2.0 pasó a estable el 23 de septiembre y la 1.2.2 incluye una corrección relacionada con entradas compartidas durante una transición de regreso. No se recomienda tomar 1.3.0 alpha para la aplicación.

La razón para evaluarla no es cambiar la navegación visible. Prisma debe conservar exactamente sus tres raíces (Personal, Inicio y Descubrir), la píldora flotante propia y el contenido de las pantallas aprobado. Navigation 3 permitiría:
- una pila independiente para cada destino raíz;
- destinos tipados para fichas, profesionales, colecciones y subsecciones;
- una clave de entrada serializable y pequeña, con IDs y parámetros, no objetos MediaItem completos;
- restauración de cada entrada mediante SaveableStateHolderNavEntryDecorator;
- un ViewModelStoreNavEntryDecorator cuando se introduzcan ViewModels;
- regreso predictivo del sistema Android y transiciones coordinadas.

El patrón oficial de múltiples pilas mantiene un back stack por destino raíz y decora las entradas de cada pila con su propio estado guardable. Es una correspondencia directa con la navegación de Prisma, aunque la migración debe probarse primero con Inicio/Descubrir/Personal y después con la pila de fichas. Conviene incluir un ID de instancia por entrada además del ID del medio: abrir la misma ficha dos veces en una pila debe permitir estados de navegación independientes.

**Decisión técnica propuesta:** mantener el puente de SaveableStateHolder entregado en el PR #1; después de que el propietario evalúe ese APK, preparar un incremento separado para probar Navigation 3 en una rama. No mezclar esa migración con Room ni con un rediseño visual.

### Persistencia: Room 2.8.5 frente a Room 3.0.3

A fecha de esta revisión, Room 2.8.5 y Room 3.0.3 son versiones estables. Room 3 introduce el paquete androidx.room3, generación Kotlin únicamente, KSP obligatorio y operaciones basadas en coroutines; su cambio principal está orientado a Kotlin Multiplatform.

Como Prisma está confirmada exclusivamente para teléfonos Android, **Room 2.8.5 es la opción conservadora recomendada para la primera base de datos**. Mantiene el paquete y el ecosistema Android tradicional, reduce el riesgo de incompatibilidades con bibliotecas que todavía utilizan Room 2.x y cubre las necesidades Local-First del proyecto. Room 3 se debe reconsiderar solo si aporta una ventaja concreta que compense el cambio de API y paquetes; no se elegirá por llevar el número mayor.

La implementación de Room 2 utilizará KSP para procesar el código Kotlin, exportación de esquemas desde la primera versión y pruebas de migración. Se prohíbe un fallback destructivo que elimine la base de datos. Las decisiones de negocio abiertas, en particular LIB-05 y MODEL-05/MODEL-06, deben quedar fuera de restricciones de esquema hasta ser resueltas.

### Preferencias: DataStore 1.3.0

DataStore 1.3.0 es la versión estable publicada el 21 de octubre de 2026. Es adecuado para un conjunto pequeño de preferencias: idioma, preferencias de filtros no relacionales, opciones visuales y estado configurado de cada destino cuando corresponda.

La versión 1.3.0 incorpora datastore-tink y AeadSerializer, que permiten cifrar datos serializados mediante AEAD. Esto no elimina la necesidad de administrar la clave de cifrado de forma segura: la clave secreta de TMDB debe seguir protegida mediante Android Keystore y no debe escribirse en texto plano, BuildConfig o logs. DataStore no sustituirá Room para listas, historial, ratings ni relaciones.

### Catálogo y búsqueda: Paging 3.5.3

Paging 3.5.3 es la versión estable actual de Paging Runtime y Paging Compose. Se reservará para consultas de catálogo que puedan crecer y paginarse, especialmente Descubrir y los carruseles que necesiten cargar más resultados.

La propuesta de lectura es Room como fuente local de UI y RemoteMediator para sincronizar páginas de TMDB con la base local. La clave de cada consulta debe incluir tipo (MOVIE/TV), filtros, orden, idioma y región. No se debe compartir accidentalmente una página de películas con una consulta de series ni reutilizar resultados que correspondan a filtros diferentes.

La búsqueda inmediata y la ficha no necesitan Paging por defecto: deben cargar lo suficiente para responder con rapidez y cancelar consultas anteriores cuando cambie la entrada.

### Red: elegir el cliente antes de implementarlo

Ktor 3.6.2 es la versión estable publicada el 25 de noviembre de 2026. Es un candidato adecuado para una aplicación Kotlin basada en coroutines, pero este documento **no declara Ktor como dependencia aprobada**. Antes de integrarlo debe compararse con una solución basada en OkHttp/Retrofit, considerando cancelación, serialización, pruebas, compatibilidad de Coil y simplicidad de la implementación.

La capa de red debe tener una única configuración HTTP reutilizable, manejo explícito de errores y límites 429, timeouts, cancelación, idioma y región. Las claves se pasan en cabeceras y nunca forman parte de URLs de logs ni mensajes de excepción.

### Compose y dependencias actuales

El proyecto utiliza Compose BOM 2026.09.00. La BOM estable más reciente consultada es **2026.12.00**, publicada el 4 de diciembre de 2026. La BOM sincroniza las versiones de las bibliotecas Compose compatibles; se recomienda actualizarla en un cambio independiente, comprobar todas las pantallas y revisar el resultado de CI antes de actualizar bibliotecas ajenas a Compose.

Lifecycle 2.11.1 es la línea estable actual que se debe evaluar al introducir ViewModels, collectAsStateWithLifecycle y la integración con Navigation 3. No incorporar Lifecycle 2.12 alpha en una build de evaluación.

### Rendimiento medible: Macrobenchmark 1.5.0

Benchmark 1.5.0 es estable desde el 9 de septiembre de 2026 y su última actualización oficial aparece el 2 de diciembre. Cuando los recorridos principales sean suficientemente estables, se recomienda un módulo de Macrobenchmark con:
- StartupTimingMetric para arranque;
- FrameTimingMetric para scroll de Inicio, Descubrir y Biblioteca, y transiciones de ficha;
- percentiles P50/P90/P95/P99 y frameOverrunMs, especialmente P95/P99;
- pruebas con un dispositivo físico representativo; no utilizar resultados de emulador como medida final.

Macrobenchmark no debe bloquear la entrega actual ni añadirse sin recorridos de UI identificables. CI puede ejecutar unit tests, lint y build de forma habitual; las métricas finales de hardware requieren dispositivo físico o laboratorio de dispositivos. El teléfono del propietario seguirá siendo necesario para la aceptación visual y táctil.

### Secuencia de adopción propuesta

1. Evaluar e integrar el PR #1 solo después de la prueba del propietario.
2. Probar Navigation 3 1.2.2 en una rama aislada, conservando los destinos, la píldora y las pantallas.
3. Resolver las decisiones de datos que afecten al esquema y construir Room 2.8.5 con pruebas de migración.
4. Incorporar DataStore 1.3.0 para preferencias pequeñas y proteger los secretos con Android Keystore.
5. Integrar TMDB con un cliente de red elegido mediante comparación breve y añadir Paging 3.5.3 donde la paginación sea necesaria.
6. Añadir Macrobenchmark cuando los recorridos de UI y la fuente de datos sean representativos.
7. Actualizar Compose BOM por separado, no junto con todas las bibliotecas nuevas.

### Referencias oficiales de versiones y patrones

- Navigation 3 y versiones: https://developer.android.com/jetpack/androidx/releases/navigation3
- Receta oficial de Navigation 3 para múltiples pilas: https://developer.android.com/guide/navigation/navigation-3/recipes/multiple-backstacks
- Decoradores y restauración de entradas: https://developer.android.com/guide/navigation/navigation-3/naventrydecorators
- Room 2.x: https://developer.android.com/jetpack/androidx/releases/room
- Room 3 y sus diferencias de API: https://developer.android.com/jetpack/androidx/releases/room3
- DataStore 1.3.0 y cifrado Tink: https://developer.android.com/jetpack/androidx/releases/datastore
- Paging 3.5.3: https://developer.android.com/jetpack/androidx/releases/paging
- Ktor 3.6.2: https://ktor.io/docs/releases.html
- Compose BOM 2026.12.00: https://developer.android.com/develop/ui/compose/bom
- Lifecycle 2.11.1: https://developer.android.com/jetpack/androidx/releases/lifecycle
- Benchmark 1.5.0: https://developer.android.com/jetpack/androidx/releases/benchmark
- Métricas de Macrobenchmark: https://developer.android.com/topic/performance/benchmarking/macrobenchmark-metrics
