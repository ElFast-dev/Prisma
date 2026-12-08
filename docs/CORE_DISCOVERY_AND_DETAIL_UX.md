# Prisma — experiencia principal: Inicio, Descubrir y ficha audiovisual

**Estado:** especificación funcional y visual de referencia propuesta para revisión. Las composiciones visuales se presentan renderizadas en el chat; este documento conserva comportamiento, estados, reglas de contenido y criterios técnicos.  
**Plataforma:** Android nativo para teléfonos, Kotlin y Jetpack Compose.  
**Dirección visual aprobada:** Cine nocturno editorial.  
**Alcance:** Inicio, Descubrir y ficha de película/serie.

Las maquetas visuales se rigen por `VISUAL_MOCKUP_STANDARD.md`. Las propuestas y asuntos aún no aprobados de este documento se mantienen registrados en `DECISIONS_AND_OPEN_ITEMS.md`; no asumir que una recomendación de UX ya fue aprobada.

## 1. Reglas que no deben cambiar

- Prisma abre en **Inicio**.
- Los destinos raíz siguen siendo Personal, Inicio (solo icono de casa) y Descubrir.
- La píldora flotante aparece únicamente en esas tres raíces. Se oculta al entrar en una ficha, subsección o ficha de profesional.
- Inicio y Descubrir comparten la misma barra integrada de búsqueda, Filtros y Ajustes: `[Buscar... (Filtros)(Ajustes)]`.
- El campo conserva exactamente el placeholder **«Buscar...»**.
- Filtros y Ajustes son iconos dentro de la misma superficie del buscador; nunca flotan fuera ni se presentan como botones separados.
- No aparece el encabezado «Películas populares», un botón de recargar ni botones permanentes «Películas»/«Series» en el Feed.
- El tipo Películas/Series se controla mediante Filtros, no ocupando espacio fijo en Inicio o Descubrir.
- Descubrir es una cuadrícula pura de pósteres; no hay títulos ni metadatos debajo de las carátulas.
- No se muestran encabezados de pantalla «Inicio» o «Descubrir», ni una cabecera de marca «PRISMA» que ocupe espacio: la navegación ya identifica el destino seleccionado.
- No se muestran controles «Ver película», «Reproducir» ni equivalentes. Prisma organiza, recomienda y registra; no reproduce películas ni series. La única acción de vídeo definida en la ficha es «Tráiler».
- La ficha mantiene estrictamente el orden, la distribución y las acciones definidos por el propietario.
- Las fichas de películas recomiendan películas; las de series recomiendan series.

## 2. Inicio — Feed principal

### Propósito

Inicio es la pantalla que se abre al entrar en Prisma. Debe presentar descubrimiento personalizado, no un listado genérico de popularidad. Espectro debe aportar valor, pero sin inventar afinidades cuando el perfil aún tiene poca información.

### Jerarquía propuesta

1. Barra integrada de búsqueda, Filtros y Ajustes, sin encabezado de pantalla encima.
2. Recomendación principal destacada de Espectro.
3. Carruseles editoriales de recomendaciones.
4. Píldora flotante inferior de tres destinos.

### Recomendación principal

La primera pieza de contenido debe tener presencia cinematográfica, con una imagen panorámica de fondo y una zona de información que no compita con la imagen.

Contenido posible:
- etiqueta breve como «Selección de Espectro»;
- título localizado;
- una explicación sencilla y sin referencias al nombre o funcionamiento interno del algoritmo, solo cuando exista evidencia;
- la carátula y la superficie de recomendación abren directamente la ficha al pulsarlas; no añadir un botón de reproducción ni un CTA «Ver película»;
- predicción personal 1–10 solo si Espectro dispone de evidencia suficiente; se identifica siempre como **estimación de Espectro**, nunca como nota personal ni puntuación TMDB.

No mostrar simultáneamente varias razones redundantes, porcentajes de confianza no calibrados y etiquetas decorativas. La recomendación debe comprenderse en pocos segundos.

### Secciones del Feed

Propuesta inicial, sujeta a revisión:
- **En sintonía contigo:** títulos que tienen afinidad sólida con el perfil.
- **Una perspectiva diferente:** recomendaciones que amplían géneros, décadas o países con cierta relación con los gustos conocidos.
- **Continúa explorando:** nuevas opciones y grupos temáticos coherentes con el tipo activo.

No crear demasiados carruseles. La primera iteración debería probar una recomendación principal y dos o tres secciones secundarias; el orden final se decidirá observando el ritmo visual y la utilidad real.

Las filas deben diferenciarse por propósito y no repetir el mismo conjunto de títulos. Un carrusel no se incluirá si no tiene suficientes candidatos relevantes.

### Cuando Espectro aún no conoce al propietario

No simular personalización. La primera experiencia puede utilizar una selección editorial o tendencias del catálogo claramente identificadas como tales, y proponer descubrir géneros o títulos. Espectro no debe afirmar «te recomendamos porque te gusta...» sin historial suficiente.

La falta de historial tampoco debe producir una pantalla vacía. Se necesita un estado de inicio útil, no una encuesta obligatoria.

### Reglas de contenido

- El tipo activo Películas/Series se respeta en todas las filas.
- La pantalla no muestra el título redundante «Inicio» ni una cabecera de marca antes de la barra de búsqueda.
- No hay botones «Ver película», «Reproducir» ni acciones que sugieran reproducción integrada.
- No reintroducir «Películas populares», controles de recarga ni botones Películas/Series en el Feed.
- No duplicar de forma inmediata la recomendación protagonista en el primer carrusel.
- La popularidad de TMDB es una señal del catálogo, no una preferencia personal.
- Las explicaciones deben poder rastrearse a señales locales, de acuerdo con `SPECTRE_V1_DESIGN.md`.

### Estados

- **Carga inicial:** bloques de dimensiones estables, sin saltos abruptos de layout.
- **Contenido disponible:** hero y filas cargadas desde catálogo/cache.
- **Conexión ausente:** utilizar contenido previamente cacheado e indicar de forma discreta si la selección puede estar desactualizada.
- **Fallo remoto:** conservar el contenido local; mostrar una opción de reintento contextual, no un botón permanente de recargar en el Feed.
- **Poco historial:** selección editorial honesta, sin atribuirla a Espectro.
- **Sin resultados para una fila:** ocultar la fila o mostrar una alternativa útil; no dejar un carrusel vacío.

## 3. Barra compartida de Inicio y Descubrir

La barra es el primer elemento de contenido de Inicio y Descubrir, sin títulos de pantalla ni cabecera de marca por encima. Es una única superficie horizontal con tres zonas integradas:
- campo de búsqueda expansible;
- icono de Filtros;
- icono de Ajustes.

El área de texto recibe la mayor parte del ancho. Los dos iconos permanecen alineados dentro de la superficie común, con estados de pulsación y descripciones accesibles. La superficie no debe fragmentarse en tres tarjetas independientes.

La búsqueda:
- consulta el tipo activo (MOVIE o TV), sin mezclar resultados;
- conserva el texto al cambiar entre Inicio y Descubrir;
- mantiene filtros aplicados separados del texto;
- restaura el resultado y desplazamiento al volver desde una ficha;
- cancela o ignora respuestas antiguas cuando una consulta posterior ya está activa.

Filtros abre la hoja modal definida en `FILTERS_LIBRARY_PROFILE_DESIGN.md`. Ajustes abre la subsección correspondiente y, por ser destino secundario, oculta la píldora raíz.

## 4. Descubrir — cuadrícula de carátulas

### Propósito y composición

Descubrir es el catálogo visual de exploración. No se añade un encabezado «Descubrir» encima: la selección en la píldora ya identifica el destino. Se diferencia deliberadamente del Feed:
- no hay hero ni recomendación editorial;
- no hay carruseles;
- no hay títulos, años, puntuaciones ni descripciones debajo;
- la zona central contiene exclusivamente pósteres;
- la barra integrada permanece en la parte superior;
- la píldora flotante permanece en la parte inferior.

### Cuadrícula

- Tres pósteres en horizontal es la referencia inicial para un teléfono de ancho habitual.
- El número de columnas se adapta al espacio real, a la legibilidad y al ancho de pantalla; no se fuerza tres columnas si los pósteres quedarían demasiado pequeños.
- Proporción de póster aproximada 2:3, sin deformar imágenes.
- Separación visual regular, márgenes exteriores contenidos y carátulas suficientemente grandes.
- La cuadrícula se desplaza verticalmente.
- La última fila siempre debe poder desplazarse por completo por encima de la píldora y de la navegación del sistema.
- No incorporar etiquetas bajo cada póster. Si un póster no tiene imagen, utilizar un placeholder editorial coherente, no un recuadro roto.

### Adaptación móvil

La cantidad de columnas se deriva del ancho real disponible, no del modelo comercial del teléfono. La composición debe funcionar en móviles estrechos y grandes, orientación horizontal, texto ampliado e insets del sistema. En un móvil estrecho puede reducirse a dos columnas si esa decisión preserva la legibilidad.

### Rendimiento

La cuadrícula utilizará componentes perezosos de Compose y paginación. No se compondrá todo el catálogo a la vez ni se descargará una lista completa sin límite.

Las imágenes usarán un cargador común, preferiblemente Coil para el stack Kotlin/Compose, con dimensiones de destino explícitas, downsampling y caché. Un póster de miniatura no debe descargar ni decodificar un fondo original de gran resolución.

El contenido local cacheado seguirá apareciendo sin conexión. Un conjunto cacheado debe identificarse como parcial cuando no represente todos los resultados de una consulta.

## 5. Ficha audiovisual — estructura compartida

La ficha es una pantalla secundaria: la píldora principal desaparece. Atrás devuelve a la pantalla que abrió el título y restaura tipo activo, filtros, consulta y posición de desplazamiento.

### Cabecera cinematográfica

- Fondo panorámico horizontal de ancho completo y en la parte superior.
- La flecha de regreso se superpone arriba a la izquierda, semitransparente.
- El menú de tres puntos verticales se superpone arriba a la derecha.
- El título localizado aparece en la zona inferior izquierda de la imagen.
- Debajo del título localizado se muestra el título original con jerarquía tipográfica menor.
- La parte inferior de la imagen necesita un degradado oscuro suficiente para que título y subtítulo se lean sobre fondos claros u oscuros.
- En Compose, construir la cabecera como una composición por capas: `Box` como contenedor, `AsyncImage` a tamaño completo, degradado con `Brush.verticalGradient`, controles en una fila superior y título en una columna inferior. No implementar la cabecera como imagen seguida de una barra de controles separada.
- La zona superior respeta `WindowInsets.statusBars`; los controles superpuestos mantienen objetivos táctiles accesibles y no quedan debajo de la barra de estado.
- Usar proporción panorámica cercana a 16:9 y altura de referencia validada en teléfono; recortar con `ContentScale.Crop` sin deformar la imagen.
- No colocar una barra sólida separada que oculte gran parte del fondo.

### Menú de tres puntos

**Listas:** abre un selector de listas personales y permite añadir el título a una o varias listas existentes. Crear una lista nueva puede ser una acción secundaria. Añadir a una lista no altera Biblioteca, Pendientes ni historial.

**Colecciones:** muestra la colección o saga relacionada si el título tiene una asociación válida. En películas puede usarse la pertenencia de colección que ofrece TMDB. Si no existe colección, no mostrar un destino vacío ni inventar una saga. La colección no equivale por sí sola a una cronología narrativa.

El menú mantiene etiquetas visibles junto a iconos reconocibles; no depender únicamente del símbolo.

### Metadatos

Debajo de la cabecera, presentar fecha, país(es) de origen mediante códigos ISO 3166-1 alfa-2, duración y géneros. El estado del título aparece debajo con menor jerarquía.

La línea de metadatos conserva una sola línea, tal como especificó el propietario. Ajustar la tipografía y el espacio disponible para mantener fecha, país, duración y géneros en la misma línea; no convertirla en dos filas. La línea de estado aparece inmediatamente debajo, en letra más pequeña.

Las películas utilizan fecha de estreno y duración de la película. Las series utilizan primera fecha de emisión, países de origen y datos apropiados de duración/episodios; no se debe mostrar la duración de una serie como si fuera una película.

Los valores ausentes se omiten o se indican como no disponibles; nunca inventar fechas o duraciones.

## 6. Biblioteca y registro de visionado desde la ficha

Los dos botones principales aparecen juntos, en una sola fila y en este orden exacto, de izquierda a derecha:
- **Añadir a vistas**
- **Pendientes**

Pendientes añade el estado Pendiente en Biblioteca; no crea una lista personalizada.

Añadir a vistas abre el selector definido:
- **Ahora:** fecha local actual del dispositivo.
- **Día de estreno:** fecha original de lanzamiento, sin limitarse a una región. En series debe definirse si la referencia es la primera emisión de la serie.
- **Seleccionar fecha:** calendario de selección manual.
- **Cancelar:** cierra el diálogo sin crear/modificar eventos.

Después del primer registro:
- desaparece Pendientes como acción separada mientras exista al menos un WatchEvent;
- la acción principal cambia a **AGREGAR VISIONADO (N)**, donde N es el número del siguiente registro;
- debajo del botón, centrada y en tamaño pequeño, aparece la fecha del último visionado;
- los textos de botones de estado y registro se muestran en mayúsculas.

La acción **EN PENDIENTES** es reversible: al tocarla se quita PendingEntry; si no existe, **PENDIENTES** lo añade. Registrar el primer visionado quita PendingEntry.

El requisito LIB-04 del PRD confirma la transición automática Pendientes → Vistas al registrar el primer visionado. Solo permanece pendiente la regla para borrar el último WatchEvent (LIB-05), registrada en `DECISIONS_AND_OPEN_ITEMS.md`.

## 7. Sinopsis y acciones

La sinopsis aparece inmediatamente debajo de las acciones de Biblioteca:
- texto contraído al entrar, con un límite de líneas apropiado;
- el control de expandir debe ser visible y accesible;
- expandir no debe abrir otra pantalla ni mover al usuario a un punto inesperado;
- al regresar de otra acción se debe preservar el estado de lectura cuando tenga sentido.

Debajo aparecen las cuatro acciones:
- **Clasificar:** calificación personal de 1 a 10 estrellas.
- **Dónde ver:** disponibilidad por región, con fecha de consulta; la ausencia de proveedor o de datos no debe interpretarse como disponibilidad universal.
- **Tráiler:** abre el vídeo/tráiler disponible, cuando exista.
- **Visionados:** consulta y permite gestionar el historial de ese título.

Las cuatro acciones permanecen en una sola fila, en este orden: Clasificar, Dónde ver, Tráiler y Visionados. Se centran horizontalmente cuando caben; si el ancho no alcanza, conservan el orden en una fila desplazable, sin pasar a dos filas o cuadrícula. Deben conservar etiquetas visibles y áreas táctiles de al menos 48 dp.

La predicción del modelo interno nunca debe mostrarse como clasificación personal ya asignada. La acción Clasificar guarda la nota global del título (MediaRating), independiente del historial. Cada WatchEvent puede tener además una nota opcional propia; se gestiona en ese registro de Visionados. Una nota global no rellena automáticamente la nota de cada evento, y clasificar un evento no cambia la nota global.

## 7.1 Estados de interacción de la ficha

### Menú contextual de tres puntos

La acción abre una hoja contextual compacta con:
- **Listas:** selector de listas personales. El título puede añadirse a una o varias listas existentes; si no hay listas, ofrecer crear la primera sin mezclar esta operación con Pendientes.
- **Colecciones:** abre la colección relacionada cuando existe. Si no hay colección conocida, el elemento no se muestra.

No abrir una nueva pantalla solo para ejecutar una acción simple; la hoja contextual mantiene la ficha visible detrás y permite cancelarla sin cambios.

### Añadir a vistas — selector de fecha

El diálogo ofrece tres opciones de igual importancia visual:
1. **Ahora**, con la fecha local actual del dispositivo.
2. **Día de estreno**, utilizando la fecha original de lanzamiento, sin imponer la región del calendario. El diálogo debe mostrar qué fecha va a registrar para evitar errores.
3. **Seleccionar fecha**, que abre el selector de calendario del dispositivo o un componente Compose equivalente.

**Cancelar** cierra el diálogo sin insertar ningún evento ni cambiar Pendientes/Vistas. El diálogo debe mostrar la fecha resultante antes de confirmar si la opción de estreno carece de una fecha inequívoca.

Para una serie, «Día de estreno» necesita una regla distinta de la película: la opción más razonable sería la primera fecha de emisión de la serie, pero se mantiene pendiente de aprobación. Una serie en curso no debe generar automáticamente un evento por cada episodio al marcar el título como visto; el seguimiento de episodios es una función distinta.

### Estado ya visto

Cuando el título ya tiene al menos un WatchEvent:
- mostrar **AGREGAR VISIONADO (N)**, con N como siguiente número de registro;
- debajo, centrada y en pequeño, la fecha del último visionado;
- no mostrar Pendientes mientras el título tenga al menos un WatchEvent;
- al tocar la acción principal se abre el mismo selector de fecha (Ahora, Día de estreno, Seleccionar fecha, Cancelar);
- cada registro inserta un evento independiente y nunca sobrescribe los anteriores.

### Clasificar

- La ventana muestra el título **Clasificar** y la escala personal de 1 a 10 estrellas.
- No añadir preguntas o textos introductorios como «¿Cuánto te ha gustado esta película?»; el control debe ser directo y sin texto innecesario.
- No precargar la nota TMDB como si fuera la nota personal.
- La predicción de Espectro, si existe, aparece separada con la etiqueta «Estimación».
- Guardar la nota global del título localmente sin crear un WatchEvent ni cambiar Biblioteca. Las notas por evento se gestionan de forma independiente desde cada registro de Visionados.
- Cambiar una nota reemplaza la nota personal vigente según la regla de datos aprobada; no genera un segundo título en Biblioteca.

### Dónde ver

- Mostrar proveedores por región, diferenciando suscripción, alquiler y compra cuando el origen de datos lo permita.
- Mostrar región utilizada y fecha/hora de actualización.
- No asegurar que el propietario tiene suscripción al proveedor.
- Si no hay resultados, decir que no hay datos disponibles para la región y consulta actuales, no que el título no se puede ver en ningún lugar.
- No bloquear el resto de la ficha si falla esta consulta.

### Tráiler

- Abrir el vídeo disponible con prioridad a un tráiler oficial cuando la fuente lo identifique claramente.
- Seleccionar el idioma preferido cuando exista una versión adecuada.
- Si el contenido no tiene vídeo disponible, mostrar un estado vacío discreto; no dejar un botón roto.

### Visionados

El historial del título muestra cada evento por separado, de más reciente a más antiguo. Cada evento puede recibir una clasificación propia (1–10) o permanecer sin clasificar; no es obligatorio añadirla al registrar el visionado:
- fecha del visionado;
- clasificación opcional propia de ese evento, que no cambia la nota global del título;
- si no tiene nota, acción **Añadir clasificación**; si ya tiene, acción **Editar clasificación**;
- posibilidad de quitar la clasificación sin eliminar el evento;
- posibilidad de eliminar el evento seleccionado, con confirmación;
- indicador de repetición cuando corresponda;
- vínculo a un ViewingPlan si el evento nació de un plan.

La nota de cada WatchEvent se administra desde ese mismo registro. Eliminar una nota no elimina el evento. Eliminar un evento no cambia las notas o fechas de los demás ni la nota global. La clasificación global también se puede eliminar desde Clasificar. Corregir o borrar un evento recalcula estadísticas y señales dependientes. La confirmación para borrar debe explicar que el registro del historial se eliminará, sin sugerir que se borrará el título del catálogo.

## 7.2 Coherencia y fallos parciales de datos

La ficha debe poder dibujarse progresivamente. La información principal (título, imagen principal, sinopsis y metadatos básicos) no debe esperar a la carga de vídeos, créditos, proveedores o recomendaciones. Cada sección secundaria puede cargar y fallar de manera independiente.

TMDB admite `append_to_response` en los detalles de películas y series para reunir subrecursos del mismo namespace en una solicitud. Debe utilizarse para reducir llamadas cuando las secciones se necesiten juntas, sin pedir por defecto recursos costosos o que el propietario todavía no ha abierto. La carga diferida de proveedores, vídeos o recomendaciones se decide con pruebas de latencia y uso; no es obligatorio traer todo al primer render.

## 8. Reparto y equipo

Se conserva el título **Reparto y equipo**.

- Carrusel horizontal de intérpretes con fotografía; el nombre y, cuando corresponda, el personaje se integran dentro de la propia imagen en la zona inferior, con degradado local y contraste suficiente.
- Cada persona abre una ficha propia.
- Debajo del carrusel aparecen, en una fila, los tres botones **Dirección**, **Escritores** y **Música**, en ese orden.
- Cada acceso abre una hoja o pantalla con la lista completa de créditos de esa categoría.
- Cada integrante de la lista abre su propia ficha.
- Si no hay créditos para una categoría, mostrar un estado vacío breve o no mostrar esa categoría.
- Las personas sin fotografía reciben un placeholder; no utilizar retratos de otra persona.

Para series se debe decidir qué créditos aparecen: los créditos agregados pueden abarcar el conjunto de la serie y no equivalen a los créditos de una sola temporada. El encabezado debe describir correctamente ese alcance.

## 9. También podría gustarte

Esta sección aparece al final de la ficha:
- una película recomienda películas;
- una serie recomienda series;
- los elementos se muestran en carrusel de pósteres limpios, sin nombre o metadatos encima o debajo;
- no duplicar el propio título ni incluir resultados ya visibles repetidamente;
- las recomendaciones de TMDB son una fuente de candidatos, no el resultado final de Espectro;
- Espectro puede reordenar o filtrar candidatos usando señales locales y reglas de diversidad;
- no atribuir afinidad a una recomendación si la razón no puede justificarse.

## 10. Diferencias de ficha entre Película y Serie

La estructura visual general puede ser común, pero los datos específicos no se deben forzar a un modelo idéntico.

**Película**
- Fecha de estreno original y fechas regionales por separado.
- Duración total de la película.
- Países de producción.
- Colección/saga cuando exista.
- Reparto y equipo de la película.
- Visionados de la película y repeticiones.

**Serie**
- Primera fecha de emisión y, cuando proceda, última fecha de emisión.
- Estado de emisión (en emisión, finalizada, cancelada, etc.).
- Temporadas y episodios; la duración por episodio no equivale a tiempo total visto.
- Países de origen y redes.
- Créditos agregados o de temporada, identificando su alcance.
- Si en el futuro se implementa seguimiento de episodios, añadir exploración de temporadas y episodios sin alterar la separación global Películas/Series.

## 11. Resiliencia y estados de interfaz

Todas las secciones deben poder funcionar aunque TMDB esté temporalmente fuera de servicio:
- mostrar metadatos e imágenes ya cacheados;
- indicar si la información remota está desactualizada cuando sea importante;
- no borrar fichas locales por error de red;
- cargar por bloques y permitir que una sección falle sin bloquear toda la ficha;
- distinguir ausencia real de datos, carga en curso y error de consulta;
- reintentar de forma contextual;
- no mostrar una pantalla de error total cuando la información principal ya está disponible localmente.

## 12. Accesibilidad, legibilidad y navegación

- Objetivos táctiles de al menos 48 dp.
- Descripciones TalkBack para iconos de regreso, menú, búsqueda, filtros y ajustes.
- Texto escalable y contraste adecuado sobre imágenes.
- Degradado de cabecera ajustado para legibilidad, sin depender de que la imagen sea oscura.
- El color no es el único indicador de selección/estado.
- La píldora principal no puede tapar el final de una cuadrícula o carrusel.
- Gestos de regreso y botón Atrás deben conservar el contexto anterior.
- Los carruseles horizontales no deben atrapar el gesto vertical de la página cuando el usuario intenta seguir desplazándose.

## 13. Reglas de imágenes y rendimiento Android

- Utilizar una sola instancia de ImageLoader compartida en el proceso.
- Cargar imágenes con Coil/AsyncImage o solución equivalente respaldada por evidencia.
- Proporcionar tamaño de destino y proporción explícitos.
- No cargar una imagen `original` para un póster de cuadrícula ni decodificar fondos grandes para miniaturas.
- Usar variantes apropiadas para póster, backdrop y retrato.
- Mantener placeholders y transiciones discretas; evitar parpadeos al recuperar desde caché.
- El recorte de backdrop debe respetar la composición; no cortar rostros o texto integrado en el arte si puede evitarse.
- La ficha puede utilizar una variante de mayor resolución que el feed, pero no necesita la original si una resolución menor satisface el tamaño real de pantalla.

## 14. Criterios de aceptación

### Inicio
- [ ] Se abre al iniciar la aplicación.
- [ ] No aparece el título redundante «Inicio» ni la cabecera de marca «PRISMA».
- [ ] No aparece ningún botón «Ver película» o «Reproducir».
- [ ] Barra de búsqueda, Filtros y Ajustes es una sola superficie integrada.
- [ ] No aparece «Películas populares».
- [ ] No hay botón de recarga en el Feed.
- [ ] No hay botones permanentes Películas/Series.
- [ ] El hero y las filas siguen el tipo activo.
- [ ] Las explicaciones de recomendaciones solo aparecen con evidencia suficiente y nunca muestran el nombre del algoritmo.
- [ ] Estado de poco historial no se presenta como personalización demostrada.
- [ ] Píldora flotante visible, sin placa rectangular externa.

### Descubrir
- [ ] No aparece el título redundante «Descubrir».
- [ ] Barra integrada idéntica a Inicio.
- [ ] Solo pósteres en el cuerpo; sin texto debajo.
- [ ] La cuadrícula se desplaza verticalmente.
- [ ] Tres columnas como referencia y adaptación al ancho disponible.
- [ ] Los pósteres mantienen proporción vertical y abren fichas.
- [ ] La píldora no tapa las últimas filas.
- [ ] La pantalla utiliza caché y paginación sin descargar el catálogo completo.

### Ficha
- [ ] Backdrop horizontal a ancho completo.
- [ ] Regreso y menú de tres puntos superpuestos sobre la cabecera.
- [ ] Título localizado y original visibles en la imagen.
- [ ] Metadatos correctos para el tipo de contenido, en una sola línea, y estado debajo en letra pequeña.
- [ ] Acciones y botones de Biblioteca conservan las filas y el orden especificados.
- [ ] Acciones Pendientes/Añadir a vistas conservan los estados definidos.
- [ ] Cancelar no cambia datos.
- [ ] Repeticiones no sobrescriben eventos previos.
- [ ] Sinopsis expandible.
- [ ] Clasificar, Dónde ver, Tráiler y Visionados funcionan en una sola fila.
- [ ] La ventana Clasificar no contiene preguntas o frases introductorias innecesarias.
- [ ] No hay CTA de reproducción ni botón «Ver película».
- [ ] Créditos y fichas de personas navegan correctamente.
- [ ] Recomendaciones no mezclan películas y series.
- [ ] Pósteres de recomendaciones no muestran título ni metadatos dentro o debajo de la carátula.
- [ ] Nombre y rol de las personas aparecen dentro de la imagen, no como rótulo separado debajo.
- [ ] Atrás recupera el contexto desde el que se abrió la ficha.

## 15. Investigación y documentación oficial

### Jetpack Compose / Android
- Lazy lists y grids: https://developer.android.com/develop/ui/compose/lists
- Window insets y edge-to-edge: https://developer.android.com/develop/ui/compose/system/insets-ui
- Navegación inferior en Compose: https://developer.android.com/develop/ui/compose/components/navigation-bar
- Carga de imágenes: https://developer.android.com/develop/ui/compose/graphics/images/loading
- Optimización de bitmaps: https://developer.android.com/develop/ui/compose/graphics/images/optimization
- Accesibilidad Compose: https://developer.android.com/develop/ui/compose/accessibility

### TMDB API oficial
- Detalles de película: https://developer.themoviedb.org/reference/movie-details
- Créditos de película: https://developer.themoviedb.org/reference/movie-credits
- Vídeos de película: https://developer.themoviedb.org/reference/movie-videos
- Recomendaciones de película: https://developer.themoviedb.org/reference/movie-recommendations
- Detalles de serie: https://developer.themoviedb.org/reference/tv-series-details
- Créditos agregados de serie: https://developer.themoviedb.org/reference/tv-series-aggregate-credits
- Vídeos de serie: https://developer.themoviedb.org/reference/tv-series-videos
- Recomendaciones de serie: https://developer.themoviedb.org/reference/tv-series-recommendations
- Fundamentos de imágenes TMDB: https://developer.themoviedb.org/docs/image-basics

## 16. Asuntos que siguen pendientes

1. Orden y cantidad exacta de carruseles en Inicio.
2. Qué mensaje verá el usuario en Inicio cuando Espectro aún tenga pocas señales.
3. Qué criterio define la recomendación protagonista y cuándo se muestra una predicción numérica.
4. Política sobre si títulos ya vistos/pedientes pueden aparecer en Inicio y Descubrir.
5. Ancho mínimo definitivo de póster y separación en Descubrir.
6. Confirmar cómo se interpreta «Día de estreno» en una serie completa.
7. Política inicial de proveedores de streaming y región.
8. Alcance de créditos agregados de series frente a créditos por temporada.
9. Aprobar las composiciones visuales antes de implementar pantallas.

Este documento no autoriza a implementar una dirección visual definitiva sin revisión del propietario. Mantiene las decisiones ya confirmadas y concreta lo que debe comprobarse en la maqueta y en las pruebas de uso.
