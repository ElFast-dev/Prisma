# Prisma — propuesta de modelo de datos local

**Estado:** propuesta conceptual para revisión; no es un esquema Room aprobado ni una migración implementada.  
**Plataforma:** Android nativo, Kotlin, Room/SQLite y DataStore.  
**Principios:** Local-First, datos personales locales, catálogo TMDB como metadatos externos y preservación del historial.

El objetivo de este documento es definir las entidades, relaciones, invariantes y operaciones atómicas necesarias para que Biblioteca, Listas, Calendario, Perfil y Espectro trabajen sobre los mismos datos sin duplicar estados ni borrar accidentalmente información personal. Los flujos de pantalla relacionados están en `FILTERS_LIBRARY_PROFILE_DESIGN.md`; las señales y el cálculo local de Espectro se desarrollan en `SPECTRE_V1_DESIGN.md`; las decisiones aprobadas y las pendientes se registran en `DECISIONS_AND_OPEN_ITEMS.md`.

## 1. Principios del modelo

1. **Identidad separada del catálogo:** una película o serie tiene una identidad local estable y un identificador TMDB externo.
2. **Tipo explícito:** Película y Serie son tipos distintos, incluso cuando comparten un mismo número de ID remoto.
3. **Historial como eventos:** cada visionado es un hecho independiente; repetir un título no crea otro título de biblioteca.
4. **Datos personales separados de metadatos:** ratings, eventos, listas, planes y preferencias no deben mezclarse con los campos descargados de TMDB.
5. **Eliminación segura:** actualizar o retirar una imagen/metadato remoto nunca debe borrar historial, rating o pertenencias a listas.
6. **Datos derivados reconstruibles:** logros, estadísticas, afinidades e insights deben poder recalcularse a partir de datos personales y metadatos locales.
7. **Fechas fieles al significado:** una fecha de visionado o de plan es una fecha de calendario elegida localmente; no debe convertirse en otro día por una conversión UTC.
8. **Esquema evolutivo:** toda modificación posterior debe conservar datos mediante migraciones probadas.

## 2. Identidad del contenido

### MediaItem

Representa una película o una serie, no el registro personal de biblioteca.

Campos conceptuales:
- `mediaId`: ID interno estable, clave primaria local.
- `mediaType`: MOVIE o TV.
- `tmdbId`: identificador externo.
- `localizedTitle`, `originalTitle`.
- `overview`.
- `posterPath`, `backdropPath`.
- `originalLanguage`.
- `popularity`, `voteAverage`, `voteCount` (metadatos TMDB, no señales de preferencia personal).
- `metadataLanguage`: idioma en el que se obtuvo la ficha.
- `lastFetchedAt`, `metadataStatus` o campos de frescura equivalentes.

**Clave única recomendada:** combinación `(mediaType, tmdbId)`. No utilizar únicamente el número TMDB como clave global; la identidad de películas y TV pertenece a espacios de endpoint distintos.

### Detalles específicos

Mantener los atributos particulares en relaciones 1:1:
- `MovieDetails(mediaId, releaseDate, runtimeMinutes, collectionId, ...)`.
- `TvDetails(mediaId, firstAirDate, lastAirDate, numberOfSeasons, numberOfEpisodes, status, ...)`.

La ficha común conserva título, sinopsis e imágenes; los campos exclusivos no se rellenan con datos ficticios para el otro tipo. El tiempo real visto de una serie no se deduce de `numberOfEpisodes` ni de la duración total.

### Géneros

Propuesta:
- `Genre(mediaType, tmdbGenreId, localizedName)`.
- `MediaGenre(mediaId, mediaType, tmdbGenreId)`.

La clave de género incluye el tipo, porque los catálogos de géneros de películas y series se consultan por separado. La relación contenido-género es de muchos a muchos.

### Personas y créditos

- `Person(personId, tmdbPersonId, name, profilePath, ...)`.
- `MediaCredit(creditId, mediaId, personId, department, job, character, displayOrder, creditType)`.

Un contenido puede asociarse con muchas personas; una persona puede participar en muchos títulos. La entidad de crédito conserva el rol concreto, el departamento y el orden de presentación. No guardar una única lista de nombres sin su relación y función.

## 3. Metadatos remotos y caché

Los datos TMDB deben tratarse como catálogo remoto cacheado, no como verdad personal.

Entidades/campos que conviene contemplar:
- metadatos de película/serie y sus detalles;
- géneros y créditos;
- colecciones;
- fechas de lanzamiento por país y tipo;
- disponibilidad por proveedor, con región y momento de consulta;
- relación entre ruta TMDB de imagen y archivo local cacheado.

### Fechas regionales de lanzamiento

Una entidad `MediaReleaseDate` debe conservar, como mínimo:
- `mediaId`;
- región ISO 3166-1;
- fecha de lanzamiento como fecha local de calendario;
- tipo de lanzamiento TMDB;
- fuente y fecha de última actualización.

No reducir todas las fechas de estreno a una única fecha universal. Para Calendario se filtra por la región configurada, sin utilizar GPS. Los distintos tipos de estreno no son intercambiables: premiere, estreno limitado, estreno en salas, digital, físico y televisión tienen significados distintos.

### Disponibilidad por proveedor

Si se implementa:
- conservar proveedor, región, tipo de monetización y fecha/hora de consulta;
- no representar una respuesta antigua como disponibilidad actual;
- no asegurar que el propietario está suscrito a un proveedor;
- no convertir la falta de datos en «no disponible».

## 4. Datos personales

### Biblioteca y PendingEntry

La Biblioteca es un agregado personal, no una copia del catálogo completo.

La propuesta actual contempla:
- `PendingEntry`: relación única de un título que está Pendiente.
- `WatchEvent`: uno por cada visionado real.
- **Vistas** se obtiene de títulos con al menos un WatchEvent.
- **Todo** es la unión de títulos con PendingEntry y títulos con WatchEvent, sin duplicar el título.

Un título nunca debe aparecer tres veces en Biblioteca porque se haya visto tres veces.

#### Transición pendiente de confirmar

La propuesta funcional actual es retirar PendingEntry cuando se registra el primer visionado, de modo que el título pase de Pendientes a Vistas. Esto coincide con el comportamiento deseado de la ficha, pero requiere confirmación antes de implementar restricciones definitivas.

Consecuencia que debe decidirse: si se borra el último WatchEvent de un título visto, ¿el título sale de Biblioteca, vuelve a Pendientes o se requiere una acción manual? El esquema no debe codificar silenciosamente una respuesta sin resolver.

Una alternativa más explícita sería una tabla `LibraryEntry` con un estado único, pero duplicaría información si la pertenencia a Vistas también se deriva del historial. No adoptar ambas estructuras sin una necesidad clara.

### WatchEvent

Campos conceptuales:
- `watchEventId` (identificador propio, no derivado del título ni de la fecha);
- `mediaId`;
- `watchedOn` como fecha de calendario local;
- `ratingScore` nullable de 1 a 10, exclusivo de ese visionado;
- `createdAt` como instante técnico;
- `source` (registro manual o finalización de un plan);
- relación opcional con `ViewingPlanItem`;
- snapshot opcional de duración usada en métricas de película.

No imponer unicidad por `(mediaId, watchedOn)`: se deben poder registrar repeticiones incluso el mismo día si el propietario así lo hace. La clave del evento es su propio ID.

**Fecha de calendario:** conservar `watchedOn` como fecha local elegida. No almacenarla únicamente como medianoche UTC ni reconstruirla después con una zona horaria distinta.

### Rating de título y clasificación por visionado

Prisma conserva dos niveles independientes de clasificación personal:

**MediaRating (nota global del título)**
- Una calificación personal vigente por `mediaId`.
- Valor entero 1–10, con fecha de calificación y actualización.
- Puede existir aunque el título no tenga ningún WatchEvent.

**WatchEvent.ratingScore (nota de ese visionado)**
- Entero nullable 1–10 dentro de cada WatchEvent.
- Cada repetición puede tener una nota diferente.
- Puede permanecer null aunque el evento exista.
- No se copia automáticamente desde MediaRating ni actualiza la nota global al editarse.

Reglas obligatorias:
- Clasificar un título no crea un WatchEvent ni cambia Biblioteca.
- Registrar un WatchEvent no obliga a asignar nota.
- Clasificar un WatchEvent no modifica otros eventos ni la nota global del título.
- La nota global y la nota de cada evento son datos diferentes.
- La nota de un evento puede añadirse después, editarse o quitarse sin borrar el evento.
- Eliminar un WatchEvent afecta solo a ese registro; no borra otros eventos, la nota global, las listas ni los metadatos del título.
- Ninguna comparte columna o significado con voteAverage de TMDB.
- Ambas sobreviven a una actualización de metadatos.


### Listas personalizadas

- `PersonalList(listId, name, description, createdAt, updatedAt)`.
- `PersonalListItem(listId, mediaId, position, addedAt)`.

Es una relación muchos-a-muchos con tabla de unión. Restricción única `(listId, mediaId)` para no duplicar un título en la misma lista. `position` permite ordenar manualmente.

Eliminar una lista elimina sus relaciones `PersonalListItem`, no los MediaItem, WatchEvent, MediaRating ni PendingEntry. Quitar un título de una lista solo elimina la relación. **Añadir un título a una lista tampoco crea un WatchEvent, no marca el título como Visto, no lo añade a Pendientes y no crea ni cambia ninguna clasificación.**

Una lista puede tener películas y series, pero la presentación no mezcla sus pósteres por defecto: aplica el filtro de tipo activo.

## 5. Calendario y planes

### ViewingPlan

Representa un plan creado por el propietario:
- `planId`;
- nombre y descripción opcional;
- origen opcional (colección/franquicia);
- modo de orden (estreno, cronológico verificado, recomendado o personalizado);
- fecha de creación y estado general.

### ViewingPlanItem

Representa un elemento de la secuencia:
- `planItemId`;
- `planId`;
- `mediaId`;
- `sequenceIndex`;
- `scheduledOn` como fecha local;
- estado (programado, completado, cancelado, según definición final);
- referencia opcional al WatchEvent creado al completar.

Al marcar un elemento como completado, una transacción debe:
1. crear un WatchEvent;
2. asociar el evento al elemento del plan;
3. cambiar el estado del elemento a completado;
4. actualizar las derivaciones que correspondan.

La operación debe ser idempotente ante toques dobles o reintentos: completar dos veces el mismo elemento no debe crear dos eventos por accidente. Si el propietario corrige la fecha o deshace una finalización, se necesita una regla explícita para el evento asociado; queda pendiente.

### Fechas de estreno y Visionados

Los acontecimientos del Calendario no son una única entidad indistinta:
- Visionado: deriva de WatchEvent.
- Estreno: deriva de metadatos de lanzamiento regional para una película que sigue Pendiente.
- Plan: deriva de ViewingPlanItem.

La UI filtra el tipo de acontecimiento y el tipo de contenido por separado.

### Colecciones y orden narrativo

La colección TMDB y el orden narrativo verificado son conceptos distintos:
- TMDB proporciona una colección y sus partes.
- El orden de lanzamiento se puede obtener de las fechas/registros de estreno.
- El orden cronológico de historia y el recomendado deben tener procedencia editorial verificada.
- El orden personalizado lo define el propietario.

No derivar el orden narrativo del orden del array `parts` recibido desde TMDB.

## 6. Espectro, logros y datos derivados

### InteractionEvent

Los eventos de dominio (WatchEvent, MediaRating, WatchEvent.ratingScore y PendingEntry) son señales primarias y deben mantenerse como datos de negocio.

Se puede añadir una tabla local de interacciones débiles (por ejemplo, abrir una ficha o seleccionar un resultado de búsqueda), pero:
- no debe registrar cada carácter tecleado;
- no debe convertir visitas repetidas a una pantalla en ratings;
- debe tener una política mínima y explícita de retención;
- no debe sincronizarse ni enviarse fuera del dispositivo.

Registrar aperturas de fichas o búsquedas como señales de Espectro sigue pendiente de definir; no convertirlo en analítica exhaustiva por defecto.

### ProfileSignal y TasteProfile

- señales derivadas de eventos y ratings;
- perfiles separados de MOVIE y TV;
- preferencia histórica e interés reciente separados;
- evidencia, volumen y explicación;
- versión del algoritmo y fecha de cálculo.

Son datos derivados y reconstruibles. Si cambia la regla de inferencia o se elimina un evento, se debe poder recalcular el perfil.

### Prediction

Guardar el resultado de una estimación de Espectro con:
- título y tipo;
- calificación prevista (solo cuando sea fiable);
- fecha de cálculo;
- versión del algoritmo;
- suficiencia/confianza cualitativa;
- factores explicables relevantes.

Conservar el momento en que se generó la predicción para poder compararla con una calificación real posterior sin fuga de información.

### Logros y estadísticas

Preferencia recomendada: calcular desde datos fuente cuando el volumen lo permita; si se cachea progreso, debe ser derivado y reconstruible. No guardar como dato fuente contadores que puedan quedar incoherentes después de editar o borrar eventos.

Las métricas deben diferenciar:
- títulos únicos;
- WatchEvents totales;
- repeticiones;
- duración estimada de películas;
- series/temporadas/episodios solo según el nivel de seguimiento realmente registrado.

## 7. Preferencias y estado de interfaz

### DataStore

Adecuado para preferencias pequeñas no relacionales:
- selecciones independientes por destino para Inicio, Descubrir, Biblioteca, Calendario y Perfil (por ejemplo, `homeMediaType`, `discoverMediaType`, `libraryMediaType`, `calendarMediaType`, `profileMediaType`);
- idioma de interfaz y de metadatos;
- región configurada del Calendario/estrenos;
- filtros aplicados por tipo cuando se representen como una preferencia pequeña y tipada;
- preferencias visuales y opciones no secretas.

DataStore no sustituye Room para relaciones, listas grandes, actualizaciones parciales complejas o integridad referencial.

### Room / estado temporal

Room conserva:
- catálogo cacheado que la app utiliza;
- biblioteca, eventos, ratings, listas y planes;
- fechas regionales y otras entidades relacionales;
- snapshots de predicciones y resultados derivados si se guardan.

El estado temporal de UI (texto de búsqueda parcial, hoja abierta, borrador de filtros, índice/scroll) debe restaurarse con APIs de estado de Compose/ViewModel, no añadirse sin criterio a la base de datos de dominio.

La clave TMDB es un secreto, no una preferencia común: su almacenamiento cifrado respaldado por Android Keystore sigue la propuesta de arquitectura existente y queda fuera del modelo de datos funcional.

## 8. Relaciones resumidas

```mermaid
erDiagram
    WATCH_EVENT {
        int ratingScore "nullable 1..10"
    }
    MEDIA_RATING {
        int ratingScore "1..10"
    }
    MEDIA_ITEM ||--o| MOVIE_DETAILS : "detalles de pelicula"
    MEDIA_ITEM ||--o| TV_DETAILS : "detalles de serie"
    MEDIA_ITEM ||--o{ MEDIA_GENRE : "clasificado"
    GENRE ||--o{ MEDIA_GENRE : "incluye"
    MEDIA_ITEM ||--o{ MEDIA_CREDIT : "creditos"
    PERSON ||--o{ MEDIA_CREDIT : "participa"
    MEDIA_ITEM ||--o| PENDING_ENTRY : "pendiente"
    MEDIA_ITEM ||--o{ WATCH_EVENT : "visionados"
    MEDIA_ITEM ||--o| MEDIA_RATING : "nota global"
    PERSONAL_LIST ||--o{ LIST_ITEM : "contiene"
    MEDIA_ITEM ||--o{ LIST_ITEM : "incluido en"
    VIEWING_PLAN ||--o{ PLAN_ITEM : "secuencia"
    MEDIA_ITEM ||--o{ PLAN_ITEM : "programado"
    PLAN_ITEM o|--o| WATCH_EVENT : "completado por"
```

El diagrama muestra relaciones conceptuales, no claves definitivas ni cardinalidades finales de todas las tablas. Room modelará las relaciones mediante claves y tablas de unión, no mediante referencias de objeto anidadas persistidas.

## 9. Índices y restricciones que deben evaluarse

- `MediaItem(mediaType, tmdbId)` único.
- `PendingEntry(mediaId)` único.
- `MediaRating(mediaId)` único: una nota global vigente por título.
- `PersonalListItem(listId, mediaId)` único.
- `PersonalListItem(listId, position)` indexado según la estrategia de orden.
- `WatchEvent(mediaId, watchedOn)` indexado, pero no único.
- `MediaGenre(mediaId, mediaType, tmdbGenreId)` único.
- `MediaCredit(mediaId, personId, department, job)` indexado; permitir múltiples créditos cuando la fuente los distinga.
- `ViewingPlanItem(planId, sequenceIndex)` único dentro del plan si se exige una sola posición por elemento.

La selección definitiva depende de las consultas reales y debe comprobarse con pruebas de Room/SQLite antes de optimizar prematuramente.

## 10. Operaciones que requieren transacciones

**Registrar visionado**
- insertar WatchEvent;
- aplicar la transición pendiente/visto que se apruebe;
- enlazar el elemento de plan si la acción procede de un plan;
- marcar estadísticas/insights derivados para recalcular.

**Completar plan**
- comprobar que el elemento no esté ya completado;
- insertar o recuperar el WatchEvent asociado;
- enlazar el evento;
- marcar el elemento completado.

**Eliminar o corregir visionado**
- modificar o borrar solo el evento fuente seleccionado;
- si se elimina el último WatchEvent, recalcular el estado Vistas; si el título vuelve a Pendientes o sale de Biblioteca sigue pendiente de confirmación;
- invalidar agregados, logros e inferencias dependientes;
- preservar la ficha de catálogo y las listas.

**Editar nota global**
- guardar valor y fecha en MediaRating;
- invalidar predicciones/afinidades dependientes;
- preservar eventos y datos TMDB.

**Clasificar un visionado**
- insertar, actualizar o dejar null solo el `ratingScore` nullable del WatchEvent seleccionado;
- no tocar otros WatchEvents, MediaRating ni Biblioteca.

**Añadir/Quitar título de lista**
- insertar/eliminar únicamente `PersonalListItem`;
- no modificar PendingEntry, WatchEvent, `WatchEvent.ratingScore` ni MediaRating.

**Eliminar lista**
- eliminar relaciones de la lista;
- no tocar biblioteca, WatchEvents, ratings o metadatos.

## 11. Migraciones y preservación de datos

- Activar exportación de esquemas Room desde la primera versión.
- Guardar los JSON de esquema en Git para revisar cambios.
- Usar migraciones incrementales automáticas cuando sean inequívocas y manuales cuando cambie el significado o la estructura.
- Probar las migraciones de versiones anteriores antes de publicar un APK.
- No utilizar una estrategia destructiva de fallback que borre la base local para resolver un fallo de migración.
- Hacer copias de seguridad/exportación local del usuario solo cuando se diseñe expresamente esa función; no subir datos a GitHub.
- No incluir en el repositorio bases de datos de uso real, ratings, historial o listas privadas.

Android recomienda conservar los datos mediante migraciones incrementales y probarlas; los archivos de esquema exportados permiten reproducir y validar la evolución.

## 12. Decisiones pendientes antes del esquema Room v1

1. Definir las claves y migraciones de las preferencias independientes de tipo por sección.
2. Confirmar la transición PendingEntry → Vistas al registrar el primer WatchEvent.
3. Decidir qué ocurre al borrar el último WatchEvent de un título visto.
4. Decidir si Ratings conserva solo la nota vigente o también el historial de cambios.
5. Aprobar qué interacciones débiles se guardan para Espectro y durante cuánto tiempo.
6. Decidir cómo se deshace/corrige la finalización de un elemento de ViewingPlan.
7. Confirmar el alcance de seguimiento de episodios de series.
8. Confirmar qué preferencias de filtros se conservan entre sesiones.

El prototipo actual incluye un modelo temporal `WatchEvent` para probar el flujo, pero no equivale a una entidad Room ni a persistencia duradera. La implementación final requiere entidad con clave propia, rating nullable, DAO/Repository y migraciones probadas.

## 13. Referencias técnicas

### Android / Room / DataStore
- Room: tipos de relaciones y tablas de unión: https://developer.android.com/training/data-storage/room/relationships
- Room: relación uno-a-muchos: https://developer.android.com/training/data-storage/room/relationships/one-to-many
- Room: relación muchos-a-muchos: https://developer.android.com/training/data-storage/room/relationships/many-to-many
- Room: migraciones de base de datos y exportación de esquemas: https://developer.android.com/training/data-storage/room/migrating-db-versions
- DataStore: tipos de preferencias, transacciones y límites frente a Room: https://developer.android.com/topic/libraries/architecture/datastore
- Paging con red y Room: https://developer.android.com/topic/libraries/architecture/paging/v3-network-db

### TMDB
- Detalles de colecciones: https://developer.themoviedb.org/reference/collection-details
- Detalles de temporada y episodios: https://developer.themoviedb.org/reference/tv-season-details
- Descubrir películas y series: https://developer.themoviedb.org/reference/discover-movie y https://developer.themoviedb.org/reference/discover-tv
- Soporte regional: https://developer.themoviedb.org/docs/region-support
