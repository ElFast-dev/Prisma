# Prisma — registro de decisiones y asuntos pendientes

**Última revisión:** 8 de diciembre de 2026.  
**Propósito:** distinguir lo confirmado de las propuestas y de los asuntos que requieren aprobación.  
**Documento central:** `PRD.md`; este registro mantiene el detalle operativo de decisiones y asuntos pendientes.  
**Regla:** documentar una propuesta no la convierte en decisión aprobada.

## Estado de implementación

- El proyecto Android nativo v0.1.0 se desarrolla en `feature/android-prototype-v0.1`; las ramas de corrección siguen separadas y sin integrar en `main`.
- Build estable de referencia: GitHub Actions #63, commit `4532ae71ac5b857a63dbbcba132a0bcf5546a6e1`, artefacto `16148530163`.
- Candidata anterior PR #1: Actions #72, commit `f9ac1f143f6ea5aaf3b99744b13ec700f7733656`, artefacto `16195939489`.
- Candidata actual PR #3: Actions #76, commit `ccdfbaea4c0cb488b6257b3d866bb2635a8c9ab5`, artefacto `16223343802` ([descarga](https://github.com/ElFast-dev/Prisma/actions/runs/48173888471/artifacts/16223343802)). `testDebugUnitTest`, `lintDebug`, `assembleDebug`, empaquetado y subida terminaron correctamente. El ZIP tiene 18,977,411 bytes y caduca el **8 de marzo de 2027**; SHA-256 del ZIP `2ac3b0d3ed4669da10d6ff4c70ccda2d11a32424f041c25c632af1367daabc91`.
- PR #1, PR #2 y PR #3 permanecen abiertos y en borrador; ninguno se ha fusionado. La build #76 es candidata de evaluación, no se ha probado visual ni táctilmente en el teléfono del propietario.
- `PRISMA_DEV_TOOLS` queda en `true` para debug y `false` para release; la opción y ruta de pruebas están condicionadas por la variante. La variante Release aún requiere validación automatizada.
- El prototipo sigue sin TMDB, Room ni DataStore persistente. El catálogo, la biblioteca y la actividad continúan en memoria.
## 1. Estados

- **Confirmado:** decisión comunicada por el propietario.
- **Propuesta:** recomendación que puede cambiar.
- **Pendiente de decisión:** requiere una elección del propietario antes de cerrar comportamiento o datos.
- **Pendiente técnico:** puede resolverse durante el desarrollo sin cambiar el producto.
- **Aprobación de publicación:** operación pública o irreversible que requiere autorización expresa.

## 2. Confirmado — no volver a preguntar salvo contradicción

| ID | Decisión | Estado |
|---|---|---|
| SCOPE-01 | Uso personal y no comercial; no multiusuario ni monetización. | Confirmado |
| SCOPE-02 | Android nativo exclusivamente; teléfonos, no tablets, iOS, web o escritorio. | Confirmado |
| TECH-01 | Kotlin y Jetpack Compose. | Confirmado |
| DATA-01 | Local-First; biblioteca, historial, listas, ratings y perfil personal locales. | Confirmado |
| CATALOG-01 | TMDB como catálogo; clave personal introducida en Ajustes, protegida en el dispositivo y nunca en Git. | Confirmado por el propietario |
| VIS-01 | Dirección visual A: Cine nocturno editorial. | Confirmado |
| VIS-02 | Fondo principal \`#121212\` y acento azul. | Confirmado; paleta completa por afinar |
| NAV-01 | Tres raíces: Personal, Inicio (solo icono de casa) y Descubrir. | Confirmado |
| NAV-02 | Píldora inferior flotante sin placa rectangular externa; visible solo en raíces, oculta en pantallas secundarias. | Confirmado |
| NAV-03 | Inicio es la pantalla inicial. | Confirmado |
| NAV-04 | Inicio y Descubrir no muestran un título de pantalla redundante ni cabecera de marca encima de la barra; la navegación ya identifica el destino. | Confirmado |
| PLAY-01 | Ningún botón «Ver película» o «Reproducir» en Prisma; tocar recomendación/carátula abre ficha. Prisma no es reproductor. | Confirmado |
| DETAIL-00 | Ficha conserva el orden exacto: carátula panorámica con controles y títulos superpuestos; metadatos en una línea y estado debajo; acciones Biblioteca en una fila; sinopsis; cuatro acciones; Reparto y equipo; También podría gustarte. | Confirmado |
| UI-DETAIL-01 | Metadatos de ficha (fecha, código país, duración y géneros) se muestran en una sola línea; estado en letra pequeña debajo. | Confirmado |
| UI-DETAIL-02 | Acciones Clasificar, Dónde ver, Tráiler y Visionados permanecen en una sola fila. | Confirmado |
| UI-DETAIL-03 | El selector Clasificar no añade preguntas o texto introductorio como «¿Cuánto te ha gustado esta película?». | Confirmado |
| DISC-01 | Barra integrada \`[Buscar... (Filtros)(Ajustes)]\`, placeholder «Buscar...» e iconos sin texto; ocupa el ancho disponible y se ajusta verticalmente a 48 dp. | Confirmado |
| DISC-02 | Descubrir muestra una cuadrícula vertical de pósteres sin metadatos debajo. | Confirmado |
| MEDIA-01 | Películas y Series son tipos diferenciados y no se mezclan por defecto. | Confirmado |
| TYPE-03 | El selector Películas/Series es independiente en Inicio, Descubrir, Biblioteca, Calendario y Perfil; cambiar un destino no modifica otros. | Confirmado |
| UI-SELECTOR-01 | Biblioteca, Calendario y Perfil muestran una píldora flotante inferior de dos segmentos, sin +, que se oculta al desplazar hacia abajo y reaparece al subir. | Confirmado |
| SEARCH-02 | La búsqueda activa muestra X de cierre, invitación, recientes eliminables y filas con carátula, tipo, año, título y sinopsis breve; busca ambos tipos. | Confirmado |
| LIB-01 | Biblioteca separa Películas y Series; dentro de cada tipo muestra Todo, Vistas y Pendientes. | Confirmado |
| LIB-02 | Un título aparece una vez en Biblioteca; cada visionado/repetición es un evento separado. | Confirmado |
| LIB-03 | Pendientes es un estado de Biblioteca; no es una lista personalizada. | Confirmado |
| LIB-04 | Al registrar el primer visionado, el título deja Pendientes y pasa a Vistas. | Confirmado |
| LIB-06 | Biblioteca permite cuadrícula de solo carátulas y lista compacta. | Confirmado |
| LIST-01 | Listas contiene colecciones personalizadas independientes de Vistas y Pendientes. | Confirmado |
| LIST-02 | Se pueden añadir títulos a listas existentes y consultar su contenido. | Confirmado |
| LIST-03 | Añadir un título a una lista nunca debe crear un WatchEvent ni modificar Pendientes, Vistas o clasificaciones. | Confirmado |
| RATE-01 | Clasificación global del título separada de la clasificación opcional de cada WatchEvent. | Confirmado |
| RATE-02 | La nota opcional de cada WatchEvent se añade/edita/quita desde su registro en Visionados; no se confunde con la clasificación global de la ficha. | Confirmado |
| WATCH-01 | Visionados abre todos los eventos del título y permite eliminarlos individualmente; los restantes no se modifican. | Confirmado |
| WATCH-02 | Si el título ya tiene eventos, la acción principal es «AGREGAR VISIONADO (N)» y abre las mismas opciones de fecha, con Cancelar. | Confirmado |
| WATCH-03 | Los botones de Biblioteca de la ficha usan mayúsculas; «Último visionado» aparece centrado y pequeño debajo de la acción para agregar el siguiente registro. | Confirmado |
| NAV-DETAIL-01 | Las fichas abiertas desde otras fichas mantienen una pila LIFO; Atrás recupera la ficha previa y luego el contexto raíz/subsección. | Confirmado |
| DETAIL-ACTIONS-01 | Las cuatro acciones de ficha se centran cuando caben y se mantienen en una única fila desplazable cuando desbordan. | Confirmado |
| CAL-01 | Calendario combina Visionados, Estrenos y Planes de visionado. | Confirmado |
| CAL-07 | Layout móvil compacto: franja semanal + agenda; selector modal para mes completo. | Propuesta en implementación |
| CAL-02 | Un plan no es visionado real; completarlo debe registrar un evento. | Confirmado |
| CAL-03 | No inferir cronología narrativa desde el orden de TMDB. | Confirmado |
| SPEC-01 | Perfil audiovisual privado, sin funciones sociales, comparativas ni clasificaciones públicas. | Confirmado |
| SPEC-02 | Espectro aprende pasivamente; sin cuestionarios o tareas obligatorias. | Confirmado |
| SPEC-03 | Perfiles de películas y series separados. | Confirmado |
| SPEC-04 | Área no explorada significa desconocida, no negativa. | Confirmado |
| SPEC-05 | No estimar horas de series sin seguimiento real de episodios. | Confirmado |
| RELEASE-01 | GitHub Releases, SemVer, changelog, APK firmado y SHA-256. | Confirmado |
| RELEASE-02 | La primera publicación de APK requiere aprobación expresa. | Confirmado |

## 3. Propuestas recomendadas — revisar antes de implementar

| ID | Propuesta | Motivo |
|---|---|---|
| FILTER-01 | Filtros abre una hoja inferior modal con selector segmentado único Películas/Series. | Control secundario contextual |
| FILTER-02 | Los cambios quedan como borrador hasta «Ver resultados»; cerrar descarta. | Evita cambios accidentales |
| FILTER-03 | Filtros iniciales: géneros, rango de año, país/origen e idioma original; campos adaptados al tipo. | Descubrimiento suficiente sin saturar |
| FILTER-04 | OR entre valores del mismo campo y AND entre campos distintos. | Semántica clara para usuario y consulta TMDB |
| TYPE-02 | Calendario conserva un filtro local de tipo de contenido que puede incluir «Todo», independiente del tipo de acontecimiento. | Separa dos dimensiones distintas |
| PROFILE-01 | El Perfil muestra cobertura de exploración por categorías como géneros, décadas y países; no muestra conocimiento ni progreso del algoritmo. | Hace visible el recorrido cinematográfico sin confundirlo con el estado interno del modelo |
| PROFILE-02 | Cobertura del perfil y confianza de una inferencia son conceptos distintos. | Evita declarar gustos con evidencia insuficiente |
| SPECTRE-01 | Empezar con una línea base local y explicable, separada por tipo. | Evaluación y corrección más sencillas |
| SPECTRE-02 | Evaluar predicción de rating y ranking por separado, con validación temporal. | No confundir precisión de nota con calidad de recomendaciones |
| MODEL-01 | \`MediaItem\` usa clave única \`(mediaType, tmdbId)\`; datos personales separados del catálogo. | Evita colisiones y mezcla de fuentes |
| MODEL-02 | Cada visionado es un \`WatchEvent\`; listas usan una relación muchos-a-muchos. | Preserva repeticiones e independencia de estados |
| MODEL-03 | Completar un plan crea o vincula un WatchEvent en una operación atómica e idempotente. | Evita eventos duplicados |
| MODEL-04 | Room para datos relacionales, DataStore para preferencias pequeñas y APIs de estado UI para estado efímero. | Separa responsabilidades |
| SYNC-01 | Evaluar Paging + RemoteMediator para catálogo, con Room como origen de lectura para UI. | Escalabilidad y uso sin conexión |

**Alineación con PRD v0.6:** la separación de películas/series por destino está confirmada en LIB-01 y FIL-06; la transición del primer WatchEvent desde Pendientes a Vistas está confirmada en LIB-04. Esos puntos ya aparecen en la sección Confirmado y no deben repetirse como propuestas. La única cuestión abierta de este ciclo es qué hacer al borrar el último WatchEvent (LIB-05).

## 4. Pendiente de decisión del propietario

| ID | Asunto | Por qué importa |
|---|---|---|
| TYPE-04 | ¿Qué tipo queda activo al instalar o restablecer Prisma? | No asumir preferencia inicial |
| LIB-05 | Al borrar el último WatchEvent de un título visto, ¿vuelve a Pendientes, sale de Biblioteca o se pide elegir? | Evita pérdida o reaparición inesperada de datos |

| CAL-04 | ¿Qué tipos de fecha de lanzamiento se muestran por defecto? | Premiere, salas, digital, físico y TV no significan lo mismo |
| CAL-05 | ¿Qué región usa Calendario para estrenos y disponibilidad? | Fechas regionales; elegir región explícitamente, nunca GPS |
| CAL-06 | ¿Recordatorios forman parte de la primera versión o se dejan para después? | Permisos y diseño de notificaciones |
| PROFILE-03 | ¿Qué logros y umbrales exactos entran en la primera versión? | Delimita alcance |
| PROFILE-04 | ¿Seguimiento de episodios se reserva para una versión posterior? | Necesario para horas/logros por episodio |
| SPECTRE-03 | ¿Se registran aperturas de fichas y búsquedas como señales débiles? ¿Durante cuánto tiempo? | Privacidad, almacenamiento y algoritmo |
| SPECTRE-04 | ¿Qué evidencia permite mostrar una predicción numérica 1–10? | Requiere calibración y criterio de abstención |
| SPECTRE-05 | ¿Cómo reaparecen títulos ya vistos, pendientes o descartados en recomendaciones? | Define exclusiones y reaparición |
| MODEL-05 | ¿Se conserva solo el rating vigente o también su historial de cambios? | Afecta trazabilidad y evaluación |
| MODEL-06 | ¿Cómo se deshace la finalización de un ViewingPlan y qué sucede con el WatchEvent? | Evita inconsistencias entre plan e historial |
| RELEASE-03 | La licencia de reutilización del código sigue sin decidirse. | Repositorio público no equivale a licencia |
| HOME-01 | Orden y cantidad de carruseles secundarios del Feed de Inicio. | Ritmo visual, densidad y jerarquía del descubrimiento |
| HOME-02 | Qué contenido editorial se muestra cuando Espectro todavía tiene pocas señales. | Evita fingir personalización y evita un Inicio vacío |
| HOME-03 | Política de reaparición de títulos vistos o pendientes en Inicio y Descubrir. | Afecta duplicados, exploración y sensación de repetición |
| DISC-03 | Ancho mínimo de póster y regla exacta para pasar de tres a dos columnas en móviles estrechos. | Legibilidad, densidad y consistencia de la cuadrícula |
| DETAIL-02 | En series, ¿«Día de estreno» registra la primera emisión de la serie? | Evita una semántica distinta que sorprenda al usuario |
| DETAIL-03 | Región de referencia para Dónde ver y frecuencia de actualización. | La disponibilidad de proveedores es regional y temporal |
| DETAIL-04 | ¿La ficha de serie presenta créditos agregados de toda la serie, de temporada o ambos? | Los agregados pueden incluir equipos de distintas temporadas |

**Conducta temporal del prototipo (no es una decisión):** al eliminar el último `WatchEvent`, el código actual retira el título de Vistas y no lo vuelve a añadir a Pendientes; por tanto deja de aparecer en Biblioteca salvo que el estado Pendiente exista por separado. Esta implementación provisional no resuelve LIB-05 y no debe trasladarse a Room como regla definitiva.

## 5. Pendiente técnico — resoluble durante desarrollo

- Revisar versiones exactas de AGP, Kotlin, Compose BOM y bibliotecas durante la evolución del proyecto Android.
- Diseñar tema Material 3 personalizado, tokens tipográficos, contraste, estados y animaciones.
- Validar tamaños mínimos de póster y columnas en teléfonos reales.
- Definir caché de imágenes, límites y política de refresco.
- Preparar pruebas de repositorios, transacciones, migraciones Room y navegación.
- Ampliar CI conforme aparezcan nuevas capas y pruebas; la compilación debug, unit tests y lint ya funcionan en la rama Android.
- Implementar cifrado de la clave TMDB con Android Keystore; no guardar secretos en Git ni logs.

## 6. Aprobaciones obligatorias antes de acciones sensibles

- No publicar un GitHub Release público de distribución sin aprobación expresa; la generación de APKs de evaluación mediante Actions está autorizada por la solicitud del propietario de descargar y probar Prisma.
- No publicar ni guardar una clave de firma o secretos en el repositorio.
- No cambiar el alcance confirmado (plataformas, uso comercial, sincronización multiusuario o telemetría) sin aprobación.
- No implementar una decisión pendiente que afecte datos personales o implique borrar/reinterpretar historial antes de resolverla.

## 7. Próxima secuencia recomendada

1. Consultar `PRD.md` antes de toda tarea y mantener los IDs y el documento actualizados.
2. Entregar el APK debug del prototipo mediante Actions y recoger la primera evaluación del propietario en su teléfono.
3. Priorizar Room/DataStore y persistencia para Biblioteca, WatchEvent, Rating y Listas.
4. Resolver cada decisión de datos justo antes de implementar el comportamiento que depende de ella; no bloquear tareas independientes.
5. Integrar TMDB con la clave personal protegida mediante Android Keystore y caché offline.
6. Sustituir el arte vectorial de demostración por imágenes y metadatos reales de TMDB.
7. Completar Calendario, planes de sagas y Espectro mediante hitos pequeños y evaluables.
8. Realizar pruebas proporcionales y entregar APK cuando un hito funcional esté listo para probar.

## 8. Documentos fuente

- `PRD.md` — documento central de requisitos y aceptación.
- `PRODUCT_DISCOVERY_REGISTER.md` — clasificación de aspectos claros, exploraciones y decisiones futuras.
- `GITHUB_MOBILE_WORKFLOW.md` — desarrollo y entrega mediante GitHub desde el teléfono.
- `VISUAL_DESIGN_SYSTEM.md` — paleta e iconografía.
- `CALENDAR_PROFILE_REDESIGN.md` — arquitectura de las dos secciones.
- `UX_FEEDBACK_LOG.md` — observaciones de la primera prueba y cambios.
- \`PROJECT_CONTEXT.md\` — contexto maestro.
- \`PRODUCT_BRIEF.md\` — propósito y alcance.
- \`VISUAL_EXPLORATION.md\` — dirección visual, navegación y conceptos.
- \`FILTERS_LIBRARY_PROFILE_DESIGN.md\` — especificación funcional.
- \`VISUAL_MOCKUP_STANDARD.md\` — requisito de presentación visual renderizada directamente en el chat, sin diagramas de caracteres.
- \`PERSONAL_SECTION_DESIGN.md\` y \`CALENDAR_PROFILE_DESIGN.md\` — funciones personales.
- \`MEDIA_TYPE_AND_SPECTRE_PROFILE.md\` y \`SPECTRE_V1_DESIGN.md\` — conocimiento y algoritmo Espectro.
- \`DATA_MODEL_PROPOSAL.md\` — entidades, relaciones, reglas y transacciones.
- \`FRANCHISE_WATCH_PLANS.md\` — programación de sagas.
- \`CORE_DISCOVERY_AND_DETAIL_UX.md\` — Inicio, Descubrir, ficha audiovisual y estados de acción.
- \`ARCHITECTURE_PROPOSAL.md\` — arquitectura técnica.
- \`RELEASE_PROCESS.md\` — proceso de versiones.


## Decisiones confirmadas — ciclo siguiente

| ID | Decisión | Estado |
|---|---|---|
| SEARCH-04 | «¿Qué estás buscando?» solo se muestra cuando no hay texto escrito ni búsquedas recientes. Si hay recientes, se muestran directamente. | Confirmado |
| LIB-07 | Cuadrícula/Lista es una preferencia de Biblioteca elevada a nivel de app y restaurable; no se reinicia al destruir/recrear LibraryScreen. | Confirmado |
| LIST-04 | Cada lista abre su detalle con todos los títulos añadidos (Películas y Series), muestra su número de títulos y permite volver desde una ficha a la lista de origen. | Confirmado |
| CATALOG-01 | En instalación nueva Inicio, Descubrir y Biblioteca no muestran carátulas ficticias; se inicia con catálogo vacío hasta TMDB o carga explícita de muestras. | Confirmado |
| TEST-03 | Entorno de pruebas debug aislado: activación explícita en Ajustes; dataset ficticio se carga solo por acción del propietario; al desactivar se oculta, al restablecer se borra. | Confirmado |
| TEST-04 | Catálogo, historial, Vistas, Pendientes, visionados, clasificaciones y listas del modo de pruebas usan colecciones separadas del estado normal. Al apagarlo se oculta y al restablecer se limpia únicamente el sandbox. | Confirmado |
