# Prisma — contexto maestro del proyecto

Este documento recoge el contexto estable que debe orientar las decisiones, el diseño, la implementación y las revisiones de Prisma. Si una tarea aislada parece entrar en conflicto con estos principios, se debe revisar el contexto completo antes de actuar.

## 1. Propósito

Prisma es una aplicación audiovisual para descubrir, organizar, clasificar y registrar películas y series. Su elemento diferencial es **Espectro**, un sistema de personalización que aprende pasivamente de la actividad normal del propietario, estima sus posibles valoraciones de 1 a 10 estrellas y mejora las recomendaciones con el tiempo.

Prisma debe llegar a comprender con precisión los gustos del propietario sin convertir el uso cotidiano en trabajo de entrenamiento.

## 2. Alcance confirmado

- Aplicación **Android nativa exclusivamente**.
- Dispositivos objetivo: **teléfonos y tablets Android**.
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
- **Calidad multidispositivo:** teléfonos y tablets Android son objetivos reales de diseño; la tablet no debe ser solo una versión estirada del teléfono.
- **Simplicidad deliberada:** no introducir complejidad multiusuario, comercial, de sincronización o infraestructura remota sin una necesidad real y una decisión explícita.

## 4. Datos y catálogo

TMDB es la fuente externa prevista para metadatos, imágenes, personas, colecciones y disponibilidad audiovisual. El propietario introducirá su propia clave API desde Ajustes. La clave debe protegerse en el dispositivo y nunca versionarse.

El propietario ha comunicado que existe una autorización específica de TMDB para el uso previsto por Prisma, incluidas las condiciones particulares de almacenamiento de metadatos e imágenes y atribución. Esta afirmación es contexto proporcionado por el propietario; los detalles privados de la autorización no se publicarán en el repositorio.

## 5. Diseño y comportamiento ya definidos

### Feed
- Fondo principal `#121212`, identidad azul.
- Píldora flotante sin contenedor cuadrado visible.
- Sin encabezado «Películas populares» ni botón de recarga.
- Películas y Series se seleccionan desde Filtros, no mediante botones fijos del feed.
- Búsqueda, Filtros y Ajustes forman una única barra integrada.

### Ficha audiovisual
- Imagen horizontal a ancho completo, flecha de regreso y menú de tres puntos superpuestos.
- Menú con acceso a Listas y Colecciones.
- Título localizado según el idioma de Ajustes, con título original debajo.
- Línea compacta de fecha, país ISO 3166-1 alfa-2, duración y géneros; estado en una segunda línea.
- Acciones Pendientes y Añadir a vistas. El registro de visionado admite fecha actual, fecha de estreno original o fecha manual.
- Conservar cada visionado en el historial, no solo el último.
- Sinopsis expandible cuando sea extensa.
- Acciones como Clasificar, Dónde ver, Tráiler y Visionados.
- Reparto y equipo con carrusel de personas y fichas individuales.
- Recomendaciones del mismo tipo de contenido: películas para películas y series para series.

Los detalles completos se mantienen en `PRODUCT_BRIEF.md`.

## 6. Contexto antes que ejecución aislada

Antes de diseñar o implementar una tarea se debe:

1. Identificar qué problema del producto resuelve.
2. Consultar las decisiones confirmadas y los requisitos relacionados.
3. Revisar cómo afecta a otras pantallas, datos, Espectro, privacidad y experiencia en teléfonos/tablets.
4. Distinguir los hechos confirmados de las propuestas y de los asuntos pendientes.
5. Elegir la solución más sencilla que mantenga la coherencia global.
6. Actualizar la documentación cuando una decisión cambie o se confirme.
7. Probar técnicamente los cambios y comprobar que no rompen funciones existentes.

No asumir requisitos nuevos por conveniencia técnica. No repetir preguntas ya respondidas. Consultar al propietario cuando una decisión sea estratégica, costosa, difícil de revertir o cambie el alcance.

## 7. Estado actual

- Visión y requisitos funcionales iniciales documentados.
- Plataforma Android nativa confirmada.
- Kotlin y enfoque Local-First confirmados.
- TMDB definido como fuente de catálogo, con clave personal configurada en Ajustes.
- Diseño visual definitivo todavía pendiente de aprobación.
- Arquitectura propuesta, aún sujeta a definición detallada antes de codificar.
- Espectro definido a nivel de objetivo, pero sus señales, modelo inicial y evaluación siguen pendientes.
- Desarrollo de la aplicación todavía no iniciado.

## 8. Fuente de verdad documental

- `README.md`: resumen del proyecto y reglas del repositorio.
- `docs/PROJECT_CONTEXT.md`: contexto maestro y decisiones estables.
- `docs/PRODUCT_BRIEF.md`: alcance y comportamiento funcional.
- `docs/ARCHITECTURE_PROPOSAL.md`: propuesta técnica y límites de arquitectura.

Cuando se actualice un requisito, revisar estos documentos para evitar contradicciones entre ellos.
