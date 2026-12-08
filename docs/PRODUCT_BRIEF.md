# Prisma — visión y requisitos del producto

**Estado:** documento de antecedentes y visión inicial; no es una especificación vigente. El PRD vigente es `docs/PRD.md` (v0.6, 8 de diciembre de 2026). Si existe una diferencia, prevalecen el PRD y el registro de decisiones.  
**Producto:** aplicación audiovisual nativa para Android, de uso exclusivamente personal y no comercial.  
**Dispositivos:** teléfonos Android exclusivamente.  
**Lenguaje y UI:** Kotlin y Jetpack Compose.  
**Motor diferencial:** Espectro.

## 1. Visión

Prisma debe convertirse en un espacio audiovisual personal que comprenda progresivamente los gustos de su usuario. No es solo un catálogo ni un clon de una base de datos cinematográfica: el valor principal está en conectar el catálogo con el historial, las preferencias y el descubrimiento personalizado.

## 2. Principios del producto

1. **Uso personal y no comercial:** Prisma se construye para el uso privado de su propietario. No es un producto comercial ni una plataforma multiusuario; no añadir funciones de monetización, cuentas de terceros o administración comercial.
2. **Local-First:** la biblioteca, listas, calificaciones, visionados, preferencias y aprendizaje personal deben residir localmente.
3. **Aprendizaje pasivo:** Espectro mejora mientras el usuario utiliza Prisma. No debe exigir trabajo específico de entrenamiento.
4. **Privacidad por defecto:** el historial audiovisual y el perfil de gustos son información personal.
5. **Resiliencia:** la indisponibilidad de TMDB no debe impedir consultar ni gestionar los datos ya guardados.
6. **Diseño coherente:** la interfaz tendrá un sistema visual propio, consistente entre pantallas.

## 3. Plataforma y alcance

- Prisma será una aplicación **Android nativa**, desarrollada en Kotlin.
- El alcance de dispositivos incluye **teléfonos Android exclusivamente**.
- Las tablets quedan fuera del alcance. Tampoco se desarrollarán versiones para iOS, escritorio ni web.
- La interfaz debe adaptarse a distintos tamaños de teléfono, orientación, barras del sistema y escalado de texto, sin diseñar layouts específicos de tablet.
- El uso previsto es exclusivamente personal y no comercial. Prisma no se diseñará como producto para terceros ni como servicio multiusuario; la visibilidad pública del código fuente en GitHub es independiente de ese uso personal. Cualquier distribución operativa a otras personas requeriría una decisión expresa.
- El repositorio de código puede servir como espacio de desarrollo y documentación, pero no debe contener datos personales, historial, claves ni información privada del propietario.

## 4. Espectro

### Objetivo

Aprender las preferencias personales para:
- seleccionar y ordenar recomendaciones;
- descubrir afinidades no evidentes;
- estimar una calificación probable de 1 a 10 estrellas;
- mejorar sus predicciones conforme se acumula actividad útil.

### Señales de aprendizaje

**Explícitas:** calificaciones y otras preferencias que el usuario decida expresar.  
**Actividad con semántica definida:** visionados, repeticiones y Pendientes tienen significados diferentes y no se convierten automáticamente en una misma señal de gusto. Una nota personal es evidencia explícita de satisfacción; un visionado confirma exposición; Pendientes expresa intención.

El registro de aperturas de fichas, búsquedas y navegación como señales débiles, así como su retención, sigue pendiente de decisión (SPECTRE-03). No se debe activar seguimiento de estas interacciones por inferencia técnica. Abrir una ficha no demuestra que una película guste.

### Requisitos de diseño algorítmico

- El aprendizaje no debe bloquear la experiencia ni exigir cuestionarios.
- Las señales y el perfil personal permanecerán localmente en la primera arquitectura.
- Debe distinguirse entre datos observados, inferencias y predicciones.
- Las predicciones deben poder evaluarse frente a futuras calificaciones reales.
- El algoritmo debe tolerar historial escaso, gustos cambiantes y datos incompletos.
- La arquitectura debe permitir sustituir o combinar estrategias de recomendación sin rehacer la aplicación.

El algoritmo concreto, sus pesos, su estrategia de evaluación y el modelo de datos todavía no están definidos.

## 5. Navegación principal y secciones raíz

Prisma tendrá exactamente tres secciones principales, accesibles mediante una única píldora flotante en la parte inferior:

1. **Personal:** espacio que agrupa las subsecciones personales, como Biblioteca, Calendario, Listas y Perfil, entre otras que se definan.
2. **Inicio:** pantalla principal y destino que se muestra al entrar en Prisma. En la píldora se representa exclusivamente mediante el icono de una casa; no debe aparecer el texto «Inicio».
3. **Descubrir:** catálogo visual de películas y series mediante una cuadrícula de carátulas.

### Comportamiento de la píldora
- La píldora está visible únicamente en las tres secciones raíz: Personal, Inicio y Descubrir.
- Se presenta en la parte inferior y no debe tener un rectángulo o placa externa adicional detrás de su forma de píldora.
- Al entrar en cualquier subsección o pantalla secundaria, la píldora desaparece.
- La navegación de regreso debe devolver a la sección raíz correspondiente; al regresar, la píldora vuelve a mostrarse.
- La aplicación abre inicialmente en **Inicio**.
- Las subsecciones no se añaden como destinos de la píldora principal.

### Personal
Personal es una sección raíz que permite entrar a destinos personales separados. Entre los ejemplos confirmados están Biblioteca, Calendario, Listas y Perfil. La lista no es exhaustiva. Cada subsección se abre como una pantalla secundaria y oculta la píldora principal.

### Inicio
Inicio es el Feed principal y la pantalla de entrada de Prisma. Su recomendación protagonista y sus carruseles deben apoyarse en datos reales; cuando no exista evidencia suficiente, se debe identificar una selección editorial en lugar de fingir personalización (HOME-03). Comienza directamente con la barra integrada de búsqueda, Filtros y Ajustes que también aparece en Descubrir; no muestra el título redundante «Inicio» ni una cabecera de marca por encima. No incluye controles de reproducción ni un botón «Ver película»: al pulsar una recomendación se abre su ficha. Descubrir, en cambio, presenta una cuadrícula pura de carátulas sin títulos ni metadatos debajo, y tampoco muestra un encabezado redundante «Descubrir».

### Descubrir
**Parte superior**
- Una única pieza horizontal e integrada con el orden exacto: `[Buscar... (Filtros)(Ajustes)]`.
- El texto del campo de búsqueda debe ser exactamente **«Buscar...»**.
- Filtros y Ajustes se representan mediante iconos, sin rótulos de texto.
- Ambos iconos forman parte de la misma superficie visual que el campo de búsqueda; no quedan flotando fuera de la barra.

**Contenido central**
- Mostrar únicamente carátulas del tipo de contenido seleccionado en Filtros: Películas o Series.
- Películas y Series no se mezclarán en una misma cuadrícula por defecto.
- No añadir títulos, años, puntuaciones, descripciones ni tarjetas de texto debajo de las carátulas en esta cuadrícula.
- Las carátulas se organizan en una cuadrícula con varias columnas y desplazamiento vertical.
- El número de columnas se adapta al ancho disponible. Tres carátulas en horizontal es una referencia para un teléfono.
- Al tocar una carátula se abre la ficha audiovisual correspondiente.
- Inicio y Descubrir conservan su propio selector de tipo y sus filtros, independientes entre sí y de Biblioteca, Calendario y Perfil. Cambiar Películas/Series en un destino no altera los demás (FIL-06).

**Parte inferior**
- La misma píldora con Personal, el icono de casa para Inicio y Descubrir, visible mientras se permanece en la sección raíz.

La barra superior y la píldora deben reservar el espacio necesario para que no tapen las carátulas ni impidan alcanzar las últimas filas al desplazarse.

### Selectores independientes por destino
Dentro de Filtros habrá una selección única:
- **Películas**
- **Series**

Cada destino conserva su propia selección y filtros. La búsqueda activa de Inicio y Descubrir permite encontrar ambos tipos de contenido y muestra el tipo de cada resultado; no se limita al selector del destino de origen. No se establece una opción «Ambos» por defecto. En Biblioteca, Películas y Series aparecen separadas antes de los estados Todo/Vistas/Pendientes.

### Pendiente de definición
- Orden y lógica de las recomendaciones de Inicio.
- Diseño detallado de la página raíz Personal.
- Contenido y organización completos de sus subsecciones.
- Presentación interna de Filtros y Ajustes.
- Ancho mínimo final de cada carátula, separación entre columnas y límites de densidad de la cuadrícula.
- Estados de carga, vacío, error y modo sin conexión.

El comportamiento detallado de Inicio, Descubrir y la ficha audiovisual, incluyendo estados de interfaz, diferencias entre películas y series, rendimiento y criterios de aceptación, se amplía en `CORE_DISCOVERY_AND_DETAIL_UX.md`.

## 6. Ficha de película o serie

### Cabecera visual

- Imagen horizontal a todo el ancho, en la parte superior.
- Flecha de regreso semitransparente, superpuesta arriba a la izquierda.
- Menú de tres puntos verticales arriba a la derecha.
- El menú ofrece:
  - **Listas:** añadir directamente a una lista personal existente.
  - **Colecciones:** consultar películas relacionadas de una saga o colección.
- El título principal aparece abajo a la izquierda sobre la imagen, en el idioma seleccionado en Ajustes.
- Debajo aparece el título original en menor tamaño.

### Información

Debajo de la imagen, mostrar en una línea:
- fecha de estreno;
- país de origen mediante código ISO 3166-1 alfa-2 entre paréntesis;
- duración o duración del episodio cuando corresponda;
- géneros.

Justo debajo, en letra pequeña, mostrar el estado del contenido (estrenada, en postproducción, planificada, etc.).

### Acciones de biblioteca y visionado

En una sola línea:
- **Añadir a vistas**
- **Pendientes**

**Pendientes:** marca el título con estado Pendiente dentro de Biblioteca. No lo añade a una lista personalizada ni crea una lista independiente llamada Pendientes.

**Añadir a vistas:** ofrece cuatro opciones: **Ahora**, **Día de estreno**, **Seleccionar fecha** y **Cancelar**. Las tres primeras registran el visionado con la fecha correspondiente; Cancelar no modifica datos. «Ahora» utiliza la fecha local del dispositivo y «Día de estreno» utiliza la fecha original del contenido.

Al registrar el primer visionado, el título deja Pendientes y pasa a Vistas (LIB-04). Cuando ya existe al menos un visionado, la ficha permite agregar otro evento y muestra el número de repetición y la fecha del último visionado. Cada repetición conserva su propio evento y su fecha; clasificar el título y clasificar un visionado son operaciones independientes.

La consecuencia de eliminar el último WatchEvent sigue pendiente de decisión (LIB-05).

### Sinopsis y acciones

- La sinopsis aparece debajo de las acciones de biblioteca.
- Si es extensa, se muestra inicialmente contraída y se expande al pulsarla.
- Acciones principales: **Clasificar**, **Dónde ver**, **Tráiler** y **Visionados**, además de otras acciones que se definan posteriormente.

### Reparto y equipo

- Sección titulada **Reparto y equipo**.
- Carrusel de personas con imágenes.
- Acciones para abrir las listas de **Dirección**, **Escritores** y **Música**.
- Cada persona debe disponer de una ficha propia.

### Descubrimiento relacionado

Al final de la ficha, sección **También podría gustarte**:
- si la ficha es una película, recomendar películas;
- si la ficha es una serie, recomendar series.

## 7. Funciones personales previstas

- Biblioteca dividida en **Películas** y **Series**; dentro de cada tipo, estados Todo, Vistas y Pendientes.
- Historial de visionados con eventos y fechas, incluyendo repeticiones.
- Listas personalizadas creadas por el propietario, independientes de los estados Vistas/Pendientes.
- Calendario de visionados, próximos estrenos de películas que estén en Pendientes y todavía no se hayan estrenado, y planes de visionado programados por el propietario.
- Perfil audiovisual privado con logros, resumen de actividad, tiempo de visionado e insights comprensibles de Espectro.
- Indicador visual del conocimiento que Espectro ha reunido sobre los gustos, con áreas todavía por explorar y sugerencias opcionales.
- Planificación de sagas y franquicias en orden de estreno, cronológico verificado, recomendado o personalizado.
- Colecciones y sagas.
- Clasificaciones personales.
- Fichas de películas, series y profesionales.
- Búsqueda y filtros.
- Disponibilidad de streaming.
- Tráilers.
- Recomendaciones de Espectro.

La estructura principal de tres secciones está definida. La propuesta funcional de Personal se encuentra en `PERSONAL_SECTION_DESIGN.md`; el Calendario y Perfil en `CALENDAR_PROFILE_DESIGN.md`; la separación Películas/Series y el progreso de Espectro en `MEDIA_TYPE_AND_SPECTRE_PROFILE.md`; y los planes de saga en `FRANCHISE_WATCH_PLANS.md`. Los detalles aún requieren revisión y aprobación.

## 8. TMDB

- TMDB será la fuente externa de metadatos audiovisuales, imágenes y datos de disponibilidad.
- Cada instalación debe permitir introducir su propia clave API personal desde Ajustes.
- La clave de TMDB no se incluirá en el código ni en el repositorio público.
- La aplicación debe conservar localmente los metadatos e imágenes ya obtenidos, de acuerdo con las condiciones de autorización comunicadas para este proyecto.
- Debe gestionar errores, límites de consultas y caídas temporales sin perder datos personales ni bloquear la biblioteca local.

**Condiciones de uso comunicadas por la dirección del proyecto:** se ha confirmado una autorización específica de TMDB que permite la distribución pública gratuita prevista, la caché de metadatos e imágenes y las condiciones de atribución descritas por el propietario del proyecto. La documentación privada de esa autorización no debe publicarse en este repositorio.

## 9. Identidad visual conocida

- Fondo principal: `#121212`.
- Color de identidad: azul.
- La dirección visual aprobada es **A. Cine nocturno editorial**.
- La paleta azul completa y el sistema tipográfico todavía deben afinarse y aprobarse.
- La identidad debe ser cinematográfica, cuidada y coherente, no una plantilla genérica.

## 10. Requisitos no funcionales

- Funcionamiento local de las funciones esenciales.
- Conservación segura de los datos personales.
- Integridad del historial y de las listas.
- Tolerancia a pérdida de conexión y errores de TMDB.
- Carga eficiente de imágenes y contenido.
- Interfaz clara, consistente y adaptable específicamente a teléfonos Android.
- Ausencia de telemetría o seguimiento innecesario.
- Migraciones de base de datos controladas y copias de seguridad consideradas desde el diseño.
- Entregas mediante GitHub Releases con APK firmado, notas de versión, changelog y SHA-256; proceso documentado en `RELEASE_PROCESS.md`.

## 11. Asuntos todavía por cerrar

1. Afinar la paleta azul completa, tipografía, proporciones, espaciado y acabados del sistema visual.
2. Definir el contenido exacto del Feed de Inicio y su algoritmo de ordenación.
3. Diseñar la página raíz Personal y el contenido de Biblioteca, Calendario, Listas y Perfil.
4. Definir el funcionamiento y la presentación de Filtros y Ajustes.
5. Determinar el ancho mínimo de pósteres, separación y densidad final de la cuadrícula Descubrir.
6. Afinar los layouts de fichas para distintos tamaños y orientaciones de teléfonos Android.
7. Modelo local de películas, series, listas, visionados, personas y señales de Espectro.
8. Alcance y comportamiento de clasificación.
9. Versión inicial de Espectro, indicador de conocimiento del perfil y método para medir su calidad.
10. Órdenes narrativos de sagas verificadas y mantenimiento de las cronologías.
11. Evolucionar el prototipo Android compilable hacia una versión persistente y conectada a TMDB; configurar GitHub Releases para versiones de distribución firmadas cuando los criterios de calidad estén satisfechos. La primera publicación de distribución requiere aprobación expresa.
12. Revisar las especificaciones propuestas de Filtros, Biblioteca y Perfil (`FILTERS_LIBRARY_PROFILE_DESIGN.md`) y la línea base de Espectro (`SPECTRE_V1_DESIGN.md`) antes de cerrar la interfaz y el algoritmo.
13. Revisar el modelo local de datos (`DATA_MODEL_PROPOSAL.md`) y cerrar cada regla pendiente justo antes de implementar las entidades Room o migraciones que dependan de ella.
14. Utilizar `DECISIONS_AND_OPEN_ITEMS.md` como registro central para evitar que una propuesta se interprete como una decisión aprobada.
