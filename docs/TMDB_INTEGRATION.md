# Integración del catálogo TMDB

## Alcance del primer cliente

El cliente se limita inicialmente a operaciones GET de catálogo. No altera todavía la base de datos ni la biblioteca personal.

Endpoints iniciales:

- `/3/search/movie`: búsqueda por texto de películas.
- `/3/search/tv`: búsqueda por texto de series.
- `/3/movie/popular`: lista popular de películas.
- `/3/tv/popular`: lista popular de series.
- `/3/configuration`: configuración segura de URL/tamaños de imágenes.

## Autenticación

Prisma admite dos credenciales que el usuario introduce desde Ajustes:

1. API Read Access Token: preferida; viaja en `Authorization: Bearer <token>`.
2. API Key v3: se añade como parámetro de autenticación `api_key` en la solicitud v3.

La credencial nunca está en código, recursos, BuildConfig, logs o CI. No se añade un interceptor de registro HTTP. Las excepciones de red descartan su causa original para que no expongan una URL con la API Key v3. Las redirecciones están desactivadas.

## Localización y región

- Idioma inicial: `es-ES`.
- Región inicial: `PA` (Panamá).
- Búsqueda de películas envía `region`; búsqueda de series no envía ese parámetro porque el endpoint de TV no lo documenta.
- `include_adult=false` se envía por defecto en búsquedas.
- Las páginas se limitan a 1–500 y el texto de búsqueda a 200 caracteres.

Idioma y región tienen funciones diferentes. El idioma pide contenido localizado; la región filtra fechas o disponibilidad regional en endpoints compatibles. No se asume que el idioma español equivalga a un mercado concreto.

## Imágenes

El endpoint de configuración proporciona `secure_base_url` y tamaños disponibles. El cliente no construye una URL desde un host arbitrario; combina la base HTTPS y los tamaños de TMDB con rutas `poster_path` o `backdrop_path` obtenidas de sus resultados. Se valida que la ruta empiece por `/` y no contenga segmentos de navegación.

## Errores y resiliencia

| Respuesta | Interpretación |
| --- | --- |
| Sin credencial | Pedir al usuario configurarla en Ajustes |
| 401 / 403 | Credencial rechazada; revisar Ajustes |
| 429 | Límite temporal; respetar `Retry-After` si viene |
| 408 / 5xx | Servicio/red temporalmente no disponible |
| Otros 4xx | Error de solicitud sin mostrar el cuerpo remoto |
| Fallo de conexión | Mensaje de conectividad, sin URL ni credencial |

Timeouts iniciales: conexión 10 s, lectura 20 s y llamada total 30 s. No se hacen reintentos indefinidos ni se registra el contenido autenticado.

## Próxima integración

1. Convertir el resultado HTTP a modelos de catálogo.
2. Guardar/actualizar `catalog_media` mediante un DAO que no escriba en `library_entries` ni en `watch_events`.
3. Implementar estados loading/error/empty/offline en Descubrir.
4. Renderizar una cuadrícula de carteles usando la configuración de imágenes y caché local.
5. Verificar que Descubrir presenta resultados locales cuando no hay red.

La caché y la biblioteca personal son conceptos distintos: vaciar la caché del catálogo nunca debe borrar estados, valoraciones ni visionados.
