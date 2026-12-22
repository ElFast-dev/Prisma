# Prisma — Product Requirements Document (PRD)

**Estado del documento:** BORRADOR  
**Estado del producto:** IDEA — definición inicial  
**Última actualización:** 2026-12-22  
**Plataforma:** Android  
**Nombre:** Prisma

> Este PRD registra la idea descrita por el director del producto. La presencia de una función en este documento no significa que esté aprobada para comenzar su implementación. Cada requisito mantiene un estado explícito y solo los requisitos en **APROBADO** pueden pasar a desarrollo.

## 1. Resumen del producto

Prisma será una aplicación Android centrada en descubrir, consultar y llevar un registro personal de películas y series. La idea incluye una navegación principal de tres secciones —Personal, Inicio y Buscar—, una biblioteca personal con títulos vistos y pendientes, un catálogo visual de carátulas y una ficha detallada para cada película o serie.

La ficha debe permitir registrar cuándo se vio un título, mantener una clasificación personal, consultar visionados, colecciones relacionadas, opciones de dónde verlo, reparto y equipo, y recomendaciones del mismo tipo de contenido.

La interfaz contempla dos temas visuales: **Obsidiana** (oscuro) y **Cuarzo** (claro).

La prioridad del proyecto es entregar pocas funciones, pero completas, fiables y bien verificadas. No se añadirán funcionalidades por iniciativa del agente.

## 2. Autoridad y estados

El usuario es el director del producto y decide qué se incluye. El agente se encarga de investigar, documentar, diseñar técnicamente, desarrollar y verificar lo que haya sido aprobado.

### 2.1 Estados

| Estado | Uso |
| --- | --- |
| **IDEA** | Parte de la idea inicial. Todavía no autoriza implementación. |
| **PROPUESTA** | Sugerencia del agente pendiente de decisión del director. |
| **PENDIENTE DE DEFINICIÓN** | Se conoce la intención, pero falta definir algún comportamiento. |
| **APROBADO** | El director autorizó explícitamente el alcance descrito. |
| **EN DESARROLLO** | Implementación en curso de un requisito aprobado. |
| **BLOQUEADO** | Existe una dependencia o decisión que impide avanzar. |
| **COMPLETADO** | Implementado y verificado con pruebas. |
| **DESCARTADO** | El director decidió no incluirlo. |

### 2.2 Reglas de aprobación

- El nombre **Prisma** y la plataforma **Android** se consideran confirmados por el director.
- Las funciones descritas en las secciones siguientes están registradas como **IDEA**, no como autorización automática para programarlas.
- Las aclaraciones necesarias están registradas como **PENDIENTE DE DEFINICIÓN**.
- Las recomendaciones técnicas o de producto del agente deben presentarse como **PROPUESTA** y esperar la decisión del director cuando afecten al producto.
- El agente no debe cambiar estados a APROBADO por su cuenta.
- Una función solo puede marcarse COMPLETADO después de implementar y verificar el comportamiento aprobado.

## 3. Objetivos

### 3.1 Objetivos de la idea

1. Permitir descubrir películas y series mediante una interfaz visual centrada en sus carátulas.
2. Permitir organizar títulos en una biblioteca personal de vistos y pendientes.
3. Permitir registrar fechas de visionado y una clasificación personal.
4. Ofrecer información detallada de películas, series, personas y colecciones relacionadas.
5. Facilitar la consulta de dónde se puede ver un título.
6. Mantener una interfaz adaptable a distintos tamaños de pantalla Android.

Todos estos objetivos continúan en estado **IDEA** hasta que el director apruebe su alcance.

### 3.2 Límites actuales

- Prisma se plantea como una aplicación Android.
- No se ha solicitado reproducir películas ni episodios. No se debe construir un reproductor por inferencia.
- No se han aprobado cuentas, perfiles de usuario, funciones sociales, sincronización en la nube, publicidad, suscripciones ni analítica.
- No se ha seleccionado proveedor de catálogo, imágenes, reparto o disponibilidad de streaming.
- No se deben generar imágenes con IA para este proyecto.

## 4. Requisitos funcionales iniciales

Todos los requisitos de esta sección tienen estado **IDEA** salvo que se indique expresamente otro estado.

### 4.1 Navegación principal

**NAV-001 — Píldora de navegación principal**  
**Estado:** IDEA

En las pantallas principales habrá una píldora flotante centrada horizontalmente en la zona inferior. Contendrá tres secciones, ordenadas de izquierda a derecha:

1. Personal
2. Inicio
3. Buscar

La píldora estará presente en las tres secciones principales. No se ha especificado si debe ocultarse o transformarse al abrir una ficha u otra pantalla secundaria.

**NAV-002 — Sección inicial**  
**Estado:** IDEA

Al iniciar la aplicación, la sección inicial será **Inicio**.

### 4.2 Personal y biblioteca

**PER-001 — Biblioteca personal**  
**Estado:** IDEA

La sección Personal contendrá una subsección llamada **Biblioteca**. En ella se podrán consultar películas y series separadas, al menos, por estos estados:

- **Vistas**
- **Pendientes**

La organización visual, los filtros y las subsecciones adicionales todavía no están definidos.

**PER-002 — Listas creadas por el usuario**  
**Estado:** IDEA

Desde el menú de opciones de una ficha se podrá agregar una película o serie a una lista creada por el usuario.

No se ha especificado todavía cómo se crean, renombran, ordenan, editan o eliminan esas listas, ni cómo se accede a ellas.

### 4.3 Inicio

**HOM-001 — Carruseles de contenido**  
**Estado:** IDEA

La sección Inicio mostrará varios carruseles de carátulas de películas y series.

Quedan pendientes de definición:
- Qué carruseles existirán.
- Qué títulos aparecerán en cada uno.
- El orden de los carruseles.
- El criterio de ordenación de los títulos.
- Si los carruseles mezclan películas y series o se separan por tipo.

No se debe inventar contenido de carruseles ni reglas de recomendación.

### 4.4 Buscar

**BUS-001 — Pantalla de búsqueda**  
**Estado:** IDEA

La pantalla Buscar tendrá en la parte superior una barra de una sola línea que incluya:

- Campo de texto con el texto de ayuda **Buscar...**
- Icono de **Filtros**
- Icono de **Ajustes**

Los tres elementos estarán integrados en la misma línea. La acción exacta del icono Ajustes está pendiente de definición; no debe asumirse que abre los ajustes generales sin confirmación.

**BUS-002 — Cuadrícula de carátulas**  
**Estado:** IDEA

Debajo de la barra se mostrarán carátulas de películas y series en una cuadrícula:

- Solo se mostrarán las carátulas, sin títulos ni descripciones debajo.
- El número de columnas se adaptará al espacio disponible y al tamaño de pantalla.
- El contenido podrá desplazarse verticalmente para consultar más resultados.

Queda pendiente confirmar qué ocurre al pulsar una carátula y cómo se representa la carga, el error o la ausencia de resultados.

**BUS-003 — Estado de búsqueda sin texto**  
**Estado:** IDEA

Al activar el campo de búsqueda se mostrará:

- El texto **¿Qué estás buscando?** si todavía no hay búsquedas recientes.
- Las búsquedas recientes si ya se han realizado búsquedas.
- Una acción para eliminar las búsquedas recientes.

Quedan pendientes el comportamiento al seleccionar una búsqueda reciente y si la eliminación afecta a una búsqueda concreta o a todo el historial. La idea descrita menciona un botón para eliminar las búsquedas recientes.

**BUS-004 — Filtros**  
**Estado:** PENDIENTE DE DEFINICIÓN

Existe un acceso a filtros, pero no se han especificado los filtros disponibles ni su comportamiento.

### 4.5 Ficha de película o serie

**FIC-001 — Imagen principal y navegación**  
**Estado:** IDEA

En la parte superior de la ficha aparecerá una imagen horizontal de la película o serie. Sobre ella:

- Arriba a la izquierda: una flecha hacia la izquierda para regresar.
- Arriba a la derecha: un menú de tres puntos verticales.

El menú permitirá agregar el título a una lista creada por el usuario. Las demás opciones del menú no están definidas y no deben añadirse por iniciativa propia.

**FIC-002 — Títulos**  
**Estado:** IDEA

Debajo de la imagen principal, alineados a la izquierda:

1. Nombre de la película o serie en español latinoamericano.
2. Nombre original de la obra.

Las reglas para elegir el título localizado y resolver traducciones ausentes están pendientes de definición y del proveedor de datos.

**FIC-003 — Datos principales**  
**Estado:** IDEA

Debajo de los títulos se mostrará una línea con información como:

- Fecha de estreno, con un formato similar a 23 Nov 1988.
- País de origen, por ejemplo (US).
- Duración, por ejemplo 1h 30m.
- Géneros, separados visualmente por comas.

La disponibilidad de cada dato depende del tipo de contenido y de la fuente que se elija. El formato final y los casos sin información están pendientes de definición.

**FIC-004 — Estado de producción o estreno**  
**Estado:** IDEA

Debajo de los datos principales se mostrará el estado de la película o serie, por ejemplo estrenada o en postproducción. La lista de estados y su traducción al español están pendientes de la fuente de datos.

**FIC-005 — Acciones Vistas y Pendientes**  
**Estado:** IDEA

Debajo de los datos principales aparecerán dos botones:

- **AÑADIR A VISTAS**
- **PENDIENTES**

Al pulsar PENDIENTES, el título se añadirá a la lista de pendientes.

Al pulsar AÑADIR A VISTAS, aparecerá una ventana con estas opciones:

1. **Ahora:** registrar el visionado con la fecha del momento en que se pulsa.
2. **Día de estreno:** registrar el visionado con la fecha de estreno.
3. **Seleccionar fecha:** permitir que el usuario elija manualmente la fecha.
4. **Cancelar:** cerrar la ventana sin registrar el visionado.

Las reglas para títulos sin fecha de estreno conocida, fechas futuras, cambios de fecha, duplicados y nuevos visionados están pendientes de definición.

**FIC-006 — Sinopsis expandible**  
**Estado:** IDEA

Debajo de los botones aparecerá la sinopsis. Si es extensa, el usuario podrá pulsarla para expandirla. El comportamiento para volver a contraerla está pendiente de concretar.

**FIC-007 — Accesos secundarios de la ficha**  
**Estado:** IDEA

Debajo de la sinopsis aparecerán cuatro accesos:

- **Clasificar**
- **Visionados**
- **Colecciones**
- **Donde ver**

Cada uno abrirá la información o interacción descrita en los requisitos siguientes.

### 4.6 Clasificación personal

**CLA-001 — Clasificar un título**  
**Estado:** IDEA

Al pulsar Clasificar aparecerá una ventana que contendrá:

- El número de la estrella seleccionada, centrado en la zona superior.
- Diez estrellas en una sola fila horizontal, visibles sin desplazamiento.
- Un botón **Clasificar** para confirmar.

La puntuación se expresará sobre 10.

**CLA-002 — Cambiar o eliminar una clasificación**  
**Estado:** IDEA

Una vez clasificado un título, el acceso de la ficha cambiará de **Clasificar** a un valor como **8/10**.

Al pulsar la puntuación se abrirá de nuevo la ventana de clasificación, mostrando la puntuación existente y un botón adicional **Eliminar**. Este botón quitará la clasificación existente.

Queda pendiente definir si la clasificación pertenece al título en general o a cada visionado individual. Esta decisión afecta también al historial de visionados.

### 4.7 Historial de visionados

**VIS-001 — Consulta de visionados**  
**Estado:** IDEA

Al pulsar **Visionados** se abrirá una ventana donde se podrán consultar las fechas asociadas a la película o serie y las clasificaciones de los visionados.

La descripción inicial también menciona la fecha en que el título se añadió a Vistas. Se debe aclarar si se quiere mostrar:
- La fecha de incorporación a la lista Vistas.
- Cada fecha en que se vio el título.
- Ambas fechas.

También queda pendiente definir si se permiten múltiples visionados y cómo se asocia una clasificación a cada uno.

### 4.8 Colecciones

**COL-001 — Obras relacionadas**  
**Estado:** IDEA

El acceso **Colecciones** permitirá consultar títulos que formen parte de una colección o saga, por ejemplo, Misión: Imposible y sus entregas.

Se plantea ofrecer filtros u ordenaciones como:
- Orden cronológico.
- Orden de estreno o lanzamiento.

Queda pendiente definir la fuente de estas relaciones, la diferencia entre una colección oficial y una lista personal y los criterios exactos de ordenación.

### 4.9 Dónde ver

**DON-001 — Disponibilidad por plataforma**  
**Estado:** IDEA

El acceso **Donde ver** permitirá consultar dónde se puede ver la película o serie.

Está pendiente definir:
- El país o región que se utilizará.
- Los tipos de disponibilidad que se mostrarán (por ejemplo, suscripción, alquiler o compra).
- Qué proveedor suministrará los datos.
- Si se abrirá una aplicación, una página web o solo se mostrará información.
- Cómo se indicará que la disponibilidad puede haber cambiado.

No se debe inventar disponibilidad ni presentar datos desactualizados como actuales.

### 4.10 Reparto y equipo

**REP-001 — Reparto**  
**Estado:** IDEA

La ficha contendrá el encabezado **Reparto y Equipo** y un carrusel horizontal de fotografías de actores y actrices.

**REP-002 — Categorías del equipo**  
**Estado:** IDEA

Debajo del carrusel aparecerán tres botones:

- **Dirección**
- **Escritores**
- **Música**

Al pulsar cada botón se mostrarán las personas correspondientes a esa categoría.

**REP-003 — Ficha de una persona**  
**Estado:** IDEA

Cada actor, actriz o integrante del equipo tendrá una ficha propia. En ella se podrán consultar las películas y series en las que ha participado.

Quedan pendientes el diseño de la ficha de persona, el nivel de detalle de los créditos y las reglas de ordenación.

### 4.11 Recomendaciones relacionadas

**REC-001 — También podría gustarte**  
**Estado:** IDEA

Al final de la ficha aparecerá el encabezado **También podría gustarte** y un carrusel de carátulas.

- Si la ficha corresponde a una película, el carrusel mostrará películas.
- Si corresponde a una serie, el carrusel mostrará series.

El algoritmo, la fuente y el orden de las recomendaciones están pendientes de definición. No se debe introducir un sistema de recomendaciones por iniciativa propia.

### 4.12 Temas visuales

**THE-001 — Obsidiana**  
**Estado:** IDEA

Tema oscuro de Prisma, llamado **Obsidiana**.

**THE-002 — Cuarzo**  
**Estado:** IDEA

Tema claro de Prisma, llamado **Cuarzo**.

Quedan pendientes las paletas de color, tipografía, formas, contraste y el comportamiento de selección del tema. No se presupone que el tema se cambie automáticamente según el sistema.

### 4.13 Ajustes

**AJU-001 — Organización por subsecciones**  
**Estado:** IDEA

La sección Ajustes estará organizada por subsecciones.

Los nombres, el orden y las opciones de cada subsección todavía no han sido especificados. No se deben inventar apartados ni preferencias.

## 5. Requisitos no funcionales y criterios de calidad

Estos criterios guían el trabajo técnico; no autorizan nuevas funciones de producto.

| ID | Criterio | Estado |
| --- | --- | --- |
| CAL-001 | Aplicación para Android; la tecnología y el grado de integración nativa quedan pendientes de investigación técnica. | APROBADO |
| CAL-002 | Interfaz adaptable al espacio disponible; la cuadrícula ajusta el número de carátulas por fila. | IDEA |
| CAL-003 | Mantener el alcance reducido y priorizar estabilidad, claridad y calidad. | APROBADO |
| CAL-004 | Investigar tecnologías, dependencias, servicios y licencias antes de adoptarlos. | APROBADO |
| CAL-005 | Probar los comportamientos implementados antes de marcarlos como completados. | APROBADO |
| CAL-006 | No generar imágenes mediante IA. | APROBADO |
| CAL-007 | No guardar secretos ni claves privadas en el repositorio. | APROBADO |
| CAL-008 | Persistencia, funcionamiento sin conexión y sincronización de datos personales. | PENDIENTE DE DEFINICIÓN |

## 6. Investigación técnica inicial

Fecha de consulta: **2026-12-22**. Esta investigación establece opciones y restricciones; no representa una selección definitiva de tecnología o proveedor.

### 6.1 Arquitectura Android

La documentación oficial de Android recomienda separar como mínimo la capa de interfaz y la capa de datos, utilizar repositorios para exponer los datos y aplicar flujo unidireccional de datos. También recomienda Jetpack Compose para nuevas aplicaciones.

Fuentes:
- [Android — Recommendations for Android architecture](https://developer.android.com/topic/architecture/recommendations)
- [Android — Guide to app architecture](https://developer.android.com/topic/architecture)

**Implicación para Prisma:** es una base técnica adecuada para estudiar cuando se apruebe el inicio del desarrollo. El framework y la arquitectura finales siguen pendientes de decisión técnica después de revisar los requisitos y herramientas disponibles.

### 6.2 Diseño adaptable

Android documenta el desarrollo de interfaces adaptables a móviles, tabletas y dispositivos plegables. La interfaz puede ajustar su disposición y navegación al tamaño disponible.

Fuente:
- [Android — Build adaptive apps](https://developer.android.com/develop/ui/compose/build-adaptive-apps)

**Implicación para Prisma:** la cuadrícula de Buscar debe calcular cuántas carátulas caben según el espacio real disponible, no usar una cantidad fija de columnas para todos los dispositivos. Los tamaños, márgenes y puntos de adaptación se definirán durante el diseño técnico.

### 6.3 Temas visuales

Jetpack Compose Material 3 permite personalizar esquema de color, tipografía y formas mediante un tema de aplicación.

Fuente:
- [Android — Material Design 3 in Compose](https://developer.android.com/develop/ui/compose/designsystems/material3)

**Implicación para Prisma:** Obsidiana y Cuarzo pueden estudiarse como dos esquemas visuales propios. No se ha elegido todavía Material 3 ni se han aprobado los valores visuales concretos.

### 6.4 Datos locales y funcionamiento sin conexión

La guía oficial de Android para aplicaciones offline-first recomienda una fuente de datos local como fuente de verdad para los datos que consume la interfaz y una fuente de red cuando el repositorio también usa datos remotos. Room se cita como una opción para datos estructurados.

Fuente:
- [Android — Build an offline-first app](https://developer.android.com/topic/architecture/data-layer/offline-first)

**Implicación para Prisma:** se debe decidir cómo se guardarán la biblioteca, las fechas de visionado, las clasificaciones, las listas y las búsquedas recientes. No se ha decidido si los datos serán únicamente locales, si habrá cuentas o si existirá sincronización. No implementar estas opciones por suposición.

### 6.5 Pruebas de interfaz

Compose dispone de APIs de prueba para localizar elementos, comprobar atributos y ejecutar acciones de usuario.

Fuente:
- [Android — Test your Compose layout](https://developer.android.com/develop/ui/compose/testing)

**Implicación para Prisma:** las interacciones de la píldora de navegación, la cuadrícula, los diálogos de visionado y clasificación, y los estados de búsqueda deberán contar con pruebas cuando se aprueben e implementen.

### 6.6 Proveedores de datos audiovisuales

TMDB es un candidato que merece evaluación porque su API documenta búsquedas y consultas de películas, series y personas, además de datos e imágenes.

Fuentes:
- [TMDB — FAQ](https://developer.themoviedb.org/docs/faq)
- [TMDB — Search & Query For Details](https://developer.themoviedb.org/docs/search-and-query-for-details)
- [TMDB — Finding Data](https://developer.themoviedb.org/docs/finding-data)
- [TMDB — Image Basics](https://developer.themoviedb.org/docs/image-basics)
- [TMDB — Discover Movies](https://developer.themoviedb.org/reference/discover-movie)
- [TMDB — Discover TV](https://developer.themoviedb.org/reference/discover-tv)

Hallazgos relevantes de la documentación consultada:

- La API permite consultar datos de películas, series y personas y sus imágenes.
- Los flujos documentados distinguen búsqueda de títulos y consulta posterior de sus detalles.
- La construcción de URL de imagen utiliza la configuración de imágenes, un tamaño y la ruta de archivo devuelta por la API.
- TMDB indica que el uso gratuito de su API está destinado a usos no comerciales y sujeto a atribución. Para proyectos comerciales indica que se debe solicitar una licencia comercial.
- La atribución indicada por TMDB incluye su logotipo aprobado y el aviso: “This product uses the TMDB API but is not endorsed or certified by TMDB.”
- TMDB indica que actualmente no proporciona un SLA.

**Estado de la decisión:** TMDB es solo un candidato de investigación. No está aprobado como proveedor de Prisma. Antes de elegirlo será necesario comprobar la cobertura de títulos y traducciones en español latinoamericano, los derechos de uso de imágenes, los requisitos de atribución, el uso previsto de Prisma (comercial o no comercial), los límites y la disponibilidad regional. La información de dónde ver contenido necesita una investigación específica adicional.

## 7. Decisiones pendientes del director

Estas cuestiones no son propuestas aprobadas. Se registran para evitar que el desarrollo invente comportamientos.

| ID | Decisión pendiente | Estado |
| --- | --- | --- |
| DEC-001 | Proveedor de datos para películas, series, personas e imágenes; naturaleza comercial o no comercial de Prisma. | PENDIENTE DE DEFINICIÓN |
| DEC-002 | País o región predeterminada para datos y disponibilidad de streaming. | PENDIENTE DE DEFINICIÓN |
| DEC-003 | Categorías y orden de los carruseles de Inicio. | PENDIENTE DE DEFINICIÓN |
| DEC-004 | Filtros disponibles en Buscar. | PENDIENTE DE DEFINICIÓN |
| DEC-005 | Acción exacta del icono Ajustes situado dentro de la barra de búsqueda. | PENDIENTE DE DEFINICIÓN |
| DEC-006 | Acción al pulsar una carátula en los resultados o carruseles. | PENDIENTE DE DEFINICIÓN |
| DEC-007 | Diseño y organización interna de Biblioteca y de las listas Vistas y Pendientes. | PENDIENTE DE DEFINICIÓN |
| DEC-008 | Creación, edición, eliminación y acceso a las listas personales mencionadas en el menú de ficha. | PENDIENTE DE DEFINICIÓN |
| DEC-009 | Si el registro de series se realiza por serie completa, temporada o episodio. | PENDIENTE DE DEFINICIÓN |
| DEC-010 | Qué fecha se utiliza como día de estreno cuando existen varias fechas o regiones. | PENDIENTE DE DEFINICIÓN |
| DEC-011 | Comportamiento de nuevos visionados, fechas repetidas y títulos sin fecha de estreno. | PENDIENTE DE DEFINICIÓN |
| DEC-012 | Si la clasificación es única por título o independiente para cada visionado. | PENDIENTE DE DEFINICIÓN |
| DEC-013 | Qué fechas se muestran exactamente en Visionados: incorporación a Vistas, visionados individuales o ambas. | PENDIENTE DE DEFINICIÓN |
| DEC-014 | Fuente y reglas de agrupación/ordenación de Colecciones. | PENDIENTE DE DEFINICIÓN |
| DEC-015 | Proveedor, cobertura geográfica y enlaces de la función Donde ver. | PENDIENTE DE DEFINICIÓN |
| DEC-016 | Diseño de las fichas de personas y detalle de sus créditos. | PENDIENTE DE DEFINICIÓN |
| DEC-017 | Fuente y reglas de También podría gustarte. | PENDIENTE DE DEFINICIÓN |
| DEC-018 | Paletas, tipografía y selección de Obsidiana y Cuarzo. | PENDIENTE DE DEFINICIÓN |
| DEC-019 | Subsecciones y opciones de Ajustes. | PENDIENTE DE DEFINICIÓN |
| DEC-020 | Almacenamiento local, copias de seguridad, cuentas y sincronización. | PENDIENTE DE DEFINICIÓN |
| DEC-021 | Versiones mínimas de Android, dispositivos soportados y criterios de adaptación a tabletas y plegables. | PENDIENTE DE DEFINICIÓN |

## 8. Criterios de aceptación y finalización

Cada requisito deberá tener criterios de aceptación concretos antes de comenzar su implementación. Como mínimo:

1. El director ha aprobado explícitamente el alcance y el comportamiento.
2. El comportamiento coincide con lo documentado, sin extras no aprobados.
3. Los estados vacíos, errores y límites relevantes están tratados.
4. Se han añadido y ejecutado pruebas pertinentes.
5. La compilación y las comprobaciones disponibles terminan correctamente.
6. Se revisaron los cambios para descartar regresiones, secretos y archivos accidentales.
7. Este PRD refleja el estado real.

Hasta cumplir estos criterios, el requisito no puede marcarse como COMPLETADO.

## 9. Historial del documento

| Fecha | Cambio |
| --- | --- |
| 2026-12-22 | Creación del PRD inicial a partir de la idea descrita por el director. Se registran estados, requisitos iniciales, investigación técnica y decisiones pendientes. |
