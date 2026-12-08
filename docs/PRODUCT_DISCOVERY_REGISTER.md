# Prisma — registro de descubrimiento y decisiones

**Documento de apoyo del PRD v0.6 · Actualizado el 8 de diciembre de 2026**

Una idea no se convierte en requisito confirmado por aparecer aquí o en una maqueta. El PRD y las decisiones expresas del propietario determinan lo aprobado. Este registro ordena lo claro, lo que merece exploración y lo que conviene decidir después. No debe bloquear tareas que no dependan de una decisión abierta.

## A. Bastante claro y estable

| Área | Estado claro |
|---|---|
| Identidad | La app se llama Prisma; su motor de personalización se llama Espectro. |
| Propósito | Descubrir, organizar, clasificar y registrar películas y series; no reproducirlas. |
| Usuario | Uso privado y personal de una persona; sin funciones sociales ni multiusuario. |
| Plataforma | Android nativo, teléfonos exclusivamente. |
| Herramientas | Todo el desarrollo, código, documentación, historial y entregas mediante GitHub. |
| Prueba | El propietario solo necesita su teléfono Android para descargar, instalar y probar el APK. No PC, Android Studio ni ADB. |
| Feedback | La evaluación del APK se comparte en este chat. |
| Local-First | Biblioteca, listas, notas, historial y perfil permanecen locales; las funciones personales deben seguir sin conexión. |
| Catálogo | TMDB proporciona metadatos, imágenes, reparto, equipo, colecciones y disponibilidad. La clave personal se introduce en Ajustes y no se versiona. |
| Navegación | Tres raíces: Personal, Inicio y Descubrir; Inicio es la entrada; píldora inferior solo en raíces. |
| Inicio | Feed de recomendaciones y descubrimiento; tocar un título abre ficha; no botones de reproducción. |
| Descubrir | Cuadrícula vertical de pósteres sin texto inferior; columnas adaptables. |
| Búsqueda | Inicio y Descubrir comparten [Buscar... (lupa)(Filtros)(Ajustes)] a todo el ancho disponible; al activar búsqueda la lupa se convierte en X y aparecen orientación, recientes eliminables y resultados cruzados con carátula y metadatos. |
| Tipos | Películas y Series no se mezclan por defecto; cada sección conserva su filtro propio, independiente del de otros destinos. Biblioteca, Calendario y Perfil usan una píldora flotante inferior de dos segmentos, sin «+». |
| Ficha | Orden y filas de acciones definidos por el propietario; no reordenar arbitrariamente. |
| Biblioteca | Películas y Series separadas; cada una con Todo, Vistas y Pendientes; modo cuadrícula solo pósteres y lista compacta. |
| Historial | Un título aparece una vez; cada repetición crea un evento independiente; cada evento puede tener una nota opcional. |
| Listas | Listas personalizadas independientes de Vistas y Pendientes y sin crear WatchEvents ni clasificaciones. |
| Calendario | Visionados reales, Estrenos y Planes son acontecimientos distintos. Un plan no significa que se vio el contenido; vista compacta de semana + agenda. |
| Perfil | Privado, con recorrido, tendencias, cobertura de exploración y logros reales; sin exponer el algoritmo. |
| Espectro (interno) | Aprende pasivamente; no cuestionarios ni entrenamiento obligatorio; predice notas solo con evidencia suficiente. Su nombre y funcionamiento no aparecen en la interfaz. |
| Honestidad | Rating TMDB, nota global personal, nota opcional por visionado, predicción, consumo e intención son datos distintos. |
| Diseño | Cine nocturno editorial, fondo #121212 y acento azul; paleta completa por afinar. |
| Calidad | Pruebas suficientes y proporcionales. No estancar entregas con validaciones repetitivas. |

## B. Ideas que conviene explorar

| Área | Qué explorar | Qué observar |
|---|---|---|
| Inicio | Número, orden y propósito de carruseles secundarios. | No repetir títulos; que cada fila aporte valor y el Feed no sea interminable. |
| Inicio sin historial | Selección editorial cuando Espectro todavía no conoce al propietario. | No fingir personalización ni dejar pantalla vacía. |
| Hero | Densidad de texto, título, imagen y explicación de afinidad. | Lectura rápida y protagonismo cinematográfico. |
| Descubrir | Ancho mínimo de póster, márgenes y paso de 3 a 2 columnas. | Legibilidad en teléfonos estrechos. |
| Selector Películas/Series | Píldora de dos segmentos en la parte inferior de Biblioteca, Calendario y Perfil; ocultar al bajar y volver a mostrar al subir. | Claridad del significado, accesibilidad y evitar mezcla accidental en Biblioteca/Perfil. |
| Filtros | Presentación del panel, campos plegables, selectores de año, país e idioma. | Facilidad de uso y altura del teléfono. |
| Biblioteca | Dos presentaciones: cuadrícula de carátulas y lista compacta con miniatura y título lateral; sin estado redundante bajo la imagen. | Identificación rápida, más densidad en lista y limpieza visual en cuadrícula. |
| Listas | Vista vacía, detalle de lista, ordenación y selección múltiple. | Gestión rápida sin confundir listas con Pendientes. |
| Calendario | Franja semanal compacta + agenda principal; selector modal para el mes completo. | Reducir altura permanente, conservar navegación temporal y distinguir visionados/estrenos/planes. |
| Planes | Selección de títulos, secuencia y fechas. | No sobrescribir eventos ni confundir plan con historial. |
| Perfil | Indicadores de cobertura por dimensiones (géneros, décadas, países/idiomas) con numerador y denominador explícitos; sin porcentaje global arbitrario. | No simular precisión ni juzgar lo no explorado. |
| Personalización | Explicaciones, diversidad y señales débiles, siempre en lenguaje natural y sin mostrar el nombre del motor interno. | Afirmaciones verificables, no afinidades inventadas. |
| Ajustes | Clave TMDB, idioma, región, caché y privacidad. | Credencial fácil de introducir y estado comprensible. |
| Accesibilidad | Lectores de pantalla, escalado, contraste e interacción táctil. | Uso real en el teléfono, sin depender solo del color. |

Explorar permite presentar maquetas y alternativas, pero debe indicarse qué parte es propuesta. No se cambia una composición confirmada mientras se explora otra.

## C. Conviene decidir después

Estas decisiones afectan al comportamiento, modelo de datos o configuración. Deben cerrarse justo antes de implementar la parte dependiente; no bloquean tareas independientes.

| ID | Asunto | Cuándo decidir |
|---|---|---|
| TYPE-04 | Tipo inicial después de instalar o restablecer. | Al cerrar el primer arranque. |
| SEARCH-03 | Persistir búsquedas recientes localmente y definir política de retención/cantidad. | Al añadir DataStore para preferencias locales; el prototipo las mantiene solo durante la sesión. |
| LIB-05 | Al borrar el último WatchEvent: sale de Biblioteca, vuelve a Pendientes o se pide elegir. | Antes de implementar borrado de historial. |
| DETAIL-01 | Al tocar Añadido a vistas por segunda vez: registrar repetición directamente o abrir opciones/historial. | Antes de cerrar interacción de repetición. |
| DETAIL-02 | En series, si Día de estreno equivale a primera emisión de la serie. | Antes de habilitar la opción para series. |
| DETAIL-03 | Región y frecuencia de actualización de Dónde ver. | Antes de integrar disponibilidad. |
| DETAIL-04 | Créditos de serie agregados, por temporada o ambos. | Antes de cerrar los créditos de series. |
| CAL-04 | Tipos de lanzamiento incluidos por defecto. | Antes de calcular estrenos. |
| CAL-05 | Región de próximos estrenos; debe ser explícita, no inferida por GPS. | Antes de implementar estrenos regionales. |
| CAL-06 | Recordatorios/notificaciones en la primera versión o posteriores. | Después del calendario básico. |
| PLAN-01 | Ritmos de planificación: diario, semanal, fines de semana o fechas manuales. | Al diseñar el plan funcional. |
| PLAN-02 | Plan de series completas o por temporada en la primera versión. | Al diseñar planes de series. |
| PLAN-03 | Secuencias mixtas solo con continuidad verificada. | Al incorporar universos mixtos. |
| PROF-03 | Logros exactos y umbrales de primera versión. | Cuando existan datos de uso. |
| PROF-04 | Posponer seguimiento individual de episodios. | Antes de calcular horas/logros de series. |
| ESP-03 | Qué señales implícitas registrar y durante cuánto tiempo. | Antes de guardar interacciones débiles. |
| ESP-04 | Evidencia mínima para mostrar predicción numérica 1–10. | Tras acumular ratings reales. |
| ESP-05 | Reaparición de títulos vistos, pendientes o descartados. | Antes de cerrar ranking de candidatos. |
| ESP-06 | Pesos y ventanas temporales del primer modelo. | Después de construir y medir una línea base. |
| RATING-01 | Qué nota global del título se mantiene al editar; las notas de cada WatchEvent son campos separados y opcionales. | Antes de cerrar Room y el historial de clasificaciones. |
| MODEL-05 | Guardar nota vigente o también historial de cambios. | Antes de cerrar el modelo de ratings. |
| MODEL-06 | Deshacer finalización de un plan y tratar el WatchEvent. | Antes de implementar edición/deshacer. |
| RELEASE-03 | Licencia de reutilización del código. | Antes de fijar condiciones de reutilización. |
| SIGN-01 | Clave de firma estable para actualizaciones sin desinstalar. | Antes de distribuir versiones persistentes a largo plazo. |

## D. No incorporar por inercia

- No elegir un algoritmo complejo antes de disponer de datos.
- No mostrar porcentaje único de conocimiento sin calibración.
- No convertir popularidad TMDB en gusto personal.
- No añadir funciones sociales o rankings públicos.
- No añadir reproducción de contenido.
- No incorporar todos los filtros que admita TMDB.
- No ofrecer disponibilidad sin región y fecha de consulta.
- No introducir telemetría o sincronización remota de datos personales.
- No repetir baterías completas de pruebas por cambios menores sin riesgo.
- No publicar un Release público sin aprobación expresa.

## E. Mantenimiento

- Al confirmar una idea, moverla a A y añadir o actualizar el requisito correspondiente del PRD.
- Una exploración aporta evidencia y recomendación, pero no aprobación automática.
- Al resolver una decisión de C, actualizar PRD y DECISIONS_AND_OPEN_ITEMS.md.
- Si una decisión cambia, registrar brevemente qué cambió, por qué y desde cuándo.
- Evitar duplicar especificaciones completas; enlazar el documento especializado.

**Documento rector:** PRD.md.
