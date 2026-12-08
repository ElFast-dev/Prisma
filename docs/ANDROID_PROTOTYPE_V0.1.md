# Prototipo Android 0.1.0

**Rama:** \`feature/android-prototype-v0.1\`  
**Estado:** prototipo Android compilable y descargable mediante GitHub Actions. Los datos y el catálogo son de demostración; no equivale a una primera versión útil con persistencia/TMDB.

## PRD y proceso obligatorio

- **PRD central:** https://github.com/ElFast-dev/Prisma/blob/main/docs/PRD.md
- **Registro de descubrimiento:** https://github.com/ElFast-dev/Prisma/blob/main/docs/PRODUCT_DISCOVERY_REGISTER.md
- **Desarrollo y pruebas desde el teléfono:** https://github.com/ElFast-dev/Prisma/blob/main/docs/GITHUB_MOBILE_WORKFLOW.md

Antes de cada tarea se consulta el PRD y se identifican los requisitos afectados.

## Último APK empaquetado para prueba móvil

- **Ejecución GitHub Actions:** https://github.com/ElFast-dev/Prisma/actions/runs/47965178502
- **Resultado:** éxito; unit tests, lint, ensamblado, empaquetado y subida completados.
- **Commit probado:** 816f83e6f5fad9a83b92956f51bbf59823311906
- **Artefacto:** Prisma-android-debug
- **Artifact ID:** 16124588833
- **Descarga directa:** https://github.com/ElFast-dev/Prisma/actions/runs/47965178502/artifacts/16124588833
- **Contenido ZIP:** Prisma-v0.1.0-debug.apk, SHA256SUMS.txt e INSTALL.txt
- **Tamaño ZIP:** 18,825,507 bytes.
- **SHA-256 del ZIP:** a31d369ee2aab9228f3293b1dcdebbe9ebc011614b4f137be9fcff02231e6e1e
- **Caducidad:** 8 de marzo de 2027.

Incluye las correcciones del primer feedback móvil: barra de búsqueda más compacta, carátulas limpias sin metadatos duplicados, nombre/rol del reparto dentro del marco de imagen, algoritmo sin presencia en la UI, feedback táctil recortado con la forma del control, Calendario Mes/Agenda sin acontecimientos inventados y Perfil sin métricas internas ni logros ficticios.

El checksum específico del APK está en SHA256SUMS.txt. Descarga el ZIP con sesión iniciada en GitHub, extráelo y abre el APK desde el gestor de archivos Android. Esta es una build debug de demostración: todavía no tiene TMDB, Room ni persistencia; los retratos del reparto son placeholders y los eventos reales del Calendario aún no están conectados.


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
- Barra integrada de búsqueda, Filtros y Ajustes en Inicio y Descubrir, sin encabezados de pantalla redundantes.
- Búsqueda y filtros locales de demostración, con Películas y Series separadas.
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
