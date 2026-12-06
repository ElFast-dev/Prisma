# Prototipo Android 0.1.0

**Rama:** \`feature/android-prototype-v0.1\`  
**Estado:** primera versión Android compilada correctamente por GitHub Actions; artefacto APK de depuración disponible para prueba manual. Aún no probada por el propietario en un teléfono real.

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

El APK es una compilación de depuración sin firma de publicación propia. No es un GitHub Release ni una versión firmada de distribución. El proyecto no ha sido probado todavía en un dispositivo físico; la compilación y las pruebas unitarias automatizadas sí pasaron.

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

El APK de depuración se genera en:

\`app/build/outputs/apk/debug/app-debug.apk\`

GitHub Actions completó correctamente la compilación, las pruebas unitarias, lint y el ensamblado. El artefacto de CI está disponible en la ejecución enlazada arriba. No se creó ningún GitHub Release; no se publicó una versión de distribución.

## Próximas iteraciones

1. Probar el APK en un teléfono Android real y registrar observaciones de interfaz y comportamiento.
2. Sustituir el arte vectorial de demostración por imágenes y metadatos reales de TMDB.
3. Implementar Room y persistencia real de Biblioteca, Visionados, Listas y preferencias, con migraciones probadas.
4. Añadir almacenamiento de la clave TMDB protegido mediante Android Keystore y un cliente resistente a fallos/offline.
5. Completar los controles de Filtros (géneros, años, país, idioma) respetando el tipo de contenido.
6. Conectar créditos, colecciones, vídeos, disponibilidad regional y recomendaciones.
7. Implementar y evaluar Espectro incrementalmente.
8. Añadir pruebas de UI/instrumentación en emulador y pruebas manuales en teléfono.
