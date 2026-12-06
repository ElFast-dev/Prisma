# Prisma — exploración visual y de experiencia

**Estado:** dirección visual Cine nocturno editorial y navegación de tres secciones aprobadas por el propietario; paleta y detalles visuales aún en desarrollo. No es una especificación de implementación.  
**Fecha de investigación:** 6 de diciembre de 2026.  
**Alcance:** Android nativo, teléfonos exclusivamente, uso personal y no comercial.

Este documento traduce los requisitos funcionales existentes a posibles estructuras visuales. Las decisiones ya confirmadas se conservan. Los detalles de presentación que todavía no se han aprobado se marcan como propuestas.

## 1. Dirección de producto que debe guiar la interfaz

Prisma debe sentirse como una sala de cine personal y, a la vez, como una biblioteca bien organizada. La imagen y el descubrimiento tienen que atraer la mirada, pero las acciones de registrar, clasificar, consultar historial y organizar contenido deben ser rápidas y claras.

La interfaz no debe convertirse en:
- una red social de cine;
- un catálogo genérico de contenido popular;
- un panel técnico lleno de métricas;
- una copia visual de Letterboxd, IMDb, Trakt o una plataforma de streaming.

La identidad propuesta es **cinematográfica, sobria y editorial**, con el azul como acento funcional y Espectro como inteligencia discreta que mejora el descubrimiento.

## 2. Investigación comparativa

La revisión de productos existentes ayuda a separar patrones útiles de funciones que no corresponden al alcance de Prisma.

| Referencia | Patrón útil | Qué no debemos importar automáticamente |
|---|---|---|
| Letterboxd | Diario audiovisual, valoración, listas y exploración visual de películas | Seguimiento social, perfiles públicos, comentarios y elementos de comunidad |
| Trakt | Historial detallado, seguimiento de series, listas, disponibilidad y recomendaciones | Funciones sociales, planes de pago, sincronización de terceros o complejidad innecesaria |
| IMDb | Fichas extensas de títulos y profesionales, búsqueda y datos de reparto/equipo | Sobrecarga de noticias, publicidad, promociones y bloques secundarios que compitan con el título |

La oportunidad de Prisma no es acumular todas esas funciones: es conectar una ficha de catálogo con la biblioteca privada y con el conocimiento que Espectro construye sobre los gustos del propietario.

## 3. Tres direcciones visuales posibles

### A. Cine nocturno editorial — seleccionada por el propietario

- Fondo casi negro, fotografía protagonista y tipografía limpia.
- Azul concentrado en selección, acciones principales e indicaciones de Espectro.
- Pósteres verticales en estanterías horizontales y cuadrículas.
- Fichas con cabecera panorámica, degradado inferior y jerarquía clara.
- Animaciones breves y discretas; nada de brillos permanentes ni efectos que compitan con las imágenes.

Esta es la dirección visual confirmada para Prisma. Equilibra la identidad ya definida (`#121212` y azul), la presentación audiovisual y el uso cotidiano de una biblioteca personal. Las direcciones B y C quedan como referencias secundarias para áreas concretas, no como alternativas pendientes.

### B. Biblioteca de autor

- Menos imagen a pantalla completa y más protagonismo de cuadrículas, listas y fechas.
- Mayor densidad de información y acceso inmediato a filtros, historial y clasificación.
- Ideal si la prioridad principal fuese administrar una colección grande.

Es una alternativa sólida para las pantallas de Biblioteca e Historial, pero menos expresiva como identidad global.

### C. Espectro digital

- Mayor presencia de visualizaciones, puntuaciones previstas, afinidades y explicaciones.
- Azul más visible y componentes de análisis.
- Hace evidente el carácter inteligente de Prisma.

No la recomiendo como dirección global: puede hacer que una aplicación audiovisual se perciba como un panel de analítica. Sí conviene incorporar algunos de sus recursos, de forma moderada, dentro de las recomendaciones y de la explicación de Espectro.

**Recomendación:** adoptar A como lenguaje general, utilizar la organización de B en Biblioteca e Historial y reservar pequeños elementos de C para Espectro.

## 4. Sistema visual preliminar

Los valores siguientes son una primera paleta de trabajo. El fondo principal `#121212` y el uso del azul proceden de los requisitos existentes; los demás tonos son propuestas para probar en prototipo.

| Rol | Color | Uso |
|---|---|---|
| Fondo principal | `#121212` | Fondo general |
| Superficie primaria | `#191B20` | Búsqueda, paneles y superficies elevadas |
| Superficie secundaria | `#20242B` | Tarjetas de datos, hojas y menús |
| Borde/divisor | `#343B46` | Separación sutil entre superficies |
| Texto principal | `#F5F7FA` | Títulos y contenido principal |
| Texto secundario | `#C3CAD5` | Metadatos y descripciones |
| Texto auxiliar | `#929CAA` | Etiquetas secundarias y estados no prioritarios |
| Azul de acento | `#5B91F3` | Iconos, selección, indicadores y enlaces |
| Azul de acción | `#2457C5` | Botón principal con texto blanco |
| Verde semántico | `#40C4A0` | Confirmaciones o estados positivos |
| Ámbar semántico | `#F5B84B` | Avisos y estados próximos |
| Rojo semántico | `#EF6B78` | Errores y acciones destructivas |

Comprobación preliminar de contraste, calculada sobre los colores propuestos:
- Texto principal sobre el fondo: aproximadamente **17,5:1**.
- Texto secundario sobre el fondo: aproximadamente **11,4:1**.
- Texto auxiliar sobre el fondo: aproximadamente **6,7:1**.
- Azul de acento sobre el fondo: aproximadamente **6,1:1**.
- Texto blanco sobre el azul de acción: aproximadamente **6,5:1**.

Estos valores no sustituyen las pruebas sobre fotografías, degradados, transparencias, estados de foco ni cambios de tamaño de texto. Los colores semánticos nunca deben ser la única forma de comunicar un estado.

### Tipografía, forma y ritmo

Propuesta inicial:
- Tipografía sans serif nativa y legible, aprovechando la escala tipográfica adaptable de Material 3.
- Jerarquía clara: título de pantalla, título de sección, nombre de contenido, metadatos y texto auxiliar.
- Retícula de espaciado basada en múltiplos de 8 dp.
- Pósteres con proporción aproximada 2:3 y esquinas moderadamente redondeadas.
- Fotografías de cabecera con proporción panorámica cercana a 16:9.
- Radios de 12–16 dp para tarjetas y superficies; píldoras reservadas para controles compactos.
- Evitar sombras fuertes. En tema oscuro, diferenciar superficies principalmente mediante tonos y bordes sutiles.

La implementación podrá aprovechar Material 3 en Compose, personalizando el tema y los componentes para mantener la identidad de Prisma en lugar de aceptar sin cambios la apariencia predeterminada.

## 5. Inicio — Feed principal

Inicio es la pantalla principal de Prisma y la que aparece al entrar en la aplicación. Debe sentirse personal, cinematográfica y orientada al descubrimiento, en lugar de ser un catálogo genérico.

Propuesta estructural:
- Barra integrada de búsqueda, Filtros y Ajustes como primer elemento: `[Buscar... (Filtros)(Ajustes)]`. No colocar encima el título «Inicio» ni una cabecera de marca «PRISMA»; la navegación ya identifica la sección.
- Recomendación principal de Espectro, con imagen protagonista, título y explicación breve de afinidad. Se abre la ficha al pulsar la carátula/superficie; no se muestra botón «Ver película», «Reproducir» ni CTA equivalente.
- Secciones horizontales de pósteres, por ejemplo «Selecciones de Espectro», «Cerca de tus gustos» y «Descubrimientos».
- No reintroducir el encabezado «Películas populares» ni un botón de recarga.
- Píldora principal inferior con tres destinos: Personal, icono de casa para Inicio y Descubrir.

La composición de contenido de Inicio toma como base el Feed conceptual ya mostrado. El orden, cantidad de carruseles, lógica de recomendación y tratamiento de los estados de poco historial todavía deben detallarse.

### Reglas de Espectro en Inicio
Espectro debe estar presente de manera discreta. Las explicaciones de afinidad solo se muestran cuando se apoyan en señales reales. La valoración estimada debe diferenciarse inequívocamente de la nota de TMDB y de la clasificación personal; se omite cuando el modelo no disponga de suficiente información.

## 6. Descubrir — cuadrícula de carátulas

Descubrir es un catálogo visual distinto del Feed de Inicio. Su contenido principal no utiliza tarjetas editoriales, carruseles ni filas de texto: muestra únicamente las carátulas de películas y series.

### Composición vertical
1. **Barra superior fija:** la pantalla comienza directamente con una única pieza horizontal e integrada con la composición exacta `[Buscar... (Filtros)(Ajustes)]`. No se coloca un encabezado «Descubrir» por encima.
   - El placeholder del buscador es exactamente «Buscar...».
   - Filtros y Ajustes se muestran solo mediante sus iconos, sin palabras visibles.
   - Los dos iconos se encuentran dentro de la misma superficie visual que el buscador.
2. **Zona central:** cuadrícula de pósteres.
   - Solo se muestran carátulas: sin título, año, nota, descripción ni metadatos debajo.
   - La cuadrícula se desplaza verticalmente y permite seguir descubriendo filas sucesivas.
   - Cada póster abre la ficha de su película o serie.
   - Películas, Series y otros criterios de selección se gestionan desde Filtros.
3. **Zona inferior:** la píldora flotante de navegación principal.

### Cuadrícula adaptable
- Tres carátulas en horizontal son una referencia inicial para un teléfono.
- En pantallas más amplias se muestran más columnas; no se fija el mismo número para todos los dispositivos.
- Se conserva la proporción de póster vertical aproximada 2:3.
- Las columnas se calculan en función del ancho real de la ventana, el ancho mínimo legible del póster y los márgenes.
- La última fila debe poder desplazarse completamente por encima de la píldora, sin quedar tapada.
- La barra superior se mantiene accesible mientras se desplaza la cuadrícula.

### Interacción
- La búsqueda filtra el catálogo sin alterar el diseño limpio de la cuadrícula.
- El icono Filtros abre los criterios de contenido, incluyendo Películas y Series.
- El icono Ajustes abre la configuración de Prisma.
- La forma exacta de presentar los paneles de Filtros y Ajustes (hoja modal, diálogo o pantalla secundaria) queda pendiente. Si se navega a una pantalla secundaria, la píldora se oculta según la regla global.

### Entrega visual de Descubrir

**Regla de entrega visual:** la maqueta de Descubrir debe presentarse como una pantalla visual renderizada directamente en el chat. No se aceptan diagramas ASCII, wireframes de caracteres ni descripciones textuales como entrega conceptual.

La propuesta visual de Descubrir debe mostrarse como una maqueta de interfaz renderizada en el chat. La revisión debe poder evaluar la barra integrada, las proporciones de carátulas, la cuadrícula y la píldora flotante, no solo su estructura textual.

## 7. Adaptación a distintos teléfonos

Prisma se diseña exclusivamente para teléfonos Android. La interfaz se adapta a los diferentes anchos y alturas móviles, pero no se crearán layouts específicos para tablets.

- Descubrir mantiene una cuadrícula vertical de pósteres; el número de columnas crece solo cuando el ancho real del teléfono lo permite sin hacer ilegibles las carátulas.
- Inicio conserva la jerarquía de recomendación principal y carruseles, ajustando recortes, márgenes y densidad.
- Personal conserva la estructura de cuatro accesos; se ajustan márgenes, tamaño y espacio vertical.
- Biblioteca, Calendario, Listas y Perfil mantienen una sola columna.
- En orientación horizontal se reorganizan controles y áreas de contenido para aprovechar el ancho, pero no se convierten automáticamente en un diseño de dos paneles.
- El estado de navegación, filtros y desplazamiento se conserva cuando cambia la orientación o el tamaño de la ventana.
- La píldora de tres destinos permanece en la parte inferior en Personal, Inicio y Descubrir.

## 8. Navegación principal — aprobada

La navegación superior de Prisma tiene tres destinos raíz y se representa mediante una única píldora flotante en la parte inferior:

1. **Personal:** área que agrupa subsecciones personales, como Biblioteca, Calendario, Listas y Perfil.
2. **Inicio:** destino inicial de la aplicación. En la píldora se representa mediante un icono de casa, sin el texto «Inicio».
3. **Descubrir:** acceso a la cuadrícula vertical de carátulas.

### Reglas de visibilidad
- La píldora aparece únicamente en Personal, Inicio y Descubrir.
- Al navegar a una subsección o pantalla secundaria, desaparece.
- La acción de volver o el gesto Atrás lleva al destino raíz y vuelve a mostrar la píldora.
- La aplicación entra en Inicio al arrancar.
- Las subsecciones personales no se añaden a la píldora principal.

### Personal
La página raíz Personal agrupa Biblioteca, Calendario, Listas y Perfil en una retícula 2×2 para teléfono. Cada destino abre una pantalla secundaria y oculta la píldora principal.

### Apariencia y adaptación
La cápsula mantiene su forma flotante y su composición en los tres destinos raíz. No tendrá una placa rectangular externa. En teléfonos se conserva en el área inferior y el contenido deja suficiente espacio para que no tape los controles ni las últimas filas.

La forma visual concreta (relleno, borde, indicador de selección y animación) sigue en afinación, respetando la composición ya definida.

## 9. Ficha de película o serie — teléfono

La ficha debe respetar la estructura ya definida por el propietario. El orden de lectura será:

1. Imagen panorámica a ancho completo.
2. Flecha de regreso semitransparente arriba a la izquierda y menú vertical de tres puntos arriba a la derecha.
3. Título localizado en la parte inferior izquierda de la imagen; título original debajo, en menor tamaño.
4. Línea única de fecha, país ISO, duración y géneros; conservar todos estos datos en la misma línea.
5. Estado del título en una línea secundaria.
6. Botones «Añadir a vistas» y «Pendientes».
7. Fecha del último visionado cuando corresponda.
8. Sinopsis expandible.
9. Acciones «Clasificar», «Dónde ver», «Tráiler» y «Visionados».
10. Reparto y equipo, con retratos y accesos a Dirección, Escritores, Música y demás categorías.
11. «También podría gustarte», manteniendo el tipo de contenido: película con películas y serie con series.

El menú de tres puntos conservará «Listas» y «Colecciones». El flujo «Añadir a vistas» mantiene las opciones Ahora, Día de estreno y Seleccionar fecha, junto a Cancelar sin cambios.

Las cuatro acciones permanecen en una sola fila, con icono y texto. Si el ancho es insuficiente, la fila permite desplazamiento horizontal; no se convierte en una cuadrícula ni se parte en dos filas.

## 10. Ficha — ajuste para teléfonos

La ficha conserva una sola columna y la cabecera panorámica a ancho completo. En teléfonos de menor altura:
- la información de fecha, país, duración y géneros conserva una sola línea;
- los botones Añadir a vistas/Pendientes permanecen en una fila;
- las cuatro acciones conservan una sola fila desplazable horizontalmente si es necesario;
- reparto, equipo y recomendaciones se mantienen como carruseles horizontales;
- la sinopsis puede expandirse sin interrumpir el flujo vertical.

No se diseña una composición específica de tablets ni una ficha de dos paneles.

## 11. Componentes y reglas de interacción

- Objetivos táctiles de al menos 48 dp para controles interactivos, incluidos los iconos de Filtros y Ajustes.
- Iconos con descripciones accesibles; los iconos poco universales deben tener texto visible.
- Contraste y jerarquía que sigan siendo claros en las fotografías oscuras y sus degradados.
- No depender solo del azul, verde, ámbar o rojo para comunicar estados.
- Tamaños de texto escalables; la interfaz debe seguir siendo utilizable con fuentes ampliadas.
- Carga de imágenes con límites explícitos de tamaño y proporción; evitar decodificar fondos panorámicos completos para mostrarlos como miniaturas.
- Estados visibles para carga, falta de conexión, datos no disponibles y error remoto, sin ocultar el contenido local existente.

## 12. Consecuencias para el diseño móvil Android

Las decisiones de layout deben basarse en el espacio real disponible en la ventana del teléfono, no en una comprobación rígida del modelo de dispositivo.

- En anchura compacta, la navegación y el contenido mantienen una sola columna.
- Si un teléfono en horizontal ofrece más anchura, la cuadrícula puede mostrar más pósteres, pero se conserva el flujo móvil.
- La altura disponible también importa: los controles superiores y la píldora inferior deben respetar los insets del sistema.
- El tamaño de texto del sistema no debe romper las tarjetas, los metadatos ni los botones.
- No se implementarán navegación lateral permanente, diseños multi-panel ni layouts de tablet.

Se utilizarán las herramientas de Compose para adaptar los componentes al espacio real de la ventana, sin ampliar el alcance más allá de los teléfonos Android.

## 13. Referencias de investigación

### Android y Jetpack Compose
- Window size classes: https://developer.android.com/develop/adaptive-apps/guides/use-window-size-classes
- Navigation bar en Jetpack Compose: https://developer.android.com/develop/ui/compose/components/navigation-bar
- Lazy lists y lazy grids en Compose: https://developer.android.com/develop/ui/compose/lists
- Window insets y edge-to-edge: https://developer.android.com/develop/ui/compose/system/insets-ui
- Navegación adaptativa con Compose: https://developer.android.com/develop/adaptive-apps/guides/build-adaptive-navigation
- Patrones de layout canónicos: https://developer.android.com/develop/adaptive-apps/guides/canonical-layouts
- Material 3 en Compose y accesibilidad: https://developer.android.com/develop/ui/compose/designsystems/material3
- Sistemas de diseño personalizados en Compose: https://developer.android.com/develop/ui/compose/designsystems/custom
- Objetivos táctiles y accesibilidad: https://developer.android.com/codelabs/jetpack-compose-accessibility
- Optimización de imágenes en Compose: https://developer.android.com/develop/ui/compose/graphics/images/optimization

### Referencias de producto
- Letterboxd — descripción del producto: https://support.letterboxd.com/hc/en-us/articles/15178651705231-What-is-Letterboxd
- Letterboxd — anuncio de actualización Android 3.0: https://letterboxd.com/crew/story/huge-update-to-our-android-app-is-out-now/
- Trakt — ficha de la aplicación Android: https://play.google.com/store/apps/details?id=tv.trakt.trakt
- IMDb — FAQ de la aplicación Android: https://help.imdb.com/article/imdb/mobile-web-apps/android-app-faq/G8LZ824YMXLJ8URG

## 14. Personal y subsecciones — propuesta funcional

El diseño funcional de Personal, Biblioteca, Calendario, Listas y Perfil se documenta en `PERSONAL_SECTION_DESIGN.md`. La página raíz Personal se plantea como cuatro accesos en una retícula 2×2 para teléfono. Las pantallas secundarias ocultan la píldora principal y muestran su propia cabecera de regreso.

La propuesta define una Biblioteca que contiene Vistas y Pendientes, un Calendario con visionados y próximos estrenos de películas pendientes, Listas reservadas a listas personalizadas y un Perfil privado con logros y explicaciones sencillas de Espectro. El detalle de logros, tiempo de visionado y estrenos por región se desarrolla en `CALENDAR_PROFILE_DESIGN.md`.

## 15. Selector global de Películas y Series

Películas y Series se mantienen como dos tipos de contenido distintos en toda Prisma. La propuesta actual recomienda una única preferencia persistente `activeMediaType`, modificable desde Filtros y desde los controles visibles de Biblioteca/Perfil. De ese modo, el tipo activo permanece coherente entre Inicio, Descubrir y las áreas personales. La regla global sigue pendiente de aprobación y se explica en `FILTERS_LIBRARY_PROFILE_DESIGN.md`. Calendario mantiene su selector de acontecimiento independiente y puede ofrecer «Todo» como filtro local explícito.

### Presentación recomendada del panel Filtros

Al pulsar el icono de filtros se abre una hoja inferior sobre la pantalla actual. Su primera sección contiene el selector de tipo de contenido, para que sea la primera decisión visible:

**Regla de entrega visual:** la hoja de Filtros debe presentarse como una interfaz visual renderizada en el chat. Sus componentes, jerarquía, estados y proporciones se valoran mediante la maqueta visible, no mediante una representación de caracteres.

- Películas y Series se presentan como un control segmentado de selección única, no como dos filtros independientes que puedan activarse a la vez.
- No se añade «Ambos» por defecto: toda pantalla de catálogo tiene un tipo activo.
- Al cambiar el tipo, la lista de géneros y los filtros dependientes cambian al catálogo correspondiente. No se arrastran identificadores de filtros incompatibles de Películas a Series.
- Los filtros comunes (por ejemplo, idioma, año o región cuando tengan sentido para ambos tipos) pueden conservar sus valores.
- «Ver resultados» confirma los cambios y actualiza las pantallas que utilicen el filtro global.
- «Restablecer» limpia los filtros de la categoría activa sin modificar datos de Biblioteca, historial ni listas.
- El diseño y las etiquetas deben seguir siendo táctiles y accesibles, incluso con fuentes ampliadas.

### Alcance del selector

- **Inicio:** el Feed muestra recomendaciones del tipo activo.
- **Descubrir:** la cuadrícula muestra únicamente carátulas del tipo activo.
- **Biblioteca:** selector Películas/Series y, debajo, Todo/Vistas/Pendientes. Todo incluye los dos estados solo dentro del tipo elegido.
- **Listas:** una lista puede contener ambos tipos, pero su vista de pósteres respeta el filtro activo y no los mezcla por defecto.
- **Calendario:** selector de tipo independiente del selector de acontecimiento (Visionados, Estrenos, Planes). «Todo» puede combinar los tipos únicamente cuando el propietario lo elige de forma explícita.
- **Espectro:** perfiles de gusto separados para películas y series.

El diseño funcional, el modelo de preferencias y las reglas de aprendizaje están en `MEDIA_TYPE_AND_SPECTRE_PROFILE.md`. La especificación ampliada de Filtros, Biblioteca y Perfil se encuentra en `FILTERS_LIBRARY_PROFILE_DESIGN.md`; la propuesta algorítmica de Espectro v1 está en `SPECTRE_V1_DESIGN.md`.

## 16. Indicador del perfil de Espectro

La página Perfil tendrá una barra visual denominada provisionalmente «Conocimiento de Espectro». Debe explicar cuánto conocimiento útil ha reunido Espectro a partir de la actividad real, no calificar al propietario ni representar un porcentaje falso de personalidad completa.

El indicador se acompañará de un mensaje breve sobre qué dimensiones ha podido conocer y qué áreas están aún por explorar. Las sugerencias son opcionales y nunca se convierten en tareas de entrenamiento.

## 17. Planes de visionado en Calendario

La interfaz de Calendario incorporará una tercera clase de evento, **Plan de visionado**, además de Visionados y Estrenos. Para planificar una saga se podrá elegir orden de estreno, cronológico verificado, recomendado o personalizado y asignar fechas a cada película. Las series podrán programarse individualmente y, cuando haya seguimiento de episodios, por temporada o episodio. El orden narrativo no se inferirá de la lista devuelta por TMDB.

El detalle está en `FRANCHISE_WATCH_PLANS.md`.

## 18. Siguiente bloque visual: Inicio, Descubrir y ficha audiovisual

Las primeras composiciones visuales renderizadas para estas tres pantallas se presentaron en el chat como propuestas de revisión. El documento `CORE_DISCOVERY_AND_DETAIL_UX.md` conserva las reglas funcionales y técnicas correspondientes; no sustituye las maquetas renderizadas ni significa que el diseño esté aprobado.

La ficha debe mantener exactamente la cabecera panorámica con regreso y menú superpuestos, título localizado y original, metadatos, acciones de Biblioteca, sinopsis expandible, cuatro acciones, reparto/equipo y recomendaciones del mismo tipo de contenido. Inicio conserva la recomendación destacada y carruseles; Descubrir conserva únicamente la cuadrícula de pósteres sin texto inferior.

## 19. Decisiones pendientes de aprobación

1. Completar y aprobar la paleta, tipografía, espaciado, radios, estado de selección y acabados de la píldora.
2. Revisar y aprobar el diseño funcional de Personal y sus subsecciones, según `PERSONAL_SECTION_DESIGN.md`.
3. Revisar el selector global de Películas/Series y su comportamiento en Biblioteca, Inicio y Descubrir.
4. Concretar el contenido, la jerarquía y el orden del Feed de Inicio.
5. Definir las ventanas o pantallas que abren Filtros y Ajustes.
6. Afinar el ancho mínimo de carátula y la cuadrícula para distintos tamaños de teléfonos.
7. Aprobar la barra de Conocimiento de Espectro y sus sugerencias.
8. Aprobar el flujo para crear planes de visionado de sagas.
9. Resolver si el estado Películas/Series será global también en Biblioteca, Listas y Perfil, o si alguna de esas áreas debe mantener un selector independiente.

La dirección general Cine nocturno editorial y la navegación raíz de tres secciones ya están aprobadas. Películas y Series se separan a través de Filtros y Biblioteca; la página Perfil incorpora el indicador de conocimiento de Espectro y Calendario incluye planes de visionado. No iniciar todavía la implementación visual definitiva: faltan decisiones sobre la paleta completa, los acabados de la píldora y los detalles de distribución. Los requisitos confirmados se mantienen como base.
