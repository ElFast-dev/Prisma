# Prisma — Product Requirements Document (PRD)

**Estado del documento:** BORRADOR  
**Estado del producto:** definición inicial con decisiones de base APROBADAS  
**Última actualización:** 2026-12-22  
**Plataforma:** Android  
**Nombre:** Prisma  
**Identificador permanente Android (`applicationId` / `namespace`):** `com.jcw.prisma`

> Este PRD registra la idea descrita por el director del producto. La presencia de una función en este documento no significa que esté aprobada para comenzar su implementación. Cada requisito mantiene un estado explícito y solo los requisitos en **APROBADO** pueden pasar a desarrollo.

## 1. Resumen del producto

Prisma será una aplicación Android centrada en descubrir, consultar y llevar un registro personal de películas y series. La idea incluye una navegación principal de tres secciones —Personal, Inicio y Buscar—, una biblioteca personal con títulos vistos y pendientes, un catálogo visual de carátulas y una ficha detallada para cada película o serie.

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
3. Buscar

La píldora estará presente en las tres secciones principales. No se ha especificado si debe ocultarse o transformarse al abrir una ficha u otra pantalla secundaria.

**NAV-002 — Sección inicial**  
**Estado:** COMPLETADO

Al iniciar la aplicación, la sección inicial será **Inicio**.

**Alcance aprobado por el director (2026-12-22):**
- Píldora flotante centrada horizontalmente en la zona inferior de las tres secciones principales.
- Orden visible de izquierda a derecha: **Personal**, **Inicio** y **Buscar**.
- La selección cambia el contenido principal entre esas tres secciones y la píldora permanece visible.
- Una instalación nueva abre en **Inicio**.
- Cada sección muestra únicamente un contenido provisional vacío identificado por su nombre. No se añaden biblioteca, carruseles, búsqueda, ajustes ni otras funciones.
- El estilo utiliza Material 3 temporal; no define Obsidiana, Cuarzo ni la identidad visual definitiva.
- No se añade navegación a fichas ni una pila de pantallas secundarias, porque ese comportamiento aún no está especificado.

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

Los tres elementos estarán integrados en la misma línea. **Alcance aprobado parcialmente el 2026-12-22:** se autoriza únicamente el icono de engranaje previsto en la zona superior de Buscar y su acción de abrir la pantalla Ajustes. El campo de texto, el icono Filtros y el resto de la barra de búsqueda continúan en IDEA y no forman parte de este incremento.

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

**THE-004 — Aplicación de la paleta cromática Océano**  
**Estado:** EN DESARROLLO

Se aplican los esquemas de color aprobados en DEC-018 para Obsidiana y Cuarzo en Material 3, junto con los tokens semánticos y auxiliares descritos en la sección 6.14. No se modifica el comportamiento de Automático ni se introducen colores dinámicos del fondo de pantalla. La implementación requiere compilación satisfactoria y validación visual y funcional manual del director en un dispositivo Android físico antes de pasar a COMPLETADO.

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


### 6.14 Paleta cromática aprobada — Océano para Obsidiana y Cuarzo

**Estado:** PALETA APROBADA (DEC-018); AJUSTE DE SUPERFICIES DE OBSIDIANA APROBADO; IMPLEMENTACIÓN EN DESARROLLO (THE-004). El director aprobó los valores Océano originales el 2026-12-22 y, el mismo día, aprobó sustituir las superficies oscuras azuladas por una escala de grises neutros con fondo `#121212`. Los acentos azul océano, cian y coral se conservan. La revisión de superficies compiló correctamente en CI Android #30 (run `51212488692`, commit `e5ad15aa2a5bad832c165ee3fbc21a0187229346`) y publicó el artefacto `Prisma-debug-e5ad15aa2a5bad832c165ee3fbc21a0187229346` (12,282,727 bytes; ID `17613180307`; vence 2027-01-06). La validación visual y funcional del director en su teléfono sigue pendiente.

#### Dirección cromática

La identidad cromática aprobada es **Océano**:
- **Azul océano:** color primario de la aplicación.
- **Cian:** color secundario.
- **Coral:** color terciario y acento.
- No se incorpora violeta a la paleta.
- Cuarzo es el tema claro y Obsidiana el tema oscuro. Ambos comparten el mismo lenguaje cromático y los roles fijos, adaptando los tonos de superficie y texto al contraste de cada tema.

Los valores hexadecimales de las tablas siguientes son los valores aprobados. No deben sustituirse por aproximaciones, colores dinámicos del sistema ni reinterpretaciones sin una nueva decisión del director.

#### Roles Material 3, superficies y texto

| Rol / token | Cuarzo — claro | Obsidiana — oscuro |
| --- | --- | --- |
| `primary` | `#176B87` | `#8CCFE0` |
| `onPrimary` | `#FFFFFF` | `#003640` |
| `primaryContainer` | `#C7EAF2` | `#004D5B` |
| `onPrimaryContainer` | `#002F3B` | `#C7F1FA` |
| `inversePrimary` | `#8CCFE0` | `#176B87` |
| `secondary` | `#42636B` | `#A8CBD1` |
| `onSecondary` | `#FFFFFF` | `#17343A` |
| `secondaryContainer` | `#C5E8EC` | `#304E54` |
| `onSecondaryContainer` | `#092F36` | `#C5E8EC` |
| `tertiary` | `#A64F42` | `#FFB4A3` |
| `onTertiary` | `#FFFFFF` | `#5F160F` |
| `tertiaryContainer` | `#FFDAD2` | `#7D2F24` |
| `onTertiaryContainer` | `#3F0704` | `#FFDAD2` |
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
| `surfaceTint` | `#176B87` | `#1A1A1A` |
| `onSurfaceVariant` | `#3F494C` | `#BDBDBD` |
| `surfaceDim` | `#D5DEE1` | `#121212` |
| `surfaceBright` | No especificado | `#303030` |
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

En Obsidiana, los fondos y las superficies generales usan únicamente los grises neutros indicados: fondo `#121212`, superficie `#1A1A1A` y contenedores de `#1E1E1E` a `#303030`. El texto principal usa `#E6E6E6` y el secundario `#BDBDBD`. Este último es el color de texto secundario (`onSurfaceVariant`), no el rol Material 3 `secondary`: dicho rol conserva el cian Océano `#A8CBD1`. Los roles `primary`, `secondary`, `tertiary` y sus contenedores continúan siendo acentos de componentes, no sustitutos de los fondos generales.

El rol `surfaceTint` de Obsidiana pasa a `#1A1A1A` para que la elevación tonal de Material 3 no aplique una capa cian sobre las superficies. Los acentos Océano permanecen disponibles en botones, selección y elementos semánticos.

#### Colores semánticos de estado

Estos roles son tokens semánticos de Prisma. Material 3 proporciona los roles cromáticos principales; los roles success, warning e info se añadirán como tokens propios sin alterar los roles estándar.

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
| `info` | `#185E7C` | `#8FCBE8` |
| `onInfo` | `#FFFFFF` | `#143446` |
| `infoContainer` | `#D6EBF5` | `#204A61` |
| `onInfoContainer` | `#003047` | `#D6EBF5` |
| `error` | `#BA1A1A` | `#FFB4AB` |
| `onError` | `#FFFFFF` | `#690005` |
| `errorContainer` | `#FFDAD6` | `#93000A` |
| `onErrorContainer` | `#410002` | `#FFDAD6` |

#### Roles fijos compartidos por ambos temas

Los colores fijos conservan sus mismos valores en Cuarzo y Obsidiana:

| Rol / token | Valor compartido |
| --- | --- |
| `primaryFixed` | `#C7EAF2` |
| `primaryFixedDim` | `#8CCFE0` |
| `onPrimaryFixed` | `#002F3B` |
| `onPrimaryFixedVariant` | `#28535F` |
| `secondaryFixed` | `#C5E8EC` |
| `secondaryFixedDim` | `#A7CCD2` |
| `onSecondaryFixed` | `#092F36` |
| `onSecondaryFixedVariant` | `#3A5C63` |
| `tertiaryFixed` | `#FFDAD2` |
| `tertiaryFixedDim` | `#FFB4A3` |
| `onTertiaryFixed` | `#3F0704` |
| `onTertiaryFixedVariant` | `#73352C` |

#### Implementación técnica

- Los dos `ColorScheme` completos están centralizados en `app/src/main/kotlin/com/jcw/prisma/PrismaColors.kt` como `QuartzColorScheme` y `ObsidianColorScheme`. Se configuran los roles principales, superficies, contornos, errores y todos los roles fijos disponibles en Material 3.
- Los roles semánticos propios de Prisma —éxito, advertencia e información— y los tokens auxiliares de texto deshabilitado, contorno fuerte y divisor se mantienen en `PrismaExtendedColors`. Se exponen dentro del árbol Compose mediante `LocalPrismaExtendedColors` y la propiedad `MaterialTheme.prismaColors`, sin añadir dependencias.
- `PrismaTheme.kt` elige los esquemas y tokens extendidos según la preferencia persistida. Conserva la selección de iconos claros/oscuros de las barras del sistema y no modifica tipografía ni formas.
- La píldora de navegación usa `surfaceContainer` como superficie y `primaryContainer` / `onPrimaryContainer` para la sección seleccionada.
- En Cuarzo, `surfaceTint` conserva el primario `#176B87`. En Obsidiana, `surfaceTint` usa el gris neutro `#1A1A1A`: Android documenta que este tono se superpone sobre la superficie y gana intensidad con la elevación tonal, por lo que mantener el cian aquí teñiría las superficies que el director pidió neutras. En Cuarzo, `surfaceBright` reutiliza `#FFFFFF`, el mismo valor aprobado para `surfaceContainerLowest`, porque la paleta no definía un valor separado para ese rol.
- Los tokens semánticos están preparados para componentes futuros; no se añadieron pantallas ni estados de producto que todavía no estén aprobados.

**Verificación automatizada:** GitHub Actions Android CI, ejecución #27 (run `51127315903`), sobre el commit `da83c499059ced649d458c04adc3f807967f2a39`, terminó correctamente. Pasaron la validación del Gradle Wrapper y `./gradlew --no-daemon :app:assembleDebug`; se subió el artefacto `Prisma-debug-da83c499059ced649d458c04adc3f807967f2a39` (12,282,797 bytes; artefacto ID `17576577955`; caducidad 2027-01-05). CI no utilizó emuladores ni pruebas instrumentadas.

La ejecución #28 (run `51127876850`) volvió a compilar la punta de `main` (`7652b35763c2fd984af0c22e4a9ecc1f1e79660f`) y terminó correctamente. Publicó `Prisma-debug-7652b35763c2fd984af0c22e4a9ecc1f1e79660f` (12,282,802 bytes; artefacto ID `17575414162`; caducidad 2027-01-05). Esta ejecución confirma la compilación de la revisión de entonces; no sustituye la validación manual de la interfaz.

La ejecución #30 (run `51212488692`) terminó correctamente sobre el commit `e5ad15aa2a5bad832c165ee3fbc21a0187229346`: validación del Wrapper y `:app:assembleDebug` completadas, con artefacto `Prisma-debug-e5ad15aa2a5bad832c165ee3fbc21a0187229346` (12,282,727 bytes; ID `17613180307`; caducidad 2027-01-06). No se utilizaron emuladores ni pruebas instrumentadas. Esta es la compilación que contiene la nueva escala gris de Obsidiana; su revisión manual sigue pendiente.

**Validación pendiente del director en dispositivo físico:** revisar Automático con el sistema claro y oscuro, Obsidiana forzado con sistema claro y oscuro, Cuarzo forzado con sistema claro y oscuro, la barra de estado y navegación, la pantalla de Ajustes y el estado seleccionado de la píldora de navegación. Confirmar que no aparecen colores ajenos a la paleta y que las pantallas existentes se leen correctamente.

#### Reglas de aplicación aprobadas

- Las acciones principales utilizan `primary` como fondo y `onPrimary` como contenido.
- El elemento seleccionado de la navegación utiliza `primaryContainer` y `onPrimaryContainer`. La superficie de la píldora utiliza el rol de superficie de contenedor correspondiente.
- Los iconos normales utilizan `onSurfaceVariant`, salvo que su función requiera un color semántico o de acción.
- Las tarjetas utilizan `surfaceContainer`.
- Los campos de texto utilizan `surfaceContainerLow`; su contorno usa `outline` en estado normal y `primary` cuando están enfocados.
- Las barras de progreso usan `primary`.
- Los diálogos utilizan `surfaceContainerHigh`.
- Los estados de éxito, advertencia, información y error utilizan sus tokens semánticos. El significado no debe comunicarse exclusivamente mediante el color: debe acompañarse de texto, icono u otra señal accesible.
- Las carátulas, carteles y demás imágenes de catálogo se muestran sin tintes, filtros ni superposiciones cromáticas de tema.
- No se activa el color dinámico basado en el fondo de pantalla Android. Prisma conserva su paleta de marca.
- Las barras de estado y navegación del sistema adoptan el color de fondo del tema activo.

#### Revisión de contraste

Se recalcularon las relaciones de contraste de los principales pares de texto y fondo de ambos temas. Los pares de texto enumerados alcanzan el mínimo de **4.5:1** establecido por WCAG 2.2 para texto normal. Los contornos de controles se evalúan por separado con el criterio de contraste no textual de **3:1**. Los ratios se redondean a dos decimales:

| Par revisado | Cuarzo | Obsidiana |
| --- | ---: | ---: |
| Texto sobre primario | 6.02:1 | 7.56:1 |
| Texto sobre contenedor primario | 11.21:1 | 7.86:1 |
| Texto sobre secundario | 6.50:1 | 7.63:1 |
| Texto sobre contenedor secundario | 10.96:1 | 6.88:1 |
| Texto sobre terciario | 5.50:1 | 7.65:1 |
| Texto sobre contenedor terciario | 13.04:1 | 7.04:1 |
| Texto principal sobre fondo | 15.83:1 | 15.01:1 |
| Texto principal sobre superficie | 16.28:1 | 13.94:1 |
| Texto secundario sobre contenedor bajo | 8.36:1 | 8.87:1 |
| Texto secundario sobre contenedor | 8.04:1 | 8.26:1 |
| Texto secundario sobre contenedor alto | 7.62:1 | 7.64:1 |
| Texto secundario sobre contenedor más alto | 7.24:1 | 7.02:1 |
| Contorno normal sobre superficie | 4.74:1 | 1.82:1 |
| Contorno fuerte sobre superficie | 4.74:1 | 5.04:1 |
| Texto sobre error | 6.46:1 | 7.72:1 |
| Texto sobre contenedor de error | 13.26:1 | 7.24:1 |

También se revisaron los pares de texto y fondo de los estados semánticos: éxito (6.73:1 en Cuarzo y 7.43:1 en Obsidiana), advertencia (6.53:1 y 8.34:1) e información (7.16:1 y 7.38:1). Todos esos pares superan 4.5:1. En Obsidiana, el contorno normal aprobado `#454545` sobre la superficie `#1A1A1A` obtiene 1.82:1: no alcanza 3:1 y, por tanto, no debe ser la única señal visual para identificar un control activo. Cuando el límite de un control necesite contraste perceptible, se utilizará el token de contorno fuerte `#8A8A8A` (5.04:1) o el color primario; el estado enfocado conserva el primario según la regla aprobada.

Esta es una comprobación estática de los pares definidos, no una certificación completa de accesibilidad ni una validación de todos los componentes en pantalla. Al implementar la paleta se deberán revisar los estados reales, tamaños de texto, iconos, controles y cualquier combinación adicional que aparezca en la interfaz.

Fuentes técnicas consultadas el 2026-12-22:
- [Android — Material Design 3 in Compose](https://developer.android.com/develop/ui/compose/designsystems/material3)
- [Android — ColorScheme de Material 3 para Compose](https://developer.android.com/reference/kotlin/androidx/compose/material3/ColorScheme)
- [Android — Material Design 3 en Compose, elevación tonal](https://developer.android.com/develop/ui/compose/designsystems/material3)
- [W3C — Web Content Accessibility Guidelines (WCAG) 2.2, criterio 1.4.3 Contrast (Minimum)](https://www.w3.org/TR/WCAG22/#contrast-minimum)
- [W3C — WCAG 2.2, criterio 1.4.11 Non-text Contrast (Minimum)](https://www.w3.org/TR/WCAG22/#non-text-contrast)

**Límite de esta decisión:** DEC-018 aprueba la paleta de color y sus reglas de uso. No aprueba todavía una tipografía, geometría de formas, estilo de iconos, animaciones, componentes adicionales ni nuevas pantallas. Esos elementos permanecen pendientes en DEC-026. El código de la paleta y la compilación debug están realizados; THE-004 permanece EN DESARROLLO hasta que el director complete y confirme la validación manual indicada arriba.

## 7. Decisiones pendientes del director

Estas cuestiones no son propuestas aprobadas. Se registran para evitar que el desarrollo invente comportamientos.

| ID | Decisión pendiente | Estado |
| --- | --- | --- |
| DEC-001 | Reglas de selección y fallback para títulos y sinopsis en español latinoamericano cuando TMDB no devuelva una localización adecuada. | PENDIENTE DE DEFINICIÓN |
| DEC-002 | País o región predeterminada para datos y disponibilidad de streaming. | PENDIENTE DE DEFINICIÓN |
| DEC-003 | Categorías y orden de los carruseles de Inicio. | PENDIENTE DE DEFINICIÓN |
| DEC-004 | Filtros disponibles en Buscar. | PENDIENTE DE DEFINICIÓN |
| DEC-005 | El icono de engranaje en la zona superior de Buscar abre la pantalla Ajustes. Solo se implementa este acceso; el campo de búsqueda y Filtros siguen pendientes. | APROBADO |
| DEC-006 | Acción al pulsar una carátula en los resultados o carruseles. | PENDIENTE DE DEFINICIÓN |
| DEC-007 | Diseño y organización interna de Biblioteca y de las listas Vistas y Pendientes. | PENDIENTE DE DEFINICIÓN |
| DEC-008 | Creación, edición, eliminación y acceso a las listas personales mencionadas en el menú de ficha. | PENDIENTE DE DEFINICIÓN |
| DEC-009 | Si el registro de series se realiza por serie completa, temporada o episodio. | PENDIENTE DE DEFINICIÓN |
| DEC-010 | Qué fecha se utiliza como día de estreno cuando existen varias fechas o regiones. | PENDIENTE DE DEFINICIÓN |
| DEC-011 | Comportamiento de nuevos visionados, fechas repetidas y títulos sin fecha de estreno. | PENDIENTE DE DEFINICIÓN |
| DEC-012 | Si la clasificación es única por título o independiente para cada visionado. | PENDIENTE DE DEFINICIÓN |
| DEC-013 | Qué fechas se muestran exactamente en Visionados: incorporación a Vistas, visionados individuales o ambas. | PENDIENTE DE DEFINICIÓN |
| DEC-014 | Fuente y reglas de agrupación/ordenación de Colecciones. | PENDIENTE DE DEFINICIÓN |
| DEC-015 | País o región que se consultará para disponibilidad de streaming y cómo se mostrarán la fecha o vigencia de esos datos de JustWatch entregados por TMDB. El proveedor y el permiso de uso ya están aprobados. | PENDIENTE DE DEFINICIÓN |
| DEC-016 | Diseño de las fichas de personas y detalle de sus créditos. | PENDIENTE DE DEFINICIÓN |
| DEC-017 | Fuente y reglas de También podría gustarte. | PENDIENTE DE DEFINICIÓN |
| DEC-018 | Paleta cromática completa de Obsidiana y Cuarzo, dirección Océano, con fondos y superficies neutrales en Obsidiana (`#121212` y escala gris), acentos, roles Material 3 y semánticos, colores fijos, contraste revisado y reglas de uso según 6.14. | APROBADO |
| DEC-019 | Resto de subsecciones y opciones de Ajustes. Apariencia está aprobada en AJU-002; no se incorporan otras subsecciones en este incremento. | PENDIENTE DE DEFINICIÓN |
| DEC-020 | Tecnología concreta de persistencia local, estructura de los datos y reglas técnicas de actualización/invalidación de caché. El enfoque Local-First ya está aprobado. | PENDIENTE DE DEFINICIÓN |
| DEC-021 | Versiones mínimas de Android, dispositivos soportados y criterios de adaptación a tabletas y plegables. | PENDIENTE DE DEFINICIÓN |
| DEC-022 | Licencia de código abierto del código de Prisma: GNU General Public License versión 3, `GPL-3.0-only`. | APROBADO |
| TEC-001 | Credencial de autenticación que se usará en el cliente: API Key v3 o API Read Access Token (Bearer). La recomendación técnica inicial es Bearer; validar cobertura en todos los endpoints de lectura antes de implementarlo. | PENDIENTE DE DEFINICIÓN |
| DEC-023 | Política de versionado y distribución mediante GitHub Releases, basada en SemVer 2.0.0 y con primera versión prevista `0.1.0-alpha.1`. | PROPUESTA |
| DEC-024 | Identificador permanente de la aplicación Android (`applicationId` y `namespace`): `com.jcw.prisma`. | APROBADO |
| TEC-002 | Custodia de una clave de firma Android y automatización de compilación, firma y publicación de APK mediante un workflow protegido de GitHub Actions. | PROPUESTA |
| TEC-003 | Base técnica Android: Gradle, Android Gradle Plugin, Kotlin, Jetpack Compose y CI de compilación debug según 6.11. | COMPLETADO |
| DEC-025 | Comportamiento del selector Ajustes → Apariencia: Automático sigue el modo del sistema; Obsidiana fuerza oscuro; Cuarzo fuerza claro; Automático es el valor inicial y la selección se guarda localmente. | APROBADO |
| DEC-026 | Tipografía, formas, iconografía, estilo de componentes y demás detalles de identidad visual de Obsidiana y Cuarzo, fuera de la paleta cromática aprobada en DEC-018. | PENDIENTE DE DEFINICIÓN |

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
