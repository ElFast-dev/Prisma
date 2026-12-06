# Exploración de rediseño UI/UX

> Estado: propuesta de exploración para revisión. Ninguna de estas composiciones se considera aprobada ni implementada.

## Objetivo

Replantear la experiencia visual de Prisma para que se perciba como una cinemateca personal contemporánea, no como un panel genérico de tarjetas. La interfaz debe priorizar el descubrimiento visual de obras, mantener la gestión de biblioteca clara y hacer que Espectro sea comprensible y corregible por el usuario.

La dirección global aprobada continúa siendo **Cine nocturno editorial**, con base oscura y acento azul. Lo que se revisa aquí es la composición y jerarquía de cada pantalla, no el nombre ni el concepto de marca.

## Decisiones de producto que la interfaz debe respetar

- Prisma es una aplicación nativa Android para teléfonos, desarrollada con Kotlin y Jetpack Compose.
- Navegación raíz: **Personal**, **Inicio** y **Descubrir**. La píldora flotante aparece solo en estas tres raíces; desaparece en subsecciones y fichas, y vuelve al regresar.
- Películas y series son tipos de contenido distintos. Biblioteca permite cambiar entre ambos; el filtro de tipo también existe en Descubrir y en el contexto general, sin ocupar el feed con dos botones grandes.
- Descubrir muestra una cuadrícula de pósteres sin título, descripción ni metadatos debajo de cada póster.
- Biblioteca separa **Vistas** y **Pendientes** para películas y series. Pendientes no es una lista personalizada.
- Listas contiene solamente listas personales creadas por el usuario.
- Un título aparece una sola vez en Biblioteca. Cada visionado se registra como un evento propio en el historial y el calendario.
- Perfiles de gusto de películas y series se mantienen separados.
- Espectro aprende de señales pasivas; no exige cuestionarios ni valoraciones para funcionar.
- No se debe tratar la ausencia de visionados de un género, país, idioma o década como rechazo.

## Principios UX rectores

### 1. Arte primero, interfaz después

En Inicio y Descubrir, el póster o fotograma es el elemento visual dominante. La tipografía y las superficies deben apoyar la lectura de la obra y no competir con ella. Las cuadrículas deben usar una proporción consistente para póster vertical y una política de recorte documentada.

### 2. Jerarquía editorial, no una sucesión de tarjetas iguales

Usar una recomendación principal con contexto, seguida de módulos de menor jerarquía. No convertir cada bloque en una tarjeta contenedora. La cuadrícula modular se reserva para colecciones visuales homogéneas; los bloques editoriales usan una jerarquía distinta.

### 3. Controles frecuentes visibles; controles avanzados bajo demanda

En filtros, mostrar primero el tipo de contenido y los géneros. Agrupar año/década, región, idioma, duración y otros criterios secundarios en secciones expandibles. Mantener el estado de los filtros al entrar y salir, mostrar los filtros activos y ofrecer una acción clara para aplicarlos o restablecerlos.

### 4. Espectro explicable, ajustable y prudente

Toda recomendación importante debería poder responder «¿Por qué aparece?». Mostrar señales comprensibles (por ejemplo, afinidad con cierto tipo de atmósfera o temas), el nivel de confianza y qué datos sustentan la inferencia. Permitir indicar que una inferencia no representa al usuario y ajustar la exploración. No mostrar porcentajes de “perfil completo” hasta que exista una métrica calibrada y validada.

### 5. Diferenciar hechos, cálculos e inferencias

En Perfil, distinguir visualmente:
- Datos observados: visionados, fechas y valoraciones registradas.
- Métricas calculadas: horas estimadas, distribución por décadas o países.
- Inferencias de Espectro: patrones y afinidades estimadas.
- Predicciones: calificación personal prevista, siempre con confianza y abstención cuando falten datos.

### 6. No confundir descubrimiento con catálogo personal

Descubrir prioriza explorar. Biblioteca prioriza localizar y administrar lo que pertenece al usuario. Perfil prioriza comprender el historial y el modelo de gusto. Inicio conecta las tres experiencias sin duplicar sus controles.

## Arquitectura propuesta por pantalla

### Inicio

- Cabecera editorial discreta.
- Una recomendación principal de Espectro con imagen panorámica, motivo breve y accesos a la ficha y a la explicación.
- Módulos secundarios de recomendaciones: familiaridad, exploración de algo nuevo y continuidad de pendientes/planes.
- Los módulos deben tener un propósito distinto y no repetir la misma fila de pósteres con títulos diferentes.
- La selección recomendada no debe presentarse como obligación ni sustituir el control de búsqueda.

### Descubrir

- Barra de una pieza con el placeholder **«Buscar...»** y los iconos de filtros y ajustes dentro del mismo contenedor.
- Tipo de contenido como filtro (Todo / Películas / Series), no como dos botones prominentes en el feed.
- Los filtros activos pueden resumirse como chips compactos debajo de la barra.
- Cuadrícula modular de pósteres; no añadir texto debajo.
- El número de columnas se calcula según el ancho disponible y la legibilidad mínima del póster, no se fija universalmente en tres.

### Filtros

- Vista de refinamiento clara, con jerarquía de arriba hacia abajo.
- Sección inicial: tipo de contenido.
- Sección de selección rápida: géneros.
- Criterios secundarios agrupados y plegables: fecha/año, país, idioma, duración y puntuación.
- Acciones persistentes al pie: aplicar y restablecer. Evitar mostrar todos los campos avanzados a la vez.
- Resumir el estado activo y conservarlo al volver al catálogo.

### Biblioteca

- Selector compacto de **Películas / Series**.
- Selector de estado **Vistas / Pendientes** claramente separado del selector de tipo.
- Resumen pequeño de colección con cifras reales calculadas, sin protagonismo excesivo.
- Ordenar y filtrar como acciones secundarias, sin desplazar el contenido.
- Pósteres con título y datos mínimos de apoyo donde ayuden a localizar y administrar obras. Mantener el mismo título una sola vez aunque existan varios visionados.
- Listas personales viven en su propio espacio y no se mezclan con Pendientes.

### Perfil

- Selector separado de perfiles de Películas y Series.
- Un mapa visual del conocimiento de Espectro, con estados cualitativos y evidencia, en vez de un porcentaje decorativo.
- Dimensiones posibles: amplitud de géneros, profundidad de señales, diversidad temporal/geográfica/lingüística y evolución.
- Bloques separados: patrones observados, afinidades inferidas, zonas aún poco exploradas y estadísticas.
- «Aún no explorado» nunca debe equivaler a «no te gusta». La exploración debe presentarse como invitación, sin presión ni rachas punitivas.
- Logros privados y métricas personales, sin rankings sociales ni comparaciones.

## Sistema visual de trabajo

### Paleta de exploración

| Token | Valor | Uso |
|---|---|---|
| Fondo base | #10141B | Fondo de pantalla |
| Superficie | #1B222D | Controles y paneles |
| Superficie elevada | #252C37 | Contenido secundario y estados elevados |
| Texto principal | #F4F6FA | Lectura principal |
| Texto secundario | #B4BECC | Descripciones y metadatos |
| Acento azul | #82A8FF | Acción primaria, selección y foco |
| Borde | #354052 | Separación de superficies |

Estos colores son una base de exploración, no una declaración de tokens definitivos. El contraste debe verificarse en cada combinación real y estado interactivo.

### Espaciado y forma

- Usar una cuadrícula base de 4/8 dp y márgenes laterales compactos de referencia de 16 dp.
- No fijar la interfaz a una sola resolución; adaptar columnas, márgenes y proporciones al ancho y a la escala de fuente del teléfono.
- Mantener targets táctiles de al menos 48 dp para acciones interactivas.
- No usar el color como único indicador de estado: combinar tono con etiqueta, icono o forma.
- Respetar insets de sistema y gestos del sistema Android.

### Tipografía y densidad

- Usar tamaños escalables (sp) y comprobar la interfaz con fuentes ampliadas.
- Reservar los tamaños grandes para títulos y una recomendación principal.
- Los metadatos secundarios deben seguir siendo legibles; no reducir el texto para forzar más columnas.
- Limitar la densidad por pantalla: un objetivo principal, acciones secundarias agrupadas y navegación estable.

## Reglas específicas de Espectro en la interfaz

1. Cada explicación debe describir señales conocidas, no atribuir preferencias que el usuario no expresó.
2. Separar “observado” de “inferido” mediante etiquetas explícitas.
3. Exponer confianza cualitativa o cuantitativa solo cuando la calibración de la versión del modelo la respalde.
4. Ofrecer una vía visible para corregir una inferencia o indicar que una sugerencia no interesa.
5. Incluir descubrimiento fuera de los patrones habituales para evitar que el feed se vuelva repetitivo; explicar por qué se ofrece una opción inusual.
6. Si no hay evidencia suficiente, mostrar “todavía no hay suficientes señales” en lugar de inventar una puntuación.

## Validación UX pendiente

Antes de aprobar las pantallas, probar tareas reales con prototipos:
- Encontrar una película mediante búsqueda y mediante exploración.
- Filtrar explícitamente por Películas o Series.
- Añadir una obra a Pendientes y localizarla después.
- Registrar dos visionados del mismo título sin duplicar la obra en Biblioteca.
- Cambiar de Películas a Series en Biblioteca y Perfil.
- Entender por qué Espectro recomienda una obra y corregir una inferencia.
- Localizar una dimensión del perfil que aún no tenga suficiente evidencia.

Observar tasa de éxito, errores, tiempo hasta completar la tarea, comprensión de etiquetas, facilidad de corrección y percepción de control. No decidir solo por preferencia estética.

## Referencias de investigación

- Android Developers — [Layouts and navigation patterns](https://developer.android.com/design/ui/mobile/guides/layout-and-content/layout-and-nav-patterns): navegación primaria y secundaria.
- Android Developers — [Content composition and structure](https://developer.android.com/design/ui/mobile/guides/layout-and-content/content-structure): jerarquía editorial, cuadrículas y márgenes.
- Android Developers — [Grids and units](https://developer.android.com/design/ui/mobile/guides/layout-and-content/grids-and-units): dp/sp, cuadrículas de 4/8 y proporciones.
- Android Developers — [Adaptive navigation](https://developer.android.com/develop/adaptive-apps/guides/build-adaptive-navigation): navegación según tamaño de ventana.
- Android Accessibility — [Touch target size](https://support.google.com/accessibility/android/answer/7101858): targets táctiles de 48 dp.
- W3C — [WCAG 2.2: Contrast Minimum](https://www.w3.org/WAI/WCAG22/Understanding/contrast-minimum.html): contraste mínimo 4.5:1 para texto normal.
- Nielsen Norman Group — [Progressive Disclosure](https://www.nngroup.com/articles/progressive-disclosure/): mostrar primero opciones esenciales y dejar las avanzadas bajo demanda.
- Wu et al. (CHI 2026) — [Rethinking User Empowerment in AI Recommender System](https://doi.org/10.1145/3772318.3791914): interfaces transparentes y controles accionables para dar agencia a las personas.
- IEEE (2025) — [Understanding Explainability in Recommender Systems—User Insights and Perspectives](https://doi.org/10.1109/ETHICS65148.2025.11098238): explicaciones comprensibles, corrección de perfiles y control del nivel de detalle.
- De Gruyter — [Explanations and user control in recommender systems](https://doi.org/10.1515/9783110988567-006): mecanismos de explicación y control como parte de sistemas recomendadores centrados en las personas.

## Estado de esta exploración

Las nuevas composiciones visuales presentadas en la conversación son **bocetos de dirección**, no pantallas aprobadas. Las imágenes de películas usadas en los bocetos son referencias visuales y no representan todavía la integración real con TMDB. No implementar una interfaz definitiva hasta recibir revisión y aprobación del propietario del proyecto.
