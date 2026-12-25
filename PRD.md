# Prisma — Product Requirements Document (PRD)

**Estado del documento:** BORRADOR  
**Estado del producto:** definición inicial con decisiones de base APROBADAS  
**Última actualización:** 2026-12-25  
**Plataforma:** Android  
**Nombre:** Prisma  
**Identificador permanente Android (`applicationId` / `namespace`):** `com.jcw.prisma`

> Este PRD registra la idea descrita por el director del producto. La presencia de una función en este documento no significa que esté aprobada para comenzar su implementación. Cada requisito mantiene un estado explícito y solo los requisitos en **APROBADO** pueden pasar a desarrollo.

## 1. Resumen del producto

Prisma será una aplicación Android centrada en descubrir, consultar y llevar un registro personal de películas y series. La idea incluye una navegación principal de tres secciones —Personal, Inicio y Descubrir (antes Buscar)—, una biblioteca personal con títulos vistos y pendientes, un catálogo visual de carátulas y una ficha detallada para cada película o serie.

La ficha debe permitir registrar cuándo se vio un título, mantener una clasificación personal, consultar visionados, colecciones relacionadas, opciones de dónde verlo, reparto y equipo, y recomendaciones del mismo tipo de contenido.

La interfaz contempla dos temas visuales: **Obsidiana** (oscuro) y **Cuarzo** (claro).

Prisma será un proyecto de **código abierto y completamente gratuito** y seguirá un enfoque **Local-First**. Los datos personales y propios de la aplicación tendrán su fuente de verdad en el dispositivo; las funciones esenciales no dependerán de la conexión a Internet.

**TMDB está aprobado como proveedor** de metadatos, imágenes y datos de disponibilidad de streaming de JustWatch obtenidos a través de TMDB, dentro de la autorización específica por escrito que el director ha proporcionado. Esa autorización permite el uso descrito, la caché ilimitada de metadatos e imágenes, la distribución pública gratuita de Prisma y la ausencia de obligaciones de atribución para este proyecto.

**Cada usuario deberá aportar sus propias credenciales de API de TMDB** en su instalación de Prisma. La aplicación no incluirá una API key o un token compartido del proyecto. La credencial se almacenará localmente y se utilizará para las peticiones de esa instalación.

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
- El identificador permanente Android **`com.jcw.prisma`** está **APROBADO** por el director para `applicationId` y `namespace`. No se debe cambiar sin autorización expresa; después de la primera distribución debe conservarse para mantener la identidad de la aplicación.
- El carácter **de código abierto y completamente gratuito** está **APROBADO**.
- El enfoque **Local-First** está **APROBADO**.
- **TMDB está APROBADO como proveedor** para los metadatos, imágenes y datos de disponibilidad de streaming de JustWatch a través de TMDB, de acuerdo con la autorización específica aportada por el director.
- Está **APROBADO** que cada usuario configure sus propias credenciales de API TMDB en su instalación de Prisma. No se incluirá una credencial compartida en el código fuente ni en el APK.
- La autorización específica de TMDB cubre el uso de los metadatos, las imágenes (carátulas, fondos, fotografías de reparto y equipo, logotipos y demás imágenes indicadas), la caché ilimitada, la distribución pública gratuita de Prisma y la ausencia de atribución para este proyecto. No se debe volver a cuestionar este permiso por referencia a condiciones generales de la FAQ pública.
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
- No se han aprobado cuentas propias de Prisma, perfiles, funciones sociales, sincronización en la nube, publicidad, suscripciones ni analítica. Local-First no implica por sí mismo sincronización entre dispositivos. Cada usuario sí necesitará una cuenta propia de TMDB para obtener sus credenciales de API; esto no equivale a iniciar sesión o sincronizar una cuenta TMDB dentro de Prisma.
- TMDB es el proveedor aprobado para metadatos, imágenes y disponibilidad de streaming de JustWatch a través de TMDB, bajo la autorización específica aportada por el director.
- Los datos de usuario y las funciones esenciales deben permanecer disponibles localmente. La información de catálogo e imágenes ya guardadas localmente deben poder consultarse sin conexión.
- Prisma es de código abierto y gratuito; el código del proyecto está licenciado bajo GNU GPL versión 3, identificador SPDX `GPL-3.0-only` (DEC-022, APROBADO).
- No se deben generar imágenes con IA para este proyecto.

## 4. Requisitos funcionales iniciales

Todos los requisitos de esta sección tienen estado **IDEA** salvo que se indique expresamente otro estado.

### 4.1 Navegación principal

**NAV-001 — Píldora de navegación principal**  
**Estado:** COMPLETADO

En las pantallas principales habrá una píldora flotante centrada horizontalmente en la zona inferior. Contendrá tres secciones, ordenadas de izquierda a derecha:

1. Personal
2. Inicio
3. Descubrir

La píldora estará presente en las tres secciones principales. No se ha especificado si debe ocultarse o transformarse al abrir una ficha u otra pantalla secundaria.

**NAV-002 — Sección inicial**  
**Estado:** COMPLETADO

Al iniciar la aplicación, la sección inicial será **Inicio**.

**Alcance aprobado por el director (2026-12-22):**
- Píldora flotante centrada horizontalmente en la zona inferior de las tres secciones principales.
- Orden visible de izquierda a derecha: **Personal**, **Inicio** y **Descubrir**.
- La selección cambia el contenido principal entre esas tres secciones y la píldora permanece visible.
- Una instalación nueva abre en **Inicio**.
- Cada sección muestra únicamente un contenido provisional vacío identificado por su nombre. No se añaden biblioteca, carruseles, búsqueda, ajustes ni otras funciones.
- El estilo utiliza Material 3 temporal; no define Obsidiana, Cuarzo ni la identidad visual definitiva.
- No se añade navegación a fichas ni una pila de pantallas secundarias, porque ese comportamiento aún no está especificado.

### 4.2 Personal y biblioteca

**PER-001 — Biblioteca personal**  
**Estado:** APROBADO

La sección **Personal** tendrá una subsección llamada **Biblioteca**, organizada por tipo de contenido:

1. **Películas**
   - **Vistas**
   - **Pendientes**
2. **Series**
   - **Vistas**
   - **Pendientes**

Reglas de contenido:

- **Películas → Vistas:** muestra películas con uno o más registros de visionado.
- **Películas → Pendientes:** muestra películas cuya marca Pendientes esté activa.
- **Series → Vistas:** muestra series que tengan al menos un visionado registrado, ya sea de la serie completa, de una temporada o de un episodio. Los historiales de los tres niveles se mantienen independientes, según VIS-002.
- **Series → Pendientes:** muestra series con la única marca Pendientes de nivel de serie completa. No existen marcas Pendientes para temporadas ni episodios, según DEC-032.
- Una película o serie puede aparecer simultáneamente en Vistas y Pendientes si conserva historial de visionados y el usuario vuelve a activar la marca Pendientes. La marca no borra el historial.

La jerarquía funcional y el diseño visual/navegación inicial de Biblioteca están aprobados en DEC-007 y DEC-033. Los filtros quedan fuera del alcance inicial; no se añaden controles de ordenación manual.

**PER-002 — Listas creadas por el usuario**  
**Estado:** IDEA

Desde el menú de opciones de una ficha se podrá agregar una película o serie a una lista creada por el usuario.

No se ha especificado todavía cómo se crean, renombran, ordenan, editan o eliminan esas listas, ni cómo se accede a ellas.

**PER-003 — Incorporar un título a Vistas o Pendientes**  
**Estado:** APROBADO

La regla se aplica tanto a películas como a series:

- **Pendientes:** el usuario puede añadir un título a Pendientes en cualquier momento, incluso si ya tiene uno o varios visionados registrados. Pendientes es una marca activa, no borra ni sustituye el historial.
- **Registrar una vista:** cada vez que el usuario registra un nuevo visionado se crea un registro independiente con la fecha local del día en que realiza la acción. Al mismo tiempo se elimina la marca activa de Pendientes.
- **Volver a Pendientes:** después de registrar un visionado, el usuario puede añadir otra vez el título a Pendientes. El historial de visionados anteriores se conserva.
- **Vistas:** un título tiene historial en Vistas cuando dispone de uno o más registros de visionado. Una película o serie con historial puede aparecer también en Pendientes si el usuario vuelve a activar esa marca; la Biblioteca presenta ambas categorías según la jerarquía aprobada en PER-001 y DEC-007. Su disposición visual exacta queda pendiente de DEC-033.

La fuente de verdad de estos registros y marcas será el almacenamiento local. Cada nuevo visionado crea un registro propio; no sobrescribe los anteriores. La fecha se establece automáticamente con el día local actual al registrar la vista. No se utiliza la fecha de estreno como fecha del visionado. La posibilidad de seleccionar o corregir manualmente la fecha queda pendiente de definición en DEC-011.

En series, la unidad de visionado puede ser la serie completa, una temporada o un episodio; las tres opciones son independientes, opcionales y combinables a elección del usuario (DEC-009). **Pendientes solo existe para la serie completa:** no se pueden marcar temporadas ni episodios como pendientes. Al registrar un visionado en cualquiera de los tres niveles se retira la única marca Pendientes de esa serie, conforme a la regla general de DEC-030 (DEC-032).

**PER-004 — Acceso y navegación a Biblioteca**  
**Estado:** EN DESARROLLO

Desde el destino principal **Personal**, el usuario accede a una única entrada llamada **Biblioteca**. Al abrirla se presenta una pantalla secundaria con la barra de búsqueda compartida con Inicio y Descubrir. El campo de búsqueda, Filtros y Ajustes están integrados dentro de una sola superficie continua. Filtros permanece deshabilitado hasta definir BUS-004.

La píldora **Películas / Series** reutiliza el mismo componente visual que la píldora principal de navegación y se sitúa flotando en la parte inferior de la pantalla, centrada horizontalmente y a la misma altura que aquella. No aparece debajo de la barra de búsqueda. Debajo de la barra, en la zona superior, permanecen los dos controles compactos **Vistas / Pendientes**, alineados a la izquierda y con menor jerarquía visual, manteniendo áreas táctiles accesibles. La selección inicial es **Películas → Vistas**.

La pantalla secundaria oculta la píldora principal de navegación. No muestra una flecha de regreso junto a la barra de búsqueda; para salir se utiliza el botón o gesto Atrás de Android. La pantalla conserva la selección de ambos selectores mientras se navega entre sus cuatro combinaciones durante la sesión de la app.

El contenido se presenta mediante una cuadrícula vertical adaptable. Cada tarjeta de contenido, cuando exista una fuente de datos conectada, mostrará una carátula vertical y el título. En esta fase no se muestran datos de ejemplo: los cuatro grupos muestran un mensaje vacío contextual hasta que se implemente la integración de biblioteca y catálogo local. Los títulos se ordenarán alfabéticamente. La cuadrícula reserva espacio inferior para que el contenido no quede oculto detrás de la píldora flotante. No se incluyen filtros ni ordenación manual.

El alcance visual de esta actualización queda descrito en DEC-036. La conexión de datos, los títulos reales, la apertura de fichas y los historiales siguen sujetos a sus requisitos y decisiones propios.

### 4.3 Inicio

**HOM-002 — Barra de búsqueda compartida**  
**Estado:** APROBADO para su presentación visual.

Inicio muestra en la parte superior la misma barra de búsqueda compartida con Biblioteca y Descubrir, junto al acceso a Ajustes. En Inicio no se muestra el icono Filtros. La introducción de texto se conserva en estado compartido con las otras superficies; la consulta a TMDB solo se inicia al pulsar Buscar/Enter en el teclado, conforme a BUS-001. La presentación de resultados sigue sujeta a BUS-002/DEC-028.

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

**BUS-001 — Barra de búsqueda en Descubrir**  
**Estado:** APROBADO para la entrada textual.

El destino principal **Descubrir** (antes etiquetado Buscar) muestra en la parte superior una única barra continua que contiene el campo de búsqueda de una sola línea con el texto de ayuda **Buscar...**, el icono Filtros y el icono Ajustes. El campo y ambos iconos forman parte de la misma superficie visual, sin botones colocados fuera de ella. La misma barra, con el mismo texto de consulta compartido, también aparece en Inicio y Biblioteca. En Inicio no se muestra Filtros.

El campo permite introducir texto para buscar películas y series en TMDB. La consulta se inicia únicamente al pulsar Buscar/Enter en el teclado: escribir o modificar el texto no realiza peticiones. Este comportamiento se aplica desde las barras compartidas de Inicio, Biblioteca y Descubrir. Una consulta vacía no se envía a TMDB. Los estados iniciales de carga, error y lista sin resultados ya están implementados; su presentación definitiva sigue pendiente de DEC-028. La integración de búsqueda pertenece a FLU-001.

El icono Filtros aparece únicamente en Descubrir y Biblioteca; permanece visualmente presente pero deshabilitado mientras BUS-004 no defina los filtros disponibles y su comportamiento.

**BUS-002 — Presentación de resultados de búsqueda**  
**Estado:** APROBADO PARCIALMENTE

El director aprueba presentar los resultados en una **lista vertical**. Cada fila muestra el título y el tipo de contenido (película o serie) para identificar el resultado. Se conserva el orden en el que TMDB devuelve los elementos; Prisma no aplica una ordenación local en esta fase. La lista utiliza carga diferida y claves estables basadas en el identificador local de catálogo para mantener el comportamiento eficiente y coherente al actualizar sus elementos.

La presentación aprobada no incluye todavía carátulas, sinopsis ni título original. Tampoco añade interacción de selección mientras permanezca pendiente la ficha básica y su conjunto de campos (DEC-029). Se muestran estados operativos mínimos para búsqueda en curso, error de petición y lista sin resultados; su estilo y tratamiento definitivo siguen sujetos a revisión.

Quedan pendientes la ficha visual completa de cada fila, el tratamiento de carátulas e imágenes ausentes, la política de ordenación, la paginación visible y el diseño definitivo de los estados de carga, error y ausencia de resultados (DEC-028). La acción de abrir una ficha al seleccionar un resultado está aprobada en DEC-006, pero su presentación sigue pendiente de DEC-029.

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
**Estado:** APROBADO para las reglas de negocio; la disposición visual de las acciones sigue pendiente de definición.

La ficha básica de películas y series ofrecerá acciones para registrar una vista y añadir el título a Pendientes. Se aplican estas reglas:

- Añadir a **Pendientes** activa la marca de pendiente para ese título y puede hacerse en cualquier momento, incluso si tiene visionados anteriores.
- Registrar una **vista** crea un nuevo registro de visionado con la fecha local del día actual. Se permiten varios registros del mismo título en una misma fecha; cada acción explícita crea su propio registro y no se deduplica por día (DEC-039). No se utiliza la fecha de estreno como fecha del visionado. La posibilidad de corregir manualmente la fecha o eliminar un registro queda pendiente de DEC-011.
- Cada nuevo visionado elimina la marca activa de Pendientes, sin borrar visionados anteriores.
- El usuario puede volver a añadir a Pendientes el mismo título después de haber registrado una vista.

La ubicación, el estilo, los textos definitivos y el tipo de control visual de estas acciones no quedan aprobados por esta regla funcional.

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

**FIC-008 — Ficha básica de catálogo para FLU-001**  
**Estado:** PENDIENTE DE DEFINICIÓN

Al seleccionar un resultado de película o serie, Prisma abrirá una ficha básica que permita identificar el título y decidir si se añade a Vistas o Pendientes.

Todavía deben aprobarse los campos concretos, el orden, la presentación y el tratamiento de los datos ausentes (DEC-029). La ficha básica permitirá acceder a las acciones de Vistas y Pendientes definidas en FIC-005. No incorpora automáticamente colecciones, disponibilidad, reparto, equipo ni recomendaciones; esos requisitos conservan sus estados individuales. La clasificación puede registrarse independientemente del visionado conforme a CLA-003, pero su interfaz sigue pendiente.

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

Una vez clasificado un título, el acceso de la ficha podrá mostrar su puntuación. El diseño de ese acceso, la edición y la eliminación de una clasificación todavía no están aprobados y deben definirse antes de implementar esa interacción.

La relación funcional entre clasificación y visionado queda definida en CLA-003. La gestión de las clasificaciones independientes del historial sigue pendiente en DEC-012.

**CLA-003 — Clasificación opcional e independiente del visionado**  
**Estado:** APROBADO

La regla se aplica tanto a películas como a series:

- Cada visionado puede tener una clasificación asociada en una escala de **1 a 10**; añadirla es opcional.
- Se puede registrar una clasificación para un título aunque no exista ningún visionado.
- Se puede registrar un visionado sin asignarle ninguna clasificación.
- Por tanto, ni el visionado obliga a clasificar ni la clasificación obliga a registrar un visionado.

La puntuación asociada a un visionado pertenece a ese registro de visionado concreto. Una clasificación realizada sin visionado es independiente del historial. Se permiten varias clasificaciones independientes para una misma película o serie; cada acción de guardar una nueva clasificación crea un registro separado y conserva las anteriores, sin sobrescribirlas (DEC-040). En series, estas clasificaciones independientes pueden aplicarse opcionalmente a la serie completa, a temporadas y a episodios, como niveles separados que el usuario puede combinar; una clasificación en un nivel no crea ni modifica clasificaciones de los demás niveles (DEC-041). La edición/eliminación y la presentación de una puntuación general siguen pendientes de DEC-012 y DEC-026.

### 4.7 Historial de visionados

**VIS-001 — Consulta de visionados**  
**Estado:** IDEA

La pantalla o ventana para consultar el historial todavía no tiene diseño aprobado. Cuando se defina, deberá poder representar los registros individuales de visionado y la clasificación opcional que corresponda a cada uno.

**VIS-002 — Registro individual de cada visionado**  
**Estado:** APROBADO

Cada acción explícita de registrar una vista crea un registro individual con la fecha local del día en que se realizó esa acción. Se permiten varios registros del mismo título en una misma fecha: el usuario decide si registra uno o varios visionados y Prisma conserva cada acción como un registro separado, sin límite diario ni deduplicación por fecha. Una película puede acumular varios registros de visionado incluso en el mismo día.

En una serie, el usuario puede elegir libremente registrar visionados en cualquiera de estos tres niveles:
- **Serie completa.**
- **Temporada.**
- **Episodio.**

Los tres niveles son independientes y opcionales. El usuario puede utilizar solo uno, dos o los tres niveles, según prefiera. Registrar la serie completa no crea registros para sus temporadas ni episodios; registrar una temporada no registra automáticamente sus episodios ni la serie completa; registrar un episodio tampoco modifica los registros de la temporada ni de la serie. Cada registro conserva su propia fecha local y puede tener una clasificación opcional de 1 a 10.

En series existe una sola marca **Pendientes** asociada a la serie completa. No hay marcas independientes para temporadas ni episodios. Registrar un visionado de la serie completa, de una temporada o de un episodio elimina esa única marca Pendientes de la serie; el usuario puede volver a añadir la serie a Pendientes después. Los registros de visionado de los tres niveles permanecen independientes.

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

### 4.12 Temas visuales y apariencia

**THE-001 — Obsidiana**  
**Estado:** APROBADO

Tema oscuro de Prisma, llamado **Obsidiana**. Se selecciona manualmente desde Ajustes → Apariencia.

**THE-002 — Cuarzo**  
**Estado:** APROBADO

Tema claro de Prisma, llamado **Cuarzo**. Se selecciona manualmente desde Ajustes → Apariencia.

**THE-003 — Selector de apariencia**  
**Estado:** COMPLETADO

En **Ajustes → Apariencia** habrá tres opciones excluyentes:

1. **Automático:** Prisma seguirá el modo claro u oscuro configurado en Android. Si el sistema cambia de tema, Prisma actualizará su apariencia mientras esta opción esté seleccionada.
2. **Obsidiana:** fuerza el tema oscuro de Prisma, independientemente del tema del dispositivo.
3. **Cuarzo:** fuerza el tema claro de Prisma, independientemente del tema del dispositivo.

Reglas aprobadas:
- En una instalación nueva, la selección predeterminada será **Automático**.
- La preferencia elegida se guardará localmente y se conservará al cerrar y volver a abrir Prisma.
- La opción Automático seguirá los cambios de tema del sistema; las opciones Obsidiana y Cuarzo mantendrán la elección manual.

La paleta cromática completa de ambos temas está aprobada y documentada en la sección 6.14. La aprobación de esa paleta no cierra el diseño visual completo: tipografía, formas, iconografía, estilo de componentes y otros detalles permanecen pendientes de definición (DEC-026).

**THE-004 — Aplicación de la paleta azul moderada**  
**Estado:** COMPLETADO

Se aplicaron los esquemas de color vigentes aprobados en DEC-018 y revisados en DEC-027 para Obsidiana y Cuarzo en Material 3, junto con los tokens semánticos y auxiliares descritos en la sección 6.14. No se modificó el comportamiento de Automático, las superficies neutrales aprobadas ni se introdujeron colores dinámicos del fondo de pantalla. La compilación debug pasó en CI Android #32 (run `51214832610`) y el director confirmó que instaló esa versión en su teléfono y que el resultado de la paleta azul está correcto. La combinación anterior Océano queda sustituida por la identidad azul moderada centrada en `#76B5F0`.

### 4.13 Ajustes

**AJU-001 — Organización por subsecciones**  
**Estado:** COMPLETADO

La pantalla principal de Ajustes muestra las subsecciones disponibles como entradas independientes. En este incremento solo aparece la entrada **Apariencia**. La configuración de TMDB y otras subsecciones no se incorporan a esta pantalla en este incremento; sus requisitos y alcance visual se mantienen separados.

**AJU-002 — Subsección Apariencia**  
**Estado:** COMPLETADO

Ajustes mostrará una entrada **Apariencia** en su pantalla principal. Al seleccionarla, se abrirá una pantalla propia que contendrá las tres opciones aprobadas en THE-003: Automático, Obsidiana y Cuarzo.

Las opciones de tema no aparecerán directamente en la pantalla principal de Ajustes. Los nombres, el orden y las demás opciones de otras subsecciones todavía no han sido especificados. No se deben inventar apartados ni preferencias.

### 4.14 Credenciales propias de TMDB

**TMDB-001 — Cada usuario aporta sus propias credenciales**  
**Estado:** APROBADO

Cada persona que utilice Prisma tendrá que obtener y añadir sus propias credenciales de API TMDB en su instalación de la aplicación.

- La configuración estará disponible en Ajustes, dentro de una subsección de TMDB.
- Prisma no tendrá una API key ni un API Read Access Token compartido, propio del proyecto, incluido en el repositorio, recursos, configuración de compilación o APK.
- Las credenciales introducidas pertenecen al usuario y se guardarán únicamente en el almacenamiento local de esa instalación, utilizando un mecanismo seguro de Android que se definirá tras investigar la solución vigente.
- Las credenciales se usarán para autenticar las peticiones de lectura dirigidas a los endpoints oficiales de TMDB. No se enviarán a un servidor de Prisma ni a terceros.
- Si no hay una credencial configurada o esta no es válida, las funciones personales y los datos que ya están guardados localmente seguirán disponibles. Las consultas en línea a TMDB necesitarán una credencial válida.
- No se trata de iniciar sesión en TMDB desde Prisma ni de autorizar a Prisma a modificar favoritos, listas o valoraciones de una cuenta TMDB. La función aprobada es aportar una credencial de aplicación para que la instalación pueda consultar el catálogo.

El tipo exacto de credencial que solicitará el campo se documenta en la investigación técnica 6.8. La recomendación preliminar es utilizar el **API Read Access Token** de TMDB mediante el encabezado HTTP **Authorization: Bearer**, pendiente de verificarlo con los endpoints de lectura que Prisma necesite.


### 4.15 Primer flujo integrado de catálogo a biblioteca

**FLU-001 — Buscar, consultar una ficha básica y guardar en la biblioteca local**  
**Estado:** APROBADO (alcance funcional general; detalles de interfaz y comportamiento siguen pendientes)

El primer flujo funcional integrado de Prisma será:

1. El usuario introduce texto en Buscar.
2. Prisma consulta TMDB para localizar películas y series; los resultados de personas no forman parte de este flujo.
3. El usuario selecciona un resultado y abre la ficha básica correspondiente.
4. Desde esa ficha, el usuario puede registrar un nuevo visionado o añadir el título a Pendientes.
5. Cada visionado crea un registro con la fecha local del día actual. Cada registro puede tener una clasificación opcional de 1 a 10; también se puede clasificar un título sin registrar un visionado.
6. Registrar un visionado elimina la marca activa de Pendientes, pero no borra visionados anteriores. El usuario puede volver a añadir el título a Pendientes más adelante.
7. La Biblioteca de Personal se organiza en **Películas** y **Series**; dentro de cada grupo se puede consultar **Vistas** y **Pendientes**. En Series, Vistas incluye cualquier historial de serie completa, temporada o episodio; Pendientes es una única marca de la serie completa.
8. Los registros personales se guardan localmente y se pueden consultar y gestionar sin conexión. La búsqueda de títulos que todavía no estén guardados requiere conexión y credenciales TMDB válidas.

**Límites expresos de FLU-001:**
- No incorpora filtros, búsqueda avanzada ni historial de búsquedas recientes.
- No incorpora los carruseles de Inicio.
- No incorpora listas personalizadas ni reseñas.
- No incorpora colecciones, disponibilidad de streaming, reparto, equipo ni recomendaciones.
- No incorpora cuentas Prisma, sincronización en la nube ni sincronización entre dispositivos.
- La fecha inicial de cada visionado es automáticamente el día local actual en que se realiza la acción; no se utiliza la fecha de estreno. Se permiten varios registros del mismo título el mismo día, uno por cada acción explícita del usuario (DEC-039). La corrección manual de fechas y la eliminación de registros siguen pendientes de DEC-011.
- La clasificación opcional asociada al visionado o independiente del historial se rige por CLA-003; la interfaz y la multiplicidad de clasificaciones independientes permanecen pendientes.
- No altera la navegación principal ni los temas Obsidiana y Cuarzo.

**Dependencias ya aprobadas:** TMDB-001 autoriza que cada usuario configure su propia credencial desde Ajustes → TMDB; CAL-008 y CAL-009 establecen el funcionamiento Local-First y la persistencia local de los datos e información de catálogo guardados.

La interfaz inicial de Biblioteca puede implementarse con la aprobación PER-004/DEC-033. Antes de completar el flujo integrado FLU-001 (búsqueda, ficha, escritura/lectura de biblioteca y datos offline) deben cerrarse los detalles pendientes DEC-001, DEC-011, DEC-012, DEC-013, DEC-028, DEC-029 y DEC-031. La compatibilidad de compilación TEC-004 ya está COMPLETADA. Las reglas de visionado, Pendientes y clasificación están fijadas en PER-003, FIC-005, CLA-003, VIS-002 y DEC-030/032. No se deben inventar los detalles restantes ni marcarlos como completados.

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
| CAL-008 | Enfoque Local-First: los datos personales tienen su fuente de verdad local y las operaciones esenciales con esos datos funcionan sin conexión. | APROBADO |
| CAL-009 | Datos de catálogo e imágenes de TMDB que ya estén guardados localmente se pueden consultar sin conexión; las respuestas de red se persisten localmente antes de alimentar la interfaz. | APROBADO |
| CAL-010 | Prisma es de código abierto y completamente gratuito. | APROBADO |
| CAL-011 | TMDB es el proveedor aprobado para metadatos, imágenes y datos de disponibilidad JustWatch entregados a través de TMDB, conforme a la autorización específica indicada en 6.6. | APROBADO |
| CAL-013 | Cada instalación debe ser configurada con las credenciales TMDB que aporte su propio usuario; no se incluye una credencial compartida en Prisma. | APROBADO |
| CAL-014 | La credencial TMDB del usuario se guarda localmente con protección adecuada y nunca se registra ni se transmite a un servidor de Prisma. | APROBADO |
| CAL-012 | La sincronización en la nube o entre dispositivos no forma parte del alcance aprobado. No implementarla sin una decisión expresa posterior del director. | FUERA DEL ALCANCE ACTUAL |

## 6. Investigación técnica inicial

Fecha de consulta: **2026-12-22**. Esta investigación establece opciones y restricciones; no representa una selección definitiva de tecnología o proveedor.

### 6.1 Arquitectura Android

La documentación oficial de Android recomienda separar como mínimo la capa de interfaz y la capa de datos, utilizar repositorios para exponer los datos y aplicar flujo unidireccional de datos. También recomienda Jetpack Compose para nuevas aplicaciones.

Fuentes:
- [Android — Recommendations for Android architecture](https://developer.android.com/topic/architecture/recommendations)
- [Android — Guide to app architecture](https://developer.android.com/topic/architecture)

**Implicación para Prisma:** se ha seleccionado **Jetpack Compose** como toolkit de interfaz para la base Android descrita en 6.11. Esta elección técnica no aprueba las pantallas o comportamientos IDEA del producto ni fija todavía la arquitectura completa, las capas de datos o el sistema de persistencia.

### 6.2 Diseño adaptable

Android documenta el desarrollo de interfaces adaptables a móviles, tabletas y dispositivos plegables. La interfaz puede ajustar su disposición y navegación al tamaño disponible.

Fuente:
- [Android — Build adaptive apps](https://developer.android.com/develop/ui/compose/build-adaptive-apps)

**Implicación para Prisma:** la cuadrícula de Buscar debe calcular cuántas carátulas caben según el espacio real disponible, no usar una cantidad fija de columnas para todos los dispositivos. Los tamaños, márgenes y puntos de adaptación se definirán durante el diseño técnico.

### 6.3 Temas visuales

Jetpack Compose Material 3 permite personalizar esquema de color, tipografía y formas mediante un tema de aplicación.

Fuente:
- [Android — Material Design 3 in Compose](https://developer.android.com/develop/ui/compose/designsystems/material3)

**Implicación técnica para Prisma (consulta: 2026-12-22):**

- isSystemInDarkTheme() permite que Automático siga el modo oscuro/claro de Android en Compose. La preferencia Obsidiana/Cuarzo sustituye explícitamente ese resultado.
- `PrismaTheme` selecciona `ObsidianColorScheme` o `QuartzColorScheme` según el modo efectivo de apariencia. Los esquemas fijos y la paleta aprobada están definidos en `PrismaColors.kt` y descritos en 6.14. No se llama a `dynamicDarkColorScheme()` ni a `dynamicLightColorScheme()`: el color dinámico del fondo de pantalla permanece desactivado. La tipografía y las formas siguen usando los valores Material 3 mientras DEC-026 continúe pendiente.
- Preferences DataStore **1.2.1** es la versión estable indicada en la documentación oficial de Android consultada el 22 de diciembre de 2026. La versión 1.3.0 probada inicialmente declaró `minSdk 24` en su manifiesto y no es compatible con el `minSdk 23` provisional de Prisma; se selecciona 1.2.1 para mantener el mínimo actual sin forzar compatibilidad. La preferencia se almacena como clave de texto local, se expone mediante Flow y se observa en Compose respetando el ciclo de vida. La ausencia de valor significa Automático.
- lifecycle-runtime-compose **2.11.0** es estable (17 de junio de 2026) y proporciona collectAsStateWithLifecycle() para observar el Flow desde la interfaz.
- Al mantener la pantalla edge-to-edge, los iconos de las barras de estado y navegación se ajustan al modo efectivo de Prisma para conservar el contraste cuando una selección manual difiere del tema Android.

Fuentes oficiales consultadas el 2026-12-22:
- [Android — Material Design 3 in Compose](https://developer.android.com/develop/ui/compose/designsystems/material3)
- [Android — DataStore](https://developer.android.com/topic/libraries/architecture/datastore)
- [AndroidX DataStore — versiones y notas de publicación (1.2.1 estable; 1.3.0-alpha11 en la tabla oficial consultada)](https://developer.android.com/jetpack/androidx/releases/datastore)
- [Android — Guía de Preferences DataStore (declara 1.2.1)](https://developer.android.com/topic/libraries/architecture/datastore)
- [AndroidX Lifecycle — versiones y notas de publicación (2.11.0 estable, 17-06-2026)](https://developer.android.com/jetpack/androidx/releases/lifecycle)
- [Android — Estado y Jetpack Compose](https://developer.android.com/develop/ui/compose/state)
- [Android — Pantallas de inicio y carga de preferencias locales antes del primer fotograma](https://developer.android.com/develop/ui/views/launch/splash-screen)
- [AndroidX Core — SplashScreen 1.2.0 estable (5-11-2025)](https://developer.android.com/jetpack/androidx/releases/core)
- [Android — Configurar edge-to-edge en Compose](https://developer.android.com/develop/ui/compose/system/setup-e2e)

### 6.4 Datos locales y funcionamiento sin conexión

La guía oficial de Android define una aplicación offline-first como aquella que conserva todas o una parte crítica de sus funciones sin Internet. Recomienda que las lecturas procedan de una fuente de datos local que actúe como fuente de verdad; cuando un repositorio utiliza red, debe combinar una fuente local y otra de red. La interfaz y la capa de dominio no deben comunicarse directamente con la red: el repositorio obtiene los datos remotos y actualiza la fuente local. Android cita Room para datos estructurados, DataStore para datos clave-valor y archivos para otros recursos.

Fuente:
- [Android — Build an offline-first app](https://developer.android.com/topic/architecture/data-layer/offline-first)
- [Android — Data layer](https://developer.android.com/topic/architecture/data-layer)

**Implicación aprobada para Prisma:**
- La biblioteca, los estados Vistas y Pendientes, los visionados, las clasificaciones, las listas personales, las búsquedas recientes y las preferencias propias de Prisma deben guardarse localmente y leerse desde esa fuente local.
- Las acciones del usuario sobre esos datos deben guardarse localmente sin exigir una conexión.
- TMDB es una fuente remota complementaria para descubrir y actualizar metadatos, imágenes y disponibilidad de streaming. Los resultados e imágenes que se incorporen al almacenamiento local deben seguir disponibles cuando no haya conexión.
- Si TMDB está temporalmente fuera de servicio, Prisma debe seguir abriendo y permitiendo gestionar los datos locales. Solo la consulta de datos que nunca se han obtenido ni guardado localmente puede necesitar conexión.
- La tecnología concreta de almacenamiento, el formato de caché y sus reglas de actualización se decidirán después de investigar las opciones técnicas. Room es una candidata documentada por Android, no una elección ya fijada.
- El enfoque Local-First no autoriza por sí mismo cuentas ni sincronización en la nube o entre dispositivos; esas funciones no están aprobadas.

### 6.5 Pruebas de interfaz

Compose dispone de APIs de prueba para localizar elementos, comprobar atributos y ejecutar acciones de usuario.

Fuente:
- [Android — Test your Compose layout](https://developer.android.com/develop/ui/compose/testing)

**Implicación para Prisma:** las interacciones de la píldora de navegación, la cuadrícula, los diálogos de visionado y clasificación, y los estados de búsqueda deberán contar con pruebas cuando se aprueben e implementen.

### 6.6 Proveedor de catálogo, imágenes y disponibilidad: TMDB

**Estado:** APROBADO por el director.

TMDB es el proveedor aprobado para los metadatos de películas, series y personas, las imágenes asociadas y los datos de disponibilidad de streaming de JustWatch que TMDB expone a través de su API.

Documentación técnica del proveedor:
- [TMDB — FAQ](https://developer.themoviedb.org/docs/faq)
- [TMDB — Search & Query For Details](https://developer.themoviedb.org/docs/search-and-query-for-details)
- [TMDB — Finding Data](https://developer.themoviedb.org/docs/finding-data)
- [TMDB — Image Basics](https://developer.themoviedb.org/docs/image-basics)
- [TMDB — Discover Movies](https://developer.themoviedb.org/reference/discover-movie)
- [TMDB — Discover TV](https://developer.themoviedb.org/reference/discover-tv)

#### Autorización específica de Prisma

El director ha proporcionado una respuesta escrita atribuida al equipo de TMDB. Esa respuesta confirma expresamente para Prisma:

1. El uso de metadatos de TMDB está permitido.
2. Se permite el almacenamiento en caché ilimitado de metadatos e imágenes.
3. No se exige atribución, logotipo ni aviso de TMDB para Prisma.
4. Se permite la distribución pública de Prisma, de código abierto y gratuitamente, sin monetización.
5. La autorización de imágenes incluye carátulas y carteles, fondos, fotografías de actores y profesionales, logotipos y las demás imágenes señaladas en la respuesta.
6. Se autoriza el uso de los datos de disponibilidad de streaming procedentes de JustWatch a través de TMDB, sin obligación adicional de atribución a JustWatch ni a otra fuente.
7. TMDB reconoce que no ofrece actualmente un SLA formal y confirma que la autorización de uso sigue siendo válida; Prisma debe funcionar correctamente cuando TMDB esté temporalmente fuera de servicio.

**Regla del proyecto:** esta respuesta específica es la autorización aplicable a Prisma y prevalece para este proyecto sobre las condiciones generales descritas en la FAQ pública. No se debe volver a plantear como pendiente la autorización, la atribución, la caché ilimitada ni el permiso para distribuir públicamente Prisma de forma gratuita. La fecha de recepción de esta confirmación por el proyecto es 2026-12-22; la fecha original de emisión de la respuesta no fue indicada en la conversación.

#### Consecuencias técnicas

- Las credenciales de acceso a TMDB deben protegerse y nunca deben incluirse en el control de versiones.
- Todas las comunicaciones con TMDB deben quedar detrás de la capa de datos/repositorios; las pantallas no deben llamar directamente a la API.
- Los metadatos e imágenes recuperados se deben persistir localmente para que el contenido ya consultado pueda verse sin conexión.
- La aplicación debe tolerar errores, interrupciones, límites de consulta y ausencia temporal de TMDB sin perder ni bloquear los datos locales.
- La autorización permite caché ilimitada; no obliga a usar una política de eliminación. La estrategia de actualización, invalidación y almacenamiento local de imágenes se definirá técnicamente sin reabrir la autorización.
- La cobertura de localización al español latinoamericano, la disponibilidad regional y los campos realmente expuestos por los endpoints deberán comprobarse durante la implementación técnica. Estas comprobaciones no ponen en duda la autorización concedida.


### 6.7 Investigación de licencias de código abierto

La licencia de código abierto se aplica al **código que Prisma posee y publica**.

**Decisión del director: APROBADA — GNU General Public License versión 3 (`GPL-3.0-only`).** La selección queda cerrada; las demás licencias de la tabla se mantienen como información comparativa y no como alternativas pendientes. No concede por sí misma derechos sobre marcas, contenido de terceros, imágenes, metadatos ni credenciales de TMDB. Las dependencias incluidas en la aplicación conservan sus propias licencias y deben revisarse por separado.

La OSI mantiene la lista de licencias aprobadas. Las licencias más relevantes para evaluar en Prisma son:

| Familia | Licencias representativas | Efecto principal | Encaje en Prisma |
| --- | --- | --- | --- |
| Permisiva | MIT, BSD-2-Clause, BSD-3-Clause | Permite usar, modificar, redistribuir e incluso crear derivados cerrados; conserva avisos de licencia y copyright. | Compatible. |
| Permisiva con cláusulas de patentes | Apache-2.0 | Permisiva, con concesión expresa de patentes y condiciones de avisos y redistribución. | Compatible; candidata si se prioriza reutilización y claridad sobre patentes. |
| Copyleft débil por archivo | MPL-2.0 | Las modificaciones de archivos cubiertos permanecen bajo MPL; permite combinar esos archivos con otros componentes bajo otras licencias. | Compatible; candidata intermedia. |
| Copyleft de bibliotecas | LGPL-3.0 | Diseñada principalmente para bibliotecas; impone condiciones para modificaciones y para enlazar o distribuir software que la utiliza. | Compatible en ciertos escenarios; menos natural como licencia de toda una aplicación Android. |
| Copyleft fuerte | GPL-3.0-only / GPL-3.0-or-later | Las obras derivadas cubiertas que se distribuyen deben respetar GPL y las obligaciones de código fuente correspondiente. | Compatible; candidata si se quiere mantener libre el software derivado distribuido. |
| Copyleft fuerte para servicios de red | AGPL-3.0-only / AGPL-3.0-or-later | Similar a GPL y añade una obligación de ofrecer el código fuente de versiones modificadas utilizadas por usuarios a través de la red. | Es válida, pero su cláusula distintiva no aporta una ventaja clara al alcance actual de Prisma, que es una app Local-First sin servidor propio aprobado. |

Fuentes:
- [OSI — Licencias de código abierto aprobadas](https://opensource.org/licenses)
- [OSI — Definición de código abierto](https://opensource.org/osd)
- [OSI — MIT](https://opensource.org/license/mit)
- [Apache Software Foundation — Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [OSI — BSD 3-Clause](https://opensource.org/license/bsd-3-clause)
- [Mozilla — FAQ MPL 2.0](https://www.mozilla.org/en-US/MPL/2.0/FAQ/)
- [OSI — GPL 3.0](https://opensource.org/license/gpl-3-0)
- [OSI — AGPL 3.0](https://opensource.org/license/agpl-3-0)
- [Creative Commons — FAQ sobre licencias para software](https://creativecommons.org/faq/)

Aclaraciones importantes:

- "Gratuito" se refiere al precio de la versión oficial de Prisma; "código abierto" se refiere a las libertades que ofrece la licencia. Son conceptos distintos.
- Una licencia aprobada por OSI no puede prohibir usos comerciales. Por tanto, terceros pueden distribuir o vender sus propias copias o derivados si cumplen la licencia. Prisma puede mantener su distribución oficial gratuita, pero una licencia de código abierto no permite imponer una prohibición general de cobrar por derivados.
- Creative Commons desaconseja sus licencias para el código de software. Pueden utilizarse para documentación, contenido visual u otras obras separadas cuando el titular tenga derechos para licenciarlas, pero no son la opción adecuada para el código fuente de Prisma.
- Las licencias permisivas permiten que terceros distribuyan derivados cerrados. Las licencias copyleft obligan a mantener abiertas determinadas partes o las obras derivadas cubiertas cuando se distribuyen, según el alcance de cada licencia.
- La elección de licencia no sustituye el análisis de licencias de dependencias. Antes de publicar binarios se debe generar y revisar un inventario de componentes y cumplir los avisos y obligaciones aplicables.

**Estado de la decisión:** se ha seleccionado **GNU GPL versión 3 (`GPL-3.0-only`)**. No se elige `GPL-3.0-or-later`; la licencia se limita a la versión 3. El archivo `LICENSE` contiene el texto íntegro de GNU GPL versión 3. Los avisos SPDX en los archivos de código y la revisión de compatibilidad de dependencias se harán al incorporar código y bibliotecas al repositorio.

### 6.8 Autenticación y credenciales de TMDB por usuario

La documentación de TMDB distingue autenticación de aplicación y autenticación de usuario:

- La autenticación de aplicación es la que identifica una aplicación o integración que consulta la API.
- Se puede usar la API Key v3 como parámetro api_key o un API Read Access Token como credencial Bearer.
- TMDB presenta el API Read Access Token como método predeterminado. Indica que tiene el mismo nivel de acceso que la API Key y que puede utilizarse tanto con métodos v3 como v4.
- Las credenciales se solicitan desde una cuenta TMDB, en la sección de ajustes/API. La guía de inicio indica que el proceso de registro no está optimizado para móviles y recomienda utilizar un navegador de escritorio.
- La autenticación de usuario TMDB es distinta: utiliza tokens/sesiones para permitir acciones sobre la cuenta TMDB del usuario, como gestionar listas y valoraciones. Esa integración no está aprobada ni es necesaria para la consulta de catálogo de Prisma.

Fuentes:
- [TMDB — Application authentication](https://developer.themoviedb.org/docs/authentication-application)
- [TMDB — Getting started](https://developer.themoviedb.org/docs/getting-started)
- [TMDB — User authentication](https://developer.themoviedb.org/docs/authentication-user)
- [Android — Android Keystore system](https://developer.android.com/privacy-and-security/keystore)

**Recomendación técnica preliminar (no decisión funcional nueva):** estudiar el uso del API Read Access Token en el encabezado HTTP Authorization: Bearer, en lugar de colocar la API Key v3 en el parámetro de la URL. La propia documentación de TMDB lo presenta como método predeterminado y compatible con las APIs v3/v4. Antes de implementarlo se verificará que todos los endpoints de lectura usados por Prisma aceptan ese método.

**Protección local:** la credencial aportada debe almacenarse cifrada en el almacenamiento privado de la aplicación, protegiendo la clave de cifrado mediante Android Keystore. Android indica que el material de claves de Keystore no es exportable y que el sistema puede restringir los usos criptográficos. Esto reduce el riesgo de extracción, pero no debe describirse como protección absoluta frente a un dispositivo comprometido o modificado.

**Flujo esperado:** el usuario obtiene sus credenciales desde su cuenta TMDB, las introduce en Prisma y la aplicación las conserva localmente. Prisma las usa directamente contra TMDB. No se debe registrar la credencial en logs ni incluirla en capturas de errores, telemetría o exportaciones.


### 6.9 Versionado y distribución mediante GitHub Releases

**Estado:** PROPUESTA — pendiente de aprobación del director.

**Base elegida por el director para esta propuesta:** Semantic Versioning 2.0.0 (SemVer). La primera etapa de publicación será Alpha y la primera versión prevista será `0.1.0-alpha.1`. La política completa descrita a continuación se presenta para revisión; no se considera aprobada hasta que el director lo confirme expresamente.

#### Convención de versión

SemVer utiliza el formato `MAJOR.MINOR.PATCH` y permite añadir un identificador de pre-lanzamiento después de un guion. La especificación está concebida para software con una API pública declarada. Prisma es una aplicación Android, por lo que esta propuesta adapta sus principios al contrato de compatibilidad que ofrece la aplicación a sus usuarios: comportamiento de la app, continuidad de actualización y compatibilidad de los datos locales y de los formatos de datos que lleguen a documentarse. No se presupone que Prisma tenga una API pública de biblioteca o servicio.

Reglas propuestas:

- **MAJOR:** cambios incompatibles con el contrato de compatibilidad establecido para versiones estables, por ejemplo, una modificación que impida utilizar datos locales o formatos previamente soportados sin una migración compatible.
- **MINOR:** nuevas capacidades o mejoras compatibles con los datos y el comportamiento ya soportados.
- **PATCH:** correcciones de errores y ajustes compatibles, sin introducir una capacidad que cambie el alcance funcional.
- Durante la etapa inicial `0.y.z`, Prisma se considera en desarrollo inicial y su contrato todavía no es estable. Se propone utilizar `0.y.z` para comunicar la evolución, sin prometer compatibilidad permanente antes de `1.0.0`.
- `1.0.0` se reservará para cuando el director considere que la base funcional y el contrato de compatibilidad de Prisma están suficientemente definidos como para declarar una primera versión estable.

#### Pre-lanzamientos

Las versiones previas a una versión final llevarán un sufijo. Se propone utilizar estas etapas, solo cuando correspondan:

| Etapa | Ejemplo | Uso propuesto |
| --- | --- | --- |
| Alpha | `0.1.0-alpha.1` | Primera distribución temprana; puede contener funciones incompletas y cambios importantes. |
| Alpha sucesiva | `0.1.0-alpha.2` | Nueva compilación Alpha del mismo objetivo de versión. El número final aumenta en cada publicación. |
| Beta | `0.1.0-beta.1` | Versión con el alcance previsto más completo, destinada a pruebas más amplias y corrección de problemas. |
| Release Candidate | `0.1.0-rc.1` | Candidata a publicación final si no aparecen problemas que requieran cambios. |
| Estable | `0.1.0` | Versión final sin sufijo de pre-lanzamiento. |

No es obligatorio publicar todas las etapas. Si el alcance evoluciona y se abre un nuevo objetivo de versión, el número base puede avanzar, por ejemplo a `0.2.0-alpha.1`. El primer `1.0.0` estable se alcanzará cuando corresponda, no necesariamente al terminar la primera Alpha.

#### Relación con Android

Android tendrá dos valores distintos:

- **`versionName`:** la versión SemVer que ven los usuarios, sin prefijo `v`; para la primera Alpha será `0.1.0-alpha.1`.
- **`versionCode`:** entero positivo interno de Android. Se propone comenzar en `1` y aumentar de uno en uno en cada APK publicado, incluidas las versiones Alpha, Beta y Release Candidate. Nunca se reutilizará ni se reducirá. No representa la versión SemVer y no se mostrará como versión al usuario.

Ejemplo de la primera publicación:

| Dato | Valor |
| --- | --- |
| `versionName` | `0.1.0-alpha.1` |
| `versionCode` | `1` |
| Git tag | `v0.1.0-alpha.1` |
| Título del GitHub Release | `Prisma v0.1.0-alpha.1` |
| Tipo de Release | Pre-release |

Android utiliza `versionCode` para determinar el orden de las versiones y evitar instalar una versión más antigua sobre otra más reciente. La cadena `versionName` es la que se muestra al usuario. Cada publicación futura deberá tener un `versionCode` mayor que el de todas las publicaciones anteriores.

#### Git tags y GitHub Releases

- Cada publicación tendrá una etiqueta Git con el prefijo `v`, seguida exactamente de la versión SemVer: `v0.1.0-alpha.1`, `v0.1.0` o `v1.0.0`.
- El título visible del Release será `Prisma v<versión>`.
- Cada GitHub Release estará asociado a su tag y contendrá notas de la versión y el APK firmado correspondiente.
- Las versiones Alpha, Beta y Release Candidate se marcarán como **Pre-release** en GitHub. Las versiones finales sin sufijo se publicarán como Releases normales.
- Los archivos de instalación directa para el canal GitHub Releases serán APK. Un Android App Bundle (`.aab`) no sustituirá al APK de descarga directa en este canal.
- Una versión publicada y su tag no se reutilizarán para corregir errores ni para reemplazar binarios. Toda corrección posterior recibirá un nuevo número de versión y un nuevo tag.

#### Fuentes

- [Semantic Versioning 2.0.0 — especificación oficial](https://semver.org/)
- [Android Developers — Cómo establecer la versión de tu app](https://developer.android.com/studio/publish/versioning)
- [GitHub Docs — About releases](https://docs.github.com/en/repositories/releasing-projects-on-github/about-releases)
- [GitHub Docs — Managing releases in a repository](https://docs.github.com/en/repositories/releasing-projects-on-github/managing-releases-in-a-repository)

### 6.10 Firma y protección de las publicaciones Android

**Estado:** PROPUESTA técnica — pendiente de aprobación explícita del director.

#### Estado real de la clave de publicación

El director ya generó en Termux una identidad de firma para los APK que Prisma distribuirá directamente mediante GitHub Releases. La clave y sus contraseñas permanecen fuera del repositorio.

Datos verificados localmente por el director:

| Dato | Valor |
| --- | --- |
| Archivo canónico | `prisma-release.p12` |
| Formato del almacén | `PKCS12` |
| Alias | `prisma-release` |
| Algoritmo de clave | RSA |
| Tamaño de clave | 2048 bits |
| Validez del certificado | 2026-12-22 a 2054-05-09 |
| Entrada comprobada | `PrivateKeyEntry` |
| Huella del certificado SHA-256 | `65:4E:BE:67:AE:89:B5:06:1E:DC:F9:9B:1C:C4:D1:D3:78:93:5B:D6:F9:B9:AB:51:43:4E:59:8D:13:70:40:A9` |

La huella es información del certificado público; no permite recuperar la clave privada. Se conserva para comprobar que los APK publicados se firmen con la identidad prevista.

**Regla de continuidad:** `prisma-release.p12` en formato PKCS12 es la identidad elegida para la distribución directa de APK de Prisma. No generar otra clave, cambiar su contraseña, convertirla ni sustituirla por un almacén JKS preexistente sin una decisión expresa del director. La clave privada, el archivo original y las copias cifradas no deben incorporarse al repositorio, a los Releases ni a los artefactos de compilación.

#### Generación y verificación local

La generación ya se realizó en Termux con OpenJDK 25 y `keytool`. El comando utilizado fue:

```sh
umask 077
mkdir -p "$HOME/prisma-signing"
chmod 700 "$HOME/prisma-signing"

keytool -genkeypair -v \
  -keystore "$HOME/prisma-signing/prisma-release.p12" \
  -storetype PKCS12 \
  -alias prisma-release \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000 \
  -dname "CN=Prisma Android Release,O=Prisma"

chmod 600 "$HOME/prisma-signing/prisma-release.p12"
```

La contraseña se introdujo de forma interactiva en Termux, sin incluirla en el comando ni en el historial. No debe copiarse a chats, capturas, archivos versionados ni logs.

La existencia y el alias se comprobaron con:

```sh
keytool -list -v \
  -storetype PKCS12 \
  -keystore "$HOME/prisma-signing/prisma-release.p12" \
  -alias prisma-release
```

El resultado confirmó `PrivateKeyEntry`, clave RSA de 2048 bits y la huella SHA-256 registrada arriba.

#### Copias de seguridad verificadas

El director creó el archivo cifrado `prisma-release.backup.age` usando age. Su recuperación se probó descifrándolo a un archivo temporal y comparándolo byte por byte con el original mediante `cmp`; el resultado fue `COPIA VERIFICADA`. Después, `keytool` volvió a confirmar que el archivo recuperado contenía el mismo alias y la misma huella SHA-256.

También se copió el respaldo cifrado a `Prisma-Backups` en el almacenamiento compartido del teléfono y se verificó la igualdad con `cmp`. El director confirmó además que guardó otra copia en una ubicación segura independiente del teléfono.

Condiciones de custodia:

- Mantener el archivo original dentro del almacenamiento privado de Termux con permisos restrictivos.
- Conservar al menos una copia cifrada fuera del teléfono y otra copia protegida adicional en una ubicación separada.
- Guardar la contraseña del almacén PKCS12 y la contraseña de age en un gestor de contraseñas. Son credenciales distintas y deben conservarse.
- No publicar el archivo `.p12`, la contraseña del almacén, la contraseña de age ni las copias de respaldo.
- El archivo `.enc` generado durante una prueba anterior con OpenSSL no es el respaldo canónico del proyecto. El respaldo de referencia es el archivo cifrado con age, cuya recuperación se verificó.
- El director informó de que existe un archivo `.jks` anterior en su Termux, pero no se verificó que contenga esta identidad. No utilizarlo como clave de publicación de Prisma ni eliminarlo sin comprobar primero si pertenece a otro uso.

#### Configuración futura en Android Gradle Plugin

La documentación vigente de Android Gradle Plugin expone la propiedad `storeType` en `SigningConfig`. Por tanto, el proyecto podrá indicar explícitamente `PKCS12` y utilizar el archivo existente `.p12` sin convertirlo a JKS.

Cuando exista el módulo Android y su archivo `build.gradle.kts`, la configuración de release utilizará:

- El archivo PKCS12 reconstruido temporalmente en el runner desde un secreto Base64.
- `storeType = "PKCS12"`.
- El alias `prisma-release`.
- Las contraseñas suministradas únicamente mediante variables de entorno/secretos protegidos.
- Ninguna contraseña literal ni ruta local del teléfono dentro de archivos Gradle versionados.

No se fijan todavía el código Kotlin DSL, las versiones de Gradle/Android Gradle Plugin ni la ruta final del módulo: no hay proyecto Gradle en el repositorio y esas decisiones deben tomarse después de crear la estructura real y comprobar compatibilidad.

#### Automatización futura con GitHub Actions

Se propone automatizar la compilación, firma, verificación y publicación al crear una etiqueta de versión autorizada, por ejemplo `v0.1.0-alpha.1`.

El diseño del workflow deberá cumplir estos controles:

1. Ejecutarse por una etiqueta de versión publicada en el repositorio, no por código no confiable de un pull request.
2. Comprobar que la etiqueta cumple la convención de versión acordada.
3. Compilar el módulo release y firmar el APK con la identidad PKCS12 descrita aquí.
4. Verificar el APK con `apksigner verify --print-certs` y comparar la huella del certificado con la huella pública registrada en este documento.
5. Crear o actualizar la publicación de GitHub solo si la compilación y la comprobación de firma terminan correctamente. Las versiones con sufijo de pre-lanzamiento se marcarán como Pre-release.
6. Conceder al job de compilación solo permisos de lectura; limitar `contents: write` al paso/job que crea el GitHub Release.
7. Limitar la disponibilidad de secretos al workflow de publicación de confianza; no usar `pull_request_target` para compilar código de contribuciones.
8. Fijar las acciones externas a SHA completos revisados, evitar imprimir secretos y eliminar el archivo PKCS12 temporal del runner al finalizar el job.

La codificación Base64 solo permite transportar el almacén como secreto; no lo cifra. La confidencialidad depende de los secretos de GitHub, de los permisos mínimos y de la protección del workflow. Las personas con permiso de escritura en el repositorio pueden tener acceso indirecto a los secretos; los permisos de colaboradores deben revisarse antes de habilitar la firma automática.

#### Límite actual y siguiente dependencia

La clave local y sus respaldos ya están generados y verificados por el director. Sin embargo, el repositorio todavía no contiene `settings.gradle.kts`, `build.gradle.kts`, `gradlew` ni un módulo Android `app`. Por ello no es posible configurar ni probar una firma Gradle real, compilar un APK o ejecutar `apksigner` sobre un artefacto de Prisma. No se debe añadir un workflow que aparente publicar una app cuando todavía no existe una compilación.

La configuración Gradle y GitHub Actions se implementará cuando el proyecto Android real tenga una estructura aprobada y pueda compilarse. Hasta entonces, la firma y la automatización permanecen como PROPUESTA, no como tarea COMPLETADA.

#### Fuentes técnicas consultadas (2026-12-22)

- [Android Developers — Sign your app](https://developer.android.com/studio/publish/app-signing)
- [Android Developers — Configure build variants and signing](https://developer.android.com/build/build-variants)
- [Android Gradle Plugin — SigningConfig API (incluye storeType)](https://developer.android.com/reference/tools/gradle-api/8.2/com/android/build/api/dsl/SigningConfig)
- [Android Developers — apksigner](https://developer.android.com/tools/apksigner)
- [GitHub Docs — Using secrets in GitHub Actions](https://docs.github.com/en/actions/how-tos/write-workflows/choose-what-workflows-do/use-secrets)
- [GitHub Docs — Workflow syntax and permissions](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax)
- [GitHub Docs — Events that trigger workflows](https://docs.github.com/en/actions/reference/workflows-and-actions/events-that-trigger-workflows)
- [GitHub Docs — Secure use reference](https://docs.github.com/en/actions/reference/security/secure-use)

**Conclusión técnica:** conservar como única identidad de firma directa el archivo PKCS12 generado por el director, respaldado con age y verificado. La integración futura utilizará `storeType = "PKCS12"`, secretos de GitHub protegidos, verificación del APK y un workflow de publicación con privilegios mínimos.



### 6.11 Base técnica inicial del proyecto Android

**Estado:** COMPLETADO — esqueleto Android mínimo, validación del Gradle Wrapper y compilación del APK debug verificados en GitHub Actions (ejecución `51022367099`). Esto no significa que existan funciones de producto ni que Prisma esté lista para distribuirse.

#### Identidad permanente y primera configuración

El director ha aprobado el identificador permanente **`com.jcw.prisma`** (DEC-024). Se utiliza tanto en `applicationId` como en `namespace`. Debe conservarse en todas las versiones distribuidas; no cambiarlo sin autorización expresa.

La configuración inicial de versión del módulo Android es:

| Propiedad | Valor |
| --- | --- |
| `applicationId` | `com.jcw.prisma` |
| `namespace` | `com.jcw.prisma` |
| `versionName` | `0.1.0-alpha.1` |
| `versionCode` | `1` |
| `compileSdk` | `37.2` (Android 17 QPR2; requisito de las versiones actuales de Compose) |
| `targetSdk` | `36` (Android 16 estable) |
| `minSdk` | `23` (temporal; requisito de Compose 1.12.1; DEC-021 sigue pendiente) |

Los dos primeros valores están aprobados como identidad permanente. La versión inicial reproduce la primera Alpha seleccionada por el director, pero la política completa SemVer y distribución sigue registrada como PROPUESTA en DEC-023.

**Alcance provisional de `minSdk`:** la primera compilación de CI llegó a la fusión de manifiestos y detectó que `androidx.compose.animation:animation-core-android:1.12.1` declara un mínimo de API 23. Por ello, el esqueleto usa temporalmente `minSdk = 23` y no fuerza una compatibilidad inferior mediante `tools:overrideLibrary`, que podría ocultar llamadas a APIs no disponibles. Esto no es todavía una promesa de compatibilidad ni una decisión definitiva sobre dispositivos. La versión mínima, los dispositivos soportados y la adaptación a tabletas/plegables siguen pendientes en DEC-021. Si se decide soportar Android 21 o 22, habrá que reevaluar y seleccionar dependencias compatibles antes de cambiar este valor.

La compilación necesita API 37 o posterior: en la primera ejecución de CI, la metadata de los módulos de Compose resueltos mediante la BOM seleccionada indicó que varios componentes (material-ripple, animation, foundation y UI) requieren compilar contra API 37 o posterior. Android 17 QPR2 (API 37.2) está disponible desde el 3 de diciembre de 2026 y se instala como `platforms;android-37.2`.

Se configura el nivel menor mediante la API oficial de Android Gradle Plugin:

```kotlin
compileSdk {
    version = release(37) {
        minorApiLevel = 2
    }
}
```

Se mantiene `targetSdk = 36` (Android 16). Android distingue `compileSdk` de `targetSdk`: compilar contra API 37.2 permite resolver las dependencias que requieren esas APIs, pero no cambia el nivel de destino de Prisma ni la adopción de los comportamientos condicionados por `targetSdk = 37`. Android 17 QPR2 no introduce cambios de comportamiento condicionados por target SDK, pero sí algunos cambios de ejecución que se aplican a todas las aplicaciones; deberán revisarse antes de la primera publicación.

La instalación de CI usa los paquetes `platforms;android-37.2` y `build-tools;37.0.0`. El nivel menor de compilación debe revisarse cuando se actualice Android SDK o cambien las versiones de las dependencias.

#### Herramientas y versiones fijadas

La combinación se eligió a partir de las matrices oficiales de compatibilidad de Android Gradle Plugin y Kotlin:

| Componente | Versión |
| --- | --- |
| JDK para Gradle y compilación | 17 |
| Android Gradle Plugin | 9.4.1 |
| Gradle Wrapper | 9.8.1 |
| Kotlin Gradle Plugin / lenguaje | 2.5.0 |
| Compose Compiler Gradle Plugin | 2.5.0 |
| Compose BOM | 2026.09.00 |
| AndroidX Activity Compose | 1.13.0 |
| Java/Kotlin bytecode target | 17 |
| Android SDK Platform | 37.2 (Android 17 QPR2) |
| Android Build Tools | 37.0.0 |

Kotlin 2.5.0 declara compatibilidad completa con Gradle 8.14–9.8.1 y AGP 8.8.2–9.4.1. Se fija Gradle 9.8.1 y AGP 9.4.1 dentro de ese rango, con JDK 17. El compilador de Compose se alinea con Kotlin 2.5.0 mediante `org.jetbrains.kotlin.plugin.compose`; AGP 9 incluye Kotlin integrado, por lo que no se añade el antiguo plugin `org.jetbrains.kotlin.android`.

El Gradle Wrapper usa la distribución oficial `gradle-9.8.1-bin.zip` y comprueba su SHA-256 antes de utilizarla. La acción `gradle/actions/wrapper-validation` valida también el JAR del Wrapper en CI.

#### Estructura creada

- `settings.gradle.kts`: repositorios y módulo `:app`.
- `build.gradle.kts` y `gradle/libs.versions.toml`: plugins y versiones centralizadas.
- `gradle/wrapper/`, `gradlew`, `gradlew.bat`: Gradle Wrapper estándar.
- `app/build.gradle.kts`: configuración Android y dependencias mínimas de Compose.
- `app/src/main/AndroidManifest.xml`: aplicación y actividad de entrada.
- `app/src/main/kotlin/com/jcw/prisma/MainActivity.kt`: actividad launcher que delega en la interfaz Compose.
- `app/src/main/kotlin/com/jcw/prisma/PrismaApp.kt`: navegación principal aprobada y tres destinos provisionales.

- `README.md`: instrucciones de compilación y límites actuales.

La base técnica inicial mostraba únicamente el nombre **Prisma** como comprobación de arranque. Tras la aprobación de NAV-001 y NAV-002, `MainActivity` delega en `PrismaApp`, que implementa exclusivamente la píldora de navegación de los tres destinos principales y sus contenidos provisionales. No se han incorporado base de datos, persistencia de producto, peticiones TMDB, fichas ni lógica funcional de biblioteca o catálogo. La paleta Océano de Obsidiana y Cuarzo se incorporó posteriormente en el incremento THE-004 (sección 6.14); la validación manual de ese incremento sigue pendiente.

#### Integración continua

Se creó `.github/workflows/android-ci.yml`:

- Se ejecuta en cada push a `main` y en pull requests dirigidas a `main`.
- Usa JDK 17 y prepara Android SDK Platform 37.2 (Android 17 QPR2) y Build Tools 37.0.0 (`targetSdk` permanece en 36).
- Valida el Gradle Wrapper.
- Ejecuta `./gradlew --no-daemon :app:assembleDebug`.
- Sube `app/build/outputs/apk/debug/app-debug.apk` como artefacto `Prisma-debug-<commit>` mediante `actions/upload-artifact@v7.0.2`, fijada al SHA completo `cf430e030ddbb5b0abf93d22962f4752f3646cd9`, con 14 días de retención e `if-no-files-found: error`.
- El artefacto permite al director descargar el APK para instalarlo y validarlo manualmente en su teléfono. No es un Release ni un APK firmado para distribución.
- No inicia emuladores ni ejecuta pruebas de interfaz instrumentadas.
- Sus permisos de token se limitan a `contents: read`.
- Las acciones de terceros están fijadas a SHA completos revisados.
- No recibe secretos, no reconstruye el archivo PKCS12, no firma APK de release y no crea GitHub Releases.

El comando local de compilación es:

```sh
./gradlew :app:assembleDebug
```

El artefacto de depuración se produce en `app/build/outputs/apk/debug/app-debug.apk`. Este APK de depuración no es una versión de distribución y utiliza la firma de depuración gestionada por Gradle/Android.

La firma del APK de release y la automatización de publicaciones permanecen como propuesta TEC-002. La clave privada PKCS12 continúa fuera del repositorio; la integración se hará después de aprobar e implementar el workflow de publicación. DEC-023 también continúa como PROPUESTA.

#### Fuentes técnicas consultadas (2026-12-22)

- [Android Developers — Android Gradle Plugin 9.4.1 release notes](https://developer.android.com/build/releases/agp-9-4-0-release-notes)
- [Android Developers — Migrate to built-in Kotlin](https://developer.android.com/build/migrate-to-built-in-kotlin)
- [Kotlin — Configure a Gradle project (compatibilidad KGP/Gradle/AGP)](https://kotlinlang.org/docs/gradle-configure-project.html)
- [Kotlin — Compose compiler migration guide](https://kotlinlang.org/docs/compose-compiler-migration-guide.html)
- [Android Developers — Compose BOM](https://developer.android.com/develop/ui/compose/bom)
- [Android Developers — Activity releases](https://developer.android.com/jetpack/androidx/releases/activity)
- [Android Developers — Configurar el SDK de Android 16](https://developer.android.com/about/versions/16/setup-sdk)
- [Android Developers — Android 17 QPR2 ya está disponible en AOSP (SDK 37.2)](https://developer.android.com/blog/posts/android-17-qpr-2-is-live-in-aosp)
- [Android Developers — CompileSdkSpec / minorApiLevel](https://developer.android.com/reference/tools/gradle-api/9.4/com/android/build/api/dsl/CompileSdkSpec)
- [Gradle — Release checksums (distribución y Wrapper JAR)](https://gradle.org/release-checksums/)



### 6.12 Navegación principal (NAV-001 y NAV-002)

**Estado:** COMPLETADO — implementado, compilado y validado manualmente por el director en su dispositivo Android el 2026-12-22.

#### Comportamiento implementado en este incremento

- Una única actividad Android muestra tres destinos principales: **Personal**, **Inicio** y **Buscar**, en ese orden.
- La píldora permanece flotante, centrada horizontalmente y próxima al borde inferior, respetando las zonas seguras del sistema.
- El destino activo se expone semánticamente como seleccionado y puede operarse mediante la interacción estándar de Compose.
- Una instalación nueva comienza en **Inicio**. La selección actual se conserva durante la recreación de la actividad mediante `rememberSaveable`.
- Los tres destinos contienen únicamente un título provisional centrado. No se simulan ni inventan pantallas funcionales para Personal o Buscar.
- En el incremento inicial de navegación, Material 3 conservaba su esquema temporal predeterminado. Ese esquema fue sustituido posteriormente por las paletas Océano aprobadas en DEC-018 e implementadas en THE-004 (sección 6.14).

#### Decisión técnica: estado local para navegación de nivel superior

Se revisó Navigation 3 de AndroidX. La versión estable verificada es **1.2.0** (publicada el 23 de septiembre de 2026; la página oficial reflejaba una actualización el 21 de octubre de 2026). Navigation 3 está diseñada para navegación con Compose y permite que la aplicación controle su pila.

Para este alcance, Prisma solo tiene tres destinos raíz y todavía no tiene destinos secundarios ni reglas de retroceso aprobadas. Se elige por ahora un único estado de sección con `rememberSaveable`, en vez de añadir Navigation 3, una pila de navegación y serialización de rutas sin necesidad funcional presente. Esta decisión mantiene el cambio pequeño y no impide incorporar Navigation 3 cuando se aprueben fichas o pantallas secundarias.

#### Validación funcional y CI

La validación visual y funcional de Prisma la realiza el director del producto personalmente en un dispositivo Android físico. El agente no inicia emuladores, no instala la aplicación en dispositivos ni ejecuta pruebas automatizadas de interacción sobre la interfaz. Se retiran el código de pruebas instrumentadas y sus dependencias para no introducir ese flujo en el proyecto.

Comprobaciones manuales del alcance NAV-001 y NAV-002:
1. Al abrir una instalación nueva, la sección visible es **Inicio**.
2. La píldora está centrada horizontalmente en la zona inferior y muestra, de izquierda a derecha, **Personal**, **Inicio** y **Buscar**.
3. La píldora permanece visible al seleccionar cualquiera de las tres secciones.
4. Seleccionar cada opción actualiza el título provisional correspondiente y el destino activo.
5. Volver a seleccionar **Inicio** muestra de nuevo ese destino.

CI se limita a validar el Gradle Wrapper y compilar el APK debug mediante `./gradlew --no-daemon :app:assembleDebug`. Después sube el APK como artefacto `Prisma-debug-<commit>` durante 14 días para que el director lo descargue. No instala ni arranca emuladores, no ejecuta pruebas instrumentadas y no utiliza la clave privada de firma. El resultado de CI confirma la compilación, no sustituye la validación funcional del director.

Fuentes técnicas consultadas el 2026-12-22:
- [AndroidX Navigation 3 — versiones y notas de publicación](https://developer.android.com/jetpack/androidx/releases/navigation3)
- [Android — fundamentos de Navigation 3](https://developer.android.com/guide/navigation/navigation-3/basics)
- [Android — guardar y administrar el estado de navegación](https://developer.android.com/guide/navigation/navigation-3/save-state)
- [Android — probar interfaces de Compose](https://developer.android.com/develop/ui/compose/testing)
- [AndroidX Test — versiones estables de sus artefactos](https://developer.android.com/jetpack/androidx/releases/test)

**Validación final:** el director confirmó el 2026-12-22 que instaló la compilación de depuración en su teléfono y que la navegación funciona correctamente. NAV-001 y NAV-002 quedan COMPLETADOS. La confirmación solo cubre el alcance de navegación aprobado; los destinos Personal y Buscar continúan mostrando contenido provisional vacío.

### 6.13 Acceso a Ajustes y selector Apariencia (BUS-001 parcial, AJU-001, AJU-002, THE-003 y DEC-025)

**Estado:** COMPLETADO — implementación, compilación debug y validación manual confirmadas por el director en su dispositivo Android (2026-12-22).

#### Alcance aprobado

- El destino Buscar muestra únicamente el icono de engranaje en su zona superior como acceso a Ajustes.
- Al pulsarlo se abre la pantalla principal de Ajustes.
- La pantalla principal de Ajustes muestra únicamente una entrada seleccionable: Apariencia.
- Al pulsar Apariencia se abre su propia subsección, que ofrece tres opciones mutuamente excluyentes: Automático, Obsidiana y Cuarzo.
- Las opciones de tema no se muestran directamente en la pantalla principal de Ajustes.
- Automático sigue el tema Android; Obsidiana fuerza oscuro; Cuarzo fuerza claro.
- Automático es el valor inicial. La opción elegida se conserva localmente y se restaura al iniciar Prisma.
- Desde Apariencia, el control de regreso y Atrás del sistema vuelven a la pantalla principal de Ajustes. Desde esa pantalla, Atrás vuelve al destino principal previamente seleccionado.
- No se implementan el campo de búsqueda, Filtros ni ninguna otra subsección de Ajustes. Sus requisitos permanecen en IDEA o PENDIENTE DE DEFINICIÓN.

#### Decisiones técnicas

- Se utiliza Preferences DataStore 1.2.1 para persistir una clave local llamada appearance_mode. El enum de aplicación distingue automatic, obsidian y quartz; valores desconocidos o ausentes se interpretan como Automático. Los errores de lectura de tipo IOException se recuperan utilizando las preferencias vacías, sin impedir el arranque.
- El Flow de preferencias se observa mediante collectAsStateWithLifecycle() de lifecycle-runtime-compose 2.11.0.
- La actividad carga la primera preferencia de apariencia de DataStore antes de crear el contenido Compose. collectAsStateWithLifecycle() usa esa preferencia cargada como valor inicial, sin mostrar Automático provisionalmente.
- Se utiliza AndroidX Core SplashScreen 1.2.0. La pantalla de inicio permanece visible mediante setKeepOnScreenCondition() hasta que se recibe la primera lectura local de la preferencia; así se evita mostrar un fotograma con un tema distinto del guardado.
- PrismaTheme resuelve el modo efectivo: Automático consulta isSystemInDarkTheme(), Obsidiana devuelve oscuro y Cuarzo devuelve claro.
- `PrismaTheme` utiliza `ObsidianColorScheme` y `QuartzColorScheme` definidos en `PrismaColors.kt`; los detalles de roles, colores y tokens semánticos están documentados en 6.14. El modo efectivo mantiene la lógica existente: Automático consulta `isSystemInDarkTheme()`, Obsidiana fuerza oscuro y Cuarzo fuerza claro.
- Los iconos edge-to-edge de las barras del sistema siguen el modo efectivo de Prisma.
- No se incorpora una biblioteca de iconos: los dos recursos vectoriales locales corresponden al engranaje y al regreso.

#### Comprobaciones realizadas y confirmadas por el director

1. Entrar en Buscar y abrir Ajustes mediante el engranaje.
2. Verificar que la pantalla principal de Ajustes muestra únicamente la entrada Apariencia.
3. Abrir Apariencia y comprobar que la pantalla propia contiene Automático, Obsidiana y Cuarzo.
4. Cambiar entre las tres opciones y comprobar el modo aplicado.
5. Cerrar y volver a abrir Prisma con Cuarzo seleccionado, comprobando que el primer fotograma de la interfaz ya es claro y que no aparece un destello negro.
6. Repetir la comprobación de persistencia con Obsidiana.
7. Con Automático, cambiar el tema del sistema Android y comprobar que Prisma responde al cambio.
8. Desde Apariencia, regresar a Ajustes; desde Ajustes, regresar a Buscar.

La validación visual y funcional en dispositivo físico corresponde al director; no se usan emuladores ni pruebas instrumentadas de interfaz. CI (ejecución #20, run `51121248456`, commit `c3842f98b567ee255ef6f591fb48259c1ff05516`, 2026-12-22) terminó correctamente: validación del Gradle Wrapper, compilación `:app:assembleDebug` y carga del artefacto `Prisma-debug-c3842f98b567ee255ef6f591fb48259c1ff05516` (12,276,047 bytes; artefacto ID `17573781399`; caduca el 2027-01-05). El director confirma que instaló y validó esta compilación en su teléfono: la pantalla principal de Ajustes muestra Apariencia como entrada independiente; el selector de los tres temas aparece dentro de esa subsección; la navegación Atrás respeta los dos niveles; la preferencia se conserva al reiniciar y Cuarzo abre sin el destello negro reportado. Con esta validación manual, AJU-001, AJU-002 y THE-003 quedan COMPLETADOS.


### 6.14 Paleta cromática revisada — Azul moderado para Obsidiana y Cuarzo

**Estado:** COMPLETADA — DEC-027 APROBADA, implementación y compilación verificadas, validación manual confirmada por el director (THE-004). La nueva dirección utiliza como referencia principal **`#76B5F0`**: un azul medio y moderado, sin saturación excesiva, para los acentos de toda la aplicación. El commit de código `a2ef5d2f93e288e4473db14a805ebb76b0e7deb1` compiló correctamente en CI Android #32 (run `51214832610`): validación del Wrapper, `:app:assembleDebug` y subida del artefacto `Prisma-debug-a2ef5d2f93e288e4473db14a805ebb76b0e7deb1` (12,282,765 bytes; artefacto ID `17612403252`). El director instaló la compilación en su teléfono y confirmó que el resultado visual de la nueva paleta está correcto el 2026-12-22.

#### Dirección cromática vigente

- **Color de selección principal:** `#76B5F0`, utilizado como `primaryContainer` en Cuarzo y Obsidiana. El contenido sobre este fondo utiliza `#102A43` para conservar contraste.
- **Azul de acción para Cuarzo:** `#356F9F`, tono más profundo de la misma familia que mantiene legibles los iconos y acciones sobre superficies claras.
- **Azul de acción para Obsidiana:** `#76B5F0`, con contenido oscuro `#102A43`.
- **Acentos secundarios y terciarios:** azules grisáceos apagados. No se usa cian ni coral como colores de marca.
- **Fondos y superficies:** permanecen neutrales. Obsidiana conserva el fondo `#121212` y su escala gris; Cuarzo conserva sus fondos y superficies claros.
- **Estados semánticos:** éxito, advertencia y error mantienen sus colores de significado (verde, ámbar y rojo). El estado informativo se integra a la familia azul aprobada.
- No se incorpora violeta ni se activa el color dinámico del fondo de pantalla Android.

Los valores hexadecimales siguientes son los valores vigentes aprobados. La paleta Océano documentada en la primera aprobación de DEC-018 queda sustituida por esta revisión; no deben restaurarse sus acentos azul petróleo, cian ni coral.

#### Roles Material 3, superficies y texto

| Rol / token | Cuarzo — claro | Obsidiana — oscuro |
| --- | --- | --- |
| `primary` | `#356F9F` | `#76B5F0` |
| `onPrimary` | `#FFFFFF` | `#102A43` |
| `primaryContainer` | `#76B5F0` | `#76B5F0` |
| `onPrimaryContainer` | `#102A43` | `#102A43` |
| `inversePrimary` | `#76B5F0` | `#356F9F` |
| `secondary` | `#506F8C` | `#A8C1DA` |
| `onSecondary` | `#FFFFFF` | `#24384C` |
| `secondaryContainer` | `#D7E4F1` | `#394F66` |
| `onSecondaryContainer` | `#1E3449` | `#DCE8F4` |
| `tertiary` | `#59738D` | `#B2C3D4` |
| `onTertiary` | `#FFFFFF` | `#263B50` |
| `tertiaryContainer` | `#DFE7F0` | `#40566D` |
| `onTertiaryContainer` | `#20364B` | `#E1EAF3` |
| `background` | `#F4F7F8` | `#121212` |
| `onBackground` | `#171D1F` | `#E6E6E6` |
| `surface` | `#F8FAFB` | `#1A1A1A` |
| `onSurface` | `#171D1F` | `#E6E6E6` |
| `surfaceContainerLowest` | `#FFFFFF` | `#1A1A1A` |
| `surfaceContainerLow` | `#F0F4F5` | `#1E1E1E` |
| `surfaceContainer` | `#EAF0F2` | `#242424` |
| `surfaceContainerHigh` | `#E4EAEC` | `#2A2A2A` |
| `surfaceContainerHighest` | `#DDE5E7` | `#303030` |
| `surfaceVariant` | `#DCE4E7` | `#303030` |
| `surfaceTint` | `#F8FAFB` | `#1A1A1A` |
| `onSurfaceVariant` | `#3F494C` | `#BDBDBD` |
| `surfaceDim` | `#D5DEE1` | `#121212` |
| `surfaceBright` | `#FFFFFF` | `#303030` |
| `outline` | `#667276` | `#454545` |
| `outlineVariant` | `#BFC9CC` | `#303030` |
| Texto terciario | `#667276` | `#BDBDBD` |
| Contorno fuerte | `#667276` | `#8A8A8A` |
| Texto deshabilitado | `#999FA2` | `#6E6E6E` |
| Divisores | `#DCE4E7` | `#303030` |
| `inverseSurface` | `#2C3336` | `#E6E6E6` |
| `inverseOnSurface` | `#EEF1F3` | `#1A1A1A` |
| `scrim` | `#000000` | `#000000` |
| Barra de estado y navegación del sistema | `#F4F7F8` | `#121212` |

Las superficies permanecen neutrales y no reciben tintes azules mediante la elevación tonal: `surfaceTint` coincide con la base de superficie en ambos temas. Los acentos azules se aplican a acciones, selección y controles, no a todos los fondos de paneles.

#### Colores semánticos de estado

Éxito, advertencia y error conservan sus colores de significado. Información utiliza el azul moderado para no mantener el azul petróleo anterior.

| Rol / token | Cuarzo — claro | Obsidiana — oscuro |
| --- | --- | --- |
| `success` | `#286747` | `#91D5A8` |
| `onSuccess` | `#FFFFFF` | `#103A25` |
| `successContainer` | `#D0F0D9` | `#1E4F36` |
| `onSuccessContainer` | `#103A25` | `#D0F0D9` |
| `warning` | `#805500` | `#F2C66D` |
| `onWarning` | `#FFFFFF` | `#3E2C07` |
| `warningContainer` | `#FFE8B4` | `#5B420C` |
| `onWarningContainer` | `#2E1B00` | `#FFE8B4` |
| `info` | `#356F9F` | `#76B5F0` |
| `onInfo` | `#FFFFFF` | `#102A43` |
| `infoContainer` | `#D7E4F1` | `#294A68` |
| `onInfoContainer` | `#1E3449` | `#E1EFFD` |
| `error` | `#BA1A1A` | `#FFB4AB` |
| `onError` | `#FFFFFF` | `#690005` |
| `errorContainer` | `#FFDAD6` | `#93000A` |
| `onErrorContainer` | `#410002` | `#FFDAD6` |

#### Roles fijos compartidos por ambos temas

| Rol / token | Valor compartido |
| --- | --- |
| `primaryFixed` | `#D8E9F9` |
| `primaryFixedDim` | `#B9D5F0` |
| `onPrimaryFixed` | `#102A43` |
| `onPrimaryFixedVariant` | `#315575` |
| `secondaryFixed` | `#DCE6F0` |
| `secondaryFixedDim` | `#C2D2E1` |
| `onSecondaryFixed` | `#1E3449` |
| `onSecondaryFixedVariant` | `#425B74` |
| `tertiaryFixed` | `#E1E8F0` |
| `tertiaryFixedDim` | `#C9D5E0` |
| `onTertiaryFixed` | `#20364B` |
| `onTertiaryFixedVariant` | `#4A6178` |

#### Implementación técnica

- `QuartzColorScheme` y `ObsidianColorScheme` se mantienen centralizados en `app/src/main/kotlin/com/jcw/prisma/PrismaColors.kt`.
- `primaryContainer` es exactamente `#76B5F0` en ambos temas; `onPrimaryContainer` es `#102A43`. Por tanto, la selección visible de la píldora usa ese azul en Cuarzo y Obsidiana.
- Cuarzo usa el primario más profundo `#356F9F` para iconos y acciones sobre superficies claras; Obsidiana utiliza `#76B5F0` con contenido oscuro.
- Los roles secundarios y terciarios se mantienen dentro de una familia de azules grisáceos, sin cian ni coral como colores de identidad.
- Los roles semánticos de éxito, advertencia e información y los auxiliares de texto deshabilitado, contorno fuerte y divisor continúan disponibles mediante `PrismaExtendedColors` y `MaterialTheme.prismaColors`.
- `PrismaTheme.kt` selecciona el esquema según la preferencia guardada; Automático sigue consultando `isSystemInDarkTheme()`. No se modifica el almacenamiento ni la navegación.
- La píldora usa `surfaceContainer` para su fondo y `primaryContainer` / `onPrimaryContainer` para la sección seleccionada.
- `surfaceTint` es neutral en ambos temas para no teñir tarjetas y superficies elevadas. Los acentos azules aparecen en las acciones y selecciones.
- No se modifican tipografía, formas, navegación, pantallas, estados semánticos de éxito/advertencia/error ni imágenes y carátulas. Las imágenes se mantienen sin tintes ni filtros.

#### Revisión de contraste

Relaciones calculadas sobre los valores hexadecimales aprobados. Los pares de texto normal enumerados superan 4.5:1, y el límite de controles se evalúa por separado con el criterio no textual de 3:1.

| Par revisado | Cuarzo | Obsidiana |
| --- | ---: | ---: |
| Texto sobre primario | 5.35:1 | 6.72:1 |
| Texto sobre contenedor primario / selección | 6.72:1 | 6.72:1 |
| Texto sobre secundario | 5.26:1 | 6.48:1 |
| Texto sobre contenedor secundario | 9.90:1 | 6.80:1 |
| Texto sobre terciario | 4.93:1 | 6.39:1 |
| Texto sobre contenedor terciario | 9.95:1 | 6.23:1 |
| Texto principal sobre fondo | 15.83:1 | 15.01:1 |
| Texto principal sobre superficie | 16.28:1 | 13.94:1 |
| Texto secundario sobre contenedor bajo | 8.36:1 | 8.87:1 |
| Texto secundario sobre contenedor | 8.04:1 | 8.26:1 |
| Texto secundario sobre contenedor alto | 7.62:1 | 7.64:1 |
| Texto secundario sobre contenedor más alto | 7.24:1 | 7.02:1 |
| Contorno normal sobre superficie | 4.74:1 | 1.82:1 |
| Contorno fuerte sobre superficie | 4.74:1 | 5.04:1 |
| Texto sobre información | 5.35:1 | 6.72:1 |
| Texto sobre contenedor de información | 9.90:1 | 7.90:1 |
| Texto sobre error | 6.46:1 | 7.72:1 |
| Texto sobre contenedor de error | 13.26:1 | 7.24:1 |

Los pares de éxito y advertencia conservan los ratios revisados en la propuesta anterior: éxito (6.73:1 en Cuarzo y 7.43:1 en Obsidiana), advertencia (6.53:1 y 8.34:1). En Obsidiana, el contorno normal `#454545` sobre `#1A1A1A` obtiene 1.82:1: no debe utilizarse como única señal visual de un límite interactivo. Cuando el borde de un control necesite distinguirse, se usará `#8A8A8A` (5.04:1) o un acento azul con contraste suficiente.

La revisión es estática; no equivale a una certificación completa de accesibilidad. La compilación debug de CI #32 está verificada y el director confirmó la revisión manual del resultado visual en su teléfono el 2026-12-22. La confirmación del director cierra THE-004 para el alcance aprobado; no constituye una certificación externa de accesibilidad.

Fuentes técnicas consultadas el 2026-12-22:
- [Android — Material Design 3 in Compose](https://developer.android.com/develop/ui/compose/designsystems/material3)
- [Android — ColorScheme de Material 3 para Compose](https://developer.android.com/reference/kotlin/androidx/compose/material3/ColorScheme)
- [W3C — WCAG 2.2, criterio 1.4.3 Contrast (Minimum)](https://www.w3.org/TR/WCAG22/#contrast-minimum)
- [W3C — WCAG 2.2, criterio 1.4.11 Non-text Contrast (Minimum)](https://www.w3.org/TR/WCAG22/#non-text-contrast)

**Límite de esta decisión:** la revisión de paleta aprueba únicamente el lenguaje cromático azul moderado y los tokens indicados. THE-004 queda COMPLETADO tras la compilación y la confirmación manual del director. No se aprueba todavía tipografía, geometría de formas, estilo de iconos, animaciones, componentes adicionales ni nuevas pantallas; esos elementos permanecen pendientes en DEC-026.

### 6.15 Arquitectura aprobada de persistencia local (DEC-020)

**Estado:** APROBADO para la selección de tecnologías y responsabilidades. Room 2.8.5 y KSP 2.3.15 quedan seleccionados técnicamente y su compatibilidad de compilación está verificada mediante CI #48. El esquema de datos, las migraciones y la política de vigencia de caché siguen pendientes en DEC-031.

La arquitectura local de Prisma utilizará:

- **Room:** almacenamiento relacional para datos estructurados de catálogo y registros personales de la biblioteca.
- **Preferences DataStore:** preferencias pequeñas de la aplicación, incluida la opción de apariencia que ya está implementada. No se utilizará para almacenar listas o registros relacionales de la biblioteca.
- **Almacenamiento privado de archivos de la aplicación:** imágenes descargadas de TMDB. Room almacenará referencias/metadata de esos archivos, no los bytes de imagen como grandes blobs.
- **Repositorios:** coordinarán el origen remoto TMDB y la fuente local. La interfaz leerá desde la fuente local; una respuesta remota se guardará en Room antes de exponerse a las pantallas.
- **Operaciones personales:** las altas y cambios en Vistas/Pendientes se escribirán localmente y no dependerán de conexión.

Esta elección no aprueba sincronización, cuentas propias de Prisma, almacenamiento remoto, una política de eliminación de caché ni un esquema de tablas definitivo.

#### Versiones seleccionadas y comprobación de compatibilidad (TEC-004)

La selección para Prisma Android es:

- **Room 2.8.5** (androidx.room:room-runtime y androidx.room:room-compiler).
- **KSP 2.3.15** (com.google.devtools.ksp).

Se prefiere Room 2.8.5 frente a Room 3.0.3 porque Prisma está aprobado exclusivamente como aplicación Android. Room 3.0.3 también compiló en la prueba, pero su versión mayor cambia al paquete androidx.room3, elimina las API SupportSQLite y requiere SQLiteDriver; su principal ampliación se orienta a Kotlin Multiplatform. Esa complejidad y esa portabilidad adicional no aportan un requisito actual de Prisma. La serie Room 2.8 mantiene el modelo Android tradicional y su versión 2.8.5 figura estable en la documentación oficial.

La combinación se comprobó en una rama/PR temporal que no se fusionó:
- Kotlin/KGP 2.5.0.
- KSP 2.3.15.
- AGP 9.4.1.
- Gradle Wrapper 9.8.1.
- JDK 17.
- minSdk 23.
- Sondas mínimas independientes de Room 2.8.5 y Room 3.0.3, ambas con entidad, DAO y base de datos anotada para ejecutar los procesadores KSP.
- GitHub Actions #48, run 51234553354, terminó correctamente: Gradle Wrapper, :app:assembleDebug y subida del artefacto. La prueba temporal se cerró sin fusionarse; no añadió dependencias a main.

La documentación oficial de KSP presenta una discrepancia que se conserva como advertencia: la guía rápida muestra KGP 2.5.0 junto con KSP 2.3.15, mientras la tabla de requisitos de KSP 2.3.15 enumera KGP 2.3.20–2.4.x. La compilación controlada con el toolchain real de Prisma demuestra que la combinación concreta funciona para los procesadores Room probados; no se interpreta como certificación universal de todos los procesadores KSP ni como prueba de runtime de la base de datos.

La dependencia no se añade aún a la aplicación: se incorporará junto con el esquema definitivo de DEC-031, para evitar tablas provisionales y migraciones innecesarias.

Fuentes oficiales consultadas el 2026-12-22:
- [AndroidX Room 2 — versiones y notas; Room 2.8.5 estable](https://developer.android.com/jetpack/androidx/releases/room)
- [AndroidX Room 3 — versiones y notas; Room 3.0.3 estable y diferencias 3.0](https://developer.android.com/jetpack/androidx/releases/room3)
- [Kotlin — KSP overview y matriz de compatibilidad](https://kotlinlang.org/docs/ksp-overview.html)
- [Kotlin — KSP quick-start; ejemplo KGP 2.5.0/KSP 2.3.15](https://kotlinlang.org/docs/ksp-quickstart.html)
- [Android — arquitectura de datos offline-first](https://developer.android.com/topic/architecture/data-layer/offline-first)

#### Verificación de versiones y compatibilidad

Consulta de documentación oficial: **2026-12-22**.

- AndroidX Room **2.8.5** figura como versión estable; las notas de la línea 2.8 fijan minSdk 23, compatible con el mínimo provisional de Prisma.
- AndroidX Room **3.0.3** también figura como estable. La guía de Room 3 prescribe `androidx.room3:room3-runtime` y `androidx.room3:room3-compiler`, y requiere KSP.
- La guía oficial de KSP muestra un ejemplo con Kotlin **2.5.0** y KSP **2.3.15**. Sin embargo, la página de visión general de KSP presenta una matriz cuyo rango de KGP llega hasta **2.4.x**. Debido a esa discrepancia documental, no se declara todavía verificada la combinación Kotlin 2.5.0/KSP ni se fija una versión de Room en Gradle.
- AGP, Gradle y JDK actuales de Prisma cumplen los mínimos generales que aparecen en esa página de KSP, pero la combinación completa debe demostrarse mediante una compilación controlada antes de añadir dependencias al proyecto.

**Decisión de implementación pendiente:** elegir Room 2.x o Room 3.x y fijar KSP únicamente después de una prueba de compatibilidad con el toolchain real. Esa prueba no debe cambiar Kotlin, AGP, Gradle ni minSdk por iniciativa propia.

Fuentes oficiales:
- [AndroidX Room 2 — versiones y notas de publicación](https://developer.android.com/jetpack/androidx/releases/room)
- [AndroidX Room 3 — versiones, dependencias y KSP](https://developer.android.com/jetpack/androidx/releases/room3)
- [Kotlin — KSP overview y matriz de compatibilidad](https://kotlinlang.org/docs/ksp-overview.html)
- [Kotlin — KSP quick-start, ejemplo Kotlin 2.5.0/KSP 2.3.15](https://kotlinlang.org/docs/ksp-quickstart.html)
- [Android — Build an offline-first app](https://developer.android.com/topic/architecture/data-layer/offline-first)
- [Android — Data layer](https://developer.android.com/topic/architecture/data-layer)

### 6.16 Integración técnica de búsqueda y ficha básica con TMDB

**Estado:** cliente de búsqueda, caché local, activación desde Buscar/Enter y lista vertical inicial implementados en la rama `feat/room-local-data-layer`; la interacción de selección y la ficha básica siguen pendientes de DEC-029.

El flujo técnico propuesto es:

1. **Autenticación:** cada petición utiliza la credencial configurada por el usuario en Ajustes → TMDB. TMDB documenta el API Read Access Token enviado como `Authorization: Bearer` como método predeterminado para API v3 y v4, con el mismo nivel de acceso que la API Key v3. Se mantiene TEC-001 como PROPUESTA hasta completar la verificación técnica.
2. **Búsqueda:** el endpoint oficial `GET /3/search/multi` permite consultar películas, series y personas en una petición. Cada resultado distingue su tipo mediante `media_type`; FLU-001 conservará únicamente los tipos `movie` y `tv`, descartando resultados `person`. El parámetro `include_adult` tiene valor predeterminado `false`; el idioma y la paginación se resolverán según DEC-001 y DEC-028.
3. **Detalle:** al elegir un resultado se consultará `GET /3/movie/{movie_id}` para películas o `GET /3/tv/{series_id}` para series. Ambos endpoints aceptan el parámetro `language`.
4. **Imágenes:** TMDB entrega rutas de imagen. La URL de imagen se construye utilizando los datos de configuración de TMDB (`base_url` y tamaño admitido) junto con el `file_path` recibido. Los archivos descargados se guardarán en almacenamiento privado y su referencia se asociará al registro local.

La clave primaria local de un elemento de catálogo deberá distinguir el tipo de medio además del identificador numérico de TMDB, ya que el flujo maneja dos tipos de entidad. La estructura exacta y sus relaciones quedan en DEC-031.

La localización española de la búsqueda y de la ficha no se fija todavía: TMDB documenta códigos de idioma combinados con región (por ejemplo, `en-US` y `pt-BR`), y DEC-001 debe definir el locale preferido y la regla de fallback para títulos y sinopsis. No se debe asumir que una traducción existe para todos los campos.

Fuentes oficiales de TMDB:
- [Application authentication](https://developer.themoviedb.org/docs/authentication-application)
- [Finding Data](https://developer.themoviedb.org/docs/finding-data)
- [Search & Query For Details](https://developer.themoviedb.org/docs/search-and-query-for-details)
- [Search Multi API reference](https://developer.themoviedb.org/reference/search-multi)
- [Movie Details API reference](https://developer.themoviedb.org/reference/movie-details)
- [TV Series Details API reference](https://developer.themoviedb.org/reference/tv-series-details)
- [Languages](https://developer.themoviedb.org/docs/languages)
- [Image Basics](https://developer.themoviedb.org/docs/image-basics)

### 6.17 Modelo conceptual de visionados, Pendientes y clasificaciones

**Estado:** reglas funcionales aprobadas por el director; el esquema físico Room v1 está EN DESARROLLO en DEC-031.

El modelo debe preservar conceptos independientes:

- **Elemento de catálogo y unidad de seguimiento:** identifica una película o una unidad de una serie. En películas, la unidad es la película. En series, puede ser la serie completa, una temporada o un episodio.
- **Visionado:** registro individual asociado a una unidad de seguimiento. Cada acción explícita de registrar una vista crea un registro nuevo y guarda la fecha local del día de la acción. Una unidad puede tener varios registros, incluso varios en una misma fecha; no se deduplican ni se impone un máximo diario (DEC-039).
- **Independencia de niveles en series:** serie completa, temporadas y episodios mantienen sus historiales por separado. Los registros no se propagan ni se crean automáticamente entre niveles. El usuario puede escoger uno o combinar varios niveles libremente.
- **Clasificación de un visionado:** relación opcional con un registro de visionado, con puntuación entre 1 y 10. Un visionado puede no tener clasificación.
- **Clasificación independiente:** clasificación asociada a una unidad de seguimiento sin necesidad de crear un visionado. En películas, la unidad es la película. En series, puede ser la serie completa, una temporada o un episodio; estos tres niveles son independientes y opcionales, y el usuario puede utilizar cualquiera o combinarlos. Una clasificación de un nivel no crea ni modifica clasificaciones de los otros niveles. Una misma unidad puede tener varias clasificaciones independientes; cada clasificación guardada se conserva como un registro separado y no sustituye las anteriores (DEC-040/041). La edición/eliminación y la presentación de una puntuación general siguen pendientes de DEC-012 y DEC-026.
- **Pendiente activo:** marca local independiente del historial. En una película, corresponde a la película; en una serie, existe una única marca asociada a la serie completa. No hay marcas Pendientes por temporada ni episodio. Puede añadirse aunque existan visionados anteriores. Al crear cualquier visionado de esa serie —a nivel de serie completa, temporada o episodio— se elimina la marca única de Pendientes; el usuario puede volver a activarla posteriormente.

No se debe reducir el historial a un booleano `watched`, sobrescribir la fecha anterior al registrar otra vista, impedir varios registros en la misma fecha ni almacenar Pendientes como un estado excluyente que elimine el historial. En series, no se deben propagar automáticamente visionados ni clasificaciones independientes entre la serie completa, temporadas y episodios. El modelo debe admitir varios registros de clasificación independiente asociados a cada unidad de seguimiento elegida, sin sobrescribir los anteriores. La gestión de edición/eliminación y la presentación de una puntuación general permanecen pendientes en DEC-012/DEC-026. La regla de Pendientes de series queda definida en DEC-032: una única marca para la serie completa, retirada al registrar un visionado en cualquiera de sus niveles.

#### Implicaciones para Room

La documentación oficial de Room describe relaciones uno-a-varios en las que una entidad principal se relaciona con múltiples entidades secundarias. Esto encaja conceptualmente con un elemento de catálogo que tenga varios registros de visionado. La clasificación opcional de cada registro puede vincularse a ese registro; una clasificación sin visionado debe permanecer vinculada a la unidad de seguimiento elegida. Una película o cada unidad de una serie debe poder asociarse a varios registros de clasificación independiente, manteniendo separados los niveles de serie completa, temporada y episodio. Esta es una guía de modelado, no una decisión final de tablas, claves ni restricciones físicas.

Para fechas de calendario, la regla del producto es guardar el día local, no reemplazarlo por la fecha de estreno ni inferirlo a partir del momento de sincronización. Android documenta que `java.time.LocalDate` está disponible en dispositivos antiguos mediante Core Library Desugaring cuando se configura el soporte correspondiente. Como Prisma conserva `minSdk 23`, la configuración y versión exactas de desugaring deben verificarse antes de elegir el tipo y formato físico de almacenamiento.

Fuentes oficiales consultadas el 2026-12-22:
- [Android — Relaciones uno-a-varios en Room](https://developer.android.com/training/data-storage/room/relationships/one-to-many)
- [Android — Relaciones de Room](https://developer.android.com/training/data-storage/room/relationships)
- [Android — APIs Java 8+ disponibles mediante desugaring (incluye java.time.LocalDate)](https://developer.android.com/studio/write/java8-support-table)
- [Android — Compatibilidad de lenguaje Java y API desugaring](https://developer.android.com/studio/write/java8-support)

### 6.18 Diseño visual y navegación de Biblioteca (DEC-033)

**Estado:** APROBADO por el director el 2026-12-22. La implementación de la interfaz está EN DESARROLLO; la conexión con datos reales sigue pendiente de FLU-001 y DEC-031.

El director aprobó una revisión adicional el 2026-12-22: la barra de búsqueda compartida se sitúa en la parte superior de Biblioteca; Películas/Series se representa como una píldora segmentada principal; Vistas/Pendientes se presentan como chips compactos alineados a la izquierda bajo la barra. Estos ajustes de Biblioteca se detallan en DEC-036.

#### Acceso desde Personal

- El destino principal **Personal** mostrará una única entrada visible llamada **Biblioteca**.
- Al pulsarla, se abrirá una pantalla secundaria titulada **Biblioteca**.
- La pantalla secundaria no mostrará una flecha de regreso en la barra de búsqueda; se sale mediante el botón o gesto Atrás de Android.
- La píldora principal de navegación quedará oculta mientras se esté dentro de Biblioteca. Al regresar, se mostrará Personal como destino principal seleccionado.
- No se añadirán en Personal otras entradas o subsecciones en este incremento.

#### Organización de Biblioteca

La pantalla secundaria tendrá esta jerarquía visual:

1. **Barra de búsqueda:** una sola superficie para el campo y los iconos que correspondan; en Biblioteca no lleva flecha de regreso.
2. **Selector de tipo:** píldora flotante, centrada y visualmente igual a la píldora principal, para **Películas** y **Series**.
3. **Selector de estado:** controles compactos para **Vistas** y **Pendientes**, alineados a la izquierda debajo de la búsqueda.
4. **Contenido:** cuadrícula de carátulas correspondiente a la combinación seleccionada.

La selección inicial al abrir Biblioteca será **Películas → Vistas**. Cambiar entre los cuatro grupos no alterará ni eliminará registros personales.

#### Presentación de títulos

- La cuadrícula de carteles verticales usa columnas adaptables según el ancho disponible y una proporción aproximada 2:3. Esto permite ajustarse a móviles y pantallas mayores.
- Cada elemento mostrará la carátula de TMDB y el título debajo. No se añadirán puntuaciones generales, contadores de visionados, distintivos, botones rápidos ni metadatos secundarios en esta primera versión de Biblioteca.
- Si no hay una carátula disponible o guardada, se mostrará un contenedor neutral de sustitución, sin inventar imágenes.
- Cada película o serie aparecerá una sola vez dentro de Vistas, aunque tenga varios visionados.
- En **Series → Vistas**, una serie aparecerá si tiene al menos un registro de serie completa, temporada o episodio. No se mostrarán temporadas ni episodios como tarjetas independientes en la cuadrícula principal de Biblioteca; sus historiales se consultarán desde la ficha/historial de la serie cuando esos detalles se definan.
- Una película o serie con historial puede aparecer también en Pendientes si la marca se activa de nuevo. Son dos categorías de consulta, no dos copias del registro.
- Al seleccionar una tarjeta, se abrirá la ficha del título cuando FIC-008/DEC-029 estén definidos e implementados. Al regresar, Biblioteca conservará los selectores y la posición de desplazamiento anteriores.

#### Estados vacíos y orden

- Si el grupo seleccionado no contiene títulos, se mostrará un mensaje breve y contextual, por ejemplo: **Todavía no tienes películas vistas** o **No tienes series pendientes**.
- El estado vacío no incluirá acciones o accesos nuevos; el usuario podrá volver a Personal y utilizar Buscar desde la navegación principal.
- Se propone ordenar los títulos alfabéticamente por el título localizado que se muestre en cada tarjeta.
- No se incluirán filtros ni controles de ordenación manual en el alcance inicial.

#### Identidad visual y límites

- La pantalla utilizará los temas Obsidiana y Cuarzo y los tokens aprobados en DEC-018/DEC-027. La selección activa utilizará el azul `#76B5F0`; fondos y superficies seguirán siendo neutrales.
- No se fijan todavía tipografía, radios concretos, iconografía adicional ni animaciones: siguen bajo DEC-026.
- Esta propuesta solo cubre el acceso, la organización y la lectura de Biblioteca. No aprueba todavía el diseño de la ficha, el historial, la edición de visionados o clasificaciones, ni el almacenamiento físico de Room.
- El acceso, la estructura de selectores, el comportamiento de los estados vacíos y la cuadrícula adaptable quedan aprobados. La implementación actual presenta estados vacíos porque todavía no existe una fuente local de títulos conectada.

#### Implementación inicial de la interfaz

La pantalla se integra desde el destino Personal. La pantalla secundaria oculta la píldora principal y conserva los dos selectores mediante estado guardable. La salida se realiza mediante Atrás de Android; no se presenta flecha de regreso en la barra. Se utiliza LazyVerticalGrid con GridCells.Adaptive de Jetpack Compose para la cuadrícula desplazable adaptable. No se añade ninguna dependencia nueva.

La capa de catálogo y biblioteca local todavía no está implementada, por lo que esta primera etapa no inventa películas, series ni carátulas de muestra. En su lugar, las cuatro combinaciones muestran sus mensajes de estado vacío. La conexión con Room, TMDB, las imágenes locales y la apertura de fichas se abordará dentro de los requisitos correspondientes de FLU-001.

Fuente técnica oficial consultada el 2026-12-22:
- [Android Developers — Lazy lists and lazy grids en Jetpack Compose](https://developer.android.com/develop/ui/compose/lists): documenta LazyVerticalGrid y GridCells.Adaptive, que ajusta automáticamente el número de columnas al ancho disponible.

### 6.19 Barra de búsqueda compartida y jerarquía de controles (DEC-034)

**Estado:** APROBADO por el director el 2026-12-22.

Se utiliza un único componente visual de barra de búsqueda compartida en las siguientes superficies:

- **Inicio:** barra de búsqueda y acceso a Ajustes; no muestra Filtros.
- **Biblioteca:** barra de búsqueda continua que contiene el campo, Filtros y Ajustes. No incluye flecha de regreso; la salida se realiza con Atrás de Android.
- **Descubrir:** barra de búsqueda, Filtros y Ajustes. Este es el nuevo nombre visible del destino principal que antes se llamaba Buscar; no se crea un cuarto destino ni se cambia la estructura de tres secciones.

La consulta escrita se mantiene en un estado compartido al cambiar entre Inicio, Biblioteca y Descubrir. La consulta a TMDB se activa únicamente al pulsar Buscar/Enter. La página recibida se cachea en Room y se presenta como una lista vertical inicial con título y tipo de medio; la ficha y los detalles visuales definitivos permanecen en FLU-001/DEC-028 y DEC-029.

El icono Filtros se muestra únicamente en Biblioteca y Descubrir. Hasta que BUS-004 defina los filtros y su comportamiento, el control permanece deshabilitado; no debe abrir una pantalla vacía ni ejecutar una acción ficticia. El acceso Ajustes funciona desde las tres superficies y debe conservar el destino de origen al regresar. En Biblioteca no se incluye una flecha de regreso dentro de la barra; la salida de la pantalla secundaria se realiza mediante Atrás de Android.

La implementación usa un componente propio sobre APIs estables de Compose para controlar estilo, estado compartido y accesibilidad. No se adopta el componible Material 3 `SearchBar` porque la documentación oficial consultada lo identifica como experimental y su expansión/sugerencias no son necesarias para este alcance.

### 6.20 Selector de Biblioteca compacto (DEC-036)

**Estado:** APROBADO por el director el 2026-12-22 y precisado en DEC-037.

Dentro de Biblioteca:
- La barra de búsqueda va primero en la parte superior.
- **Películas / Series** se muestra en una píldora flotante centrada en la parte inferior de la pantalla, en la misma posición que la píldora principal de navegación en las secciones principales. Reutiliza exactamente su componente visual (contenedor, sombra, altura, separación y estilo de selección).
- **Vistas / Pendientes** se muestra debajo de la barra, alineado a la izquierda, mediante controles compactos de menor jerarquía visual.
- Los controles compactos mantienen áreas táctiles adecuadas para accesibilidad aun cuando su representación gráfica sea más pequeña.
- La selección de cada grupo es independiente y se conserva al regresar de Ajustes o al cambiar entre las cuatro combinaciones.

### 6.21 Ocultar y mostrar la píldora de navegación con el desplazamiento (DEC-035)

**Estado:** APROBADO por el director el 2026-12-22.

La píldora inferior de navegación principal se comporta así en las superficies principales donde se muestra:
- Al desplazar el contenido hacia abajo (el contenido avanza y el gesto mueve la lista hacia arriba), la píldora se oculta con una animación breve.
- Al desplazar el contenido hacia arriba, la píldora vuelve a aparecer.
- La detección usa el sistema de desplazamiento anidado de Compose, sin consumir los deltas del contenido. Un umbral pequeño evita cambios por movimientos mínimos accidentales.
- En Biblioteca, la píldora principal ya está oculta por ser una pantalla secundaria; DEC-035 no la vuelve a mostrar ahí. Los selectores propios de Biblioteca no son la píldora de navegación principal.
- La píldora inicia visible al abrir Prisma.

La animación debe mantener accesible la navegación: el desplazamiento hacia arriba siempre debe poder volver a mostrar la píldora, incluso si el contenido llega a su límite superior.

### 6.22 Correcciones de composición visual de Biblioteca y Personal (DEC-037)

**Estado:** APROBADO por el director el 2026-12-22.

La revisión correctiva concreta tres reglas:

1. **Píldora Películas / Series:** debe ser una píldora flotante como la navegación principal, colocada en la parte inferior y centrada, no debajo de la barra de búsqueda. Reutiliza el mismo componente de selección para mantener igualdad de forma, superficie, sombra, espaciado, altura y estilo de selección. No debe estirarse como un selector ancho independiente.
2. **Barra de búsqueda integrada:** el campo de búsqueda y los iconos que correspondan a cada pantalla comparten una única superficie redondeada. Los iconos no aparecen separados fuera del buscador. En Inicio aparecen el campo y Ajustes; en Biblioteca y Descubrir aparecen el campo, Filtros y Ajustes. En Biblioteca no aparece una flecha de regreso a la izquierda de la barra. El botón/gesto Atrás de Android mantiene la salida de la pantalla secundaria.
3. **Personal sin encabezado repetido:** la pantalla Personal no presenta un título textual "Personal" encima de su contenido, porque la sección activa ya está identificada mediante la píldora de navegación inferior. La entrada Biblioteca permanece visible.

La corrección se implementa mediante un componente reutilizable para la píldora principal y la de Biblioteca, una única superficie para la búsqueda y la eliminación del encabezado redundante. No modifica la navegación principal, la paleta cromática, los estados de Biblioteca ni las reglas de Pendientes/Vistas.

### 6.23 Posición inferior de la píldora Películas / Series (DEC-038)

**Estado:** APROBADO por el director el 2026-12-22.

La píldora **Películas / Series** de Biblioteca debe ocupar la zona inferior de la pantalla, centrada horizontalmente, exactamente como la píldora de navegación principal en Personal, Inicio y Descubrir. Es un control flotante anclado al borde inferior del área segura, con el mismo margen inferior de 16 dp utilizado por la navegación principal. No forma parte de la columna superior ni se coloca debajo del buscador.

Los controles compactos **Vistas / Pendientes** permanecen debajo de la barra de búsqueda, alineados a la izquierda. La cuadrícula desplazable reserva espacio inferior suficiente para que sus elementos no queden tapados por la píldora flotante.

La implementación utiliza un contenedor Box y Modifier.align(Alignment.BottomCenter), el mismo patrón de anclaje empleado por la píldora principal. La zona segura del sistema y el margen inferior se mantienen iguales. No se añade una nueva animación ni se modifica el comportamiento de la navegación principal.

Fuente técnica oficial consultada el 2026-12-22:
- [Android Developers — BoxScope / Modifier.align](https://developer.android.com/reference/kotlin/androidx/compose/foundation/layout/BoxScope): Modifier.align(Alignment.BottomCenter) posiciona el elemento en la parte inferior y centrado dentro de Box.

### 6.24 Varios visionados del mismo título en una misma fecha (DEC-039)

**Estado:** APROBADO por el director el 2026-12-22.

Se permite registrar varias veces la misma película o serie durante un mismo día local. Cada acción explícita de registrar una vista crea un registro independiente, aunque ya exista otro registro del mismo título con esa misma fecha. Prisma no aplica deduplicación por fecha ni establece un máximo diario; el usuario decide cuántas veces registra un visionado.

La regla se aplica a películas y series. En series se conserva la independencia aprobada para serie completa, temporada y episodio (DEC-009): la regla de múltiples registros en la misma fecha se evalúa para la unidad de seguimiento elegida y no propaga registros a otros niveles. Cada registro mantiene su propia clasificación opcional de 1 a 10.

Esta decisión no define todavía la corrección manual de fechas, la edición/eliminación de visionados ni una protección frente a una pulsación accidental repetida; esas cuestiones permanecen en DEC-011. No se añadirá confirmación, ventana de deduplicación o bloqueo diario sin aprobación del director.

Implicación para DEC-031: el futuro esquema de Room no debe imponer una restricción única que impida más de un visionado de una misma unidad de seguimiento en la misma fecha.

### 6.25 Varias clasificaciones independientes por título (DEC-040)

**Estado:** APROBADO por el director el 2026-12-22.

Para películas y series, el usuario puede guardar varias clasificaciones independientes del historial de visionados para una misma unidad de seguimiento. Cada acción explícita de guardar una clasificación independiente crea un registro de clasificación separado. Una clasificación nueva no sobrescribe ni elimina las anteriores.

Esta regla se aplica a clasificaciones independientes, es decir, las que no están vinculadas a un registro concreto de visionado. Las clasificaciones asociadas a visionados siguen perteneciendo a su registro individual y mantienen su opcionalidad conforme a CLA-003.

La granularidad independiente de las clasificaciones en series —serie completa, temporada y episodio— y su carácter opcional se define en DEC-041 y en 6.26. La edición/eliminación, la presentación de una puntuación general y la interfaz concreta para añadir, consultar y gestionar las clasificaciones permanecen pendientes en DEC-012 y DEC-026.

La regla de persistencia obliga a que el futuro esquema DEC-031 admita más de un registro independiente de clasificación asociado a la misma unidad de seguimiento, sin una restricción única que los sustituya entre sí.

### 6.26 Clasificaciones independientes por niveles de series (DEC-041)

**Estado:** APROBADO por el director el 2026-12-22.

En las series, las clasificaciones independientes del historial pueden guardarse en tres niveles separados:
- **Serie completa.**
- **Temporada individual.**
- **Episodio individual.**

Cada nivel es opcional y funciona de forma independiente. El usuario puede usar solo uno, varios o los tres. Guardar una clasificación para la serie completa no crea ni modifica clasificaciones de temporadas o episodios; lo mismo se aplica en sentido inverso y entre temporadas y episodios. Las clasificaciones de visionados continúan vinculadas a sus registros concretos y no se confunden con estas clasificaciones independientes.

Cada clasificación guardada se conserva como un registro separado, sin sobrescribir las anteriores, conforme a DEC-040. La escala sigue siendo de 1 a 10 según CLA-003. La edición/eliminación, la presentación de una puntuación general y la interfaz concreta permanecen pendientes de DEC-012/DEC-026.

### 6.27 Esquema físico de persistencia local (DEC-031)

**Estado:** EN DESARROLLO. El modelo Room, los DAO, el repositorio y la conexión reactiva de Biblioteca están implementados en `feat/room-local-data-layer`. El esquema JSON generado por Room ya está validado y versionado en `app/schemas/com.jcw.prisma.data.local.PrismaDatabase/1.json`. CI #68 compiló el APK y exportó el esquema para el commit `a829e06180e75aafcec495b507f9b2e320592260`; la ejecución CI #69 verifica el commit que incorpora el JSON. La suite de pruebas JVM está añadida al código, pero todavía no se ha ejecutado.

#### Componentes y responsabilidades

La base de datos se denomina `prisma_local.db`, utiliza Room 2.8.5 y se exporta desde KSP a `app/schemas`. La primera versión del esquema es la versión 1. El acceso se centraliza en `PrismaDatabaseProvider`; las pantallas no deben acceder directamente a los DAO. `RoomLibraryRepository` proporciona las operaciones locales y agrupa escrituras relacionadas en transacciones.

#### Tablas

| Tabla | Responsabilidad | Clave / relaciones |
| --- | --- | --- |
| `catalog_items` | Metadatos básicos cacheados de películas y series, rutas remotas de imágenes y rutas locales de archivos descargados. | ID estable `movie:{tmdbId}` o `tv:{tmdbId}`; combinación tipo + ID TMDB única. |
| `series_seasons` | Metadatos locales de temporadas. | Clave compuesta serie + número de temporada; FK a `catalog_items`. |
| `series_episodes` | Metadatos locales de episodios. | ID de episodio TMDB; FK compuesta a su temporada y unicidad serie + temporada + episodio. |
| `tracking_units` | Unidad personal que puede recibir visionados y clasificaciones. | Clave estable por título, temporada o episodio; FK a `catalog_items`. |
| `viewings` | Cada acción explícita de registrar una vista. | UUID independiente; FK a `tracking_units`. |
| `ratings` | Clasificaciones asociadas a un visionado o independientes. | UUID independiente; FK a `tracking_units` y FK compuesta opcional al visionado de esa misma unidad. |
| `pending_items` | Marca activa de Pendientes. | El ID del elemento de catálogo es la clave primaria; máximo una marca por película o serie completa. |

#### Invariantes de negocio preservadas

- Vistas se deriva de la existencia de uno o más registros en `viewings`; no se almacena un booleano `watched`.
- Cada nuevo visionado crea un UUID nuevo. No hay restricción única por fecha, por lo que se conservan varios visionados intencionales del mismo título en un mismo día.
- La fecha de visionado se guarda como `LocalDate` en formato ISO `YYYY-MM-DD`, separado del instante técnico de creación en milisegundos. El instante se captura una sola vez para mantener coherencia entre fecha local y orden de inserción.
- Las unidades de serie completa, temporada y episodio tienen claves independientes. La capa de dominio rechaza temporadas y episodios para películas, y valida los números de temporada/episodio.
- Cada clasificación se conserva como una fila nueva. `viewing_id = null` significa clasificación independiente del historial; cuando no es nulo, una FK compuesta garantiza que el visionado pertenezca a la misma unidad de seguimiento.
- La puntuación se valida en el rango inclusivo 1–10 tanto en el objeto de dominio como en la entidad de persistencia.
- Pendientes no depende del historial. Su clave primaria es el elemento de catálogo, de modo que solo puede existir una marca por título. En una transacción de registro de visionado se elimina esa marca, incluso si el visionado corresponde a una temporada o episodio de una serie.
- La Biblioteca ordena los resultados alfabéticamente y deriva Películas/Series → Vistas/Pendientes mediante consultas que comprueban la existencia de registros.

#### Integridad, caché e imágenes

Las relaciones utilizan claves foráneas e índices en columnas de relación y consulta. El borrado en cascada se reserva para dependencias de catálogo jerárquicas (temporada → episodios) y para registros que pertenecen a una unidad de seguimiento. En cambio, las referencias desde unidades de seguimiento y Pendientes hacia el título de catálogo utilizan `RESTRICT`: una limpieza accidental del catálogo no debe borrar el historial personal ni las marcas activas. La política de eliminación explícita de títulos y sus datos personales todavía no está definida; no se añade una operación para hacerlo. Las consultas de Biblioteca e historiales incluyen claves de desempate para mantener un orden determinista. Las escrituras que afectan a más de una tabla usan `RoomDatabase.withTransaction`. Antes de guardar episodios, el repositorio exige que los metadatos de su temporada ya existan localmente.

Los metadatos guardan el instante de obtención `metadata_fetched_at_epoch_ms`. No se aplica caducidad automática ni expulsión por antigüedad. Las actualizaciones parciales se combinan con el registro local existente: los campos no presentes en una respuesta no borran sin querer sinopsis, fechas ni otros detalles ya guardados. Si cambia una ruta remota de imagen, se invalida su ruta local para evitar mostrar el archivo anterior; si la ruta remota no cambia, se conserva la copia local. Las imágenes no se guardan como BLOB en SQLite; las tablas conservan la ruta relativa del proveedor y la ruta al archivo dentro del almacenamiento privado de la aplicación. El ciclo de descarga, sustitución y limpieza de esos archivos se implementará junto con la integración de TMDB; no se debe borrar un archivo que todavía esté referenciado.

No se configura `fallbackToDestructiveMigration`. Todo cambio futuro de esquema debe aumentar la versión, añadir una migración explícita y probar que los datos personales se conservan. Los JSON exportados de Room deben versionarse en `app/schemas` y utilizarse como referencia para futuras migraciones.

#### Fechas en dispositivos compatibles

Como `minSdk` permanece provisional en 23, se habilita core library desugaring 2.1.5 para utilizar `java.time.LocalDate` y `Clock` sin elevar el mínimo técnico de Android. La fecha personal se interpreta en la zona horaria local del dispositivo; no se almacena como instante UTC.

#### Verificación

Se añaden pruebas JVM para la generación de claves estables de seguimiento y la escala de clasificación. El CI seguirá sin iniciar emuladores ni ejecutar pruebas instrumentadas de interfaz, conforme a las instrucciones del proyecto. La verificación de integración ya comprobó que Room exporta siete tablas y que las referencias de `tracking_units` y `pending_items` a `catalog_items` usan `ON DELETE RESTRICT`. El JSON de esquema versión 1 quedó versionado en la ruta indicada. CI #68 compiló `:app:assembleDebug` y subió el APK de depuración y el esquema generado para el commit `a829e06180e75aafcec495b507f9b2e320592260`; CI #69 está ejecutándose sobre el commit que añade el esquema versionado. La Biblioteca observa ya los listados locales de Room para Películas/Series y Vistas/Pendientes. Las pruebas JVM están escritas, pero no se han ejecutado, por lo que DEC-031 permanece EN DESARROLLO. No se ejecutan emuladores ni pruebas instrumentadas de interfaz.

#### Fuentes técnicas consultadas el 2026-12-24

- [Android Developers — Room](https://developer.android.com/training/data-storage/room)
- [Android Developers — Definir entidades](https://developer.android.com/training/data-storage/room/defining-data)
- [Android Developers — Relaciones en Room](https://developer.android.com/training/data-storage/room/relationships)
- [Android Developers — Migraciones de Room](https://developer.android.com/training/data-storage/room/migrating-db-versions)
- [Android Developers — Versiones de Room (2.8.5)](https://developer.android.com/jetpack/androidx/releases/room)
- [Android Developers — Core library desugaring](https://developer.android.com/studio/write/java8-support)
- [Google KSP — Release 2.3.15](https://github.com/google/ksp/releases/tag/2.3.15)



### 6.28 Almacenamiento seguro de credenciales TMDB (TMDB-001)

**Estado:** EN DESARROLLO.

La credencial de aplicación seleccionada para la integración será el **API Read Access Token** de TMDB. El cliente HTTP la enviará en el encabezado `Authorization: Bearer`; no se incluirá una credencial compartida en el código fuente, los recursos, la configuración Gradle ni el APK. Este token pertenece al usuario que lo proporciona y no implica autenticación de usuario TMDB ni acceso para modificar su cuenta.

#### Protección local

- La clave de cifrado AES de 256 bits se genera y conserva en **Android Keystore**, con permisos limitados a cifrar y descifrar mediante AES-GCM.
- El token se cifra con `AES/GCM/NoPadding` y una IV aleatoria nueva para cada escritura. La IV y el texto cifrado se guardan juntos en un archivo de formato versionado, con etiqueta de autenticación GCM.
- El archivo se almacena en `Context.noBackupFilesDir`, excluido de las copias automáticas Android. Esto evita restaurar un texto cifrado en otro dispositivo sin la clave correspondiente.
- Las escrituras se realizan mediante `AtomicFile` para evitar dejar un archivo parcial si el proceso se interrumpe.
- El token no se guarda en Room, Preferences DataStore, preferencias de texto plano ni logs. Tampoco se envía a servidores de Prisma.
- La pantalla de Ajustes lo oculta mientras se introduce y permite reemplazarlo o eliminarlo. El estado de “guardado” solo confirma la persistencia local: no afirma que TMDB haya aceptado la credencial.
- Si el usuario elimina la app o pierde la clave del Keystore, puede ser necesario volver a introducir su token. No existe recuperación automática de esta credencial desde una copia del archivo cifrado.

No se utiliza `EncryptedSharedPreferences` ni `EncryptedFile` de AndroidX Security Crypto: la documentación oficial marca esas APIs y su `MasterKey` como obsoletas. Se usa directamente Android Keystore, disponible desde API 23 mediante `KeyGenParameterSpec`, y el almacenamiento privado del sistema.

La protección reduce la exposición del token en reposo, pero no es una garantía frente a un dispositivo comprometido, código malicioso ejecutado con los permisos de la aplicación o inspección de memoria mientras la credencial se utiliza.

#### Verificación y límites

La pantalla puede guardar, sustituir y eliminar la credencial de forma local, pero no realiza solicitudes de red desde Ajustes. La credencial se utiliza al iniciar una búsqueda con Buscar/Enter, según la sección 6.29. La presentación de resultados sigue sujeta a BUS-002/DEC-028 y la ficha básica a FIC-008/DEC-029.

Fuentes oficiales consultadas el 2026-12-25:
- [TMDB — Application authentication](https://developer.themoviedb.org/docs/authentication-application)
- [Android — KeyGenParameterSpec](https://developer.android.com/reference/android/security/keystore/KeyGenParameterSpec)
- [Android — Context.noBackupFilesDir](https://developer.android.com/reference/android/content/Context#getNoBackupFilesDir())
- [Android — AtomicFile](https://developer.android.com/reference/android/util/AtomicFile)
- [AndroidX Security Crypto — APIs obsoletas](https://developer.android.com/reference/androidx/security/crypto/package-summary)

### 6.29 Cliente de búsqueda TMDB y persistencia de resultados (FLU-001)

**Estado:** cliente de red, mapeo, persistencia local, disparo desde Buscar/Enter y lista vertical inicial de resultados implementados en `feat/room-local-data-layer`. La interacción para abrir la ficha y la presentación visual definitiva siguen pendientes de DEC-029/DEC-028.

#### Petición y autenticación

- Prisma utiliza el endpoint oficial `GET https://api.themoviedb.org/3/search/multi`, que devuelve películas, series y personas en una misma respuesta.
- Cada consulta lee el API Read Access Token desde `TmdbTokenStore` y lo envía exclusivamente en el encabezado `Authorization: Bearer`. No se incluye como query parameter ni se registra en logs.
- Se envían `query`, `include_adult=false` y `page`. El campo `language` es opcional y, por ahora, se omite: DEC-001 debe concretar el idioma preferido y la regla de fallback antes de fijarlo en la interfaz.
- La página se valida dentro del rango permitido por la API (1 a 500). La petición se ejecuta fuera del hilo principal y utiliza tiempos límite finitos de conexión, lectura y llamada.
- Se filtran los resultados por `media_type`: solo `movie` y `tv` entran en Prisma; los resultados `person` se descartan.
- Los campos de búsqueda se transforman a `CatalogItemEntity`: ID de TMDB con prefijo de tipo, título, título original, sinopsis y rutas remotas de carátula/fondo. Un resultado sin ID positivo o sin título visible se omite.

#### Persistencia Local-First

- Los títulos de una página se guardan en Room antes de devolver la página al llamador.
- El guardado de lote se agrupa en una transacción y reutiliza la fusión de metadatos existente: una respuesta resumida no elimina sinopsis, detalles o rutas locales ya guardados.
- No se guardan personas, parámetros de búsqueda ni credenciales en Room.
- La consulta local de Biblioteca sigue leyendo exclusivamente Room; el cliente remoto no se conecta directamente a la UI.
- Se distinguen los errores de credencial ausente, token rechazado, acceso denegado, límite de consultas (429), servicio temporalmente no disponible, otros estados HTTP, fallo de red y respuesta JSON no válida. Los mensajes no contienen el token.

#### Alcance que permanece pendiente

La barra inicia una consulta solo cuando el usuario pulsa Buscar/Enter; no hay peticiones por cada cambio de texto. La consulta se ejecuta con el token local y los resultados se cachean en Room antes de conservar la página recibida en la sesión. Una consulta vacía se descarta como validación técnica y no se envía a TMDB. La lista vertical inicial muestra el título y el tipo de medio y conserva el orden recibido de TMDB. Se presentan mensajes operativos mínimos de carga, error y ausencia de resultados. Siguen pendientes en DEC-028 el diseño definitivo de filas, tratamiento de imágenes, política de ordenación, paginación visible y estilo definitivo de esos estados. La apertura de la ficha no se conecta hasta resolver DEC-029. Tampoco se establece el idioma final/fallback (DEC-001) ni los campos y diseño de la ficha básica (DEC-029). No se ha validado todavía una petición real con una credencial TMDB del director.

#### Verificación técnica

Se añaden pruebas JVM con un servidor HTTP simulado para comprobar:
- El método y ruta de búsqueda y los parámetros enviados.
- El encabezado Bearer y que la credencial no forma parte de la URL.
- El filtrado de personas y el mapeo de películas/series.
- La omisión del parámetro de idioma mientras DEC-001 siga abierto.
- El rechazo local cuando no existe token y el mapeo de errores 401/429 sin exponer la credencial.

El CI del proyecto sigue limitado a compilar el APK debug y subir el artefacto/esquema; no ejecuta emuladores. Las pruebas JVM están escritas pero deberán ejecutarse en un flujo autorizado antes de marcar el requisito como COMPLETADO.

Fuentes oficiales consultadas el 2026-12-24:
- [Android Developers — Lazy lists and grids in Jetpack Compose](https://developer.android.com/develop/ui/compose/lists)
- [Android Developers — Compose performance best practices](https://developer.android.com/develop/ui/compose/performance/bestpractices)
- [TMDB — Search Multi](https://developer.themoviedb.org/reference/search-multi)
- [TMDB — Application authentication](https://developer.themoviedb.org/docs/authentication-application)
- [TMDB — Errors](https://developer.themoviedb.org/docs/errors)
- [OkHttp — documentación oficial y plataformas compatibles](https://okhttp.org/)
- [Moshi — documentación oficial y code generation](https://github.com/square/moshi)

## 7. Decisiones pendientes del director

Estas cuestiones no son propuestas aprobadas. Se registran para evitar que el desarrollo invente comportamientos.

| ID | Decisión pendiente | Estado |
| --- | --- | --- |
| DEC-001 | Reglas de selección y fallback para títulos y sinopsis en español latinoamericano cuando TMDB no devuelva una localización adecuada. | PENDIENTE DE DEFINICIÓN |
| DEC-002 | País o región predeterminada para datos y disponibilidad de streaming. | PENDIENTE DE DEFINICIÓN |
| DEC-003 | Categorías y orden de los carruseles de Inicio. | PENDIENTE DE DEFINICIÓN |
| DEC-004 | Filtros disponibles en Buscar. | PENDIENTE DE DEFINICIÓN |
| DEC-005 | El icono de engranaje en la zona superior de Buscar abre la pantalla Ajustes. El campo de texto para la búsqueda del flujo FLU-001 también está aprobado; Filtros sigue fuera de alcance. | APROBADO |
| DEC-006 | Al seleccionar un resultado de película o serie en FLU-001 se abre su ficha básica. La acción está aprobada; los campos de la ficha siguen pendientes en DEC-029. | APROBADO |
| DEC-007 | Jerarquía funcional de Biblioteca: Personal → Biblioteca → Películas / Series; cada tipo contiene Vistas y Pendientes. En series, Vistas acepta historial de serie completa, temporada o episodio, mientras Pendientes es una marca única de la serie completa. | APROBADO |
| DEC-008 | Creación, edición, eliminación y acceso a las listas personales mencionadas en el menú de ficha. | PENDIENTE DE DEFINICIÓN |
| DEC-009 | En series se pueden registrar visionados en tres niveles independientes y opcionales: serie completa, temporada y episodio. El usuario puede usar cualquiera o combinarlos. Registrar un nivel no crea ni modifica visionados de los otros niveles. | APROBADO |
| DEC-010 | Fecha de estreno regional para futuras funciones que la necesiten. No aplica al registro de visionados de FLU-001, que guarda el día local actual en que se registra la vista. | FUERA DEL ALCANCE DE FLU-001 |
| DEC-011 | Corrección manual de la fecha, eliminación de registros de visionado y tratamiento de una pulsación repetida accidental. La posibilidad de varios visionados intencionales del mismo título en un día ya está aprobada en DEC-039. | PENDIENTE DE DEFINICIÓN |
| DEC-012 | Gestión restante de clasificaciones independientes: edición y eliminación de registros y presentación de una puntuación general/resumen. La escala 1–10, la independencia opcional respecto a visionados, la posibilidad de guardar varias clasificaciones por unidad y los niveles independientes y opcionales de series están aprobados en CLA-003 y DEC-040/041. | PENDIENTE DE DEFINICIÓN |
| DEC-013 | Presentación del historial de Visionados y si se mostrará además una fecha independiente de primera incorporación a Vistas. Cada registro individual ya conserva su fecha local de visionado. | PENDIENTE DE DEFINICIÓN |
| DEC-014 | Fuente y reglas de agrupación/ordenación de Colecciones. | PENDIENTE DE DEFINICIÓN |
| DEC-015 | País o región que se consultará para disponibilidad de streaming y cómo se mostrarán la fecha o vigencia de esos datos de JustWatch entregados por TMDB. El proveedor y el permiso de uso ya están aprobados. | PENDIENTE DE DEFINICIÓN |
| DEC-016 | Diseño de las fichas de personas y detalle de sus créditos. | PENDIENTE DE DEFINICIÓN |
| DEC-017 | Fuente y reglas de También podría gustarte. | PENDIENTE DE DEFINICIÓN |
| DEC-018 | Paleta cromática completa vigente de Obsidiana y Cuarzo: acento azul moderado centrado en `#76B5F0`, familia secundaria/terciaria azul grisácea, superficies neutrales, roles Material 3 y semánticos, colores fijos, contraste y reglas de uso según 6.14. | APROBADO |
| DEC-019 | Resto de subsecciones y opciones de Ajustes. Apariencia está aprobada en AJU-002; no se incorporan otras subsecciones en este incremento. | PENDIENTE DE DEFINICIÓN |
| DEC-020 | Arquitectura de persistencia local: Room 2.8.5 + KSP 2.3.15 para datos estructurados (compatibilidad de compilación verificada en TEC-004); Preferences DataStore para preferencias pequeñas; archivos privados para imágenes. El esquema, migraciones y política de caché siguen en DEC-031. | APROBADO |
| DEC-021 | Versiones mínimas de Android, dispositivos soportados y criterios de adaptación a tabletas y plegables. | PENDIENTE DE DEFINICIÓN |
| DEC-022 | Licencia de código abierto del código de Prisma: GNU General Public License versión 3, `GPL-3.0-only`. | APROBADO |
| TEC-001 | Credencial de autenticación del cliente: PROPUESTA de usar API Read Access Token mediante Authorization: Bearer, método que TMDB documenta como predeterminado para API v3 y v4. El tipo de credencial y su validación final siguen pendientes de confirmación técnica. | PROPUESTA |
| DEC-023 | Política de versionado y distribución mediante GitHub Releases, basada en SemVer 2.0.0 y con primera versión prevista `0.1.0-alpha.1`. | PROPUESTA |
| DEC-024 | Identificador permanente de la aplicación Android (`applicationId` y `namespace`): `com.jcw.prisma`. | APROBADO |
| TEC-002 | Custodia de una clave de firma Android y automatización de compilación, firma y publicación de APK mediante un workflow protegido de GitHub Actions. | PROPUESTA |
| TEC-003 | Base técnica Android: Gradle, Android Gradle Plugin, Kotlin, Jetpack Compose y CI de compilación debug según 6.11. | COMPLETADO |
| DEC-025 | Comportamiento del selector Ajustes → Apariencia: Automático sigue el modo del sistema; Obsidiana fuerza oscuro; Cuarzo fuerza claro; Automático es el valor inicial y la selección se guarda localmente. | APROBADO |
| DEC-026 | Tipografía, formas, iconografía, estilo de componentes y demás detalles de identidad visual de Obsidiana y Cuarzo, fuera de la paleta cromática aprobada en DEC-018. | PENDIENTE DE DEFINICIÓN |
| DEC-027 | Revisión de la identidad cromática: sustituir la familia de acentos Océano por un azul moderado alrededor de `#76B5F0` para toda la app, manteniendo grises neutrales de Obsidiana, neutrales de Cuarzo y colores semánticos de éxito, advertencia y error. | APROBADO |
| DEC-028 | Interacción de búsqueda: Buscar/Enter, descarte de consultas vacías, lista vertical inicial con título/tipo y estados operativos mínimos ya implementados; permanecen pendientes el estilo definitivo de filas y estados, carátulas, ordenación manual y paginación visible. La ficha se rige por DEC-029. | PENDIENTE DE DEFINICIÓN |
| DEC-029 | Campos y disposición de la ficha básica de película o serie que se abrirá desde un resultado en FLU-001. | PENDIENTE DE DEFINICIÓN |
| DEC-030 | Modelo de Vistas/Pendientes: cada nuevo visionado crea un registro con la fecha local actual y retira la marca activa de Pendientes; Pendientes puede añadirse de nuevo en cualquier momento, incluso con visionados anteriores. | APROBADO |
| DEC-031 | Esquema Room v1, relaciones, DAO, repositorio local, timestamps de caché e imágenes mediante rutas privadas; implementación y verificación en curso. | EN DESARROLLO |
| DEC-032 | En series, Pendientes existe solo como una marca única de la serie completa; no hay Pendientes por temporada ni episodio. Registrar un visionado en cualquiera de los tres niveles elimina la marca única de la serie, que puede añadirse de nuevo manualmente. | APROBADO |
| DEC-033 | Diseño visual y navegación aprobados para Biblioteca: acceso desde Personal, pantalla secundaria con Películas/Series y Vistas/Pendientes, cuadrícula adaptable de carátulas, estados vacíos y orden alfabético. Su implementación de interfaz está en desarrollo según PER-004. | APROBADO |
| DEC-034 | Barra de búsqueda compartida en Inicio, Biblioteca y Descubrir; Inicio no muestra Filtros, Biblioteca y Descubrir sí (deshabilitado mientras BUS-004 siga pendiente). Ajustes funciona en las tres superficies. | APROBADO |
| DEC-035 | La píldora inferior de navegación se oculta al desplazar hacia abajo y reaparece al desplazar hacia arriba. En Biblioteca, la navegación principal ya está oculta por ser una pantalla secundaria. | APROBADO |
| DEC-036 | En Biblioteca, Películas/Series se presenta como una píldora segmentada principal y Vistas/Pendientes como controles compactos alineados a la izquierda bajo la barra de búsqueda. | APROBADO |
| DEC-037 | Corrección de composición: Películas/Series reutiliza la misma píldora flotante que la navegación principal; buscador e iconos forman una única barra continua, sin flecha de salida en Biblioteca; Personal no repite el encabezado "Personal". | APROBADO |
| DEC-038 | La píldora Películas/Series se ancla a la zona inferior centrada de Biblioteca, a la misma altura y margen inferior que la píldora principal; Vistas/Pendientes permanece bajo la búsqueda. La cuadrícula reserva espacio inferior. | APROBADO |
| DEC-039 | Se permiten varios visionados intencionales del mismo título en una misma fecha local; cada acción explícita crea un registro independiente, sin deduplicación ni límite diario. | APROBADO |
| DEC-040 | Se permiten varias clasificaciones independientes del historial por cada unidad de seguimiento; cada clasificación guardada crea un registro separado y no sobrescribe las anteriores. | APROBADO |
| DEC-041 | En series, las clasificaciones independientes pueden aplicarse opcionalmente a la serie completa, a temporadas y a episodios. Los tres niveles son independientes y combinables; clasificar un nivel no crea ni modifica clasificaciones de los otros. | APROBADO |
| TEC-004 | Compatibilidad de compilación verificada en CI #48 para Room 2.8.5 y Room 3.0.3 con KSP 2.3.15, Kotlin 2.5.0, AGP 9.4.1, Gradle 9.8.1, JDK 17 y minSdk 23. Se selecciona Room 2.8.5 para la app Android-only; el esquema y caché permanecen en DEC-031. | COMPLETADO |

## 8. Criterios de aceptación y finalización

Cada requisito deberá tener criterios de aceptación concretos antes de comenzar su implementación. Como mínimo:

1. El director ha aprobado explícitamente el alcance y el comportamiento.
2. El comportamiento coincide con lo documentado, sin extras no aprobados.
3. Los estados vacíos, errores y límites relevantes están tratados.
4. Se añaden y ejecutan pruebas automatizadas pertinentes a la lógica cuando corresponda. La validación visual y funcional de la app en un dispositivo Android físico corresponde al director del producto.
5. La compilación y las comprobaciones automatizadas disponibles terminan correctamente; el CI no inicia emuladores ni pruebas instrumentadas de UI.
6. Se revisaron los cambios para descartar regresiones, secretos y archivos accidentales.
7. Este PRD refleja el estado real.

Hasta cumplir estos criterios, el requisito no puede marcarse como COMPLETADO.

## 9. Historial del documento

| Fecha | Cambio |
| --- | --- |
| 2026-12-22 | Creación del PRD inicial a partir de la idea descrita por el director. Se registran estados, requisitos iniciales, investigación técnica y decisiones pendientes. |
| 2026-12-22 | El director confirma que Prisma será de código abierto, completamente gratuito y Local-First, y aporta autorización escrita específica de TMDB para metadatos, imágenes, caché ilimitada, disponibilidad JustWatch vía TMDB y distribución pública gratuita sin atribución. Se actualizan los requisitos y deja de figurar esta autorización como pendiente. |
| 2026-12-22 | El director establece que cada usuario aportará sus propias credenciales de API TMDB. Se documentan la configuración local, la ausencia de una clave compartida en el APK y la investigación de autenticación y almacenamiento seguro. Se añade una comparación de licencias de código abierto sin seleccionar todavía una. |
| 2026-12-22 | El director selecciona GNU GPL versión 3 (`GPL-3.0-only`) como licencia del código de Prisma. Se registra la decisión y se incorpora el archivo LICENSE con el texto íntegro de GPLv3. |
| 2026-12-22 | El director selecciona SemVer 2.0.0 y la primera etapa Alpha `0.1.0-alpha.1` como base para revisar la propuesta de versionado. Se documentan la relación con `versionCode`, Git tags, GitHub Releases y una propuesta de firma Android desde Termux con automatización protegida de GitHub Actions. La política y el flujo de firma quedan en estado PROPUESTA, pendientes de aprobación. |
| 2026-12-22 | El director genera y verifica en Termux la clave de publicación `prisma-release.p12` (PKCS12, alias `prisma-release`, RSA 2048) y comprueba una copia cifrada con age mediante recuperación, comparación byte a byte y verificación de huella. Confirma además una copia externa segura. Se actualiza la propuesta de firma para usar PKCS12 y se añade `.gitignore` para excluir material de firma, respaldos cifrados, secretos locales y artefactos de compilación. La integración Gradle/GitHub Actions queda pendiente porque el repositorio aún no contiene proyecto Android/Gradle. |
| 2026-12-22 | El director aprueba `com.jcw.prisma` como identificador permanente de Prisma. Se registra como `applicationId` y `namespace` iniciales; no se modificará sin autorización expresa y se conservará al distribuir la primera versión. |
| 2026-12-22 | Se crea la estructura inicial Android con `com.jcw.prisma`, Gradle Wrapper 9.8.1, AGP 9.4.1, Kotlin 2.5.0 y Jetpack Compose. Se configura un CI para compilar APK debug sin secretos ni firma de release. La compilación se configura para Android 17 QPR2 con `compileSdk` API 37.2 (`minorApiLevel = 2`), porque Compose requiere API 37 o posterior; `targetSdk = 36` se mantiene y `minSdk = 23` se establece provisionalmente tras el requisito de AndroidX Compose Animation 1.12.1; DEC-021 continúa pendiente. CI instala `platforms;android-37.2` y Build Tools 37.0.0. La ejecución de GitHub Actions `51022367099` terminó correctamente: validación del Wrapper y `:app:assembleDebug` completados. Se marca TEC-003 COMPLETADO únicamente para el esqueleto técnico y CI inicial; las funciones del producto y la firma/publicación de release siguen pendientes. |
| 2026-12-22 | El director aprueba NAV-001 y NAV-002. Se inicia el desarrollo de la navegación de tres destinos; se conserva Inicio como destino inicial. Se limita el incremento a la píldora inferior, selección de sección y contenido provisional vacío. Se documenta el uso temporal de estado Compose guardable, pruebas instrumentadas y ejecución de CI en emulador; el estilo Material 3 sigue siendo provisional. |
| 2026-12-22 | El director indica que la validación funcional de Prisma la realizará personalmente en su dispositivo Android y solicita eliminar el emulador del proceso. Se retiran el emulador, las pruebas instrumentadas de UI y sus dependencias. El CI queda limitado a validar el Gradle Wrapper y compilar el APK debug; NAV-001 y NAV-002 permanecen EN DESARROLLO hasta la revisión funcional del director. |
| 2026-12-22 | Se añade a Android CI la subida del APK debug como artefacto `Prisma-debug-<commit>`, con 14 días de retención, para que el director pueda descargarlo e instalarlo en su teléfono. Se usa `actions/upload-artifact@v7.0.2` fijada a SHA completo. No es un GitHub Release ni utiliza la clave PKCS12. Se actualizan README y PRD con el procedimiento de descarga y prueba manual. |
| 2026-12-22 | La ejecución de GitHub Actions `51109764016` termina correctamente (compilación y carga del artefacto). Se verifica el artefacto `Prisma-debug-cdfcc836138dda6151310d49b57685de47eaf9f1`, con tamaño 11.27 MB y caducidad 2027-01-05. NAV-001 y NAV-002 continúan EN DESARROLLO hasta que el director instale y valide manualmente la app. |
| 2026-12-22 | El director confirma que instaló la compilación de Prisma en su teléfono y que la navegación funciona correctamente. NAV-001 y NAV-002 pasan a COMPLETADO según la validación manual del director. |
| 2026-12-22 | El director aprueba THE-001, THE-002, THE-003 y AJU-002: Ajustes → Apariencia tendrá Automático (sigue el tema Android), Obsidiana (oscuro) y Cuarzo (claro). Automático será el valor inicial; la selección se guardará localmente y persistirá entre aperturas. Las paletas, tipografía, formas y detalles visuales siguen pendientes. Se registra DEC-025 como APROBADO; la funcionalidad todavía no está implementada.
| 2026-12-22 | El director confirma que el icono de engranaje previsto en la zona superior de Buscar abrirá Ajustes. DEC-005 pasa a APROBADO. Se autoriza parcialmente BUS-001 solo para ese icono y su navegación; el campo de búsqueda y Filtros no se incorporan. Apariencia continúa siendo la única subsección de Ajustes aprobada para este incremento. |
| 2026-12-22 | CI ejecuta correctamente sobre `e1142c129bc3ea3b5fbd2251fd9a925c27c2fed5` (run `51117225186`): validación del Wrapper, `:app:assembleDebug` y subida del artefacto `Prisma-debug-e1142c129bc3ea3b5fbd2251fd9a925c27c2fed5` (12,175,717 bytes; caduca 2027-01-05). Se mantiene el estado EN DESARROLLO hasta la validación manual de Ajustes → Apariencia por el director en su teléfono. |
| 2026-12-22 | El director corrige la estructura de Ajustes: la pantalla principal debe mostrar la entrada Apariencia y el selector debe estar dentro de esa subsección. También informa de un destello negro al iniciar con Cuarzo guardado. Se implementan la navegación anidada y la pantalla Splash durante la lectura de la preferencia local. Tras instalar y probar la nueva compilación, el director confirma que todo funciona correctamente, incluido el arranque con Cuarzo sin destello negro; AJU-001, AJU-002 y THE-003 pasan a COMPLETADO. |
| 2026-12-22 | El director aprueba la paleta cromática completa Océano para Obsidiana y Cuarzo: roles Material 3, superficies, textos, colores semánticos, roles fijos, reglas de aplicación y revisión estática de contraste. Se documenta en 6.14, DEC-018 pasa a APROBADO y los detalles restantes de tipografía, formas, iconografía y estilo de componentes se separan en DEC-026 (PENDIENTE DE DEFINICIÓN). La aprobación se registra sin modificar el código de la aplicación. |
| 2026-12-22 | Se implementa la paleta Océano aprobada en `PrismaColors.kt` y `PrismaTheme.kt`; se adapta la píldora de navegación en `PrismaApp.kt` para utilizar la superficie de contenedor y el contenedor primario seleccionado. Se exponen tokens semánticos mediante CompositionLocal. CI Android #27 (run `51127315903`, commit `da83c499059ced649d458c04adc3f807967f2a39`) valida Wrapper y compila `:app:assembleDebug`; publica el artefacto `Prisma-debug-da83c499059ced649d458c04adc3f807967f2a39` (12,282,797 bytes; ID `17576577955`; vence 2027-01-05). Se añade THE-004 en estado EN DESARROLLO hasta la validación manual del director en su dispositivo. |
| 2026-12-22 | CI Android #28 (run `51127876850`) vuelve a compilar correctamente la punta de `main` (`7652b35763c2fd984af0c22e4a9ecc1f1e79660f`) y publica el artefacto `Prisma-debug-7652b35763c2fd984af0c22e4a9ecc1f1e79660f` (12,282,802 bytes; ID `17575414162`; vence 2027-01-05). Se sincroniza README con el estado real de la paleta Océano: implementada y compilada, con validación visual manual pendiente. THE-004 sigue EN DESARROLLO. |
| 2026-12-22 | El director aprueba que Obsidiana sustituya sus superficies azuladas por una escala neutral: fondo `#121212`, superficie `#1A1A1A`, contenedores `#1E1E1E` / `#242424` / `#2A2A2A` / `#303030`, texto `#E6E6E6`, texto secundario `#BDBDBD` y contorno `#454545`. Se conservan los acentos Océano (azul, cian y coral). Se documenta que `surfaceTint` pasa a gris para impedir elevación tonal cian y que el contorno normal `#454545` no alcanza por sí solo 3:1; el token de contorno fuerte queda en `#8A8A8A`. Se actualizan código y documentación; CI #30 compila correctamente el APK y la validación visual manual sigue pendiente. |
| 2026-12-22 | El director solicita sustituir la identidad de acentos Océano porque no le agrada su combinación de azul petróleo, cian y coral. Se aprueba la nueva dirección azul moderada centrada en `#76B5F0` para toda la aplicación; los acentos secundarios y terciarios pasan a azules grisáceos, la píldora seleccionada usa `#76B5F0` en ambos temas y se conservan fondos neutrales, la escala gris `#121212` de Obsidiana y los colores semánticos de éxito, advertencia y error. Se registra DEC-027 APROBADO y se actualiza la paleta vigente de DEC-018; THE-004 continúa EN DESARROLLO hasta compilación y validación manual. |
| 2026-12-22 | CI Android #32 (run `51214832610`) valida el Gradle Wrapper, compila `:app:assembleDebug` y sube el artefacto `Prisma-debug-a2ef5d2f93e288e4473db14a805ebb76b0e7deb1` (12,282,765 bytes; ID `17612403252`; vence `2027-01-06T01:06:27Z`). El APK contiene el acento azul `#76B5F0`; THE-004 permanece EN DESARROLLO hasta la validación manual del director. |
| 2026-12-22 | El director confirma que instaló la compilación CI #32 con la paleta azul moderada y que el resultado visual está correcto. THE-004 pasa a COMPLETADO; DEC-027 y la paleta vigente de DEC-018 quedan implementadas y validadas para el alcance aprobado. Tipografía, formas e iconografía permanecen pendientes en DEC-026. |
| 2026-12-22 | El director aprueba definir el primer flujo integrado de catálogo a biblioteca. Se registra FLU-001 como APROBADO en su alcance general: búsqueda textual de películas/series, apertura de una ficha básica, incorporación a Vistas o Pendientes y lectura local sin conexión. Se aprueban el campo de texto de Buscar, la consulta a TMDB y el alcance mínimo de Biblioteca; los detalles de resultados, ficha y transición de estados quedan pendientes. El director acepta Room para datos estructurados, mantiene Preferences DataStore para preferencias y reserva archivos privados para imágenes; DEC-020 pasa a APROBADO. Se documenta la investigación vigente de TMDB, Room y KSP. No se modifica código ni se añaden dependencias. |
| 2026-12-22 | El director define y aprueba las reglas de visionados, Pendientes y clasificaciones para películas y series: cada acción de registrar una vista crea un registro independiente con la fecha local del día actual; cada visionado puede tener una clasificación opcional de 1 a 10; también se puede clasificar sin visionado; Pendientes puede añadirse en cualquier momento, y registrar una nueva vista elimina la marca activa sin borrar el historial. El usuario puede volver a añadir el título a Pendientes. Se actualizan PER-003, FIC-005, CLA-003, VIS-002, FLU-001 y DEC-030. La unidad de registro de series, las reglas de duplicados/edición, la multiplicidad de clasificaciones independientes y su presentación siguen pendientes. No se modifica código ni se añaden dependencias. |
| 2026-12-22 | El director aprueba las tres granularidades de visionado para series —serie completa, temporada y episodio— como opciones independientes y opcionales que el usuario puede combinar. Los registros no se propagan entre niveles ni marcan automáticamente otros niveles como vistos. DEC-009 pasa a APROBADO; se documenta en VIS-002 y en el modelo conceptual de persistencia. Se añade DEC-032 para definir cómo interactúa Pendientes con esa jerarquía. No se modifica código ni se añaden dependencias. |
| 2026-12-22 | El director define Pendientes para series como una marca única de la serie completa: no se podrán marcar temporadas ni episodios como pendientes. Registrar un visionado en cualquiera de los tres niveles elimina esa única marca de la serie; se puede volver a añadir manualmente. DEC-032 pasa a APROBADO y se actualizan PER-003, VIS-002 y el modelo conceptual 6.17. Los historiales de serie completa, temporadas y episodios siguen siendo independientes. No se modifica código ni se añaden dependencias. |
| 2026-12-22 | El director aprueba la organización funcional de Biblioteca: Personal → Biblioteca → Películas / Series; cada tipo de contenido contiene Vistas y Pendientes. En series, Vistas reúne los títulos con historial en cualquiera de los niveles de visionado y Pendientes corresponde solo a la marca única de la serie completa. DEC-007 pasa a APROBADO; los detalles visuales y de navegación específica se separan en DEC-033 (PENDIENTE DE DEFINICIÓN). Se actualizan PER-001 y FLU-001. No se modifica código ni se añaden dependencias. |
| 2026-12-22 | Se prepara una propuesta de diseño para Biblioteca (DEC-033): acceso como subsección de Personal, pantalla secundaria con selectores Películas/Series y Vistas/Pendientes, cuadrícula adaptable de carátulas, mensajes vacíos y orden alfabético. Se registra como PROPUESTA, pendiente de aprobación; no se modifica código ni se añaden dependencias. |
| 2026-12-22 | El director aprueba la propuesta de Biblioteca (DEC-033). Se implementa la entrada Biblioteca en Personal y una pantalla secundaria con selectores Películas/Series y Vistas/Pendientes, cuadrícula adaptable preparada para datos reales y mensajes vacíos contextuales. La pantalla conserva sus selectores durante la sesión, oculta la píldora principal y permite regresar mediante flecha o Atrás de Android. La conexión a catálogo/Room y los títulos reales no se incorporan en este incremento. PER-004 queda EN DESARROLLO hasta compilación y validación manual. Sin dependencias nuevas. |
| 2026-12-22 | El director solicita una barra de búsqueda compartida en Inicio, Biblioteca y Descubrir; Filtros no se muestra en Inicio, mientras que Biblioteca y Descubrir muestran Filtros y Ajustes. Se aprueba el comportamiento de ocultar la píldora de navegación al desplazarse hacia abajo y mostrarla al desplazarse hacia arriba. El destino Buscar pasa a llamarse Descubrir sin añadir una sección principal. Se registran DEC-034 y DEC-035 como APROBADOS. |
| 2026-12-22 | El director solicita que Películas/Series sea una píldora segmentada principal y que Vistas/Pendientes se reduzca a controles compactos bajo la barra de búsqueda, alineados a la izquierda. Se registra DEC-036 como APROBADO. |
| 2026-12-22 | El director identifica tres errores visuales en el incremento anterior: la píldora Películas/Series no coincidía con la píldora principal, la búsqueda y sus iconos estaban visualmente separados y Biblioteca mostraba una flecha de salida no deseada; además Personal repetía su nombre como encabezado. Se aprueba la corrección: reutilizar el componente común de píldora flotante, integrar campo e iconos en una única superficie y eliminar la flecha de Biblioteca y el encabezado Personal. Se registra DEC-037 como APROBADO; la implementación queda en desarrollo hasta CI y validación del director. |
| 2026-12-22 | El director aclara que la píldora Películas/Series debe estar en la parte inferior de Biblioteca, centrada y a la misma altura que la píldora principal de las tres secciones. Vistas/Pendientes permanece bajo la búsqueda. Se registra DEC-038 como APROBADO; la cuadrícula debe reservar espacio para no quedar tapada por el control flotante. |
| 2026-12-22 | Se resuelve TEC-004 mediante una prueba aislada en una rama/PR temporal no fusionada. CI #48 (run 51234553354) compila sondas de Room 2.8.5 y 3.0.3 con KSP 2.3.15, Kotlin 2.5.0, AGP 9.4.1, Gradle 9.8.1, JDK 17 y minSdk 23; ambos procesadores generan sus bases de datos. Se seleccionan técnicamente Room 2.8.5 y KSP 2.3.15 para Prisma Android-only por evitar los cambios de API de Room 3 y no necesitar el alcance KMP. La PR temporal #1 se cierra sin fusionarse y no se añaden dependencias a main. DEC-031 continúa PENDIENTE DE DEFINICIÓN para el esquema físico, migraciones y caché. |
| 2026-12-22 | El director confirma que puede registrar la misma película o serie varias veces en un mismo día, según decida hacerlo. Cada acción explícita crea un registro independiente; Prisma no deduplica por fecha ni establece un máximo diario. Se registra DEC-039 como APROBADO. La corrección/eliminación de registros y el tratamiento de una pulsación accidental repetida permanecen pendientes en DEC-011. |
| 2026-12-22 | El director aprueba que una misma película o serie pueda tener varias clasificaciones independientes del historial. Cada clasificación nueva se guarda como registro separado y conserva las anteriores, sin sobrescribirlas. DEC-040 pasa a APROBADO. La edición/eliminación, la presentación de una puntuación general y la aplicación de clasificaciones a los niveles de una serie siguen pendientes en DEC-012/DEC-026. Se actualizan CLA-003, el modelo conceptual de 6.17 y las implicaciones para DEC-031; no se modifica código ni se añaden dependencias. |
| 2026-12-22 | El director aprueba que las clasificaciones independientes de series tengan tres niveles opcionales e independientes: serie completa, temporada y episodio. El usuario puede registrar clasificaciones en cualquiera de ellos o combinarlos, sin que una clasificación en un nivel cree o modifique las de otros niveles. Se registra DEC-041 como APROBADO. Se actualizan CLA-003, el modelo conceptual 6.17, DEC-012 y el registro de decisiones; la edición/eliminación y la puntuación general siguen pendientes. No se modifica código ni se añaden dependencias. |
| 2026-12-24 | Se inicia la implementación de DEC-031 en la rama `feat/room-local-data-layer`: se incorporan Room 2.8.5, KSP 2.3.15, core library desugaring para fechas locales, tablas normalizadas para catálogo/series/seguimiento/visionados/clasificaciones/Pendientes, DAO, repositorio transaccional y pruebas JVM de invariantes. DEC-031 pasa a EN DESARROLLO hasta la compilación de CI y la revisión del esquema exportado. |
| 2026-12-24 | El director aprueba que la búsqueda compartida se inicie únicamente al pulsar Buscar/Enter. Se conectan Inicio, Biblioteca y Descubrir con el cliente autenticado TMDB; cada consulta se realiza sin enviar el token en parámetros, cancela el trabajo anterior y persiste la página obtenida en Room. El formato y la presentación de resultados permanecen pendientes de BUS-002/DEC-028. CI #73 compila correctamente el APK debug del commit `319cf02bc7bc427ccdef6fb4a0f63819ad039dba`; se actualiza README y PRD. |
| 2026-12-24 | El director aprueba el formato de lista vertical para los resultados. Se implementa una fila por título con su tipo de medio, conservación del orden de TMDB y estados operativos iniciales de carga, error y lista vacía en Inicio, Biblioteca y Descubrir. Se mantienen pendientes el diseño definitivo, carátulas, paginación visible y ficha básica; no se añaden interacciones de selección antes de DEC-029. Se documenta la implementación técnica con LazyColumn y claves estables conforme a la guía oficial de Jetpack Compose. |
