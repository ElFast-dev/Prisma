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

## Regla de seguimiento

1. Cada feedback confirmado se registra en el PRD y se enlaza aquí.
2. Corregir primero lo inequívoco.
3. Cuando se requiere rediseño, investigar y presentar una propuesta visual coherente antes de programar a ciegas.
4. No dar una corrección por cerrada hasta que el propietario pruebe la nueva APK en el teléfono.
5. La prueba manual se limita a la pantalla afectada y a una regresión razonable; no se repite toda la aplicación por cada ajuste menor.
