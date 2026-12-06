# Prisma — diseño de Personal y sus subsecciones

**Estado:** propuesta funcional y visual para revisión. La sección raíz Personal está confirmada; el detalle de sus subsecciones es una propuesta de diseño y todavía no está aprobado.  
**Dirección visual:** Cine nocturno editorial.  
**Plataforma:** Android nativo, Kotlin y Jetpack Compose.  
**Objetivo:** teléfonos y tablets Android.

Este documento desarrolla el área Personal sin alterar la navegación principal ya acordada.

## 1. Principio de organización

Personal debe ser el espacio privado donde el propietario consulta y organiza lo que ha visto, lo que quiere ver, sus listas y la evolución de sus gustos.

Cada subsección debe tener una responsabilidad clara:
- **Biblioteca:** qué películas y series has visto.
- **Calendario:** cuándo registraste cada visionado.
- **Listas:** qué quieres ver y cómo organizas títulos por colecciones personales.
- **Perfil:** resumen de tu actividad, tus valoraciones y el perfil de gustos que Espectro aprende.

Personal no es una cuenta de usuario, una red social ni una pantalla de configuración. No debe introducir perfiles públicos, seguidores, comentarios ni datos de otras personas. **Ajustes** sigue siendo una pantalla separada, accesible desde el icono de engranaje de la barra integrada de Inicio y Descubrir.

## 2. Navegación y visibilidad

### Entrada a Personal
Personal es uno de los tres destinos raíz de la píldora inferior: Personal, Inicio (solo icono de casa) y Descubrir. La píldora está visible en la página raíz Personal.

### Entrada a una subsección
Al pulsar Biblioteca, Calendario, Listas o Perfil:
- se abre una pantalla secundaria;
- la píldora de tres secciones desaparece por completo;
- aparece una barra superior propia, normalmente con flecha de regreso y título de la pantalla;
- Atrás (botón o gesto del sistema) regresa a la página raíz Personal y vuelve a mostrar la píldora.

Si se abre un título desde Biblioteca, Calendario o una Lista, la ficha se coloca encima de esa pantalla en la pila de navegación. Al regresar, debe mantenerse la subsección anterior, sus filtros, el elemento seleccionado y la posición de desplazamiento.

La navegación conserva el origen correcto: si se entra a una ficha desde Descubrir, Atrás vuelve a Descubrir; si se entra desde Biblioteca, vuelve a Biblioteca. No debe redirigir siempre a Personal.

## 3. Página raíz Personal

### Objetivo
Ser un punto de acceso rápido, no un segundo Feed ni un panel lleno de estadísticas.

### Composición propuesta para teléfono

```text
┌─────────────────────────────────────┐
│ Personal                            │
│                                     │
│ ┌────────────────┐ ┌──────────────┐ │
│ │   Biblioteca   │ │  Calendario  │ │
│ │  Tus títulos   │ │ Tus fechas   │ │
│ │    vistos      │ │ de visionado │ │
│ └────────────────┘ └──────────────┘ │
│                                     │
│ ┌────────────────┐ ┌──────────────┐ │
│ │     Listas     │ │    Perfil    │ │
│ │ Pendientes y   │ │ Tus gustos y │ │
│ │ colecciones    │ │  actividad   │ │
│ └────────────────┘ └──────────────┘ │
│                                     │
│             píldora                 │
└─────────────────────────────────────┘
```

- Cuatro accesos en tarjetas sobrias, dispuestas en dos columnas.
- Cada tarjeta incluye icono, nombre y una descripción corta.
- Se puede mostrar una cantidad real y útil (por ejemplo, títulos vistos o listas creadas) cuando exista información; no se deben inventar números ni mostrar contadores vacíos.
- La página no necesita un carrusel de recomendaciones: esa función corresponde a Inicio.
- La píldora sigue visible porque esta es la sección raíz Personal.

### Adaptación para tablet
Usar una cuadrícula con más aire y tarjetas de tamaño controlado. En ventanas muy anchas pueden distribuirse en una fila o en una retícula 2×2; no se deben estirar las tarjetas hasta ocupar anchuras excesivas. La píldora permanece abajo, igual que en las otras dos secciones raíz.

## 4. Biblioteca

### Responsabilidad
La Biblioteca representa el conjunto de películas y series que el propietario ha registrado como vistas. Es una vista por título, no una repetición del diario de visionados.

Una película o serie aparece una sola vez en la cuadrícula principal aunque se haya visto varias veces. Su ficha y su historial muestran todos los visionados asociados. La tarjeta puede indicar la fecha del último visionado y la valoración personal si existe.

### Composición propuesta
- Barra superior con Atrás y título «Biblioteca».
- Controles de filtro: Todo, Películas y Series.
- Búsqueda y opciones de ordenar en un área compacta, sin convertir la pantalla en otra copia del buscador global.
- Cuadrícula adaptable de pósteres.
- Información auxiliar bajo cada póster: título, año y fecha del último visionado; la valoración personal puede aparecer como dato secundario.
- Acceso a la ficha al tocar el título o póster.

### Orden inicial recomendado
«Vistos recientemente» primero, usando la fecha del último WatchEvent. Otras ordenaciones posibles: título, año de estreno y valoración personal. Las opciones finales se definirán durante el diseño detallado.

### Filtros candidatos
- Tipo: películas o series.
- Periodo de visionado.
- Con o sin clasificación personal.
- Género.
- Ordenación.

Los filtros avanzados no deben saturar la pantalla; se pueden agrupar en una hoja de filtros.

### Distinción importante
- **Biblioteca:** una entrada por título visto.
- **Visionados/Historial:** uno o varios registros por cada ocasión en que se vio ese título.

No se debe guardar únicamente una fecha de último visionado y perder las anteriores.

## 5. Calendario

### Interpretación recomendada para la primera versión
El Calendario de Personal será, inicialmente, un **calendario personal de visionados registrados**, no un calendario público de estrenos. Esta decisión conecta directamente con los eventos de visionado que ya contempla la ficha audiovisual y evita mezclar actividad personal con fechas de lanzamiento del catálogo.

Un calendario de estrenos o emisiones, si alguna vez se desea, sería una vista diferente y una decisión posterior.

### Composición propuesta para teléfono
- Barra superior con Atrás, «Calendario» y control de mes/año.
- Cuadrícula mensual.
- Los días con visionados muestran una señal discreta, un contador o miniaturas muy pequeñas cuando exista espacio.
- Al seleccionar un día, debajo del calendario aparece la lista de visionados de esa fecha.
- Cada elemento de la lista muestra póster, título, tipo de contenido y clasificación personal si existe.
- Si hay varios visionados en un día, se listan individualmente y se conserva su orden.
- Si se registra solamente fecha, no se muestra una hora inventada.
- Un día vacío muestra un estado neutro, por ejemplo «No registraste visionados este día».

El calendario debe permitir ir a mes anterior/siguiente y volver al mes actual. Al abrir una ficha y regresar, se mantiene el mes y el día seleccionados.

### Adaptación para tablet
En ventanas expandidas:
- panel principal con el calendario mensual;
- panel secundario con los visionados del día seleccionado.

En ventanas compactas o medianas se conserva una sola columna, alternando el mes y el detalle del día según el espacio. El patrón de lista-detalle está recomendado por Android para colecciones con elementos seleccionables; su distribución se adapta al ancho de la ventana.

### Semántica de fecha
Como el requisito actual registra una **fecha** y no una hora exacta, la base de datos debe preservar la fecha local elegida como fecha de calendario. No convertirla de forma inadvertida en otra fecha al cambiar de zona horaria. Si en el futuro se necesita hora de visionado, debe añadirse como dato opcional separado.

## 6. Listas

### Responsabilidad
Listas organiza los títulos pendientes y las listas personales creadas por el propietario.

### Estructura propuesta
La primera entrada será la lista especial **Pendientes**. Debajo aparecen las listas personales en el orden elegido por el propietario.

La lista Pendientes no es una lista personalizada común:
- recibe títulos desde el botón «Pendientes» de la ficha y desde acciones equivalentes;
- se puede consultar como una lista normal;
- tiene su propio contador;
- no debe confundirse con los títulos ya vistos que aparecen en Biblioteca.

### Listas personalizadas
Propuesta de funciones:
- crear una lista con nombre y descripción opcional;
- cambiar nombre y descripción;
- agregar un título desde su ficha mediante «Listas» en el menú de tres puntos;
- quitar un título de una lista sin borrar el título de la Biblioteca ni su historial;
- reordenar elementos manualmente;
- eliminar una lista con confirmación, sin borrar sus títulos ni los visionados;
- admitir películas y series en una lista, salvo que el propietario más adelante prefiera restringirlo.

### Presentación
Pantalla de Listas: tarjetas o filas compactas con collage de pósteres, nombre y número de elementos. La lista Pendientes debe distinguirse de las listas creadas, pero conservar la misma identidad visual.

Detalle de una lista: nombre, descripción si existe, cantidad de títulos, controles de orden y cuadrícula de carátulas. Al seleccionar un título se abre su ficha.

### Decisión pendiente
En la ficha ya se definió que, después de registrar un título como visto, desaparece el botón «Pendientes». Recomiendo retirar ese título de la lista Pendientes en el mismo momento y conservarlo en Biblioteca, pero la retirada automática debe confirmarse expresamente antes de implementarla. No asumir que eliminar el botón equivale automáticamente a borrar el elemento de la lista.

## 7. Perfil

### Propósito
Perfil será el **perfil audiovisual privado del propietario**, no un perfil social ni una cuenta.

Debe presentar una visión comprensible de la actividad y los gustos personales, utilizando datos que Prisma realmente tenga almacenados.

### Bloques propuestos

**Resumen personal**
- Películas vistas.
- Series registradas.
- Total de visionados.
- Clasificaciones personales emitidas.

Los contadores deben tener definiciones inequívocas; el total de visionados no equivale al número de títulos diferentes de la Biblioteca.

**Tus valoraciones**
- Distribución de notas personales de 1 a 10.
- Promedio personal, si hay suficientes valoraciones.
- Títulos con las notas más altas.
- No mezclar notas personales con puntuaciones externas de TMDB.

**Tus gustos**
- Géneros más presentes entre las valoraciones y visionados.
- Directores, actores u otros profesionales recurrentes, solo cuando los datos disponibles permitan calcularlo.
- Tendencias temporales, sin afirmar que el propietario prefiere algo por una sola interacción.

**Espectro**
- Resumen de afinidades aprendidas.
- Características y temas recurrentes que respaldan las recomendaciones.
- La predicción de futuras notas debe identificarse como estimación y no como calificación real.
- No mostrar una precisión o porcentaje de confianza inventado. Si el modelo todavía no tiene suficientes señales, mostrar un estado de aprendizaje inicial o no presentar una predicción.

El perfil debe poder consultarse sin completar formularios ni realizar actividades de entrenamiento.

## 8. Reglas compartidas de interacción

- Todas las subsecciones tienen una cabecera secundaria con Atrás y el nombre del destino.
- La píldora principal nunca aparece dentro de Biblioteca, Calendario, Listas, Perfil ni fichas secundarias.
- El Atrás del sistema y el gesto Atrás deben respetar la pila real de navegación.
- Los filtros, el mes seleccionado, la posición de la cuadrícula y la lista abierta se conservan cuando el usuario entra a una ficha y regresa.
- Las acciones destructivas (eliminar lista, borrar un visionado) solicitan confirmación y explican qué dato se eliminará.
- Quitar un elemento de una lista no borra su ficha de catálogo, Biblioteca, clasificación ni historial.
- Los controles táctiles deben tener objetivos cómodos y etiquetas accesibles. Las carátulas sin texto visible necesitan descripciones para lectores de pantalla.
- Las pantallas deben seguir funcionando sin conexión cuando los datos están guardados localmente.

## 9. Adaptación a teléfono y tablet

| Pantalla | Teléfono | Tablet |
|---|---|---|
| Personal | Cuatro tarjetas en 2×2 | Retícula más amplia, con anchura limitada |
| Biblioteca | Cuadrícula de pósteres con filtros compactos | Más columnas; controles de filtros con mayor espacio |
| Calendario | Mes y agenda seleccionada apilados | Mes y visionados del día en dos paneles |
| Listas | Listado de listas y detalle a pantalla completa | Lista de listas y contenido seleccionado en paneles cuando convenga |
| Perfil | Bloques en una columna | Resumen y gustos en dos columnas |

La adaptación depende del ancho y alto reales de la ventana, no solo del nombre del dispositivo. Si el usuario redimensiona la app, gira la tablet o usa pantalla dividida, se conserva el estado de navegación, los filtros y el desplazamiento. Android recomienda diseños adaptables y ofrece patrones como lista-detalle para ventanas amplias.

Para pantallas con pósteres o imágenes grandes (por ejemplo una ficha audiovisual) no se debe forzar automáticamente un panel de lista-detalle solo por existir espacio. El detalle audiovisual puede necesitar todo el ancho disponible.

## 10. Modelo de información que respalda las pantallas

Entidades conceptuales:
- **MediaItem:** una película o serie del catálogo.
- **WatchEvent:** cada registro individual de visionado, con fecha local y referencia al título. Un título puede tener múltiples WatchEvent.
- **Rating:** clasificación personal del título, independiente de la puntuación externa.
- **PendingItem:** pertenencia a la lista especial Pendientes.
- **UserList:** una lista creada por el propietario.
- **UserListItem:** relación de un título con una lista y su posición manual.
- **TasteProfile:** preferencias inferidas por Espectro; debe poder reconstruirse o actualizarse a partir de señales y clasificaciones.

La Biblioteca se calcula como el conjunto distinto de títulos que tienen al menos un registro de visionado. El Calendario agrupa WatchEvent por fecha. El Perfil agrega datos de Biblioteca, WatchEvent, Rating y TasteProfile. Las listas no duplican ni poseen los datos del catálogo.

No se debe modelar el historial con un simple campo `lastWatchedAt`: ese valor puede derivarse del último WatchEvent, pero no reemplaza los eventos anteriores.

## 11. Referencias de investigación

### Patrones de producto
- Letterboxd — diferencia entre marcar como visto y registrar un visionado, 30 de septiembre de 2026: https://support.letterboxd.com/hc/en-us/articles/15178778774543-What's-the-difference-between-marking-a-film-watched-and-logging-it
- Letterboxd — diferencia entre listas y Watchlist, 30 de septiembre de 2026: https://support.letterboxd.com/hc/en-us/articles/15179261056143-What's-the-difference-between-my-lists-and-my-watchlist
- Trakt — actualización de producto de noviembre de 2026 (calendario, historial, listas y recomendaciones): https://roadmap.trakt.tv/changelog/rocket-trakt-product-update-november-2026
- Trakt — tutorial de Watchlist e historial, marzo de 2026: https://forums.trakt.tv/t/what-is-the-watchlist-what-kind-of-items-should-i-add-to-it/104850

### Android
- Android — patrones de lista-detalle adaptables: https://developer.android.com/develop/adaptive-apps/guides/list-detail
- Android — calidad de aplicaciones adaptables: https://developer.android.com/docs/quality-guidelines/adaptive-app-quality
- Jetpack Compose — selectores de fecha: https://developer.android.com/develop/ui/compose/components/datepickers

## 12. Decisiones que requieren aprobación posterior

La estructura Personal como sección raíz y los nombres de Biblioteca, Calendario, Listas y Perfil se mantienen según lo acordado. Antes de implementar cada pantalla se deben revisar y aprobar estos puntos:
1. Página Personal como retícula 2×2 de accesos.
2. Biblioteca como cuadrícula de títulos vistos y sus controles de filtro/orden.
3. Calendario dedicado a visionados personales, sin mezclar estrenos.
4. Listas con Pendientes especial y listas personalizadas debajo.
5. Perfil como resumen audiovisual privado y vista de Espectro.
6. Retirada automática del título de Pendientes cuando se registra como visto.
