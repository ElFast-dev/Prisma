# Prisma — planes de visionado de sagas y franquicias en Calendario

**Estado:** propuesta funcional para revisión.  
**Plataforma:** Android nativo para teléfonos exclusivamente.  
**Fuentes de catálogo:** TMDB y, para órdenes narrativos, cronologías verificadas y documentadas.

## 1. Propósito

El Calendario no solo debe mostrar estrenos y visionados ya registrados. También debe permitir crear un **plan de visionado**: seleccionar una película, una serie o una saga, decidir en qué orden verla y asignar fechas a cada título.

Ejemplo: abrir la colección Rápidos y Furiosos, elegir un orden y programar cada película en días concretos. Prisma mostrará el plan como una secuencia organizada de acontecimientos de calendario.

## 2. Entrada al plan

El flujo podrá iniciarse desde:
- la ficha de una película que pertenezca a una colección;
- la página de la colección o saga;
- Calendario, mediante «Crear plan de visionado».

Al iniciar desde una película, Prisma detecta la colección relacionada cuando TMDB proporciona esa relación y ofrece revisar la saga completa. El propietario puede quitar títulos que no quiera incluir.

## 3. Primero: elegir qué se va a ver

La pantalla de selección muestra:
- nombre de la saga, colección o serie;
- póster de cada título;
- estado en Biblioteca: Pendiente, Visto o no añadido;
- duración conocida, si existe;
- fecha de estreno;
- indicaciones de contenido que forma parte de otra continuidad o es un spin-off, si esos datos han sido verificados.

Por defecto se seleccionan títulos que no se han registrado como vistos. Los vistos aparecen marcados y pueden incluirse manualmente si el propietario desea repetirlos.

El plan nunca debe marcar automáticamente un título como visto. Programar una película no significa haberla visto.

## 4. Segundo: elegir el orden

Mostrar un selector claro, con explicación breve de cada opción:

### Orden de estreno
Ordena por fecha original de estreno, de la más antigua a la más reciente. Es la opción recomendada como punto de partida para una primera visualización cuando no existe una guía narrativa verificada.

### Orden cronológico de la historia
Ordena según la cronología interna del universo narrativo, no por la fecha en que se estrenó la obra.

Solo debe ofrecerse como orden válido cuando exista una cronología suficientemente verificada. No se debe deducir de la fecha de estreno, el número de película, el orden de TMDB ni el orden del arreglo de resultados de una colección.

### Orden recomendado
Una guía curada para primera visualización, si Prisma dispone de una secuencia justificada y actualizada. Debe indicar brevemente quién o qué fuente respalda la recomendación. Si no hay una guía confiable, no se ofrece una recomendación inventada.

### Orden personalizado
Permite mover títulos manualmente y guardar el orden elegido para ese plan. El orden personalizado no modifica el orden de la colección ni los datos de TMDB.

## 5. Tercer paso: elegir las fechas

Después de seleccionar títulos y orden, Prisma presenta tres maneras de distribuirlos:

1. **Cada día:** asigna una película por día a partir de la fecha elegida.
2. **Cada semana:** asigna una película por semana.
3. **Elegir fechas:** el propietario selecciona una fecha individual para cada título.

Se puede permitir una distribución personalizada por fines de semana como mejora posterior. Antes de guardar se presenta una vista previa completa con el orden, los pósteres y todas las fechas.

### Validaciones
- Si un título tiene un estreno regional futuro posterior a la fecha propuesta, Prisma advierte que la planificación queda antes de su estreno.
- No se inventan fechas de estreno faltantes.
- Se advierten fechas duplicadas o varios títulos programados el mismo día, pero se permite una maratón cuando el propietario así lo quiere.
- Si hay títulos sin fecha de estreno, pueden programarse manualmente.
- Si ya hay un evento en el día elegido, no se sobrescribe; se agrega una segunda entrada.

## 6. Cómo aparece en Calendario

El Calendario distingue tres clases de evento:
- **Visionado:** evento real registrado desde la ficha o el historial.
- **Estreno:** fecha externa de lanzamiento de una película pendiente, según la región de referencia.
- **Plan de visionado:** fecha elegida por el propietario para ver un título.

Cada tipo tiene icono, etiqueta y descripción accesible, además de color. No se depende solo del color.

Al abrir un acontecimiento de plan se puede:
- abrir la ficha del título;
- mover la fecha;
- cambiar el orden del plan;
- marcarlo como visto, lo que abre el flujo normal de registro de visionado;
- quitarlo del plan sin borrar historial ni datos del título.

Si llega la fecha y no se registra el visionado, el evento queda pendiente de acción. Prisma no debe asumir que el propietario lo vio ni marcarlo como completado automáticamente.

## 7. Estado y cambios del plan

Un plan puede tener estados:
- Programado.
- En curso.
- Pausado.
- Completado.
- Cancelado.

Cancelar un plan elimina sus citas futuras, pero no borra visionados reales ni valoraciones ya registradas. Si el propietario modifica el orden, Prisma actualiza las fechas futuras conservando los eventos pasados.

## 8. Relación con Biblioteca

La propuesta es que los títulos programados se incorporen a Biblioteca > Pendientes si todavía no tienen un estado. Así Calendario y Biblioteca mantienen una sola fuente de verdad de la intención de ver el título.

No obstante, añadir el plan a Pendientes automáticamente debe mantenerse como decisión de producto pendiente antes de implementarlo. El plan puede existir sin marcar el título como visto.

Cuando un evento se marca como visto:
- se crea un WatchEvent real;
- el título pasa a Vistas según las reglas de Biblioteca aprobadas;
- la cita de ese plan se marca completada;
- otras citas del mismo título se mantienen solo si el propietario creó repeticiones deliberadas.

## 9. Qué puede aportar TMDB y qué no debe inventarse

TMDB proporciona:
- colecciones de películas con sus partes y datos de catálogo;
- fechas originales y regionales de estreno;
- metadatos de temporadas y episodios para series.

TMDB no garantiza que el orden devuelto de una colección sea la cronología narrativa. El orden de estreno se puede calcular a partir de fechas, pero el cronológico y el recomendado requieren una fuente de continuidad o una guía editorial verificada.

Una colección de TMDB es una agrupación de películas. No equivale necesariamente a una franquicia narrativa completa con series, especiales y spin-offs. Para universos mixtos se necesita un modelo de franquicia propio y relaciones verificadas entre títulos. Un título puede pertenecer a más de una línea temporal o continuidad.

### Trazabilidad del orden
Cada secuencia cronológica o recomendada debe conservar:
- fuente o criterio utilizado;
- fecha de última verificación;
- autoría del dato (curado, fuente oficial, cálculo de estreno);
- nota breve cuando una ubicación tenga ambigüedad;
- versión de la secuencia para que los planes ya creados no cambien silenciosamente.

Si no hay cronología verificada, Prisma ofrece Orden de estreno y Orden personalizado, sin fingir precisión.

## 10. Planificación de series

El propietario también podrá programar una serie en una fecha. En una primera versión, el plan puede referirse a la serie completa o a una temporada cuando el catálogo disponga de esa estructura.

La planificación de episodios individuales y el seguimiento real de cuáles se han visto es una función distinta y requiere su propio historial de episodios. No se calculará tiempo visto de series usando la duración completa de todos los episodios si no se ha registrado que fueron vistos.

En sagas mixtas de películas y series, la vista de plan puede incluir ambos tipos solo cuando el propietario elija una cronología mixta verificada. Esto no elimina la separación global de Películas y Series en Biblioteca, Inicio y Descubrir.

## 11. Modelo de datos propuesto

- **Franchise:** identidad local de una saga o universo, con posibles enlaces a colecciones TMDB.
- **FranchiseEntry:** título, tipo de contenido, continuidad, orden de estreno, orden narrativo, orden recomendado y procedencia de cada orden.
- **ViewingPlan:** plan creado por el propietario, su nombre, tipo de secuencia y estado.
- **ViewingPlanItem:** título, posición, fecha local prevista y estado del plan.
- **MovieReleaseDate:** fecha, región, tipo de lanzamiento y última consulta.
- **WatchEvent:** registro real de visionado, independiente del plan.

La fecha prevista se almacena como fecha local de calendario, no como una marca UTC que pueda cambiar de día al convertir la zona horaria.

## 12. Referencias de investigación

### TMDB
- Detalle de colección y sus partes: https://developer.themoviedb.org/reference/collection-details
- Imágenes de colección: https://developer.themoviedb.org/reference/collection-images
- Descubrimiento de películas y filtros regionales: https://developer.themoviedb.org/reference/discover-movie
- Regiones y tipos de estreno: https://developer.themoviedb.org/docs/region-support
- Detalles de temporadas y episodios: https://developer.themoviedb.org/reference/tv-season-details

### Órdenes de visionado
- Movies in Order — metodología que distingue orden de estreno calculable por fechas y cronología narrativa curada, con advertencias para universos de líneas temporales mixtas: https://www.moviesinorder.site/methodology
- Watch In Order — ejemplo de producto que ofrece orden de estreno, cronológico y planificación de sagas: https://watchinorder.app/
- I Like Movies — ejemplos de sagas y continuidad que combinan películas y series: https://ilikemovies.app/watch-orders

## 13. Decisiones pendientes de aprobación

1. Confirmar si se ofrece automáticamente añadir a Pendientes los títulos incorporados a un plan.
2. Confirmar qué opciones de ritmo se incluyen en la primera versión.
3. Definir si los planes de series comienzan por serie completa o también por temporada.
4. Definir cómo se mantendrán las cronologías verificadas sin depender de un servicio remoto adicional.
5. Aprobar si un plan mixto de películas y series puede aparecer como una sola secuencia cuando existe una continuidad documentada.
