# Prisma — diseño de Personal y sus subsecciones

**Estado:** propuesta funcional para revisión, corregida según las decisiones más recientes del propietario.  
**Dirección visual:** Cine nocturno editorial.  
**Plataforma:** Android nativo, exclusivamente para teléfonos.  
**Tecnologías:** Kotlin y Jetpack Compose.

Este documento define el área Personal sin alterar la navegación principal de tres destinos ya aprobada.

## 1. Propósito de Personal

Personal es el centro privado para consultar lo que el propietario ha visto, lo que tiene pendiente, sus listas propias, su actividad temporal y su perfil audiovisual.

Tiene cuatro subsecciones:
1. Biblioteca.
2. Calendario.
3. Listas.
4. Perfil.

No son destinos de la píldora principal. Al entrar en cualquiera de ellas, la píldora desaparece. El botón o gesto Atrás regresa a la raíz Personal y vuelve a mostrarla.

## 2. Página raíz Personal

La página raíz debe ser un centro de acceso, no un segundo Feed ni un panel de estadísticas.

### Composición propuesta
- Título «Personal».
- Cuatro accesos visuales en una cuadrícula 2×2: Biblioteca, Calendario, Listas y Perfil.
- Cada acceso muestra un icono, su nombre y una descripción breve.
- Se pueden mostrar contadores reales (por ejemplo, películas vistas o listas creadas) cuando aporten valor. No mostrar ceros decorativos ni números inventados.
- La píldora principal permanece visible en la parte inferior porque Personal es un destino raíz.

```text
┌─────────────────────────────────────┐
│ Personal                            │
│                                     │
│ ┌────────────────┐ ┌──────────────┐ │
│ │   Biblioteca   │ │  Calendario  │ │
│ │ Vistas y       │ │ Visionados y │ │
│ │ pendientes     │ │ próximos     │ │
│ └────────────────┘ └──────────────┘ │
│                                     │
│ ┌────────────────┐ ┌──────────────┐ │
│ │     Listas     │ │    Perfil    │ │
│ │ Tus listas     │ │ Logros y     │ │
│ │ personalizadas │ │ Espectro     │ │
│ └────────────────┘ └──────────────┘ │
│                                     │
│             píldora                 │
└─────────────────────────────────────┘
```

## 3. Biblioteca

### Responsabilidad
Biblioteca contiene los títulos que el propietario ha marcado como **Vistos** o **Pendientes**. Pendientes no es una lista personalizada ni una subsección separada: es un estado de la biblioteca.

### Organización propuesta
Biblioteca mantiene dos tipos de contenido separados:
1. Selector superior: **Películas** / **Series**.
2. Dentro del tipo elegido: **Todo** / **Vistas** / **Pendientes**.

«Todo» muestra Vistas y Pendientes del tipo seleccionado, nunca mezcla películas y series. Los filtros y la ordenación se adaptan al tipo de contenido. La selección de tipo, estado, filtros y desplazamiento se conserva al abrir una ficha y regresar.

La propuesta ampliada conecta el primer selector con el estado persistente global `activeMediaType`: cambiar el tipo en Biblioteca también cambia el tipo activo al volver a Inicio, Descubrir, Listas o Perfil. Esta decisión aún requiere aprobación; no crear estados duplicados que se contradigan. El estado Todo/Vistas/Pendientes sí pertenece exclusivamente a Biblioteca y puede conservarse por tipo.

- Los títulos se presentan en una cuadrícula de pósteres adaptada a teléfonos.
- Debajo del póster se puede mostrar título y año; en Vistas también la fecha del último visionado y la nota personal, si existen.
- Películas y Series no se combinan en la misma cuadrícula por defecto.

### Estado de biblioteca y visionados
Un título se cuenta una sola vez en la Biblioteca, aunque se haya visto varias veces. Cada visionado se guarda como un evento separado. Por tanto:
- Biblioteca = títulos únicos.
- Historial = eventos de visionado.
- Repetir una película añade otro evento, no otra entrada de título.

**Transición propuesta:** al registrar un título pendiente como visto, deja de pertenecer al estado Pendientes y pasa a Vistas. El botón «Pendientes» desaparece de la ficha, conforme al comportamiento ya definido. Volver a ver una película añade un nuevo evento a su historial.

Los títulos pueden pertenecer simultáneamente a una o varias Listas personalizadas sin que eso altere su estado de Biblioteca.

## 4. Calendario

Calendario combinará tres tipos de acontecimiento:
- **Visionados:** días en los que se registraron películas o series vistas.
- **Estrenos:** fechas futuras de películas que están en Pendientes y todavía no se han estrenado en la región de referencia.
- **Planes de visionado:** fechas elegidas por el propietario para organizar películas o series, por ejemplo como parte de una saga.

Las películas y series se mantienen diferenciadas mediante el selector de tipo de contenido. Los próximos estrenos externos se limitan inicialmente a películas que estén en Pendientes y aún no se hayan estrenado. Los planes pueden organizar películas o series y una saga puede tener un orden de estreno, cronológico verificado, recomendado o personalizado.

El diseño detallado de fechas regionales, agenda, actualización y recordatorios se encuentra en `CALENDAR_PROFILE_DESIGN.md`; la planificación de sagas y secuencias en `FRANCHISE_WATCH_PLANS.md`. El filtro de tipo de contenido y el de tipo de acontecimiento son independientes; el Calendario puede ofrecer «Todo» como selección local explícita sin cambiar la preferencia global.

## 5. Listas

Listas contiene exclusivamente las listas personalizadas creadas por el propietario. No incluye una lista especial Pendientes.

Funciones propuestas:
- Crear una lista con nombre y descripción opcional.
- Cambiar nombre y descripción.
- Añadir títulos desde el menú «Listas» de la ficha audiovisual.
- Retirar títulos de una lista sin alterar Biblioteca, clasificación ni historial.
- Reordenar manualmente los elementos.
- Eliminar una lista con confirmación, sin borrar los títulos ni sus datos personales.
- Una lista puede guardar títulos de ambos tipos, pero su consulta utiliza el selector Películas/Series para no mezclar sus pósteres en una cuadrícula por defecto.

Una pantalla puede mostrar cada lista con nombre, cantidad de títulos y un pequeño collage de pósteres. Al abrirla, muestra su contenido en una cuadrícula.

## 6. Perfil

Perfil será un perfil audiovisual privado que reúne:
- Logros personales.
- Resumen sencillo de actividad.
- Tiempo dedicado a ver películas, calculado a partir de visionados registrados y duraciones conocidas.
- Lo que Espectro ha aprendido sobre los gustos del propietario, expresado en frases claras y comprensibles.

No es un perfil social, no tiene seguidores, publicaciones, clasificaciones públicas ni comparaciones con otros usuarios. Perfil incorpora el indicador «Conocimiento de Espectro» y sugerencias de áreas por explorar, tal como se desarrolla en `MEDIA_TYPE_AND_SPECTRE_PROFILE.md`. La jerarquía visual, las métricas y las reglas de presentación se amplían en `FILTERS_LIBRARY_PROFILE_DESIGN.md`; las señales y el método de evaluación del algoritmo se desarrollan en `SPECTRE_V1_DESIGN.md`. Los logros, métricas y tiempo de visionado se detallan en `CALENDAR_PROFILE_DESIGN.md`.

## 7. Navegación y comportamiento compartidos

- Cada subsección muestra una cabecera secundaria con Atrás y el título de la pantalla.
- La píldora principal no se muestra en Biblioteca, Calendario, Listas, Perfil ni fichas secundarias.
- Atrás y el gesto del sistema respetan la pila real de navegación.
- Abrir una ficha desde Biblioteca, Calendario o una Lista y regresar debe conservar filtros, selección y posición de desplazamiento.
- Quitar un título de una Lista personalizada no borra su ficha de catálogo ni altera Biblioteca o historial.
- Eliminar un registro de visionado requiere confirmación y actualiza los logros y las métricas que dependan de él.
- Las pantallas muestran información local disponible aun sin conexión.

## 8. Alcance de dispositivos y adaptación

Prisma se diseñará y desarrollará exclusivamente para **teléfonos Android**. Las tablets quedan fuera del alcance.

Aun dentro de los teléfonos hay variaciones de ancho, alto, orientación, barras del sistema y tamaño de fuente. La interfaz debe responder al espacio real de la ventana sin convertirse en un diseño para tablet:
- En teléfonos compactos, Biblioteca usa menos columnas y mantiene pósteres legibles.
- En teléfonos grandes, la cuadrícula puede mostrar más pósteres por fila.
- En horizontal, las pantallas deben reorganizar sus controles sin comprimir textos ni tapar acciones.
- La página raíz Personal conserva sus cuatro accesos y puede adaptar sus proporciones.
- El Calendario puede reducir el tamaño visual de la cuadrícula mensual y priorizar la agenda cuando la altura sea limitada.

No se crearán layouts, navegación lateral ni modos de dos paneles destinados a tablets como parte de la plataforma acordada.

## 9. Modelo conceptual

- `MediaItem`: identidad del título (película o serie).
- `PendingEntry`: estado Pendiente de un título; no es una lista del usuario.
- `WatchEvent`: cada visionado individual, vinculado al título y a una fecha de calendario local.
- `Rating`: clasificación personal independiente de la puntuación TMDB.
- `PersonalList` y `PersonalListItem`: listas creadas por el propietario, independientes de Pendientes/Vistas.
- `MovieReleaseDate`: fecha de lanzamiento, región y tipo obtenidos desde TMDB.
- `AchievementProgress`: progreso derivado de la actividad local.
- `TasteInsight`: resumen o inferencia comprensible derivada de señales y valoraciones de Espectro.

Las entidades, claves, relaciones e invariantes se desarrollan en `DATA_MODEL_PROPOSAL.md`; este mapa conceptual no constituye todavía el esquema Room definitivo.

La Biblioteca combina títulos con un `PendingEntry` y títulos con al menos un `WatchEvent`. Un título visto se cuenta una vez en la Biblioteca; sus diferentes visionados permanecen separados para historial, Calendario, tiempo y logros.

La página Perfil mostrará insights separados para películas y series y distinguirá datos observados de patrones e inferencias. El indicador no será una evaluación del usuario ni exigirá tareas de entrenamiento.

## 10. Decisiones que siguen abiertas

1. Aprobar el diseño visual de la página raíz Personal.
2. Aprobar selector Películas/Series y estados Todo/Vistas/Pendientes en Biblioteca.
3. Confirmar la transición de Pendientes a Vistas al marcar un título como visto.
4. Aprobar la combinación de visionados, estrenos y planes de visionado en Calendario.
5. Aprobar las reglas para cronologías verificadas y órdenes personalizados de sagas.
6. Aprobar los tipos de estreno y la región de referencia del Calendario.
7. Aprobar el indicador de Conocimiento de Espectro y sus dimensiones.
8. Aprobar el conjunto inicial de logros y el cálculo de tiempo de películas.
9. Decidir posteriormente el seguimiento de episodios para calcular horas y logros de series.
