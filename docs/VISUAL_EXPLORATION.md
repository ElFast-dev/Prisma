# Prisma — exploración visual y de experiencia

**Estado:** propuesta preliminar para revisión; no es un diseño aprobado ni una especificación de implementación.  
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

### A. Cine nocturno editorial — recomendada

- Fondo casi negro, fotografía protagonista y tipografía limpia.
- Azul concentrado en selección, acciones principales e indicaciones de Espectro.
- Pósteres verticales en estanterías horizontales y cuadrículas.
- Fichas con cabecera panorámica, degradado inferior y jerarquía clara.
- Animaciones breves y discretas; nada de brillos permanentes ni efectos que compitan con las imágenes.

Es la que mejor equilibra la identidad ya definida (`#121212` y azul), la presentación audiovisual y el uso cotidiano de una biblioteca personal.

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

## 5. Feed — propuesta para teléfono

El Feed debe sentirse personal, visual y fácil de recorrer. No debe volver a introducir el encabezado «Películas populares», un botón de recarga ni botones fijos para alternar Películas y Series.

Esquema de distribución:

```text
┌────────────────────────────────────┐
│ Prisma                             │
│                                    │
│ ┌───────────────────────────────┐  │
│ │ Buscar…             [Filtros][⚙]│ │
│ └───────────────────────────────┘  │
│                                    │
│ Para ti                            │
│ ┌────────────────────────────────┐ │
│ │       Imagen de recomendación  │ │
│ │                                │ │
│ │       Título                   │ │
│ │       Motivo de afinidad       │ │
│ └────────────────────────────────┘ │
│                                    │
│ Selecciones de Espectro            │
│ [Póster] [Póster] [Póster] →       │
│                                    │
│ Cerca de tus gustos                │
│ [Póster] [Póster] [Póster] →       │
│                                    │
│ Descubrimientos                    │
│ [Póster] [Póster] [Póster] →       │
│                                    │
│          [píldora flotante]        │
└────────────────────────────────────┘
```

### Comportamiento

- **Búsqueda integrada:** campo, botón Filtros y botón Ajustes forman una sola superficie. Los iconos quedan dentro del extremo derecho del mismo control, no flotando fuera.
- **Filtros:** Películas, Series y los demás criterios se eligen dentro del panel de filtros. No se duplican como botones fijos en el Feed.
- **Píldora flotante:** se mantiene como elemento independiente y sin una placa rectangular adicional debajo, según el requisito visual existente.
- **Recomendaciones:** cada carrusel tiene una razón de existir y no debe repetir continuamente el mismo contenido.
- **Pósteres:** título y año con jerarquía contenida; los metadatos no deben competir con la imagen.
- **Estados vacíos:** cuando Espectro aún tenga poca información, el Feed podrá mostrar descubrimientos generales claramente diferenciados de las recomendaciones personalizadas.

### Espectro en el Feed

Espectro debe sentirse presente, no invasivo. Puede explicar una recomendación con frases breves cuando la explicación esté respaldada por señales reales, por ejemplo: «Por tu interés en la ciencia ficción» o «Afinidad con películas de este director».

La posible valoración futura debe etiquetarse explícitamente como estimación de Espectro, nunca confundirse con la puntuación de TMDB ni con la nota personal. Solo se mostrará cuando el modelo tenga datos suficientes y una estimación utilizable; de lo contrario, se omite.

## 6. Feed — adaptación para tablet

En una ventana mediana o expandida, el Feed debe aprovechar el ancho sin estirar cada póster ni convertir las filas en carruseles excesivamente largos.

Propuesta:
- Navegación vertical en el lateral.
- Barra integrada de búsqueda, filtros y ajustes en la zona superior del contenido.
- Rejillas adaptativas con tarjetas de anchura controlada.
- Más pósteres visibles a la vez y carruseles más variados cuando aporten valor.
- En ventanas muy amplias, limitar el ancho de lectura y distribuir el contenido en columnas; no dejar que las líneas de texto ocupen toda la pantalla.
- Mantener selección, búsqueda, scroll y estado de filtros al cambiar orientación o tamaño de ventana.

## 7. Navegación global — propuesta inicial

Para evitar duplicidades, propongo cuatro destinos principales:

1. **Inicio:** Feed y recomendaciones de Espectro.
2. **Biblioteca:** títulos vistos, historial, clasificaciones y estadísticas personales.
3. **Pendientes:** contenido guardado para ver más adelante.
4. **Listas:** listas personales creadas por el propietario.

La búsqueda permanece disponible desde la barra integrada y Ajustes se abre desde el icono de engranaje, como ya se especificó. Colecciones y sagas se consultan desde la ficha del título. Las fichas de personas se abren desde reparto y equipo.

Esta estructura es una propuesta, no una decisión aprobada. Espectro no necesita convertirse en una pestaña independiente: es el motor transversal que ordena y enriquece Inicio y las recomendaciones.

En teléfonos, los destinos pueden ocupar una navegación inferior compacta. En tablets, esa navegación se transforma en una barra lateral o rail. Los controles y rótulos conservan la misma jerarquía en ambos tamaños.

## 8. Ficha de película o serie — teléfono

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

## 9. Ficha — adaptación para tablet

No conviene comprimir la ficha en una columna estrecha al lado de otra pantalla. La ficha necesita espacio para su imagen, sinopsis y reparto.

Propuesta para ventanas amplias:
- Cabecera panorámica en todo el ancho del área de contenido, respetando límites de altura y recorte.
- Debajo, una columna principal para sinopsis, reparto, equipo y recomendaciones.
- Una columna secundaria para acciones personales, estado de visionado, clasificación y disponibilidad.
- Carruseles con más personas y pósteres visibles, sin ampliar las imágenes hasta perder su proporción.
- En ventanas medianas o partidas, volver a una sola columna si los paneles quedan demasiado estrechos.

## 10. Componentes y reglas de interacción

- Objetivos táctiles de al menos 48 dp para controles interactivos, incluidos los iconos de Filtros y Ajustes.
- Iconos con descripciones accesibles; los iconos poco universales deben tener texto visible.
- Contraste y jerarquía que sigan siendo claros en las fotografías oscuras y sus degradados.
- No depender solo del azul, verde, ámbar o rojo para comunicar estados.
- Tamaños de texto escalables; la interfaz debe seguir siendo utilizable con fuentes ampliadas.
- Carga de imágenes con límites explícitos de tamaño y proporción; evitar decodificar fondos panorámicos completos para mostrarlos como miniaturas.
- Estados visibles para carga, falta de conexión, datos no disponibles y error remoto, sin ocultar el contenido local existente.

## 11. Consecuencias para la adaptación Android

Las decisiones de layout deben basarse en el espacio real de la ventana, no en una comprobación rígida de «es tablet». Como referencia de diseño:
- Compacto: menos de 600 dp de ancho.
- Medio: desde 600 dp hasta menos de 840 dp.
- Expandido: desde 840 dp hasta menos de 1200 dp.
- Grande: desde 1200 dp hasta menos de 1600 dp.
- Extra grande: desde 1600 dp.

También se debe considerar la altura disponible. Un teléfono en horizontal o una ventana dividida puede tener anchura mediana y altura compacta, por lo que no necesariamente debe mostrar dos paneles.

En la implementación se evaluará la navegación adaptativa de Material 3 para Compose y una cuadrícula adaptativa de pósteres. Los componentes concretos y las dependencias se fijarán cuando se apruebe el diseño y se defina la versión de Android objetivo.

## 12. Referencias de investigación

### Android y Jetpack Compose
- Window size classes: https://developer.android.com/develop/adaptive-apps/guides/use-window-size-classes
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

## 13. Decisiones pendientes de aprobación

1. Dirección general: Cine nocturno editorial, Biblioteca de autor o una combinación.
2. Paleta completa derivada del fondo `#121212` y el azul de identidad.
3. Navegación global propuesta: Inicio, Biblioteca, Pendientes y Listas.
4. Composición exacta del Feed, especialmente el tamaño de la recomendación principal y la posición de la píldora flotante.
5. Composición en dos columnas de la ficha para tablets.

No se debe iniciar la implementación visual definitiva hasta que el propietario revise y apruebe la dirección. Los requisitos funcionales previos siguen vigentes independientemente de la dirección visual elegida.
