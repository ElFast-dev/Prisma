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
- Interfaces de repositorio que no exponen Retrofit ni Room.

### Datos

- Room / SQLite para catálogo persistido, biblioteca personal y visionados.
- DataStore para preferencias de interfaz y configuración no secreta.
- Fuente TMDB aislada detrás de un cliente y repositorio de catálogo.
- Mapeadores entre DTO remotos, entidades locales y modelos de dominio.
- Caché de imágenes con política de almacenamiento controlada por la aplicación.

## Separación de catálogo e información personal

No se guarda la valoración dentro de la entidad que representa los metadatos de TMDB.

El primer esquema Room (versión 1) establece:

- catalog_media: identidad interna, identificador TMDB opcional, tipo, título, sinopsis, referencias de imágenes, fecha y puntuación agregada remota.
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

La primera versión de Biblioteca permite añadir títulos manualmente, filtrar entre Todo/Vistas/Pendientes, cambiar estados, valorar de 1 a 10, registrar visionados repetidos y eliminar entradas. La entrada y su primer evento de visionado se escriben en una transacción. Mover una obra de Vista a Pendiente conserva los eventos anteriores.

## Sincronización y conflictos

No se necesita sincronización entre dispositivos en la primera versión. No se introduce un modelo de conflictos distribuido ni un servidor propio. Si en el futuro se añade sincronización, habrá que definir identidad, cifrado, resolución de conflictos y recuperación antes de implementarla.

## Caché

- Los metadatos se almacenan localmente y se actualizan de forma explícita.
- La caché de imágenes debe ser reutilizable y sobrevivir a reinicios.
- El código debe distinguir errores de red, límites de API, ausencia de datos y fallos de decodificación.
- Las políticas de expiración y limpieza se documentarán aunque el proyecto disponga de la autorización específica de caché descrita por su propietario.

## Credenciales

- El usuario introduce su credencial TMDB en Ajustes.
- No se incorpora ninguna credencial por defecto.
- No se guarda en BuildConfig, recursos, preferencias en claro ni logs.
- El secreto se cifra con una clave protegida por Android Keystore.
- La UI permite reemplazar y eliminar la credencial.
- La app debe explicar que la protección local no evita que un dispositivo comprometido o con depuración avanzada revele secretos que el propio usuario introdujo.

## Esquemas y migraciones

Room exporta los esquemas JSON con el Room Gradle Plugin. El esquema inicial versionado está en app/schemas/dev.elfast.prisma.data.local.PrismaDatabase/1.json y se añade como asset de androidTest.

RoomSchemaTest lee ese JSON con el parser JSON del sistema Android, ejecuta el SQL generado en una base SQLite en memoria y verifica las tablas, columnas y claves foráneas con borrado en cascada. Esta comprobación evita depender de MigrationTestHelper mientras la versión de Room usada en el proyecto presenta una incompatibilidad binaria de Kotlin Serialization en esa ruta de prueba.

Esta prueba valida el snapshot v1 exportado, no una migración entre dos versiones. Cuando se introduzca v2, se deberá añadir una migración incremental y una prueba de recorrido con datos representativos que demuestre la conservación de valoraciones, estados y visionados. No se deben usar migraciones destructivas para datos personales reales.

## Escala modular

La primera implementación usa un solo módulo Gradle (:app) con paquetes por responsabilidad. Se extraerán módulos únicamente cuando existan límites estables y beneficios medibles en aislamiento, compilación o pruebas.
