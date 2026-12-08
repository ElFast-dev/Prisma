# Prisma — diseño detallado del Calendario y Perfil

**Estado:** propuesta de producto para revisión; recoge las correcciones más recientes del propietario.  
**Plataforma:** teléfonos Android exclusivamente.  
**Fuente de catálogo:** TMDB.  
**Principios:** Local-First, privacidad y lenguaje simple.

> **Documento de diseño anterior.** Para los nuevos layouts y la jerarquía visual vigentes, consulta [CALENDAR_PROFILE_REDESIGN.md](CALENDAR_PROFILE_REDESIGN.md). En particular, el Perfil ya no presenta «Conocimiento de Espectro», niveles internos ni progreso del algoritmo. El nombre Espectro no aparece en la interfaz. Este archivo conserva antecedentes y detalles funcionales útiles, pero cualquier contradicción visual queda supersedida por el documento nuevo y por el PRD.

## 1. Calendario — propósito

El Calendario debe responder de forma rápida a dos preguntas:
- ¿Qué vi en una fecha concreta?
- ¿Cuándo se estrenan las películas que tengo en Pendientes y todavía no han llegado a su fecha de estreno?

Por ello combinará actividad personal y próximos estrenos. No será únicamente un diario ni una lista externa de estrenos populares.

## 2. Calendario — estructura propuesta

### Controles superiores
- Cabecera secundaria: Atrás y «Calendario».
- Mes y año seleccionados, con controles anterior/siguiente.
- Acción «Hoy» para volver a la fecha actual.
- Selector de tipo de contenido: **Películas** / **Series**.
- Selector de evento: **Todo**, **Visionados**, **Estrenos** y **Planes**.
- «Todo» significa todos los tipos de evento del tipo de contenido elegido; no mezcla películas y series por defecto.
- Los estrenos externos siguen siendo fechas de lanzamiento de películas pendientes. Los planes pueden incluir una película o una serie.
- Acceso a una vista de agenda cronológica, además de la cuadrícula mensual.

### Cuadrícula mensual
- Cada día puede contener indicadores discretos para uno o ambos tipos de evento.
- Visionados y estrenos deben distinguirse visualmente sin depender solo del color; se pueden combinar color, icono y etiqueta accesible.
- Al seleccionar un día, la agenda inferior muestra todos los eventos de esa fecha.
- Si hay varios visionados o estrenos el mismo día, se muestran individualmente y ordenados por tipo y título.
- Si el mes no contiene eventos, se mantiene la cuadrícula y se ofrece un estado vacío claro.

### Agenda
La agenda es una lista cronológica útil para fechas cercanas:
- «Próximos 7 días».
- «Este mes».
- «Más adelante».
- Un grupo opcional «Pendientes ya estrenadas», para títulos que siguen en Pendientes pero cuya fecha regional ya pasó.
- «Sin fecha conocida», para películas pendientes sin una fecha fiable en TMDB.

La agenda debe permitir abrir la ficha del título desde cada evento. Los eventos de visionado muestran la fecha registrada; los de estreno muestran fecha y tipo de lanzamiento; los planes muestran la fecha que el propietario eligió y su posición dentro de la secuencia.

## 3. Calendario — eventos de visionado

Cada `WatchEvent` registrado desde la ficha se representa en el día elegido:
- Ahora: fecha actual del dispositivo.
- Día de estreno: fecha original de estreno según el comportamiento ya solicitado para la ficha.
- Seleccionar fecha: fecha elegida manualmente.

Cada repetición crea un evento nuevo. Dos visionados del mismo título en fechas distintas aparecen en ambos días. Dos visionados el mismo día se conservan como dos eventos, aunque la interfaz puede agruparlos bajo el título y mostrar el contador.

Los planes de visionado son una tercera clase de acontecimiento, independiente de los visionados reales y de las fechas de estreno. Su secuencia, los órdenes disponibles y las reglas para asignar fechas están definidas en `FRANCHISE_WATCH_PLANS.md`.

La fecha de calendario debe conservarse como fecha local sin hora si eso es lo que el propietario registró. No se debe convertir a UTC y desplazarla al día anterior o siguiente. Si en el futuro se guarda hora exacta, se añadirá como campo separado y opcional.

Al pulsar el evento se abre la ficha de la película o serie. Al volver se conserva el mes, día, filtro y posición de agenda.

## 4. Calendario — estrenos de películas pendientes

### Regla de inclusión
Un estreno futuro aparece en Calendario si:
1. Es una película.
2. Está en el estado **Pendientes** de Biblioteca.
3. Tiene una fecha de lanzamiento futura y utilizable.
4. La fecha corresponde a la región de referencia seleccionada o a la fecha principal de TMDB cuando no exista fecha regional.

Una película pendiente cuya fecha ya pasó no se convierte automáticamente en Vista. Sigue en Biblioteca > Pendientes, pero deja la lista de próximos estrenos y puede aparecer en el grupo «Pendientes ya estrenadas».

Una película pendiente sin fecha conocida continúa en Biblioteca y puede aparecer en «Sin fecha conocida». No se debe inventar una fecha para completar el calendario.

### Fechas y tipos de lanzamiento
La API de TMDB dispone de un endpoint de fechas de lanzamiento por película. Distingue:
- Premiere.
- Theatrical (limited).
- Theatrical.
- Digital.
- Physical.
- TV.

Son eventos diferentes. «Digital» no significa por sí solo que una película esté disponible en una plataforma concreta. La disponibilidad por proveedor sigue siendo una consulta separada de «Dónde ver».

Propuesta de presentación:
- En el calendario, cada evento lleva una etiqueta breve como «Premiere», «Cines», «Digital» o «TV».
- Si la película tiene varias fechas futuras en la región elegida, la agenda puede mostrar cada fecha como evento diferenciado; en la vista mensual se puede agrupar el mismo título en un único bloque de día cuando coincidan.
- Filtros por tipo: Todos, Cines, Digital y TV. «Physical» puede quedar dentro de Todos o como filtro secundario, ya que no siempre corresponde a lo que el propietario considera un estreno para ver.
- Desde la ficha se puede consultar el detalle de todas las fechas conocidas.

No se debe convertir una fecha de estreno digital en una afirmación de disponibilidad en Netflix, Disney+, Prime Video u otro proveedor.

### Región de referencia
Las fechas pueden variar entre países. La región del calendario debe salir de un ajuste explícito de Prisma (código ISO 3166-1 alfa-2), no del GPS.

Propuesta:
- Usar la región que el propietario seleccione en Ajustes.
- Si no hay región seleccionada, utilizar la fecha principal de TMDB y etiquetarla como fecha principal.
- Si TMDB no dispone de fecha para la región elegida, aceptar la fecha principal de respaldo y no presentarla como confirmada localmente.
- Permitir cambiar la región desde Ajustes; cambiarla actualiza el calendario, no el historial de visionados ni las fechas originales ya registradas.

La documentación de TMDB indica que `region` sirve para mostrar fechas de lanzamiento regionales y que, si no se ha cargado una fecha para ese país, la API recurre a la fecha principal. Por eso Prisma debe guardar también qué región se consultó y qué tipo de fecha se está mostrando.

### Actualizaciones y fiabilidad
- Las fechas remotas pueden cambiar. Guardar la última fecha conocida y la fecha/hora de consulta.
- Al abrir Calendario con conexión, actualizar los datos vencidos de las películas pendientes de manera controlada.
- Puede programarse una actualización periódica no urgente mediante WorkManager.
- Si TMDB está caído, mostrar la fecha local guardada y conservar la biblioteca. Si los datos están antiguos, usar una indicación discreta «Última actualización…».
- Cuando cambia la fecha en TMDB, actualizar el evento futuro; no mantener una fecha anterior como si siguiera confirmada.
- Cuando la fecha pasa, mover el título fuera de Próximos estrenos sin modificar su estado Pendiente.

## 5. Calendario — recordatorios opcionales

Función propuesta:
- El propietario puede activar un recordatorio para una película pendiente.
- Opciones sencillas: el mismo día o un día antes; una semana antes puede añadirse si resulta útil.
- Cada película puede tener recordatorio independiente y se puede desactivar.
- Notificación local en el dispositivo, no necesita cuenta, servidor ni servicio push.
- Si la fecha del estreno cambia o la película deja de estar Pendiente, actualizar o cancelar el recordatorio.

La app no debe solicitar permiso de notificaciones al iniciarse. En Android 13 y posteriores se requiere el permiso de ejecución `POST_NOTIFICATIONS` para notificaciones normales; se debe pedir cuando el propietario active por primera vez un recordatorio y después de explicarle su utilidad. Para estos recordatorios por fecha no conviene solicitar acceso a alarmas exactas sin una necesidad real. Android recomienda alarmas inexactas cuando bastan y reservar las exactas para situaciones que verdaderamente exigen precisión.

## 6. Perfil — propósito y jerarquía

Perfil es el lugar donde Prisma resume de forma comprensible la vida audiovisual del propietario y lo que Espectro ha aprendido.

No es un tablero de analítica complicado. Debe utilizar frases, cifras sencillas e insignias visuales, evitando gráficos densos, porcentajes que no aportan una explicación y terminología de ciencia de datos.

Composición propuesta:
1. **Resumen:** unas pocas cifras importantes.
2. **Logros:** insignias conseguidas y próximos hitos.
3. **Lo que Espectro sabe de ti:** descripciones sencillas de los gustos observados e inferidos.
4. **Tus favoritos:** géneros, películas, series u otros elementos destacados cuando existan datos suficientes.
5. **Conocimiento de Espectro:** indicador visual de cuánto conocimiento útil se ha reunido sobre los gustos y qué dimensiones siguen por explorar, sin convertirlo en una obligación para el propietario.

## 7. Perfil — resumen personal

Cifras recomendadas:
- Películas vistas: cantidad de películas distintas con al menos un visionado registrado.
- Series vistas: cantidad de series registradas como vistas; no equivale a número de episodios.
- Visionados: número de eventos guardados, incluyendo repeticiones.
- Tiempo viendo películas: suma de la duración conocida de cada evento de visionado de una película. Si se vio una película tres veces, se contabiliza su duración tres veces.

Ejemplo de presentación:
- «Has visto 100 películas».
- «Has registrado 128 visionados».
- «Has dedicado 40 h 48 min al cine».

### Precisión del tiempo
- La duración se toma de los metadatos de película de TMDB cuando está disponible.
- Cada evento utiliza una duración conocida y, de forma recomendable, una instantánea de los minutos usados en el cálculo para no cambiar retroactivamente las estadísticas si el dato remoto se corrige.
- Si no hay duración conocida, el evento sigue contando como visionado, pero no suma minutos al total.
- El texto debe dejar claro que es tiempo calculado a partir de duraciones registradas, no una medición del tiempo real frente a la pantalla.
- No incluir horas de series como si fueran exactas si Prisma solo registra la serie completa y no qué episodios se vieron.

### Series y seguimiento de episodios
TMDB proporciona temporadas y episodios con fechas de emisión y duración estimada, pero esos metadatos no dicen qué episodios ha visto realmente el propietario. Para calcular horas de series y logros por episodios hará falta una función de seguimiento local por episodio o temporada. Se propone evaluar esa función como una ampliación posterior y no inventar tiempo visto a partir de la duración total de una serie.

## 8. Perfil — logros

Los logros reconocen hitos naturales del uso de Prisma. Deben ser privados, locales y positivos:
- Sin tablas de clasificación públicas.
- Sin compartir automáticamente.
- Sin avisos que culpabilicen al propietario por romper una racha.
- No exigir calificaciones ni cuestionarios como tareas para entrenar Espectro.
- La pantalla puede mostrar insignias bloqueadas con progreso sencillo, pero sin hacer que la experiencia diaria se centre en desbloquearlas.

### Familias de logros y ejemplos

**Hitos de cine**
- Primera película vista.
- 10 películas vistas.
- 50 películas vistas.
- 100 películas vistas.
- 250 películas vistas.

El conteo se basa en películas distintas, no en repeticiones.

**Constancia**
- «Una película al día»: al menos un visionado de película en cada uno de siete días naturales locales consecutivos.
- Hitos posteriores pueden reconocer periodos mayores si el propietario lo considera divertido.

Cada día cuenta una sola vez para la racha. Ver cinco películas el mismo día no equivale a cinco días. Las fechas retroactivas registradas por el propietario se tienen en cuenta. No se muestran avisos negativos ni se penaliza una pausa.

**Exploración**
- Ver películas de varios géneros distintos.
- Explorar cine de diferentes décadas o países.
- Descubrir películas de un género que no aparecía antes en la biblioteca.

Estos logros se calculan con los metadatos disponibles y no deben exigir tareas especiales.

**Colecciones**
- Completar una saga o colección de películas conocida en TMDB.
- Solo se considera completa frente a los títulos actualmente identificados y estrenados; si TMDB incorpora otro título, el estado puede recalcularse y explicarse.

**Series**
- Un logro como «Primera serie completada» requiere una definición clara de completado. Para una primera versión puede usarse solo si el propietario registra la serie completa como vista. Los logros por temporadas o episodios requieren el futuro seguimiento de episodios.

### Cálculo y persistencia
- Los logros se derivan de WatchEvent, Library state, Rating y metadatos relevantes.
- El progreso se recalcula cuando el propietario añade, corrige o elimina un visionado.
- Los hitos no deben duplicarse.
- Un cambio de fecha puede modificar una racha, porque la racha se basa en los días naturales registrados.
- Los logros y el perfil se calculan localmente y no requieren transmitir el historial a un servidor.

## 9. Perfil — «Lo que Espectro piensa de ti»

Espectro debe expresarse con frases breves, no con gráficas complejas.

Ejemplos de insights:
- «Tu género favorito parece ser la ciencia ficción».
- «Sueles disfrutar especialmente de los dramas».
- «Has visto más películas de la década de 1990».
- «Tus valoraciones más altas suelen ser de películas de misterio».

Es importante distinguir:
- **Dato observado:** «Has visto 24 películas de ciencia ficción».
- **Patrón calculado:** «El género que más has visto es Drama».
- **Inferencia de Espectro:** «Parece que disfrutas especialmente la ciencia ficción».

«Más visto» y «favorito» no significan lo mismo. El favorito debe inferirse a partir de señales de satisfacción (por ejemplo, valoraciones propias y otras señales fiables), no solo del número de títulos de un género.

### Reglas de confianza y legibilidad
- No mostrar una conclusión definitiva con dos o tres títulos.
- No inventar porcentajes de certeza.
- Cuando falten señales, mostrar «Espectro todavía está conociendo tus gustos».
- Cada insight puede tener una frase secundaria breve que explique de dónde viene, sin exponer pesos ni fórmulas.
- No confundir una predicción de futura valoración con una nota que el propietario ya dio.
- No confundir valoración TMDB con clasificación personal.

El indicador y sus dimensiones deben separar Películas y Series y evitar confundir ausencia de exploración con rechazo. Su diseño y las reglas de lenguaje se desarrollan en `MEDIA_TYPE_AND_SPECTRE_PROFILE.md`; la jerarquía visual y la distinción de métricas están ampliadas en `FILTERS_LIBRARY_PROFILE_DESIGN.md`, el algoritmo local en `SPECTRE_V1_DESIGN.md` y las entidades locales en `DATA_MODEL_PROPOSAL.md`.

## 10. Fuentes técnicas y de producto

### TMDB
- Fechas de lanzamiento de una película: https://developer.themoviedb.org/reference/movie-release-dates
- Soporte regional y fallback a fecha principal: https://developer.themoviedb.org/docs/region-support
- Filtros de descubrimiento con fecha regional y tipos de lanzamiento: https://developer.themoviedb.org/reference/discover-movie
- Detalles de temporada y episodios: https://developer.themoviedb.org/reference/tv-season-details

### Android
- Permiso de notificaciones Android 13+: https://developer.android.com/develop/ui/compose/notifications/notification-permission
- Programar alarmas y preferencia por alarmas inexactas: https://developer.android.com/develop/background-work/services/alarms
- Trabajo persistente con WorkManager: https://developer.android.com/develop/background-work/background-tasks/persistent
- Accesibilidad y semántica de iconos/elementos gráficos: https://developer.android.com/develop/ui/compose/accessibility/semantics

### Patrones de producto
- Letterboxd — diferencia entre marcar como visto y registrar un visionado: https://support.letterboxd.com/hc/en-us/articles/15178778774543-What-s-the-difference-between-marking-a-film-watched-and-logging-it
- Letterboxd — estadísticas y desgloses personales: https://letterboxd.com/welcome/

## 11. Decisiones pendientes de aprobación

1. Qué tipos de lanzamiento aparecerán por defecto en Calendario y cuáles serán filtros secundarios.
2. Qué región se usará para los estrenos; la recomendación es elegirla explícitamente en Ajustes, sin depender de GPS.
3. Si los recordatorios serán parte de la primera versión o una mejora posterior.
4. Qué logros se incluirán en la primera versión y sus umbrales exactos.
5. Si se incorporará seguimiento de episodios para calcular horas de series y logros por temporada.
6. Cómo se mantendrán y verificarán los órdenes narrativos de franquicias y los órdenes recomendados.
