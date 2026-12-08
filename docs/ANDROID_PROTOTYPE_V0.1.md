# Prototipo Android 0.1.0

**Rama:** \`feature/android-prototype-v0.1\`  
**Estado:** prototipo Android compilable y descargable mediante GitHub Actions. Los datos y el catálogo son de demostración; no equivale a una primera versión útil con persistencia/TMDB.

## PRD y proceso obligatorio

- **PRD central:** https://github.com/ElFast-dev/Prisma/blob/main/docs/PRD.md
- **Registro de descubrimiento:** https://github.com/ElFast-dev/Prisma/blob/main/docs/PRODUCT_DISCOVERY_REGISTER.md
- **Desarrollo y pruebas desde el teléfono:** https://github.com/ElFast-dev/Prisma/blob/main/docs/GITHUB_MOBILE_WORKFLOW.md

Antes de cada tarea se consulta el PRD y se identifican los requisitos afectados.

## Último APK empaquetado para prueba móvil

- **Ejecución GitHub Actions:** https://github.com/ElFast-dev/Prisma/actions/runs/47981650140
- **Resultado:** éxito; `testDebugUnitTest`, `lintDebug`, `assembleDebug`, empaquetado y subida completados.
- **Último commit Android compilado:** `5e1c06d5a4f5e5a39bed330862bdb797eac54521` (tercer ciclo UX; la nueva iteración de historial está pendiente de CI).
- **Commit de documentación posterior:** `ad40b1c5120853140f0c6f67fe4fe0cb0b47697a` (sin cambios de código fuente).
- **Artefacto:** `Prisma-android-debug`
- **Artifact ID:** `16133705517`
- **Descarga directa:** https://github.com/ElFast-dev/Prisma/actions/runs/47981650140/artifacts/16133705517
- **Contenido ZIP:** `Prisma-v0.1.0-debug.apk`, `SHA256SUMS.txt` e `INSTALL.txt`
- **Tamaño ZIP:** 18,876,504 bytes.
- **SHA-256 del ZIP:** `1224a43f490af03c3993faae039c7a08ae0223c4bd50edcf363d334a47a1ad17`
- **Caducidad:** 8 de marzo de 2027.

Incluye este tercer ciclo de correcciones de UX:
- Filtros de tipo independientes: Inicio, Descubrir, Biblioteca, Calendario y Perfil conservan sus propias selecciones.
- Biblioteca, Calendario y Perfil muestran una píldora flotante inferior de dos opciones, Películas y Series; no hay opción «+».
- La barra de búsqueda y las píldoras se ocultan al desplazar el contenido hacia abajo y reaparecen al desplazarlo hacia arriba.
- Búsqueda activa con teclado, X de cierre, invitación «¿Qué estás buscando?», historial reciente con borrado individual y total.
- Resultados cruzados de películas y series en filas con carátula, icono de tipo, año, título y sinopsis breve.
- «Noche sin paz» se añadió al catálogo demo para probar el resultado de búsqueda.
- Se conserva el calendario semanal compacto y la escala de diez estrellas visible en una sola línea.

El checksum específico del APK está en `SHA256SUMS.txt`. Descarga el ZIP con sesión iniciada en GitHub, extráelo y abre el APK desde el gestor de archivos Android.

**Límites de esta build:** sigue siendo un prototipo de demostración. No integra TMDB, Room ni persistencia; listas, visionados y preferencias se mantienen temporalmente en memoria. El historial de búsquedas también se pierde al cerrar el proceso. Los eventos de Calendario no están conectados todavía a datos reales y el selector de tipo allí es visual/estatal hasta que exista esa fuente de eventos. El APK #54 está compilado por CI; no ha sido instalado ni verificado en el teléfono del propietario. La nueva iteración debe pasar CI antes de instalarse.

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
