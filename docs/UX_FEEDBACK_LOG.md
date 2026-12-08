# Prisma — registro de feedback UX

Este documento registra observaciones del propietario obtenidas al probar builds reales en su teléfono y su resolución. El feedback no se considera aprobado ni cerrado solo porque se haya cambiado el código: el cierre visual requiere la siguiente prueba del propietario.

## 7 de diciembre de 2026 — primera revisión del prototipo 0.1.0

| ID | Observación | Acción tomada | Estado |
|---|---|---|---|
| UX-001 | La barra de búsqueda ocupa demasiado ancho. | Se redujo a 88% del ancho disponible, centrada y con máximo propuesto de 360 dp, igual en Inicio y Descubrir. | Código corregido; pendiente evaluación visual en teléfono. |
| UX-002 | Espectro aparece como etiqueta/función de interfaz, aunque es el algoritmo. | Se retiró el nombre, la etiqueta y la explicación de las pantallas; se verificó que ninguna fuente Kotlin de UI contiene la palabra. | Código corregido; pendiente evaluación visual en teléfono. |
| UX-003 | En Inicio se repite título sobre la carátula, debajo y además se muestra fecha. | Pósteres de Inicio sin texto superpuesto ni debajo; carátulas limpias por defecto. El hero también queda sin título ni metadatos. | Código corregido; pendiente evaluación visual. |
| UX-004 | Iconografía y paleta no comparten todavía un sistema lógico. | Investigación y propuesta de tokens, familia de iconos, semántica, contraste y estados en VISUAL_DESIGN_SYSTEM.md. | Propuesta pendiente de revisión. |
| UX-005 | Calendario necesita rediseño funcional y visual. | Diagnóstico del calendario ficticio y nueva arquitectura Mes/Agenda con Visionados, Estrenos y Planes en CALENDAR_PROFILE_REDESIGN.md; se quitó el contenido inventado y se conectó la vista vacía Mes/Agenda. | Esqueleto implementado; faltan eventos reales y filtros; requiere revisión visual. |
| UX-006 | Perfil necesita rediseño funcional y visual. | Se retiró el bloque de conocimiento interno y los logros ficticios; el esqueleto presenta recorrido, tendencias, exploración y logros. | Estructura inicial en rama; falta cobertura real por dimensiones y datos persistentes. |
| UX-007 | Al mantener pulsados controles aparece un contorno rectangular sobre píldoras y controles redondeados. | Se aplicó clipping en navegación raíz, subsecciones, selector de tipo, carátulas, accesos de créditos, opciones de visionado y títulos de sección; flechas del Calendario usan IconButton. | Corrección ampliada; requiere prueba táctil en teléfono. |
| UX-008 | En «También podría gustarte» se repite el título dentro y fuera del póster. | Póster limpio sin título dentro ni debajo; el comportamiento se aplica también por defecto a otros usos de PosterArtwork. | Código corregido; pendiente evaluación visual. |
| UX-009 | El nombre de cada actor aparece fuera de la fotografía. | Nombre y rol se integran en la parte inferior de la imagen con degradado de contraste. La imagen sigue siendo un placeholder de iniciales hasta integrar TMDB. | Posición del texto corregida; falta foto real y evaluación visual. |

| UX-010 | Se descartó el concepto de Películas / + / Series. | El selector definitivo tiene únicamente dos segmentos: Películas y Series, sin opción combinada ni botón +. | Decisión confirmada; implementación visual en este ciclo. |
| UX-011 | El Calendario ocupa demasiada altura. | Se cambió a franja semanal compacta y agenda; el mes completo se abre en hoja modal. | Implementado en rama; pendiente validación visual. |
| UX-012 | Añadir a una lista no debe crear un visionado. | La ruta de lista permanece separada de watchedIds; el PRD y el modelo de datos ahora prohíben que PersonalListItem cree/modifique WatchEvent, Pendientes o ratings. | Regla documentada; asegurarla también en Room y pruebas de repositorio. |
| UX-013 | Clasificar obliga a desplazar horizontalmente para ver las diez estrellas. | Se reemplazaron diez botones que ocupaban 480 dp por una escala única de diez posiciones, todas visibles y con número centrado encima. | Implementado en rama; pendiente prueba de interacción. |
| UX-014 | Biblioteca repite título y estado debajo de la portada. | Cuadrícula ahora contiene solo carátulas; se añade alternativa de lista compacta con miniatura y título lateral, sin estado debajo. | Implementado en rama; pendiente revisión del diseño de lista. |
| UX-015 | La barra de búsqueda es demasiado alta, no demasiado estrecha. | Se restauró el ancho completo y se redujo la altura a 48 dp en Inicio y Descubrir. | Implementado en rama; pendiente evaluación visual. |
| UX-016 | Cambiar Películas/Series en una sección altera otras secciones. | Se separaron los estados de tipo de Inicio, Descubrir, Biblioteca, Calendario y Perfil; sus filtros de género también son independientes en Inicio y Descubrir. | Implementado en prototipo; requiere prueba de regresión. |
| UX-017 | El selector de tipo debe ser una píldora flotante inferior y desaparecer/reaparecer según el desplazamiento. | Se retiró de la parte superior del contenido y se colocó en el borde inferior de Biblioteca, Calendario y Perfil; se anima al ocultar en desplazamiento hacia abajo y mostrar al subir. | Implementado en prototipo; requiere prueba de gesto. |
| UX-018 | La búsqueda necesita un modo activo con orientación, historial y resultados descriptivos. | Se añadió modo expandido, X de cierre, búsquedas recientes con borrado individual/total y filas con carátula, tipo, año, título y sinopsis breve. | Implementado en prototipo; historial temporal en memoria. |
| UX-019 | La búsqueda y las píldoras flotantes no deben ocupar espacio fijo durante el desplazamiento. | Se conectó la visibilidad a los eventos de desplazamiento y se añadieron márgenes inferiores al contenido de Biblioteca y Perfil. | Implementado en prototipo; requiere validación en teléfono. |
| UX-020 | La X debía sustituir la lupa a la izquierda; el mensaje de búsqueda debía centrarse y ocultarse cuando hay recientes. | Se movió el control de búsqueda a la izquierda, se centró la invitación y se muestra solo cuando no existe historial reciente. Los detalles quedan a la izquierda de la carátula en cada resultado. | Implementado en prototipo; requiere prueba visual. |
| UX-021 | Visionados no debe ser un simple aviso; debe mostrar y administrar cada repetición. | Se añadió hoja de historial con todos los eventos, fecha, nota opcional, edición/eliminación de nota y eliminación individual de evento. | Implementado con datos de sesión; pendiente persistencia Room. |
| UX-022 | Al abrir fichas desde otras fichas, Atrás saltaba al origen. | Se añadió pila de IDs de ficha para recuperar la ficha anterior antes de volver a Inicio, Descubrir o Biblioteca. | Implementado en prototipo; requiere prueba con varias fichas. |
| UX-023 | Las cuatro acciones de ficha aparecían alineadas a la izquierda. | Se centra el grupo cuando cabe y se mantiene la fila desplazable cuando no cabe. | Implementado en prototipo; requiere comprobación en el ancho del teléfono. |
| UX-024 | No se podían quitar visionados, Pendientes ni clasificaciones. | Se añadieron eliminación individual de WatchEvent con confirmación, alternancia Pendientes/En Pendientes, eliminación de nota de evento y eliminación de nota global. | Implementado en sesión; pendiente persistencia Room. |
| UX-025 | Los textos de acciones de Biblioteca se veían pequeños y la fecha del último visionado no estaba centrada. | Los estados/acciones pasan a mayúsculas y el último visionado queda centrado y pequeño bajo «AGREGAR VISIONADO (N)». | Implementado en prototipo; requiere validación visual. |


## Regla de seguimiento

1. Cada feedback confirmado se registra en el PRD y se enlaza aquí.
2. Corregir primero lo inequívoco.
3. Cuando se requiere rediseño, investigar y presentar una propuesta visual coherente antes de programar a ciegas.
4. No dar una corrección por cerrada hasta que el propietario pruebe la nueva APK en el teléfono.
5. La prueba manual se limita a la pantalla afectada y a una regresión razonable; no se repite toda la aplicación por cada ajuste menor.

- **UX-029 — La invitación de búsqueda debía desaparecer cuando había recientes:** ahora solo se muestra si el historial está vacío; con recientes, la lista aparece desde el principio.
- **UX-030 — La vista de Biblioteca se reiniciaba al navegar:** Cuadrícula/Lista pasa a estado de nivel de aplicación con restauración saveable; se mantiene al abrir fichas y al salir/regresar a Biblioteca.
- **UX-031 — Las listas se podían crear y seleccionar desde una ficha, pero no abrir:** cada tarjeta es clicable y abre un detalle con sus títulos, contador y estado vacío; Atrás desde una ficha vuelve a la lista.
- **UX-032 — Se mostraban carátulas ficticias en una instalación nueva:** el catálogo inicial ahora está vacío. El catálogo de demostración solo puede cargarse en el entorno de pruebas.
- **UX-033 — El modo de pruebas mezclaba catálogo y actividad de demostración:** se reorganiza como sandbox de activación explícita; carga por separado catálogo, fichas adicionales y actividad personal; se puede ocultar o restablecer.

- **UX-034 — El modo de pruebas podía compartir estados con el espacio normal:** se separan también búsquedas recientes, Vistas, Pendientes, WatchEvents, ratings y listas. Desactivarlo oculta el sandbox; restablecerlo no borra datos normales.
- **UX-035 — La Biblioteca vacía indicaba añadir desde fichas aunque todavía no existe catálogo:** el texto ahora explica que podrá hacerse cuando el catálogo esté conectado.
