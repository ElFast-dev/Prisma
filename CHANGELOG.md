# Changelog

Todas las modificaciones relevantes de Prisma se documentarán aquí y en la página de GitHub Releases.

Este proyecto usa versiones con el formato `MAJOR.MINOR.PATCH` y etiquetas Git `vMAJOR.MINOR.PATCH`. Las versiones alpha y beta se identifican como pre-releases.

## Unreleased

### Added
- Modo de pruebas exclusivo de build debug: creación de fichas, lote de diez títulos, carga de Biblioteca/Perfil/Listas/recientes y restablecimiento temporal; desactivado en Release.
- Catálogo ficticio y actividad personal del entorno de pruebas aislados del estado normal.
- Aplicación instalada con catálogo vacío; las carátulas de muestra requieren carga explícita desde el entorno interno.
- Detalle de listas navegable con sus títulos y cantidad; modo de vista de Biblioteca guardado a nivel de aplicación.

### Added
- Historial completo de visionados en ficha, administración de registros individuales y clasificación opcional por evento, independiente de la nota global.
- Pila de navegación entre fichas; regreso a la ficha anterior antes del contexto raíz.
- Eliminación de visionados y clasificaciones, y retirada reversible de Pendientes desde la ficha.
- Tercer ciclo de feedback: filtros de Películas/Series independientes por sección, píldoras flotantes inferiores y búsqueda expandida con historial y resultados descriptivos.
- Segundo ciclo de feedback móvil: Biblioteca en cuadrícula/lista, Calendario semanal compacto, escala de diez estrellas visible y clasificación opcional por visionado definida en el modelo.
- Segundo ciclo de feedback: selector de biblioteca de cuadrícula/lista compacta, calendario semanal compacto y escala de clasificación de diez estrellas visible sin desplazamiento.
- Modelo de clasificación separado: nota global del título y nota opcional por WatchEvent; listas independientes del historial.
- Sistema visual propuesto para paleta por roles, iconografía coherente, geometría, estados táctiles y reglas comunes de póster/personas.
- Rediseño investigado de Calendario y Perfil: vistas Mes/Agenda, acontecimientos diferenciados y recorrido personal sin mostrar el algoritmo.
- Registro de feedback real de la primera instalación, con acciones por observación.
- PRD central del producto con requisitos, prioridades, criterios de aceptación y estados separados de certeza e implementación.
- Registro ordenado de lo confirmado, las exploraciones y las decisiones para después.
- Flujo operativo para desarrollo, descarga de APK y pruebas desde un teléfono mediante GitHub.
- Plantilla de Pull Request que exige trazabilidad a IDs del PRD.
- Especificación funcional propuesta de Filtros, Biblioteca y Perfil.
- Diseño de referencia de Espectro v1: señales locales, recomendación, predicción y evaluación.
- Propuesta de modelo de datos Local-First: catálogo, biblioteca, historial, listas, planes, Espectro y migraciones.
- Registro central de decisiones confirmadas, propuestas, asuntos pendientes y aprobaciones obligatorias.
- Especificación de UX para Inicio, Descubrir y ficha audiovisual, con estados, diferencias entre medios y criterios de aceptación.
- Estándar obligatorio de maquetas conceptuales renderizadas en el chat; se elimina ASCII como formato de diseño.

### Changed
- Los nuevos WatchEvent se guardan con fecha ISO yyyy-MM-dd y se presentan en el idioma de Prisma.
- La selección manual y la acción Día de estreno bloquean fechas futuras para el historial de visionados.
- La edición de una clasificación desde Visionados vuelve al historial y conserva su posición.
- Las diez estrellas admiten selección por toque y arrastre horizontal.
- Los filtros derivan géneros de los títulos del tipo seleccionado, sin reutilizar el conjunto de películas para series.
- Los nombres de listas se normalizan al crear para evitar duplicados por espacios y mayúsculas.
- La navegación conserva una pila de fichas padre al entrar y salir de colecciones anidadas.
- Los controles táctiles revisados alcanzan 48 dp y las pantallas secundarias aplican insets de navegación.
- Navegación conserva por destino el desplazamiento de Inicio, Descubrir, Biblioteca, Listas y fichas al abrir contenido relacionado y regresar.
- La búsqueda conserva la consulta y el modo de resultados al abrir una ficha y volver.
- Listas, selector de listas, reparto y recomendaciones usan contenedores perezosos con claves estables.
- El historial presenta los visionados en orden de fecha real, con desempate por registro más reciente y análisis de meses español/inglés independiente del locale del JDK.
- La búsqueda invalida su caché cuando cambia el catálogo recibido, no solo cuando cambia su contador de revisión.
- Búsqueda corregida: X a la izquierda, invitación centrada solo sin recientes y detalles a la izquierda de la carátula en las filas de resultados.
- Acciones de ficha centradas cuando caben; textos de Biblioteca en mayúsculas y fecha del último visionado centrada bajo el botón para agregar el siguiente.
- Los selectores de tipo ya no comparten estado global: Inicio, Descubrir, Biblioteca, Calendario y Perfil mantienen valores independientes.
- Búsqueda: entrada activa con lupa que cambia a X, teclado, invitación, historial eliminable y filas con póster, tipo, año, título y sinopsis truncada.
- Biblioteca, Calendario y Perfil muestran el selector Películas/Series como píldora flotante inferior; sin segmento +; se oculta al bajar y reaparece al subir.
- Barra integrada corregida a ancho completo y altura de 48 dp; se reduce verticalmente en lugar de estrecharse.
- Las listas personales quedan explícitamente independientes de visionados, estados de Biblioteca y clasificaciones.
- Calendario usa semana compacta y selector modal del mes completo.
- Barra de búsqueda restaurada a ancho completo y reducida verticalmente a 48 dp; Inicio y Descubrir comparten el mismo tamaño.
- Biblioteca elimina el nombre/estado debajo de los pósteres en cuadrícula y añade lista compacta con título lateral.
- Calendario pasa de cuadrícula mensual permanente a semana compacta + agenda y selector mensual modal.
- Añadir un título a una lista no registra un visionado ni cambia Biblioteca.
- El algoritmo Espectro queda explícitamente invisible para el usuario; la interfaz comunica datos y sugerencias con lenguaje humano.
- Inicio, Descubrir, Biblioteca, Colecciones y recomendaciones utilizan carátulas limpias; nombre y rol del reparto se integran dentro de la fotografía.
- Barra de búsqueda más compacta y centrada; feedback táctil recortado con la geometría de cada control.
- Calendario deja de mostrar acontecimientos ficticios; Perfil deja de mostrar métricas internas y logros de demostración.
- README, contexto maestro, decisiones y proceso de distribución alineados con el estado real del prototipo Android.
- Documentación maestra y arquitectura enlazadas con las nuevas especificaciones; la preferencia global Películas/Series queda expresamente pendiente de aprobación.
- Inicio y Descubrir comienzan directamente con la barra integrada, sin encabezados redundantes ni cabecera de marca; no existe CTA de reproducción.
- Se reafirma el orden exacto de la ficha: metadatos en una sola línea, acciones de Biblioteca en una fila, sinopsis, cuatro acciones en una fila, Reparto y equipo y recomendaciones.
- El diálogo Clasificar queda sin pregunta introductoria ni texto innecesario.

### Fixed
- La invitación «¿Qué estás buscando?» desaparece cuando existen búsquedas recientes.
- La presentación Cuadrícula/Lista de Biblioteca se conserva entre navegación y reapertura de la sección.
- Las listas abren su contenido y el botón Atrás devuelve desde una ficha a la lista de origen.
- Inicio y Descubrir ya no muestran carátulas ficticias al instalar la aplicación.

### Security
- 
