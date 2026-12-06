# Prisma — exploración visual y de experiencia

**Estado:** dirección visual Cine nocturno editorial y navegación de tres secciones aprobadas por el propietario; paleta y detalles visuales aún en desarrollo. No es una especificación de implementación.  
**Fecha de investigación:** 6 de diciembre de 2026.  
**Alcance:** Android nativo, teléfonos y tablets, uso personal y no comercial.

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
- Encabezado de Prisma discreto.
- Barra integrada de búsqueda, Filtros y Ajustes, siguiendo la composición ya definida para el Feed principal y compartiendo componente con Descubrir: `[Buscar... (Filtros)(Ajustes)]`.
- Recomendación principal de Espectro, con imagen protagonista, título y explicación breve de afinidad.
- Secciones horizontales de pósteres, por ejemplo «Selecciones de Espectro», «Cerca de tus gustos» y «Descubrimientos».
- No reintroducir el encabezado «Películas populares» ni un botón de recarga.
- Píldora principal inferior con tres destinos: Personal, icono de casa para Inicio y Descubrir.

La composición de contenido de Inicio toma como base el Feed conceptual ya mostrado. El orden, cantidad de carruseles, lógica de recomendación y tratamiento de los estados de poco historial todavía deben detallarse.

### Reglas de Espectro en Inicio
Espectro debe estar presente de manera discreta. Las explicaciones de afinidad solo se muestran cuando se apoyan en señales reales. La valoración estimada debe diferenciarse inequívocamente de la nota de TMDB y de la clasificación personal; se omite cuando el modelo no disponga de suficiente información.

## 6. Descubrir — cuadrícula de carátulas

Descubrir es un catálogo visual distinto del Feed de Inicio. Su contenido principal no utiliza tarjetas editoriales, carruseles ni filas de texto: muestra únicamente las carátulas de películas y series.

### Composición vertical
1. **Barra superior fija:** una única pieza horizontal e integrada con la composición exacta `[Buscar... (Filtros)(Ajustes)]`.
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

### Maqueta de estructura

```text
┌──────────────────────────────────────┐
│ Buscar...                 [≡] [⚙]    │
├──────────────────────────────────────┤
│ [Póster]  [Póster]  [Póster]          │
│                                      │
│ [Póster]  [Póster]  [Póster]          │
│                                      │
│ [Póster]  [Póster]  [Póster]          │
│                                      │
│ [Póster]  [Póster]  [Póster]          │
│                                      │
│          [Personal  ⌂  Descubrir]     │
└──────────────────────────────────────┘
```

La maqueta muestra solo la estructura. Los iconos, el tamaño real de la barra y la forma final de la píldora se concretarán en el diseño de alta fidelidad.

## 7. Adaptación a tablets y ventanas amplias

La cuadrícula de Descubrir debe aumentar el número de columnas cuando aumenta el ancho disponible, manteniendo la proporción y un tamaño mínimo legible para cada póster. En Inicio, los carruseles y la recomendación principal aprovechan el espacio sin estirar las imágenes ni alargar excesivamente las líneas de texto.

En las fichas audiovisuales se mantiene la cabecera panorámica y se puede utilizar una composición de dos columnas debajo cuando exista espacio suficiente: contenido editorial en la columna principal y acciones personales en una columna secundaria.

**La píldora de tres secciones permanece en la parte inferior también en tablets.** No se sustituye automáticamente por un rail o una barra lateral: esa decisión forma parte de la navegación elegida por el propietario. Las tablets muestran más pósteres por fila, no una navegación raíz distinta.

El layout se adapta al espacio real de la ventana y a sus dimensiones actuales, incluidas orientación horizontal y ventanas divididas. La altura también importa: una ventana baja puede requerir una sola columna incluso si tiene bastante anchura.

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
La página raíz Personal agrupará el acceso a Biblioteca, Calendario, Listas, Perfil y otras subsecciones que se definan. El diseño de esa página y el detalle de cada destino continúan pendientes.

### Apariencia y adaptación
La cápsula mantiene su forma flotante y su composición en los tres destinos raíz. No tendrá una placa rectangular externa. En tablets permanece en el área inferior; el espacio extra se aprovecha en el contenido, especialmente en la cuadrícula de Descubrir.

La forma visual concreta (relleno, borde, indicador de selección y animación) sigue en afinación, respetando la composición ya definida.

## 9. Ficha de película o serie — teléfono

La ficha debe respetar la estructura ya definida por el propietario. El orden de lectura será:

1. Imagen panorámica a ancho completo.
2. Flecha de regreso semitransparente arriba a la izquierda y menú vertical de tres puntos arriba a la derecha.
3. Título localizado en la parte inferior izquierda de la imagen; título original debajo, en menor tamaño.
4. Línea de fecha, país ISO, duración y géneros. Si no cabe, debe fluir a una segunda línea sin reducir el texto hasta hacerlo ilegible.
5. Estado del título en una línea secundaria.
6. Botones «Añadir a vistas» y «Pendientes».
7. Fecha del último visionado cuando corresponda.
8. Sinopsis expandible.
9. Acciones «Clasificar», «Dónde ver», «Tráiler» y «Visionados».
10. Reparto y equipo, con retratos y accesos a Dirección, Escritores, Música y demás categorías.
11. «También podría gustarte», manteniendo el tipo de contenido: película con películas y serie con series.

El menú de tres puntos conservará «Listas» y «Colecciones». El flujo «Añadir a vistas» mantiene las opciones Ahora, Día de estreno y Seleccionar fecha, junto a Cancelar sin cambios.

Para la fila de acciones, propongo botones compactos con icono y texto, o una cuadrícula de dos columnas cuando el ancho sea insuficiente. No deben convertirse en iconos pequeños difíciles de identificar.

## 10. Ficha — adaptación para tablet

No conviene comprimir la ficha en una columna estrecha al lado de otra pantalla. La ficha necesita espacio para su imagen, sinopsis y reparto.

Propuesta para ventanas amplias:
- Cabecera panorámica en todo el ancho del área de contenido, respetando límites de altura y recorte.
- Debajo, una columna principal para sinopsis, reparto, equipo y recomendaciones.
- Una columna secundaria para acciones personales, estado de visionado, clasificación y disponibilidad.
- Carruseles con más personas y pósteres visibles, sin ampliar las imágenes hasta perder su proporción.
- En ventanas medianas o partidas, volver a una sola columna si los paneles quedan demasiado estrechos.

## 11. Componentes y reglas de interacción

- Objetivos táctiles de al menos 48 dp para controles interactivos, incluidos los iconos de Filtros y Ajustes.
- Iconos con descripciones accesibles; los iconos poco universales deben tener texto visible.
- Contraste y jerarquía que sigan siendo claros en las fotografías oscuras y sus degradados.
- No depender solo del azul, verde, ámbar o rojo para comunicar estados.
- Tamaños de texto escalables; la interfaz debe seguir siendo utilizable con fuentes ampliadas.
- Carga de imágenes con límites explícitos de tamaño y proporción; evitar decodificar fondos panorámicos completos para mostrarlos como miniaturas.
- Estados visibles para carga, falta de conexión, datos no disponibles y error remoto, sin ocultar el contenido local existente.

## 12. Consecuencias para la adaptación Android

Las decisiones de layout deben basarse en el espacio real de la ventana, no en una comprobación rígida de «es tablet». Como referencia de diseño:
- Compacto: menos de 600 dp de ancho.
- Medio: desde 600 dp hasta menos de 840 dp.
- Expandido: desde 840 dp hasta menos de 1200 dp.
- Grande: desde 1200 dp hasta menos de 1600 dp.
- Extra grande: desde 1600 dp.

También se debe considerar la altura disponible. Un teléfono en horizontal o una ventana dividida puede tener anchura mediana y altura compacta, por lo que no necesariamente debe mostrar dos paneles.

En la implementación se evaluará la navegación adaptativa de Material 3 para Compose y una cuadrícula adaptativa de pósteres. Los componentes concretos y las dependencias se fijarán cuando se apruebe el diseño y se defina la versión de Android objetivo.

## 13. Referencias de investigación

### Android y Jetpack Compose
- Window size classes: https://developer.android.com/develop/adaptive-apps/guides/use-window-size-classes
- Navigation bar en Jetpack Compose: https://developer.android.com/develop/ui/compose/components/navigation-bar
- Lazy lists y lazy grids en Compose: https://developer.android.com/develop/ui/compose/lists
- Window insets y edge-to-edge: https://developer.android.com/develop/ui/compose/system/insets-ui
- Navegación adaptativa con Compose: https://developer.android.com/develop/adaptive-apps/guides/build-adaptive-navigation
- Patrones de layout canónicos: https://developer.android.com/develop/adaptive-apps/guides/canonical-layouts
- Diseño de apps multimedia para pantallas grandes: https://developer.android.com/media/implement/surfaces/large_screens
- Calidad de apps adaptativas: https://developer.android.com/develop/adaptive-apps/quality-guidelines/adaptive-app-quality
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

El diseño funcional propuesto para Personal, Biblioteca, Calendario, Listas y Perfil se documenta en `PERSONAL_SECTION_DESIGN.md`. La página raíz Personal se plantea como cuatro accesos en una retícula 2×2 para teléfono, con una distribución más amplia en tablet. Las pantallas secundarias ocultan la píldora principal y muestran su propia cabecera de regreso.

La propuesta prioriza una biblioteca de títulos vistos, un calendario de visionados fechados, Pendientes separado de listas personalizadas y un perfil audiovisual privado con métricas derivadas de datos reales. Estos detalles son propuestas de diseño, no aprobaciones funcionales definitivas.

## 15. Decisiones pendientes de aprobación

1. Completar y aprobar la paleta, tipografía, espaciado, radios, estado de selección y acabados de la píldora.
2. Revisar y aprobar el diseño funcional de Personal y sus subsecciones, según `PERSONAL_SECTION_DESIGN.md`.
3. Concretar el contenido, la jerarquía y el orden del Feed de Inicio.
4. Definir las ventanas o pantallas que abren Filtros y Ajustes.
5. Afinar el ancho mínimo de carátula y las columnas de Descubrir en distintos tamaños de ventana.
6. Completar los layouts de fichas y otras pantallas secundarias para tablets.

La dirección general Cine nocturno editorial y la navegación raíz de tres secciones ya están aprobadas. No iniciar todavía la implementación visual definitiva: faltan decisiones sobre la paleta completa, los acabados de la píldora, la página Personal y los detalles de distribución. Los requisitos confirmados se mantienen como base.
