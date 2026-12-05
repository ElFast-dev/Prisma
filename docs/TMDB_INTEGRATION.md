# Integración del catálogo TMDB

## Alcance implementado

Prisma conecta el cliente HTTP con Room y la pantalla Descubrir. Las llamadas remotas no se ejecutan desde composables: el ViewModel coordina un repositorio de catálogo que utiliza el cliente TMDB y el DAO local.

Endpoints iniciales:

- \`/search/movie\`: búsqueda por texto de películas.
- \`/search/tv\`: búsqueda por texto de series.
- \`/movie/popular\`: lista popular de películas.
- \`/tv/popular\`: lista popular de series.
- \`/configuration\`: configuración segura de URL y tamaños de imágenes.

## Autenticación

Prisma admite dos credenciales que el usuario introduce desde Ajustes:

1. API Read Access Token: preferida; viaja en \`Authorization: Bearer\`.
2. API Key v3: se añade como parámetro de autenticación \`api_key\` en solicitudes v3.

La credencial no está en código, recursos, BuildConfig, logs o CI. No se añade un interceptor de logging HTTP. Las excepciones de red descartan la causa original para que no expongan una URL autenticada. Las redirecciones están desactivadas.

## Localización y región

- Idioma inicial: \`es-ES\`.
- Región inicial: \`PA\` (Panamá).
- La búsqueda de películas envía \`region\`; la búsqueda de series no lo envía porque ese endpoint no lo documenta.
- La búsqueda desactiva contenido adulto por defecto.
- El texto de búsqueda se limita a 200 caracteres.

Idioma y región tienen funciones diferentes: el idioma solicita metadatos localizados; la región filtra fechas de estreno en endpoints compatibles.

## Caché de catálogo

Los resultados se mapean a \`MediaEntity\` y se escriben en \`catalog_media\`. La consulta local utiliza el tipo de medio y, cuando existe, filtra por título u original title. La interfaz observa Room, por lo que conserva resultados previamente descargados mientras una búsqueda o actualización está en curso y puede mostrarlos sin conexión.

La actualización es deliberadamente conservadora:

- Busca primero la ficha por \`(tmdbId, mediaType)\`.
- Si existe, actualiza sus columnas con \`UPDATE\` manteniendo la clave primaria interna.
- Si no existe, inserta una fila nueva.
- Nunca usa conflicto \`REPLACE\` para fichas del catálogo, porque éstas son padres de entradas personales con borrado en cascada.
- Cada conjunto remoto reemplaza atómicamente sus vínculos query→resultados, no las fichas.
- La clave vacía representa populares; las consultas de texto se mantienen separadas y respetan el orden remoto.
- No elimina filas del catálogo al cambiar de consulta o tipo.

La caché de metadatos es distinta de la biblioteca. Una búsqueda no crea entradas personales automáticamente y no toca estados, notas, valoraciones ni visionados.

## Imágenes

El endpoint de configuración proporciona \`secure_base_url\` y tamaños disponibles. La configuración pública se guarda localmente y se refresca al menos cada 30 días. La ruta de imagen se compone con la base HTTPS, un tamaño permitido y el \`poster_path\` o \`backdrop_path\` devuelto por TMDB. Se rechazan rutas que incluyan segmentos de navegación, query, fragmentos o caracteres de control de ruta.

Coil 3 carga imágenes con OkHttp y mantiene caché de memoria y disco. La caché en disco se limita al 5 % del espacio disponible para evitar consumir el almacenamiento del dispositivo sin límite; el sistema operativo puede eliminar archivos temporales, por lo que el catálogo conserva la ruta y puede volver a descargar el cartel.

## Descubrir

- La búsqueda usa una espera de 350 ms para evitar solicitar cada pulsación.
- Los controles Películas / Series cambian el endpoint.
- Sin búsqueda, se muestran los listados populares.
- La cuadrícula mantiene tres columnas y solo presenta carátulas.
- Al seleccionar una carátula, se muestran los metadatos disponibles y acciones para añadirla a Pendientes o marcarla como Vista.
- Si el título ya pertenece a la biblioteca, Prisma informa al usuario y no modifica su estado, valoración ni historial.
- Los resultados locales continúan observándose aunque falle la red.

## Errores y resiliencia

| Respuesta | Interpretación |
| --- | --- |
| Sin credencial | Pedir al usuario configurarla en Ajustes |
| 401 / 403 | Credencial rechazada; revisar Ajustes |
| 429 | Límite temporal; respetar \`Retry-After\` si viene |
| 408 / 5xx | Servicio/red temporalmente no disponible |
| Otros 4xx | Error de solicitud sin mostrar el cuerpo remoto |
| Fallo de conexión | Mensaje de conectividad, sin URL ni credencial |

Los timeouts iniciales son 10 s de conexión, 20 s de lectura y 30 s por llamada. No se hacen reintentos indefinidos ni se registra contenido autenticado.

## Siguientes pasos

1. Paginación explícita para búsquedas y listados.
2. Ficha completa TMDB, créditos, géneros y detalles.
3. Filtros de género, año, puntuación y proveedores.
4. Pruebas instrumentadas de la caché de imágenes y del comportamiento offline.
5. Política avanzada de limpieza de catálogo huérfano, sin borrar datos personales.

Room se elevó de v1 a v2 mediante una migración incremental que únicamente crea `catalog_query_results`. La prueba parte del snapshot v1 y demuestra que una ficha, una valoración personal y el evento de visionado sobreviven.

La caché y la biblioteca son conceptos distintos: limpiar catálogo nunca debe borrar estados, valoraciones ni visionados.