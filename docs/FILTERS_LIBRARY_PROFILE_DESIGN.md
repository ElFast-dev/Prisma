# Prisma — especificación funcional propuesta: Filtros, Biblioteca y Perfil

**Estado:** especificación funcional de apoyo; los detalles visuales y las propuestas indicadas siguen pendientes. El PRD v0.6 y `DECISIONS_AND_OPEN_ITEMS.md` prevalecen si hubiera contradicción. La selección Películas/Series es independiente por destino (FIL-06); la búsqueda encuentra ambos tipos (NAV-03); el detalle de cada lista muestra todos sus títulos (LIST-04).  
**Fecha de investigación:** 6 de diciembre de 2026.  
**Plataforma:** Android nativo, teléfonos exclusivamente; Kotlin y Jetpack Compose.  
**Dirección visual:** Cine nocturno editorial.  
**Principios:** Local-First, privacidad, separación Películas/Series y aprendizaje pasivo.

Este documento concreta las reglas funcionales y los estados de tres áreas de Prisma. La composición visual se evalúa mediante maquetas de interfaz renderizadas directamente en el chat, no mediante diagramas ASCII, bloques de caracteres o descripciones que sustituyan una pantalla.

## 1. Resumen de reglas confirmadas y propuestas

| Área | Regla propuesta |
|---|---|
| Tipo de contenido | Cada destino mantiene su selección propia de Películas o Series. No existe «Ambos» como estado predeterminado en los selectores locales. |
| Independencia por destino | Inicio, Descubrir, Biblioteca, Calendario y Perfil conservan tipos independientes; cambiar uno no modifica los demás. |
| Búsqueda | La búsqueda de Inicio y Descubrir encuentra películas y series, aunque el destino de origen tenga un tipo seleccionado. |
| Listas | Cada lista muestra todos los títulos añadidos, tanto películas como series; no se filtra por el selector de otro destino. |
| Filtros de catálogo | Género, periodo/año, país de origen y lenguaje original; cada conjunto se adapta al tipo de contenido. |
| Aplicación | Los cambios del panel Filtros son borradores hasta pulsar «Ver resultados». |
| Biblioteca | Selector de tipo primero; después Todo, Vistas o Pendientes. Todo incluye solo títulos de Biblioteca del tipo activo. |
| Historial | Un título aparece una vez en Biblioteca; cada visionado individual es un evento independiente. |
| Listas | Son colecciones personalizadas, nunca estados de Biblioteca. El detalle incluye todos los títulos añadidos, películas y series, conforme a LIST-04. |
| Calendario | El tipo de acontecimiento (Visionados, Estrenos, Planes) es independiente del tipo de contenido. «Todo» puede combinar películas y series solo como elección explícita del Calendario. |
| Perfil | Mantiene su propia selección de Películas/Series y muestra el perfil de Espectro de ese tipo; los modelos nunca se mezclan. |
| Conocimiento de Espectro | Progreso cualitativo y desglosado; no mostrar un porcentaje agregado sin calibración. |

**Regla confirmada por FIL-06:** cada destino conserva su propia selección Películas/Series. Cambiar a Series en Biblioteca no cambia Inicio, Descubrir, Calendario ni Perfil. La selección y los filtros aplicados deben persistirse/restaurarse por destino, sin un `activeMediaType` global compartido.

La independencia del tipo no significa que la consulta de búsqueda se limite al tipo seleccionado. La búsqueda de Inicio y Descubrir combina resultados de películas y series y etiqueta cada fila. Las secciones personales sí muestran el tipo elegido en su propio selector. Los filtros de género/año/país/idioma se mantienen asociados al destino y al tipo correspondiente; Biblioteca conserva además sus criterios de estado y ordenación.

## 2. Filtros — composición conceptual

El botón de Filtros vive dentro de la barra superior integrada ya aprobada: `[Buscar... (Filtros)(Ajustes)]`. Al pulsarlo, se propone abrir una hoja inferior modal; no una nueva sección raíz ni una pantalla con navegación independiente.

### Entrega visual de la pantalla

**Primera revisión visual presentada en el chat:** hoja inferior de Cine nocturno editorial con selector Películas/Series, filtros y acciones inferiores. La composición todavía es conceptual y requiere la revisión del propietario.

El panel debe desplazarse verticalmente cuando no quepa en la altura disponible. La acción principal permanece accesible en una zona inferior segura, sin quedar tapada por el teclado ni por los insets del sistema.

### 2.1 Tipo de contenido

- Control segmentado de selección única: Películas o Series.
- El tipo elegido en el panel es el del destino desde el que se abrió; no es una preferencia compartida con otros destinos.
- El tipo activo siempre está seleccionado; no hay estado vacío ni «Ambos» en este selector.
- Cambiar el tipo cambia los campos dependientes y el endpoint de catálogo correspondiente para ese destino.
- Los filtros específicos se guardan por destino y tipo. Al volver a Películas o Series en ese destino, se recuperan sus filtros aplicados anteriores.
- Nunca se reutiliza un identificador de género de películas como si perteneciera al catálogo de series.
- El cambio solo afecta a ese destino después de «Ver resultados». Cerrar o descartar la hoja elimina el borrador y conserva el estado aplicado.
- La selección en un destino no modifica la selección ni los filtros de los otros destinos.

### 2.2 Filtros incluidos inicialmente

**Géneros.** Selección múltiple mediante chips. Los géneros se cargan desde los catálogos oficiales separados de TMDB para películas y series. Dentro de un mismo criterio, seleccionar varios géneros significa «cualquiera de estos» (OR); combinar género con año, país o idioma significa que se deben cumplir los distintos criterios (AND). Este contrato debe mantenerse igual tanto en la interfaz como en la consulta.

**Año o periodo.** Campo de año inicial y final, o selector de rango compacto. La etiqueta y el dato cambian según el tipo:
- Películas: fecha/año de estreno de la película.
- Series: primera fecha de emisión / año de primera emisión.
No presentar la fecha de estreno de una película y la primera emisión de una serie como si fueran el mismo dato de origen.

**País.**
- Películas: país(es) de producción.
- Series: país(es) de origen.
La interfaz puede conservar la etiqueta breve «País de origen» y explicar el matiz en el selector, o mostrar la etiqueta específica del tipo.

**Idioma original.** Usa el código de idioma original del contenido, no el idioma de traducción de los textos que Prisma muestra. TMDB documenta códigos ISO 639-1 para idiomas y códigos ISO 3166-1 para países.

### 2.3 Filtros que no conviene poner en primer nivel

No llenar la primera versión de controles con certificaciones, número mínimo de votos, puntuación TMDB, redes, compañías, duración, subtipos o fechas avanzadas. La API admite más criterios, pero una capacidad de API no implica que deba convertirse en una opción visible.

Se propone reservar «Más filtros» para futuras necesidades. Disponibilidad por plataforma/proveedor se debe tratar con especial cuidado: depende de región y fecha de consulta, no debe prometerse como dato permanente y no es equivalente a tener una suscripción válida del usuario.

### 2.4 Ordenación

La ordenación es distinta de filtrar. Propuesta inicial:
- Relevancia de Espectro (en Inicio; no debe ser una simple ordenación de TMDB).
- Popularidad del catálogo.
- Fecha más reciente / más antigua.
- Mejor valoradas en TMDB, siempre con volumen de votos suficiente para evitar que pocas valoraciones dominen.

La popularidad de TMDB no debe presentarse como gusto del propietario ni como calidad objetiva. TMDB explica que su popularidad incorpora interacciones y actividad de su propio ecosistema.

### 2.5 Aplicar, cancelar y restablecer

- **Ver resultados:** confirma en una operación el tipo y los filtros de catálogo que se ven en el panel.
- **Cerrar/Atrás/descartar:** descarta cambios temporales no aplicados.
- **Restablecer:** limpia los filtros de catálogo del tipo que se está editando; no cambia Películas/Series, no borra la búsqueda escrita, no modifica Biblioteca, historial o Listas y no altera los filtros guardados del otro tipo.
- El icono Filtros puede mostrar un pequeño indicador cuando haya criterios de catálogo activos. No se recomienda mostrar un número ruidoso si basta un punto.
- Si no hay filtros secundarios, el panel sigue mostrando el tipo activo.

### 2.6 Búsqueda

- La búsqueda de Inicio y Descubrir utiliza ambos tipos de contenido y combina los resultados de los endpoints de películas y series en una lista identificada por tipo.
- El tipo seleccionado en el destino de origen no limita ni filtra la búsqueda cruzada.
- Cambiar Películas/Series en el panel de Filtros no debe convertir la búsqueda cruzada en una búsqueda de tipo único; el selector gobierna el catálogo de descubrimiento no buscado.
- Buscar por texto es distinto de explorar con filtros; limpiar filtros no elimina el texto de búsqueda.
- Los resultados guardan el contexto de consulta y tipo para que Atrás recupere la misma cuadrícula y posición.
- Mientras se escribe, aplicar un pequeño retardo de entrada antes de solicitar datos; cancelar solicitudes antiguas cuando llega una consulta posterior para evitar que una respuesta atrasada reemplace los resultados nuevos.

## 3. Estado global y persistencia

### 3.1 Estado canónico

Cada destino mantiene una preferencia independiente `MediaType` con dos valores:
- `MOVIE`
- `TV`

El estado se conserva por separado para Inicio, Descubrir, Biblioteca, Calendario y Perfil. No existe una única fuente global `activeMediaType` compartida entre esos destinos. El valor inicial de cada selector deberá definirse antes del lanzamiento; no se asumirá aquí cuál prefiere el propietario.

La selección de Listas no filtra el detalle de una lista: LIST-04 exige mostrar todos los títulos añadidos, de ambos tipos. En Calendario, «Todo» puede ser una opción local explícita que combina eventos de películas y series; no se propaga a los demás destinos.

### 3.2 Estado de filtros

Separar tres niveles:
1. **Aplicado:** el conjunto de filtros que determina los resultados visibles.
2. **Borrador:** el que se está editando dentro de la hoja modal.
3. **Restauración de pantalla:** búsqueda, scroll, selección y posición de navegación.

Guardar los filtros aplicados por tipo de contenido para que los filtros de películas no desaparezcan al cambiar temporalmente a series. El borrador no debe modificar resultados hasta confirmarse.

### 3.3 Qué persiste y dónde

- Preferencias duraderas (tipo activo, filtros aplicados, idioma/región de catálogo): almacenamiento local de preferencias.
- Estado pequeño y transitorio (hoja abierta, borrador simple, selección/scroll en curso): estado de UI guardado y restaurable.
- Contenido de catálogo, Biblioteca, eventos, listas y ratings: base de datos local.
- No persistir objetos grandes ni listas completas dentro del estado de instancia; guardar identificadores y reconstruir datos desde Room.

La guía de Android diferencia estado de UI temporal, `rememberSaveable`/`SavedStateHandle` y almacenamiento persistente, y recomienda conservar como mínimo entradas del usuario y estado de navegación relevante.

## 4. Biblioteca — composición conceptual

### Composición visual renderizada

**Primera revisión visual presentada en el chat:** pantalla de Biblioteca con selector de tipo, estados, ordenación y cuadrícula de carátulas de referencia. La composición todavía es conceptual y requiere la revisión del propietario.

La composición mantiene una sola columna de navegación. En teléfonos compactos, la cuadrícula reduce columnas para mantener pósteres legibles. No se convierte en un diseño de dos paneles.

### 4.1 Jerarquía

1. Cabecera secundaria con Atrás y «Biblioteca».
2. Selector Películas/Series, conectado al estado propio de Biblioteca.
3. Selector Todo/Vistas/Pendientes, propio de Biblioteca y conservado al cambiar de tipo.
4. Ordenación.
5. Cuadrícula de títulos.

Los dos selectores tienen funciones distintas: el primero decide qué universo de contenido se ve; el segundo qué estado de Biblioteca se consulta.

### 4.2 Definición de los estados

**Todo:** unión de los títulos del tipo activo que pertenecen a Biblioteca como Vistos o Pendientes. Se muestra una sola entrada por título.

**Vistas:** títulos del tipo activo con al menos un `WatchEvent`. Cada título aparece una sola vez; puede indicarse la fecha del último visionado. Repeticiones no duplican la tarjeta.

**Pendientes:** títulos del tipo activo que tienen estado Pendiente y no se han registrado como vistos según la regla de transición finalmente aprobada.

La biblioteca no es el catálogo completo de TMDB. Un título descubierto no aparece aquí hasta que el propietario lo añade a Vistas o Pendientes.

### 4.3 Título frente a evento

- `MediaItem` representa una película o serie única.
- `WatchEvent` representa una visualización concreta, con su propia fecha.
- Una película vista tres veces genera un título en Biblioteca y tres eventos en el historial/Calendario.
- Las métricas de repeticiones cuentan eventos, no títulos distintos.
- Las listas personalizadas no duplican ni reemplazan estos estados.

### 4.4 Transición Pendientes → Vistas

La ficha establece que, al registrar el primer visionado, desaparezca la acción «Pendientes» y el título pase a Vistas. Esta transición está **confirmada en el requisito LIB-04 del PRD v0.6** y debe implementarse junto con la inserción del primer `WatchEvent`.

La decisión pendiente es el caso de borrar el último evento (LIB-05): no decidir silenciosamente si el título debe volver a Pendientes, desaparecer de Biblioteca o requerir una acción explícita.

### 4.5 Ordenación y metadatos

Propuesta inicial de ordenaciones:
- Última actividad (predeterminada en Vistas).
- Añadido recientemente (predeterminada en Pendientes).
- Año de estreno / primera emisión.
- Título.
- Calificación personal cuando exista.

La tarjeta debe priorizar póster y nombre. En Vistas puede mostrar última fecha y nota personal cuando existan; en Pendientes puede mostrar fecha de estreno próxima solo cuando el dato regional sea fiable. No presentar metadatos ausentes como cero o como una fecha inventada.

### 4.6 Acciones y consistencia

- Abrir un póster lleva a la ficha del título.
- Al regresar se restauran estado Todo/Vistas/Pendientes, tipo, ordenación, búsqueda si existe y desplazamiento.
- Añadir/quitar un título de una Lista no altera Biblioteca.
- Registrar un visionado actualiza la pertenencia a estados, la fecha de última actividad, el historial, Calendario, métricas y Espectro en una operación coherente.
- Corregir o borrar un evento recalcula los agregados dependientes.

### 4.7 Estados vacíos y sin conexión

- Biblioteca completamente vacía: explicación breve y acceso a Descubrir.
- Vistas vacío: indicar que todavía no hay visionados registrados de ese tipo.
- Pendientes vacío: invitar a añadir títulos desde una ficha; no crear una lista falsa.
- Filtro sin coincidencias: distinguir «No hay títulos en este estado» de «Ningún resultado coincide con los criterios».
- Sin conexión: la Biblioteca local debe seguir abriéndose, filtrándose y ordenándose. Las imágenes no descargadas pueden usar placeholders; un error de red no debe borrar los títulos guardados.
- No indicar que una búsqueda del catálogo está completa cuando solo se dispone de resultados cacheados.

## 5. Listas y Calendario — alcance del tipo compartido

### Listas

Una Lista puede contener películas y series. Al abrir su detalle debe mostrar todos los títulos añadidos, de ambos tipos, sin filtrarlos por la selección de Biblioteca, Perfil, Inicio o Descubrir. Esta regla está confirmada por LIST-04. Si la lista está vacía, mostrar el estado vacío; no ocultar títulos por pertenecer al otro tipo.

Quitar un título de una lista solo elimina la relación `PersonalListItem`; no debe borrar el título, estado de Biblioteca, rating ni historial.

### Calendario

El calendario tiene dos controles ortogonales:
- **Tipo de acontecimiento:** Visionados, Estrenos y Planes.
- **Tipo de contenido:** Películas, Series o Todo (esta última solo como elección explícita del propio Calendario).

El tipo de acontecimiento no debe confundirse con Películas/Series. Los estrenos externos se limitan inicialmente a películas pendientes según el alcance vigente; un plan manual puede contener películas o series. Un plan no crea un visionado real hasta que el propietario lo marca como completado.

## 6. Perfil — jerarquía propuesta

### Entrega visual del Perfil

**Primera revisión visual presentada en el chat:** Perfil con indicadores cualitativos de Espectro, métricas, insights, áreas por explorar y logros. Las barras mostradas son ilustrativas y no constituyen una fórmula aprobada.

La barra superior es ilustrativa: no debe rellenarse con un porcentaje ni con valores ficticios. Se recomienda que la primera versión visual desglosada muestre las cuatro dimensiones cualitativas, en lugar de dar una puntuación matemática total no validada. La composición exacta se revisará antes de implementar.

### 6.1 Selector Películas/Series

El selector de Perfil utiliza la preferencia independiente de ese destino. Al elegir Series, muestra datos, logros e insights de series; no convierte patrones de películas en preferencias televisivas. El cambio no modifica la selección de los demás destinos.

### 6.2 Orden de contenido

1. Conocimiento de Espectro.
2. Observaciones y métricas de actividad.
3. Inferencias de gusto con su evidencia.
4. Sugerencias «Aún por explorar».
5. Logros privados.

El orden puede cambiar tras el prototipo, pero Espectro debe distinguir claramente lo que sabe por observación de lo que está infiriendo.

### 6.3 Cuatro dimensiones

- **Amplitud:** variedad de géneros, décadas, países, idiomas y otros atributos explorados.
- **Profundidad:** calidad de las señales disponibles, especialmente ratings personales y visionados confirmados.
- **Consistencia:** repetición de patrones en distintos títulos y contextos; un único título no declara un favorito.
- **Evolución:** capacidad de reconocer intereses recientes sin borrar la preferencia de largo plazo ni penalizar periodos sin actividad.

No mezclar la cobertura del perfil con la confianza en una inferencia concreta. Espectro puede conocer bastantes áreas y, aun así, no tener datos suficientes para afirmar un género favorito. La lógica de señales, afinidades, predicción y evaluación se desarrolla en `SPECTRE_V1_DESIGN.md`.

### 6.4 Lenguaje de los insights

Rotular o redactar cada contenido según su naturaleza:
- **Observado:** «Has visto 18 películas de ciencia ficción».
- **Calculado:** «El género que más aparece en tus visionados es Drama».
- **Inferido:** «Parece que disfrutas especialmente del misterio».
- **Predicho:** «Espectro estima que esta película podría gustarte».

No decir «favorito» cuando solo se cuenta volumen. No equiparar ausencia de datos con rechazo. Cada inferencia debe aportar una explicación breve de la evidencia usada y omitir la afirmación si no hay evidencia suficiente.

### 6.5 Métricas honestas

**Películas:** se puede mostrar tiempo estimado a partir de la duración conocida de cada película y de cada evento de visionado. Una repetición vuelve a sumar la duración. El texto debe decir que es una estimación derivada de metadatos, no una medición exacta del tiempo real.

**Series:** no calcular horas vistas a partir de la duración total o el número total de episodios si no existe seguimiento de los episodios que el propietario ha visto. En la primera versión mostrar métricas de títulos/series registradas; las horas y logros por episodios quedan para una función futura.

**Actividad:** distinguir títulos únicos, eventos totales y repeticiones.

### 6.6 Logros y sugerencias

- Los logros son privados y derivados de actividad real.
- No hay comparaciones, clasificaciones públicas, rachas culpabilizantes ni presión para consumir más.
- No pedir valoraciones como tarea de entrenamiento.
- Las sugerencias de exploración son optativas y se pueden ignorar.
- Un género no explorado es desconocido, no una carencia personal ni un disgusto.
- Las correcciones/borrados de eventos o notas deben recalcular insights y progreso.

## 7. Local-First, red y grandes catálogos

- Room es la fuente local de lectura para la interfaz.
- La Biblioteca y los datos personales se consultan localmente, sin esperar a TMDB.
- Inicio/Descubrir pueden pedir páginas nuevas a TMDB, guardar respuestas localmente y mostrar el estado de caché.
- La cuadrícula debe ser paginada/virtualizada; no se debe descargar ni componer el catálogo completo.
- En el modo sin conexión se muestran resultados previamente guardados y se explica que pueden ser parciales; no simular un catálogo global completo.
- Las páginas remotas se guardan asociadas a una clave de consulta que incluya tipo, filtros, ordenación, idioma/región y página.
- Un cambio de filtros cancela la carga de la consulta anterior para evitar mezclar resultados.
- Una respuesta vacía válida es distinta de un fallo de red. El error de actualización no debe borrar los datos locales.

Android documenta el patrón Paging + RemoteMediator para cargar desde red hacia Room, manteniendo la base local como origen de lo que consume la interfaz.

## 8. Accesibilidad y comportamiento en teléfonos

- Todos los controles táctiles interactivos deben disponer de un objetivo de al menos 48 dp.
- El selector segmentado debe exponer una selección única a TalkBack; no se debe depender solo del color azul para indicar selección.
- Los chips seleccionados comunican su estado mediante semántica, forma y color.
- Los iconos Filtros, Ajustes y Atrás tienen descripciones accesibles.
- El panel modal se puede cerrar con Atrás y gesto; el foco y la lectura accesible deben mantenerse coherentes.
- El teclado no debe cubrir la búsqueda ni la acción «Ver resultados».
- Con texto ampliado, el contenido de la hoja se desplaza; no se recorta la zona inferior.
- Las cuadrículas respetan proporción 2:3 y el tamaño mínimo legible en cada ancho de teléfono.
- Los cambios de orientación o la recreación de actividad no deben borrar la búsqueda aplicada, los filtros ni la posición de lectura.

## 9. Criterios de aceptación antes de programar

### Filtros
- [ ] Solo puede estar activo Películas o Series.
- [ ] El tipo se conserva al navegar entre Inicio, Descubrir y Personal.
- [ ] Los filtros de género de un tipo no se reutilizan para el otro.
- [ ] Los cambios no aplicados no modifican la cuadrícula.
- [ ] Restablecer no elimina búsqueda, datos personales ni filtros del otro tipo.
- [ ] La combinación de filtros tiene semántica OR dentro de cada grupo y AND entre grupos.
- [ ] La búsqueda no devuelve un mosaico mezclado de películas y series.
- [ ] Sin red se indica que el resultado procede de datos guardados y puede ser parcial.

### Biblioteca
- [ ] Todo/Vistas/Pendientes nunca mezcla tipos de contenido.
- [ ] Un título visto varias veces aparece una sola vez.
- [ ] Cada repetición crea un evento individual.
- [ ] Modificar una lista no cambia Biblioteca ni historial.
- [ ] Atrás restaura filtros y desplazamiento.
- [ ] Biblioteca funciona sin conexión.

### Perfil
- [ ] El perfil de películas y el de series no comparten conclusiones sin evidencia separada.
- [ ] «Más visto» no se presenta automáticamente como «favorito».
- [ ] Las predicciones se diferencian de notas reales y puntuaciones TMDB.
- [ ] No se muestra un porcentaje sin calibración.
- [ ] Las horas de series no se inventan sin seguimiento de episodios.
- [ ] Borrar o corregir eventos recalcula los datos dependientes.

## 10. Decisiones aún pendientes

1. Definir el valor inicial de cada selector por destino (TYPE-04), sin eliminar la independencia confirmada por FIL-06.
2. Aprobar el diseño visual final de Filtros (altura, expansión, chips, selector de país/idioma y botones).
3. Aprobar la ordenación inicial disponible en Descubrir y Biblioteca.
4. Definir qué ocurre si se borra el último WatchEvent (LIB-05); la transición inicial Pendientes → Vistas ya está confirmada por LIB-04.
5. Aprobar la representación de Conocimiento de Espectro como cuatro indicadores cualitativos antes de definir un índice agregado.
6. Decidir si los filtros de proveedor de streaming se incorporarán después, y con qué región.
7. Decidir qué logros exactos estarán en la primera versión.

No implementar estos paneles hasta revisar las maquetas visuales renderizadas y resolver las decisiones que afecten al comportamiento global.

El modelo local de entidades y relaciones que sustenta estos flujos está propuesto en `DATA_MODEL_PROPOSAL.md`; el estado de aprobación de cada regla se concentra en `DECISIONS_AND_OPEN_ITEMS.md`.

## 11. Fuentes técnicas y de producto

### Android oficial
- Crear una hoja inferior modal en Jetpack Compose: https://developer.android.com/develop/ui/compose/quick-guides/content/create-bottom-sheet
- Botones segmentados de selección única: https://developer.android.com/develop/ui/compose/components/segmented-button
- Guardar estado de UI en Compose: https://developer.android.com/develop/ui/compose/state-saving
- Arquitectura de UI en Compose y flujo unidireccional: https://developer.android.com/develop/ui/compose/architecture
- Arquitectura offline-first: https://developer.android.com/topic/architecture/data-layer/offline-first
- Paginación con red y Room: https://developer.android.com/topic/libraries/architecture/paging/v3-network-db
- Accesibilidad y objetivos táctiles de 48 dp: https://developer.android.com/codelabs/jetpack-compose-accessibility

### TMDB oficial
- Cómo localizar datos: https://developer.themoviedb.org/docs/finding-data
- Descubrir películas: https://developer.themoviedb.org/reference/discover-movie
- Descubrir series: https://developer.themoviedb.org/reference/discover-tv
- Idiomas ISO usados por TMDB: https://developer.themoviedb.org/docs/languages
- Soporte regional: https://developer.themoviedb.org/docs/region-support
- Popularidad y tendencias: https://developer.themoviedb.org/docs/popularity-and-trending
