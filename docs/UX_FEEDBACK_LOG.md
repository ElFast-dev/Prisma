# Prisma — registro de feedback UX

Este documento registra observaciones del propietario obtenidas al probar builds reales en su teléfono y su resolución. El feedback no se considera aprobado ni cerrado solo porque se haya cambiado el código: el cierre visual requiere la siguiente prueba del propietario.

## 8 de diciembre de 2026 — primera revisión del prototipo 0.1.0

| ID | Observación | Acción tomada | Estado |
|---|---|---|---|
| UX-001 | La barra de búsqueda ocupa demasiado ancho. | Se redujo a 88% del ancho disponible, centrada y con máximo propuesto de 360 dp. | Corregido en rama; requiere validación en teléfono. |
| UX-002 | Espectro aparece como etiqueta/función de interfaz, aunque es el algoritmo. | Se retiró de Inicio y Perfil; el PRD ahora prohíbe mostrar la marca o nombre del algoritmo en la UI. | Corregido en el prototipo; falta barrido del resto de pantallas. |
| UX-003 | En Inicio se repite título sobre la carátula, debajo y además se muestra fecha. | Se retiraron título y fecha de los pósteres de los carruseles; la ficha conserva la información. El hero deja de mostrar el nombre del algoritmo y título superpuesto. | Corregido en rama; requiere validación visual. |
| UX-004 | Iconografía y paleta no comparten todavía un sistema lógico. | Investigación y propuesta de tokens, familia de iconos, semántica, contraste y estados en VISUAL_DESIGN_SYSTEM.md. | Propuesta pendiente de revisión. |
| UX-005 | Calendario necesita rediseño funcional y visual. | Diagnóstico del calendario ficticio y nueva arquitectura Mes/Agenda con Visionados, Estrenos y Planes en CALENDAR_PROFILE_REDESIGN.md. | Propuesta pendiente de revisión; implementación real aún no iniciada. |
| UX-006 | Perfil necesita rediseño funcional y visual. | Se elimina la presentación del algoritmo; propuesta de recorrido, actividad, tendencias, exploración y logros reales. | Parte corregida; rediseño integral pendiente de revisión. |
| UX-007 | Al mantener pulsados controles aparece un contorno rectangular sobre píldoras y controles redondeados. | Se aplica clipping de forma antes de clickable en navegación raíz, selector de tipo, tarjetas de Personal y accesos de créditos; ScreenHeader usa IconButton. | Corrección inicial; requiere auditoría completa y prueba táctil. |
| UX-008 | En «También podría gustarte» se repite el título dentro y fuera del póster. | Póster de recomendación ahora es imagen limpia, sin texto dentro ni debajo. | Corregido en rama; requiere validación visual. |
| UX-009 | El nombre de cada actor aparece fuera de la fotografía. | Nombre y rol se integran en la parte inferior de la imagen con degradado de contraste. | Corregido en rama; requiere validación visual. |

## Regla de seguimiento

1. Cada feedback confirmado se registra en el PRD y se enlaza aquí.
2. Corregir primero lo inequívoco.
3. Cuando se requiere rediseño, investigar y presentar una propuesta visual coherente antes de programar a ciegas.
4. No dar una corrección por cerrada hasta que el propietario pruebe la nueva APK en el teléfono.
5. La prueba manual se limita a la pantalla afectada y a una regresión razonable; no se repite toda la aplicación por cada ajuste menor.
