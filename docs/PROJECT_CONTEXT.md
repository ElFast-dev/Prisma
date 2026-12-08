# Prisma — contexto maestro del proyecto

Este documento recoge el contexto estable que debe orientar las decisiones, el diseño, la implementación y las revisiones de Prisma. El documento rector de requisitos es `docs/PRD.md`; debe consultarse antes de cada tarea. Si una tarea aislada parece entrar en conflicto con estos principios, se revisa el PRD y los documentos relacionados antes de actuar.

## 1. Propósito

Prisma es una aplicación audiovisual para descubrir, organizar, clasificar y registrar películas y series. Su elemento diferencial es un algoritmo de personalización interno que aprende pasivamente de la actividad normal del propietario, estima posibles valoraciones de 1 a 10 y mejora recomendaciones. El nombre técnico interno es Espectro; no debe aparecer en la interfaz, donde solo se muestran resultados útiles en lenguaje natural.

Prisma debe llegar a comprender con precisión los gustos del propietario sin convertir el uso cotidiano en trabajo de entrenamiento.

## 2. Alcance confirmado

- Aplicación **Android nativa exclusivamente**.
- Dispositivos objetivo: **teléfonos Android exclusivamente**. Las tablets quedan fuera del alcance.
- Lenguaje: **Kotlin**.
- Interfaz prevista: **Jetpack Compose**.
- Uso: **personal y no comercial**, para su propietario.
- No es una aplicación comercial, un servicio público multiusuario ni un producto que deba monetizarse.
- No desarrollar iOS, web o escritorio salvo que el propietario cambie expresamente el alcance.

## 3. Principios de producto y tecnología

- **Local-First:** los datos personales, biblioteca, listas, clasificaciones, visionados, preferencias y señales de Espectro deben permanecer localmente en el dispositivo.
- **Privacidad:** nunca incluir claves API, tokens, historial personal, bases de datos o copias privadas en el repositorio.
- **Aprendizaje pasivo:** Espectro aprende durante el uso normal; no debe exigir cuestionarios ni tareas manuales de entrenamiento.
- **Resiliencia:** los datos ya guardados deben seguir disponibles cuando TMDB no responda o no haya conexión.
- **Coherencia:** toda función debe encajar con el propósito, las pantallas, el modelo de datos, el lenguaje visual y las decisiones ya confirmadas.
- **Calidad móvil:** diseñar para distintos tamaños de teléfonos Android, orientación, insets y escalado de texto. No crear una experiencia para tablets.
- **Simplicidad deliberada:** no introducir complejidad multiusuario, comercial, de sincronización o infraestructura remota sin una necesidad real y una decisión explícita.

## 4. Datos y catálogo

TMDB es la fuente externa prevista para metadatos, imágenes, personas, colecciones y disponibilidad audiovisual. El propietario introducirá su propia clave API desde Ajustes. La clave debe protegerse en el dispositivo y nunca versionarse.

El propietario ha comunicado que existe una autorización específica de TMDB para el uso previsto por Prisma, incluidas las condiciones particulares de almacenamiento de metadatos e imágenes y atribución. Esta afirmación es contexto proporcionado por el propietario; los detalles privados de la autorización no se publicarán en el repositorio.

## 5. Navegación y diseño confirmados

### Dirección visual
- Dirección seleccionada: **A. Cine nocturno editorial**.
- Fondo principal: `#121212`.
- Identidad azul; la paleta completa continúa en afinación.
- El lenguaje visual debe ser cinematográfico, sobrio y editorial.

### Tres secciones principales
Prisma tendrá tres destinos raíz en una píldora flotante inferior:
1. **Personal**, que agrupa subsecciones personales como Biblioteca, Calendario, Listas y Perfil.
2. **Inicio**, pantalla principal y destino inicial al abrir Prisma. En la píldora se representa mediante el icono de una casa, sin el texto «Inicio».
3. **Descubrir**, catálogo visual de carátulas.

La píldora aparece solamente en estas tres secciones raíz. Al abrir una subsección o pantalla secundaria desaparece; al regresar a la sección raíz vuelve a aparecer. Las subsecciones personales no son destinos adicionales de la píldora.

### Inicio
Inicio contiene el Feed principal, orientado al descubrimiento personalizado y a recomendaciones explicadas en lenguaje cotidiano. La pantalla comienza directamente con la barra integrada de búsqueda, Filtros y Ajustes, que comparte con Descubrir. No muestra un encabezado «Inicio» ni una cabecera de marca «PRISMA» por encima de la barra: el usuario ya conoce el destino por la navegación seleccionada. No ofrece botones «Ver película» o «Reproducir» porque Prisma no es un reproductor; al pulsar una recomendación se abre su ficha. Es diferente de Descubrir, que muestra una cuadrícula pura de carátulas.

### Descubrir
- No mostrar un encabezado de pantalla «Descubrir» ni una cabecera de marca por encima de la barra: la selección de la píldora inferior ya identifica el destino.
- Parte superior: barra integrada de 48 dp con la composición `[Buscar... (lupa)(Filtros)(Ajustes)]` en reposo; al activar la búsqueda la lupa pasa a X y se abre el área de orientación, recientes y resultados.
- Placeholder de búsqueda exactamente: «Buscar...».
- Filtros y Ajustes son iconos, integrados dentro de la misma superficie de búsqueda, sin rótulos de texto; el modo activo oculta estos dos controles.
- Contenido central: exclusivamente carátulas del tipo de contenido seleccionado, sin títulos ni metadatos bajo ellas.
- Inicio, Descubrir, Biblioteca, Calendario y Perfil conservan estados de tipo independientes. Cambiar Películas/Series en un destino no afecta a otro.
- Biblioteca, Calendario y Perfil muestran su selector local dentro de una píldora flotante inferior de dos segmentos; sin «+».
- En Inicio y Descubrir la búsqueda entra en modo activo, muestra X de cierre a la izquierda, recientes eliminables y resultados cruzados con metadatos a la izquierda de la carátula.
- La ficha conserva una pila de navegación entre títulos relacionados y permite administrar todos los WatchEvents del título, con nota opcional independiente por evento, edición y eliminación.
- Cuadrícula de varias columnas con desplazamiento vertical.
- Las columnas se adaptan al ancho disponible. Tres pósteres en una fila son una referencia para teléfono; dispositivos más anchos muestran más.
- Al tocar una carátula se abre su ficha audiovisual.
- Películas y Series se seleccionan mediante Filtros, no con botones fijos en esta pantalla.

### Visionados y ficha
- Cada repetición es un evento individual, mostrado y administrado desde Visionados dentro de la ficha.
- Una nota por evento puede añadirse, cambiarse o quitarse sin alterar la nota global ni las otras repeticiones.
- El historial permite borrar un evento y retirar Pendientes desde la ficha.
- Las fichas abiertas desde recomendaciones conservan una pila propia para que Atrás vuelva a la ficha inmediatamente anterior.

### Personal y pantallas secundarias
Personal es una sección raíz desde la que se entra a Biblioteca, Calendario, Listas, Perfil y futuras áreas personales. La píldora se oculta al navegar a esos destinos secundarios. La misma regla se aplica a las demás pantallas secundarias, como fichas audiovisuales y fichas de profesionales. Biblioteca separa Películas y Series, y dentro de cada tipo ofrece Todo, Vistas y Pendientes. Calendario combina visionados reales, estrenos de películas pendientes y planes de visionado. Listas contiene únicamente listas personalizadas. Perfil presenta el recorrido audiovisual, métricas comprensibles, tendencias, cobertura de exploración por géneros/épocas/países y logros reales. No muestra el nombre, marca, conocimiento interno ni progreso del algoritmo. Los diseños se documentan en `PERSONAL_SECTION_DESIGN.md`, `CALENDAR_PROFILE_DESIGN.md`, `MEDIA_TYPE_AND_SPECTRE_PROFILE.md` y `FRANCHISE_WATCH_PLANS.md`.

La acción o gesto de regreso retorna al destino raíz correspondiente y restablece la píldora. La presentación concreta de Filtros y Ajustes todavía debe definirse.

El PRD v0.6 confirma que Inicio, Descubrir, Biblioteca, Calendario y Perfil mantienen selecciones Películas/Series independientes (FIL-06). Cambiar el tipo en un destino no modifica los demás. La búsqueda de Inicio y Descubrir sí encuentra ambos tipos (NAV-03), y el detalle de cada lista muestra todos sus títulos, películas y series (LIST-04). Las propuestas antiguas de un selector global compartido quedan supersedidas por estas decisiones confirmadas.

Los detalles completos y los elementos todavía pendientes están en `PRODUCT_BRIEF.md` y `VISUAL_EXPLORATION.md`.

## 6. Contexto antes que ejecución aislada

Antes de diseñar o implementar una tarea se debe:

1. Identificar qué problema del producto resuelve.
2. Consultar las decisiones confirmadas y los requisitos relacionados.
3. Revisar cómo afecta a otras pantallas, datos, Espectro, privacidad y experiencia en teléfonos Android.
4. Distinguir los hechos confirmados de las propuestas y de los asuntos pendientes.
5. Elegir la solución más sencilla que mantenga la coherencia global.
6. Actualizar la documentación cuando una decisión cambie o se confirme.
7. Probar técnicamente los cambios y comprobar que no rompen funciones existentes.

No asumir requisitos nuevos por conveniencia técnica. No repetir preguntas ya respondidas. Consultar al propietario cuando una decisión sea estratégica, costosa, difícil de revertir o cambie el alcance.

## 7. Estado actual

**Documento central obligatorio:** `docs/PRD.md`. Antes de cualquier diseño, implementación, corrección o cambio de alcance se consulta el PRD y los IDs afectados. `PRODUCT_DISCOVERY_REGISTER.md` separa lo confirmado, las exploraciones y las decisiones posteriores. Las especificaciones especializadas desarrollan el PRD, no lo sustituyen.

- Visión y requisitos funcionales iniciales documentados.
- Plataforma Android nativa confirmada.
- Kotlin y enfoque Local-First confirmados.
- TMDB definido como fuente de catálogo; la introducción y protección de la clave personal desde Ajustes sigue pendiente de implementación.
- Dirección visual Cine nocturno editorial aprobada.
- Navegación raíz de tres secciones aprobada.
- Películas y Series se mantienen separadas; cada destino conserva su selector independiente (FIL-06). No existe una preferencia global compartida entre áreas personales.
- Biblioteca separada por tipo y estados Todo/Vistas/Pendientes.
- Calendario con visionados, estrenos pendientes y planes de visionado definidos a nivel funcional.
- Perfil en rediseño: recorrido, tendencias, cobertura de exploración y logros reales; el algoritmo no es visible en la interfaz.
- GitHub Releases elegido como canal de versiones; todavía no hay GitHub Release de distribución.
- Existe el prototipo Android nativo v0.1.0 en `feature/android-prototype-v0.1`; la última compilación estable verificada de la rama es la ejecución #63 de GitHub Actions (`48015707578`), con `testDebugUnitTest`, `lintDebug`, `assembleDebug`, empaquetado y subida correctos. El artefacto `Prisma-android-debug` es el ID `16148530163`. El prototipo usa datos de demostración y aún no integra TMDB, Room ni persistencia real.
- Inicio como pantalla inicial y Descubrir como cuadrícula vertical de pósteres definidos.
- Arquitectura técnica documentada como propuesta y en proceso de materialización en el prototipo; Room, repositorios, ViewModels y DataStore siguen pendientes de implementación.
- Espectro definido a nivel de objetivo, pero sus señales, modelo inicial y evaluación siguen pendientes; existe una propuesta de línea base y evaluación local en `SPECTRE_V1_DESIGN.md`.
- Los detalles de Filtros, Biblioteca y Perfil se han ampliado como especificación funcional propuesta; sus maquetas visuales renderizadas y reglas globales aún requieren revisión.
- Las propuestas visuales se presentan directamente en el chat como interfaces renderizadas; no se usan diagramas ASCII ni bloques de caracteres como diseño conceptual. Regla documentada en `VISUAL_MOCKUP_STANDARD.md`.
- El desarrollo Android ya comenzó con un prototipo compilable. La primera versión útil con persistencia, TMDB e historial real todavía no está implementada.

## 8. Fuente de verdad documental

- `docs/PRD.md`: fuente de verdad del producto; requisitos, alcance, criterios de aceptación y estado.
- `docs/VISUAL_DESIGN_SYSTEM.md`: sistema visual propuesto, paleta, iconografía, espaciado y estados de interacción.
- `docs/CALENDAR_PROFILE_REDESIGN.md`: rediseño propuesto de Calendario y Perfil, sin exponer el algoritmo.
- `docs/VISUAL_DESIGN_SYSTEM.md`: paleta por roles, iconografía, contraste e interacción.
- `docs/UX_FEEDBACK_LOG.md`: observaciones reales de la prueba móvil y su resolución.
- `docs/PRODUCT_DISCOVERY_REGISTER.md`: qué está claro, qué se debe explorar y qué decidir después.
- `docs/GITHUB_MOBILE_WORKFLOW.md`: trabajo, construcción y pruebas utilizando GitHub desde el teléfono.
- `README.md`: resumen del proyecto y reglas del repositorio.
- `docs/PROJECT_CONTEXT.md`: contexto maestro y decisiones estables.
- `docs/PRODUCT_BRIEF.md`: antecedentes y visión inicial del producto.
- `docs/VISUAL_EXPLORATION.md`: dirección visual, navegación y propuestas de layout.
- `docs/PERSONAL_SECTION_DESIGN.md`: diseño funcional propuesto de Personal, Biblioteca, Calendario, Listas y Perfil.
- `docs/CALENDAR_PROFILE_DESIGN.md`: diseño detallado de estrenos, historial, recordatorios, logros y explicaciones de Espectro.
- `docs/MEDIA_TYPE_AND_SPECTRE_PROFILE.md`: separación de Películas/Series e indicador de conocimiento del perfil.
- `docs/FILTERS_LIBRARY_PROFILE_DESIGN.md`: comportamiento de Filtros, selecciones independientes por destino, Biblioteca y jerarquía propuesta de Perfil.
- `docs/SPECTRE_V1_DESIGN.md`: señales, perfilado, recomendaciones y evaluación local de Espectro v1.
- `docs/DATA_MODEL_PROPOSAL.md`: entidades locales, relaciones, operaciones atómicas, restricciones y migraciones propuestas.
- `docs/DECISIONS_AND_OPEN_ITEMS.md`: registro central de decisiones confirmadas, propuestas y asuntos pendientes de aprobación.
- `docs/CORE_DISCOVERY_AND_DETAIL_UX.md`: especificación de Inicio, Descubrir y la ficha audiovisual, con estados, rendimiento y criterios de aceptación.
- `docs/VISUAL_MOCKUP_STANDARD.md`: requisito de maquetas renderizadas directamente en el chat, sin ASCII ni sustitutos textuales.
- `docs/FRANCHISE_WATCH_PLANS.md`: cronologías y planes de visionado de sagas en Calendario.
- `docs/RELEASE_PROCESS.md`: proceso profesional de versiones con GitHub Releases.
- `docs/ARCHITECTURE_PROPOSAL.md`: propuesta técnica y límites de arquitectura.

Cuando se actualice un requisito, actualizar primero el PRD y revisar las especificaciones afectadas para evitar contradicciones.

## Estado actual del prototipo Android — 8 de diciembre de 2026

- Rama base estable del prototipo: `feature/android-prototype-v0.1`; no integrar en `main` sin petición explícita.
- Último build debug estable de esa rama: GitHub Actions #63, commit `4532ae71ac5b857a63dbbcba132a0bcf5546a6e1`; pruebas unitarias, lint, ensamblado y subida correctos. Artefacto `16148530163`.
- Candidata anterior PR #1: GitHub Actions #72, commit `f9ac1f143f6ea5aaf3b99744b13ec700f7733656`; su artefacto `16195939489` queda superado por la candidata del PR #3.
- Candidata más reciente PR #3: rama `fix/stability-and-interaction-pass`, apilada sobre PR #1; GitHub Actions #76, commit `ccdfbaea4c0cb488b6257b3d866bb2635a8c9ab5`. `testDebugUnitTest`, `lintDebug`, `assembleDebug`, empaquetado y subida terminaron correctamente. Artefacto `Prisma-android-debug` ID `16223343802` ([descarga](https://github.com/ElFast-dev/Prisma/actions/runs/48173888471/artifacts/16223343802)); ZIP de 18,977,411 bytes, caduca el 8 de marzo de 2027. Digest SHA-256 del ZIP: `2ac3b0d3ed4669da10d6ff4c70ccda2d11a32424f041c25c632af1367daabc91`.
- PR #1 y PR #3 siguen abiertos, en borrador y sin fusionar. PR #2 también sigue en borrador; ninguna de estas candidatas está integrada en `main`.
- El entorno de pruebas aparece solo en compilaciones debug y requiere activación expresa. La configuración Release fija `PRISMA_DEV_TOOLS=false`; la variante Release aún no se ha validado en esta CI.
- La instalación empieza con un catálogo vacío. Las muestras se cargan manualmente dentro del entorno de pruebas, que mantiene colecciones separadas del estado normal.
- Biblioteca conserva su presentación durante la sesión; Listas tiene detalle y navegación de regreso.
- Persistencia real, TMDB, Room y DataStore siguen pendientes. La candidata #76 no ha sido evaluada táctil ni visualmente por el propietario en su teléfono.