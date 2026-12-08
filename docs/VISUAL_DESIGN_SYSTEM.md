# Prisma — sistema visual, iconografía e interacciones

**Versión de trabajo:** 0.1 · **Estado:** propuesta de sistema, pendiente de validación visual del propietario  
**Producto:** Android nativo para teléfonos  
**PRD rector:** docs/PRD.md

Este documento resuelve un problema transversal observado en el primer APK: los elementos no comparten todavía un lenguaje visual consistente. Los componentes no deben diseñarse como piezas aisladas; deben obedecer a un mismo sistema de color, tipografía, geometría, iconografía y estados.

## 1. Objetivos del sistema

1. Dar a Prisma una identidad cinematográfica nocturna, editorial y sobria.
2. Mantener las imágenes audiovisuales como protagonistas; no duplicar títulos y metadatos con etiquetas dentro y fuera del póster.
3. Utilizar color para comunicar jerarquía, selección y estados reales; no usar un color distinto por pantalla.
4. Utilizar una familia de iconos reconocible, con grosor, tamaño y alineación coherentes.
5. Hacer que el estado pulsado respete la silueta del control; una píldora no debe mostrar un rectángulo al mantener pulsado.
6. Conservar estados de foco visibles para teclado y accesibilidad, pero dibujados con la forma adecuada.
7. Mantener objetivos táctiles y semántica accesible.

## 2. Dirección que ya está decidida

- Base nocturna: #121212.
- Identidad azul.
- Estética editorial cinematográfica.
- Los pósteres deben mantener la proporción vertical y dominar las superficies de descubrimiento.
- No convertir la app en una interfaz multicolor, de neón o con tarjetas brillantes por todas partes.
- No modificar las formas y orden de pantallas que el propietario ya haya confirmado.

El tono exacto del azul, las superficies derivadas y los colores semánticos propuestos en este documento son una evolución por validar, no una decisión de marca nueva.

## 3. Paleta propuesta por roles

Material 3 recomienda definir roles —primary, secondary, tertiary, surface y sus colores de contenido— en vez de asignar colores aislados a cada widget. La capa de texto o icono debe tener una pareja on-* con contraste suficiente. Las superficies oscuras se diferencian mediante tonos y elevación tonal, no añadiendo sombras fuertes a cada tarjeta.

### 3.1 Neutrales

| Token | Propuesta | Uso |
|---|---|---|
| background | #121212 | Fondo general de Prisma; se conserva la base ya elegida. |
| surface | #1B1F26 | Tarjetas, paneles y superficies principales. |
| surfaceContainer | #252B34 | Campos integrados, chips y contenedores secundarios. |
| surfaceRaised | #2D3541 | Menús y capas que realmente necesitan separarse. |
| onSurface | #F4F5F8 | Texto principal y símbolos de alto énfasis. |
| onSurfaceVariant | #A6AFBD | Texto secundario, fechas y metadatos. |
| outline | #414956 | Bordes funcionales cuando sean necesarios. |
| outlineVariant | #303640 | Separadores discretos, sin convertirlos en cajas. |

### 3.2 Azul de identidad

| Token | Propuesta | Uso |
|---|---|---|
| primary | #3268C5 | Acción principal y selección con texto blanco. |
| onPrimary | #FFFFFF | Texto e iconos sobre primary. |
| primaryBright | #79A7F5 | Acentos, iconos sobre fondos oscuros y pequeños énfasis. |
| primaryContainer | #213B62 | Selección secundaria o contenedor activo de bajo énfasis. |
| onPrimaryContainer | #DCE8FF | Contenido del contenedor azul oscuro. |

El azul actual #3975DB mantiene la identidad ya reconocida, pero su contraste medido con el fondo #121212 es aproximadamente 4,23:1; para texto normal no alcanza el umbral 4,5:1. El blanco sobre ese azul es aproximadamente 4,43:1. La variante propuesta #3268C5 mejora el contraste del blanco a aproximadamente 5,35:1; la variante clara #79A7F5 tiene aproximadamente 7,72:1 sobre #121212. Son cálculos de contraste relativo sRGB; deben validarse también en la interfaz real y con estados de color.

### 3.3 Colores semánticos

| Token | Propuesta | Uso correcto |
|---|---|---|
| success | #64C6A2 | Confirmación real: guardado completado o acción satisfactoria. |
| warning | #E6B968 | Aviso que requiere atención; no usarlo para cada estreno. |
| error | #FF6B75 | Error, fallo o acción destructiva claramente identificada. |
| rating | #E6B968 | Estrellas de clasificación personal; no confundir con éxito. |

Los colores semánticos no son colores decorativos. El estado debe seguir entendiéndose en escala de grises mediante icono, forma y texto. No asignar verde a «visto» como si ver una película fuera una acción positiva, ni rojo a «pendiente» como si fuera un error.

### 3.4 Reglas de aplicación

- El azul es el único color de marca dominante y representa acción/selección.
- Los neutrales ocupan la mayor parte de la pantalla.
- El dorado se reserva principalmente para la nota personal de estrellas.
- Verde y rojo solo aparecen para estados semánticos reales.
- No utilizar un color exclusivo para cada sección raíz.
- No usar texto pequeño azul sobre una superficie azul.
- No colocar texto blanco normal en un azul que no supere el contraste necesario.
- No depender del color como única forma de diferenciar estados.

## 4. Iconografía

### Familia y estilo

- Una sola familia visual: iconos Material de estilo Outlined para acciones normales y variante Filled del mismo símbolo para estados seleccionados cuando exista pareja equivalente.
- No mezclar outline fino, glyphs rellenos pesados, emojis y caracteres Unicode improvisados en una misma barra.
- Mantener un tamaño visual de referencia de 24 dp, con correcciones ópticas pequeñas cuando un símbolo parezca más ligero o pesado.
- Mantener grosor, terminales, perspectiva y escala coherentes.
- Iconos familiares y directos; no usar metáforas rebuscadas.
- Cada icono importante tiene etiqueta visible cuando la acción no sea inequívoca, o descripción semántica cuando el control sea solo icono.

### Mapa de iconos propuesto

| Área/acción | Metáfora |
|---|---|
| Personal | Persona |
| Inicio | Casa |
| Descubrir | Brújula/Explorar |
| Biblioteca | Biblioteca de medios |
| Calendario | Calendario |
| Listas | Marcador/Lista |
| Perfil | Perfil de persona |
| Buscar | Lupa |
| Filtros | Controles deslizantes |
| Ajustes | Engranaje |
| Atrás | Flecha atrás |
| Más opciones | Tres puntos verticales |
| Vistas/historial | Historial o marca de verificación |
| Pendientes | Marcador con acción de añadir |
| Clasificar | Estrella |
| Dónde ver | Televisor o proveedores |
| Tráiler | Claqueta/vídeo; no implica reproducción desde Prisma |
| Visionados | Historial |
| Estrenos | Ticket/calendario de estreno |
| Plan de visionado | Calendario con marcador |
| Error | Símbolo de error |

No reutilizar un mismo símbolo para conceptos distintos si el usuario puede confundirlos. «Pendientes» no debe usar el mismo símbolo y estado que una lista personalizada.

## 5. Geometría, espaciado y tipografía

### Espaciado
Utilizar una escala limitada basada en múltiplos de 4 dp: 4, 8, 12, 16, 20, 24 y 32. Los componentes adyacentes que cumplen funciones distintas deben tener aire; no comprimirlos simplemente para que quepa más información.

### Radios
- Píldoras y controles segmentados: radio completamente redondo.
- Carátulas: radio pequeño y constante, referencia 8 dp.
- Tarjetas: radios de referencia 14–18 dp.
- Paneles modales: forma propia de Material 3, sin mezclar radios aleatorios.

### Tipografía
- Título de pantalla secundaria: jerarquía titleLarge.
- Encabezado de sección: titleMedium.
- Título de ficha: headline.
- Texto normal: body.
- Metadatos, fecha, personaje: tamaño menor, pero legible y con contraste.
- Evitar repetir el título del contenido en varias jerarquías dentro de una misma tarjeta.

## 6. Estados de interacción y forma

Cada componente debe diseñar y revisar al menos estos estados: Normal, Seleccionado, Pulsado, En foco (teclado/switch access/dispositivo externo), Deshabilitado y Cargando cuando aplique.

### Forma de la indicación
- La zona de indicación pulsada debe heredar la forma visible: círculo para control circular, cápsula para píldora, radio de tarjeta para tarjeta.
- Aplicar clipping de forma antes del modificador clickable cuando se use una indicación acotada.
- Preferir controles Material 3 que ya resuelven ripple, foco y semántica.
- No desactivar todas las indicaciones de foco para corregir un borde rectangular: el foco de teclado es necesario. Se debe hacer coincidir su geometría con la forma del elemento.
- Evitar doble interacción, por ejemplo, una Surface y un elemento hijo ambos clicables para la misma acción.
- Las filas seleccionables se implementan con semántica de selección/toggle cuando corresponda, no como texto clicable sin estado accesible.

### Objetivos táctiles y semántica
- Objetivo de referencia: al menos 48 × 48 dp para controles táctiles.
- Mantener separación suficiente para evitar pulsaciones accidentales.
- Cada icono tiene descripción accesible, o null cuando es decorativo y la acción está descrita por el contenedor.
- La selección debe anunciarse con estado semántico, no solo con color.
- En elementos personalizados, usar role, stateDescription y acciones semánticas apropiadas.

## 7. Reglas para búsqueda, clasificación y Biblioteca

### Barra de búsqueda
- Utiliza todo el ancho disponible dentro de los márgenes laterales habituales.
- La corrección solicitada es vertical: altura de referencia 48 dp; no estrechar horizontalmente.
- Búsqueda, Filtros y Ajustes permanecen en una superficie integrada.

### Clasificación 1–10
- Las diez estrellas aparecen simultáneamente en una sola línea, sin desplazamiento horizontal.
- El número elegido aparece centrado encima de la escala.
- Se presenta como un único deslizador discreto para accesibilidad; la zona interactiva tiene altura suficiente.
- El número cambia al tocar cada posición; no depender solo del color.

### Biblioteca
- En cuadrícula se muestran exclusivamente carátulas.
- La lista compacta usa miniatura a la izquierda y, como propuesta, título al lado; no repite el estado «Vista/Pendiente» debajo.
- Ambas presentaciones abren la misma ficha y no cambian el estado del título.

## 8. Reglas de consistencia para carátulas y personas

### Descubrimiento e Inicio
- Carátula sin título, fecha, nota, género ni descripción superpuestos o debajo.
- Pulsar la carátula abre la ficha, donde sí está la información completa.
- Los títulos de las filas del Feed describen el conjunto, no duplican el nombre de cada título.
- Los pósteres de Inicio, Descubrir y recomendaciones usan la misma proporción, radio, comportamiento de recorte y tratamiento de carga.

### Recomendaciones en ficha
- Póster limpio sin título encima ni debajo.
- Toda la identidad textual se consulta al abrir la ficha.
- No añadir pequeñas etiquetas o badges sobre las imágenes que compitan con el arte.

### Reparto y equipo
- El nombre de la persona se superpone dentro de la fotografía en la zona inferior.
- Usar degradado oscuro local solo donde se ubica el texto.
- Si se muestra personaje, va dentro de la misma composición, con menor jerarquía.
- No colocar el nombre como rótulo separado inmediatamente debajo de la foto.
- Si no hay fotografía, utilizar un placeholder neutro que conserve la misma geometría.

### Biblioteca
La Biblioteca puede mostrar título y estado fuera de la carátula porque tiene función de gestión, pero no debe imprimir el mismo título dentro del póster y repetirlo fuera. El estado Vistas/Pendientes es metadato de biblioteca, no texto superpuesto a la imagen.

## 9. Cómo revisar el sistema

Revisar pantallas de 320–360 dp y móviles más amplios; escalado de fuente; contraste; coherencia de familia de iconos; silueta correcta durante pulsación y foco; lectura con TalkBack; consistencia de pósteres y personas; y que el color no sea el único indicador de estado.

## 10. Investigación y referencias

1. Android Developers — Theming in Compose with Material 3: roles de color, tipografía, formas y elevación tonal. https://developer.android.com/codelabs/jetpack-compose-theming
2. Google Fonts — Material Symbols guide: estilos Outlined, Rounded y Sharp; ejes variables Fill, Weight, Grade y Optical Size. https://developers.google.com/fonts/docs/material_symbols?hl=en
3. Android Developers — Material 3 in Compose: roles Primary, Secondary, Tertiary, neutros, énfasis y elevación tonal. https://developer.android.com/develop/ui/compose/designsystems/material3
4. Android Accessibility Help — Touch target size: referencia mínima táctil de 48 dp y recomendaciones para Compose. https://support.google.com/accessibility/android/answer/7101858
5. Android Developers — Handling user interactions: estados y feedback de interacción. https://developer.android.com/develop/ui/compose/touch-input/user-interactions/handling-interactions
6. Android Developers — Semantics: roles, estados y descripciones para accesibilidad y pruebas. https://developer.android.com/develop/ui/compose/accessibility/semantics
7. W3C — WCAG 2.2: no depender solo del color; contraste mínimo de texto 4.5:1 y contraste no textual 3:1 para componentes/gráficos relevantes. https://www.w3.org/TR/WCAG/
8. WAI — Non-text contrast: los indicadores de controles y estados importantes necesitan contraste perceptible. https://www.w3.org/WAI/WCAG22/Understanding/non-text-contrast
9. Apple Human Interface Guidelines — Icons: simplicidad, metáforas reconocibles y consistencia visual de pesos y formas. https://developer.apple.com/design/human-interface-guidelines/icons
10. Minnesota IT Services — Data Visualization Basics: usar etiquetas, formas y texto alternativo; no depender solo del color. https://mn.gov/mnit/about-mnit/accessibility/data-visualization/basics.jsp

## 11. Selector Películas / + / Series — exploración

El propietario propone una píldora con tres segmentos: Películas, un signo «+» en el centro y Series. El significado del segmento central no se considera aprobado todavía.

**Opción A — «+» significa combinar ambos tipos**
- Segmentos: Películas / + / Series.
- El + selecciona la vista combinada «Películas y Series».
- Su etiqueta accesible debe ser «Ambos tipos», aunque visualmente solo se vea el símbolo.
- Solo se muestra en superficies donde mezclar títulos es válido; no en Biblioteca ni Perfil mientras se mantengan separados.

**Opción B — texto explícito «Ambas»**
- Segmentos: Películas / Ambas / Series.
- Es la opción más clara sin explicación adicional, aunque ocupa más ancho.

**Opción C — dos segmentos y botón + separado**
- Películas / Series siguen siendo un selector exclusivo.
- Un botón + independiente abre una acción secundaria, por ejemplo «Ver ambos tipos».
- Requiere un toque adicional, pero distingue mejor selección de tipo y acción.

No asignar al + el significado de «Añadir a una lista» o «Añadir título»: no pertenece al selector de tipo. La decisión final debe evaluarse en pantallas reales y mantener el comportamiento separado de Biblioteca y Perfil.
