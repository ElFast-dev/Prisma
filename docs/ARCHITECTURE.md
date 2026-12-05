# Arquitectura de Prisma

## Principio general

Prisma es una aplicación **Local-First**. Room constituye la fuente de verdad para la información personal persistente. Las fuentes remotas son mecanismos de importación y actualización de catálogo, nunca la fuente de lectura de la biblioteca.

## Capas

### Presentación

- Jetpack Compose y Material 3.
- Pantallas organizadas por funcionalidad.
- ViewModels para estado de pantalla y coordinación de casos de uso.
- Sin llamadas HTTP ni acceso SQL desde composables.
- Las pantallas observan flujos del repositorio local.

### Dominio

- Entidades y reglas independientes del proveedor externo.
- Tipos explícitos para medio (MOVIE, SERIES), estado (WATCHED, PLANNED) y filtros.
- Validación de valoraciones personales enteras en el rango 1–10.
- Interfaces de repositorio que no exponen clientes HTTP ni Room.

### Datos

- Room / SQLite para catálogo persistido, índices exactos de resultados por consulta, biblioteca personal y visionados.
- DataStore para preferencias de interfaz no sensibles.
- Android Keystore + AES-GCM para secretos locales como la credencial TMDB.
- Cliente TMDB aislado detrás de un repositorio de catálogo.
- Mapeadores entre DTO remotos, entidades locales y modelos de dominio.
- Caché de imágenes persistente para carteles y fondos.

## Separación de catálogo e información personal

No se guarda la valoración dentro de la entidad que representa los metadatos de TMDB.

El esquema Room v2 amplía el catálogo sin alterar las tablas personales. La migración 1→2 añade `catalog_query_results`, una relación que conserva el orden de cada búsqueda o lista popular y la fecha de descarga.

- catalog_media: identidad interna, identificador TMDB opcional, tipo, título, sinopsis, referencias de imágenes, fecha y puntuación agregada remota.
- catalog_query_results: relación entre ficha, tipo, clave normalizada de búsqueda (vacía para populares), posición y fecha de descarga.
- library_entries: relación única entre un medio y la biblioteca personal, estado, valoración personal de 1 a 10, notas y marcas temporales.
- watch_events: un evento por visionado, fecha propia, valoración opcional y notas. Una obra puede tener múltiples eventos.

La identidad de catálogo se compone del identificador externo y el tipo de medio. Películas y series no colisionan aunque compartan un identificador numérico. Las fichas introducidas manualmente pueden existir sin identificador TMDB y recibirlo cuando se implemente la vinculación al catálogo.

Las relaciones personales usan claves internas estables. Eliminar una entrada de la biblioteca elimina sus eventos por cascada; no modifica otras fichas de catálogo.

## Flujo de lectura

1. La pantalla observa un Flow proveniente de un repositorio local.
2. Room emite lo que ya existe, sin esperar a la red.
3. Si procede, un caso de uso solicita refresco remoto.
4. La respuesta se valida y mapea.
5. Se actualizan únicamente campos de catálogo.
6. Room vuelve a emitir el estado actualizado.

La UI no debe bloquear esperando a TMDB para pintar la biblioteca.

## Flujo de escritura personal

1. El usuario cambia un estado, valoración, fecha, lista o nota.
2. El caso de uso valida la operación.
3. Una transacción local se confirma en Room.
4. La interfaz observa el nuevo estado mediante Flow.
5. Espectro recibirá señales de aprendizaje después de persistir la operación.

La Biblioteca permite añadir títulos manualmente, filtrar entre Todo/Vistas/Pendientes, cambiar estados, valorar de 1 a 10, registrar visionados repetidos y eliminar entradas. La entrada y su primer evento de visionado se escriben en una transacción. Mover una obra de Vista a Pendiente conserva los eventos anteriores.

## Credenciales de TMDB

La pantalla Ajustes permite guardar una API Key v3 o un API Read Access Token. Se recomienda el token Bearer porque TMDB lo admite en las API v3 y v4.

El secreto se guarda como ciphertext AES-GCM en preferencias privadas. La clave AES de 256 bits se genera y conserva en Android Keystore; el archivo de preferencias solo contiene el IV y el texto cifrado en Base64. Se utiliza AAD fija para vincular el ciphertext al propósito de la credencial. No se escribe el secreto en logs, BuildConfig, recursos ni archivos del repositorio.

La pantalla no vuelve a leer el secreto para mostrarlo: solo presenta el tipo de credencial configurada. El usuario puede reemplazarlo o eliminarlo. La protección del Keystore reduce la exposición en reposo, pero no evita que un dispositivo comprometido o una app ejecutándose bajo depuración avanzada inspeccione secretos durante su uso.

La API Key v3 necesita viajar como parámetro de autenticación en la URL; el cliente HTTP deberá desactivar los logs de URL/cabeceras y sanear mensajes de error. El token Bearer se enviará en Authorization y es el método recomendado.

## Cliente HTTP de TMDB

El acceso al catálogo está encapsulado en `TmdbApiClient`, que utiliza OkHttp. No se incorpora un interceptor de logging HTTP. La aplicación envía el API Read Access Token como `Authorization: Bearer`; cuando el usuario selecciona API Key v3, se añade como parámetro `api_key` de la consulta. Los errores no conservan el texto de excepciones de red ni muestran la URL autenticada.

Los endpoints iniciales son búsqueda y popular de películas y series, además de configuración de imágenes. Las consultas se localizan en español (`es-ES`) y la región inicial de presentación/disponibilidad es Panamá (`PA`); la región solo se envía en los endpoints que la admiten. La búsqueda de contenido adulto queda desactivada por defecto.

El cliente distingue credenciales ausentes o rechazadas, límite HTTP 429 (incluyendo `Retry-After` cuando existe), errores HTTP, indisponibilidad temporal y fallos de conexión. No reintenta indefinidamente ni bloquea la lectura local. Las redirecciones HTTP están desactivadas para no arrastrar credenciales a otros hosts.

Las rutas de imagen se construyen con el `secure_base_url` y los tamaños devueltos por `/configuration`, junto con `poster_path` o `backdrop_path` obtenidos de TMDB. La configuración pública de imágenes se conserva localmente y se renueva cada 30 días. La caché de carteles de Coil utiliza memoria y disco, con un límite de almacenamiento para no consumir el espacio del dispositivo sin control.

Los resultados de búsqueda y las listas populares se almacenan en `catalog_media`. El DAO actualiza cada ficha usando su clave primaria interna estable: no utiliza inserciones con conflicto `REPLACE`, ya que reemplazar una fila padre con claves foráneas `ON DELETE CASCADE` podría eliminar entradas personales e historial. Las valoraciones, estados y eventos de visionado no se actualizan desde TMDB.

Al añadir desde Descubrir, una transacción comprueba primero si ya existe una entrada personal. Si existe, la operación no altera su estado, nota ni eventos; si no existe, crea la entrada y, para el estado Vista, el primer evento de visionado. La cuadrícula muestra únicamente carteles; al seleccionar una obra, la ficha permite añadirla como pendiente o vista.

## Sincronización y conflictos

No se necesita sincronización entre dispositivos en la primera versión. No se introduce un modelo de conflictos distribuido ni un servidor propio. Si en el futuro se añade sincronización, habrá que definir identidad, cifrado, resolución de conflictos y recuperación antes de implementarla.

## Caché

- Los metadatos se almacenan localmente y se actualizan de forma explícita.
- La caché de imágenes debe ser reutilizable y sobrevivir a reinicios.
- El código debe distinguir errores de red, límites de API, ausencia de datos y fallos de decodificación.
- La expiración y la limpieza no deben borrar datos personales del historial.

## Esquemas y migraciones

Room exporta los esquemas JSON con el Room Gradle Plugin. Los snapshots Room v1 y v2 están versionados en `app/schemas/dev.elfast.prisma.data.local.PrismaDatabase/` y se añaden como assets de androidTest. La migración 1→2 crea únicamente el índice relacional del catálogo; no modifica ni recrea `catalog_media`, `library_entries` o `watch_events`.

`RoomSchemaTest` lee los JSON exportados, ejecuta el SQL generado en SQLite en memoria y verifica tablas, columnas, índices y claves foráneas con borrado en cascada. `RoomMigrationTest` crea una base v1 a partir de su snapshot, inserta una película valorada y un evento de visionado, ejecuta Room con la migración 1→2 y comprueba que esos datos personales siguen intactos y que la nueva tabla está disponible.

Toda evolución posterior debe añadir una migración incremental y una prueba de recorrido con datos representativos. No se deben usar migraciones destructivas para datos personales reales.

## Escala modular

La primera implementación usa un solo módulo Gradle (:app) con paquetes por responsabilidad. Se extraerán módulos únicamente cuando existan límites estables y beneficios medibles en aislamiento, compilación o pruebas.
