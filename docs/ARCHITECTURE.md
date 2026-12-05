# Arquitectura de Prisma

## Principio general

Prisma será una aplicación **offline-first / Local-First**. Room constituye la fuente de verdad para la información persistente que usa la interfaz. Las fuentes remotas son mecanismos de importación y actualización, no la base de lectura de las pantallas.

## Capas

### Presentación

- Jetpack Compose y Material 3.
- Pantallas organizadas por funcionalidad.
- ViewModels para estado de pantalla y coordinación de casos de uso.
- Sin llamadas HTTP ni acceso SQL desde composables.

### Dominio

- Entidades y reglas independientes del proveedor externo.
- Casos de uso pequeños y verificables.
- Reglas para cambiar estado, valorar, registrar visionados y mantener listas.
- Interfaces de repositorio que no exponen Retrofit ni Room.

### Datos

- Room / SQLite para catálogo persistido, biblioteca personal, visionados, listas y perfil derivado.
- DataStore para preferencias de interfaz y configuración no secreta.
- Fuente TMDB aislada detrás de un cliente y repositorio de catálogo.
- Mapeadores entre DTO remotos, entidades locales y modelos de dominio.
- Caché de imágenes con política de almacenamiento controlada por la aplicación.

### Espectro

- Procesamiento local y determinista de señales personales.
- Perfil de preferencias versionado.
- Generación de características de catálogo.
- Predicción, explicación y calibración separadas de la interfaz.
- Evaluación mediante conjuntos de validación temporales o retrospectivos.

## Separación de catálogo e información personal

No se debe almacenar la valoración dentro de la entidad que representa los metadatos de TMDB.

Modelo conceptual:

- `CatalogItem`: identidad externa, tipo, título, fechas, sinopsis, géneros y referencias de imágenes.
- `PersonalLibraryEntry`: estado personal, puntuación, notas y fechas de alta/actualización.
- `WatchEvent`: un evento por visionado, con fecha propia.
- `UserList` y `UserListItem`: listas y pertenencia ordenada.
- `SpectrumProfile`: versión, señales agregadas y fecha de cálculo.
- `SpectrumPrediction`: obra, puntuación estimada, confianza, explicación y versión del modelo.

Las relaciones deben usar identificadores internos estables y conservar el identificador TMDB como referencia externa. El tipo de contenido también forma parte de la identidad remota para evitar colisiones entre películas y series.

## Flujo de lectura

1. La pantalla observa un Flow proveniente de un repositorio local.
2. Room emite inmediatamente lo que ya existe.
3. Si procede, un caso de uso solicita refresco remoto en segundo plano.
4. La respuesta se valida y mapea.
5. Se actualizan únicamente campos de catálogo.
6. Room vuelve a emitir el estado actualizado.

La UI no debe bloquear esperando a TMDB para pintar la biblioteca.

## Flujo de escritura personal

1. El usuario cambia un estado, valoración, fecha, lista o nota.
2. El caso de uso valida la operación.
3. La transacción local se confirma en Room.
4. La interfaz refleja el nuevo estado.
5. Espectro recibe un evento de aprendizaje después de persistir la operación.

Los fallos de red no afectan este flujo.

## Sincronización y conflictos

No se necesita sincronización entre dispositivos en la primera versión. Por tanto, no se introducirá un modelo de conflictos distribuido ni un servidor propio. Si en el futuro se añade sincronización, habrá que definir identidad, cifrado, resolución de conflictos y recuperación antes de implementarla.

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

## Escala modular

La primera implementación usa un solo módulo Gradle (`:app`) con paquetes por responsabilidad. Se extraerán módulos únicamente cuando existan límites estables y beneficios medibles en aislamiento, compilación o pruebas.
