# Prototipo Android 0.1.0

**Rama:** \`feature/android-prototype-v0.1\`  
**Estado:** prototipo Android compilable y descargable mediante GitHub Actions. Los datos y el catálogo son de demostración; no equivale a una primera versión útil con persistencia/TMDB.

## PRD y proceso obligatorio

- **PRD central:** https://github.com/ElFast-dev/Prisma/blob/main/docs/PRD.md
- **Registro de descubrimiento:** https://github.com/ElFast-dev/Prisma/blob/main/docs/PRODUCT_DISCOVERY_REGISTER.md
- **Desarrollo y pruebas desde el teléfono:** https://github.com/ElFast-dev/Prisma/blob/main/docs/GITHUB_MOBILE_WORKFLOW.md

Antes de cada tarea se consulta el PRD y se identifican los requisitos afectados.

## Build estable de referencia — rama base `feature/android-prototype-v0.1`

- **Ejecución GitHub Actions:** https://github.com/ElFast-dev/Prisma/actions/runs/48015707578
- **Resultado:** éxito; `testDebugUnitTest`, `lintDebug`, `assembleDebug`, empaquetado y subida completados.
- **Commit Android compilado:** `4532ae71ac5b857a63dbbcba132a0bcf5546a6e1`
- **Artefacto:** `Prisma-android-debug`
- **Artifact ID:** `16148530163`
- **Descarga directa:** https://github.com/ElFast-dev/Prisma/actions/runs/48015707578/artifacts/16148530163
- **Contenido ZIP:** `Prisma-v0.1.0-debug.apk`, `SHA256SUMS.txt` e `INSTALL.txt`
- **Tamaño ZIP:** 18,961,926 bytes.
- **Caducidad:** 8 de marzo de 2027.

## Build candidata más reciente — PR #3

- **Estado:** CI superada; pendiente de evaluación táctil y visual del propietario en su teléfono.
- **Pull Request:** https://github.com/ElFast-dev/Prisma/pull/3
- **Rama:** `fix/stability-and-interaction-pass`, apilada sobre `fix/navigation-state-and-history` (PR #1).
- **Ejecución GitHub Actions:** https://github.com/ElFast-dev/Prisma/actions/runs/48173888471
- **Resultado:** éxito; `testDebugUnitTest`, `lintDebug`, `assembleDebug`, empaquetado y subida completados.
- **Commit candidato:** `ccdfbaea4c0cb488b6257b3d866bb2635a8c9ab5`
- **Artefacto:** `Prisma-android-debug`, ID `16223343802`.
- **Descarga:** https://github.com/ElFast-dev/Prisma/actions/runs/48173888471/artifacts/16223343802
- **Tamaño ZIP:** 18,977,411 bytes.
- **SHA-256 del ZIP:** `2ac3b0d3ed4669da10d6ff4c70ccda2d11a32424f041c25c632af1367daabc91`.
- **Caducidad:** 8 de marzo de 2027.

Incluye los cambios del PR #1 y la ronda de estabilización del PR #3: fechas ISO y compatibilidad con fechas antiguas, bloqueo de fechas futuras, retorno al historial tras editar clasificaciones, ajuste por arrastre de estrellas, restauración de colecciones anidadas, prevención de duplicados en listas, géneros derivados del catálogo del tipo seleccionado y mejoras de insets/objetivos táctiles. La compilación no equivale a prueba física; esta APK aún no ha sido evaluada por el propietario en su teléfono. No está integrada en `main` ni es un GitHub Release.

## Build candidata anterior — PR #1 (superada por PR #3)

- **Estado:** compilada correctamente; pendiente de evaluación táctil y visual del propietario.
- **Pull Request:** https://github.com/ElFast-dev/Prisma/pull/1
- **Ejecución GitHub Actions:** https://github.com/ElFast-dev/Prisma/actions/runs/48126804088
- **Resultado:** éxito; `testDebugUnitTest`, `lintDebug`, `assembleDebug`, empaquetado y subida completados.
- **Commit candidato:** `f9ac1f143f6ea5aaf3b99744b13ec700f7733656`
- **Artifact ID:** `16195939489`
- **Descarga:** https://github.com/ElFast-dev/Prisma/actions/runs/48126804088/artifacts/16195939489
- **Tamaño ZIP:** 18,971,297 bytes.
- **Caducidad:** 8 de marzo de 2027.

Esta APK contiene correcciones de navegación y conservación de estado, historial cronológico, carruseles perezosos y la actualización del changelog. Es una build de evaluación procedente de un PR aún no integrado; no sustituye la APK estable #63 ni constituye un GitHub Release.
Incluye el sexto ciclo de correcciones y separación del entorno de pruebas:
- **Búsqueda:** «¿Qué estás buscando?» solo aparece cuando el campo está vacío y no existen búsquedas recientes. Si hay recientes, se muestran directamente.
- **Biblioteca:** Cuadrícula/Lista queda guardada a nivel de aplicación mediante `rememberSaveable`; se mantiene al abrir una ficha, volver y salir/regresar a Biblioteca.
- **Listas:** las tarjetas se pueden abrir, muestran la cantidad de títulos y tienen un detalle con películas y series. Abrir una ficha desde la lista y volver conserva el contexto de la lista.
- **Instalación limpia:** Inicio, Descubrir y Biblioteca empiezan sin títulos ni carátulas ficticias mientras TMDB no esté conectado.
- **Entorno de pruebas:** se activa expresamente desde Ajustes en builds debug. No carga muestras por sí solo; el propietario decide cuándo cargar catálogo, crear fichas, añadir un lote o poblar actividad.
- **Aislamiento:** catálogo, búsquedas, Vistas, Pendientes, visionados, ratings y listas ficticios usan estado separado del espacio normal. Apagar el entorno los oculta; restablecerlo borra solo sus datos.
- **Compilación Release:** `PRISMA_DEV_TOOLS=false`; la sección y ruta del entorno no aparecen en la build de distribución.

**Límites:** esta build sigue usando datos en memoria, no TMDB, Room ni DataStore. El catálogo ficticio solo se activa desde el entorno de pruebas y los datos temporales se pierden al cerrar la aplicación. CI confirma pruebas unitarias, lint, ensamblado y empaquetado; todavía falta la evaluación táctil y visual del propietario en su teléfono.

## Primera compilación verificada

- **GitHub Actions:** https://github.com/ElFast-dev/Prisma/actions/runs/47682463369
- **Resultado:** `BUILD SUCCESSFUL`.
- **Tareas completadas:** `testDebugUnitTest`, `lintDebug`, `assembleDebug`.
- **Artefacto:** `prisma-debug-v0.1` (ZIP de 18.8 MB).
- **APK dentro del ZIP:** `app-debug.apk` (19,365,933 bytes).
- **SHA-256 del APK:** `1ee7018711aac155155dcc9df6a5df5cde5c682bdf5891461a73aa062c7d5d7f`.
- **Artifact ID:** `16001845947`.
- **Retención del artefacto:** hasta el 20 de diciembre de 2026.
- **SHA-256 del ZIP de Actions:** `982d1a3635dee23c79ccc24744536bcd90abd822111ea181c230175c7966d3e8`.

El APK es una compilación debug firmada con la clave debug de CI. No es un GitHub Release ni una versión de distribución estable. El propietario debe instalarla y evaluarla desde su teléfono; ese feedback se recoge en este chat.

## Qué incluye

- Proyecto Android nativo con Kotlin y Jetpack Compose.
- Tema oscuro de Prisma: fondo \`#121212\`, superficies oscuras y acento azul.
- Inicio como destino inicial.
- Píldora flotante para Personal, Inicio y Descubrir, solo en pantallas raíz.
- Barra integrada de búsqueda, Filtros y Ajustes en Inicio y Descubrir, sin encabezados redundantes; el campo entra en modo activo, cambia lupa por X y se oculta/reaparece con el desplazamiento.
- Filtros independientes por destino: Inicio, Descubrir, Biblioteca, Calendario y Perfil conservan su selección de tipo.
- Búsqueda de demostración con modo activo, recientes de sesión y resultados cruzados de Películas y Series.
- Cuadrícula vertical de pósteres en Descubrir, sin rótulos debajo de cada carátula.
- Ficha audiovisual con la secuencia del propietario: cabecera horizontal, metadatos en una línea, estado, botones de Biblioteca, sinopsis, cuatro acciones, Reparto y equipo y recomendaciones del mismo tipo.
- Registro de Vistas/Pendientes y clasificación en memoria durante la sesión.
- Biblioteca, Calendario, Listas, Perfil y Ajustes como pantallas navegables.
- Pruebas unitarias para separación de tipos, búsqueda, género y recomendaciones.

## Qué es provisional o no está conectado

- El catálogo actual es de demostración, no proviene de TMDB.
- Los pósteres y fondos se dibujan con arte abstracto vectorial de muestra; no son imágenes finales ni carteles oficiales.
- Room, DataStore, caché persistente e historial duradero todavía no están implementados.
- La clave personal de TMDB no se solicita ni se almacena aún. El apartado Ajustes indica este estado; la integración debe usar Android Keystore antes de habilitar el campo.
- Dónde ver y Tráiler muestran estados provisionales; todavía no consultan TMDB.
- Calendario, planes de saga y Espectro contienen estructura de demostración; no calculan datos reales.
- Los cambios de esta versión se pierden al cerrar la aplicación. Esta limitación es intencional y debe desaparecer antes de una versión de uso real.

## Compilación

Requiere JDK 17 y Android SDK 37 (Android 17) para compilar; `targetSdk` permanece en 36 en esta versión.

\`\`\`bash
./gradlew testDebugUnitTest lintDebug assembleDebug
\`\`\`

El APK de depuración se empaqueta para el teléfono como Prisma-v0.1.0-debug.apk, junto con SHA256SUMS.txt e INSTALL.txt. GitHub Actions publica el conjunto como artefacto ZIP Prisma-android-debug con retención de 90 días.

GitHub Actions completó correctamente la compilación, las pruebas unitarias, lint y el ensamblado. El artefacto de CI está disponible en la ejecución enlazada arriba. No se creó ningún GitHub Release; no se publicó una versión de distribución.

## Próximas iteraciones

1. Instalar el artefacto Prisma-android-debug desde GitHub en el teléfono y compartir las observaciones de interfaz y comportamiento en este chat.
2. Sustituir el arte vectorial de demostración por imágenes y metadatos reales de TMDB.
3. Implementar Room y persistencia real de Biblioteca, Visionados, Listas y preferencias, con migraciones probadas.
4. Añadir almacenamiento de la clave TMDB protegido mediante Android Keystore y un cliente resistente a fallos/offline.
5. Completar los controles de Filtros (géneros, años, país, idioma) respetando el tipo de contenido.
6. Conectar créditos, colecciones, vídeos, disponibilidad regional y recomendaciones.
7. Implementar y evaluar Espectro incrementalmente.
8. Añadir pruebas de UI/instrumentación cuando aporten cobertura a flujos críticos y validar manualmente en teléfono los hitos relevantes.
