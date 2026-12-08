# Prototipo Android 0.1.0

**Rama:** \`feature/android-prototype-v0.1\`  
**Estado:** prototipo Android compilable y descargable mediante GitHub Actions. Los datos y el catálogo son de demostración; no equivale a una primera versión útil con persistencia/TMDB.

## PRD y proceso obligatorio

- **PRD central:** https://github.com/ElFast-dev/Prisma/blob/main/docs/PRD.md
- **Registro de descubrimiento:** https://github.com/ElFast-dev/Prisma/blob/main/docs/PRODUCT_DISCOVERY_REGISTER.md
- **Desarrollo y pruebas desde el teléfono:** https://github.com/ElFast-dev/Prisma/blob/main/docs/GITHUB_MOBILE_WORKFLOW.md

Antes de cada tarea se consulta el PRD y se identifican los requisitos afectados.

## Último APK empaquetado para prueba móvil

- **Ejecución GitHub Actions:** https://github.com/ElFast-dev/Prisma/actions/runs/48001863444
- **Resultado:** éxito; `testDebugUnitTest`, `lintDebug`, `assembleDebug`, empaquetado y subida completados.
- **Commit Android y documentación compilados:** `e39c4cc8bf707e580d408ccf588239e213fb86e7`
- **Artefacto:** `Prisma-android-debug`
- **Artifact ID:** `16142345308`
- **Descarga directa:** https://github.com/ElFast-dev/Prisma/actions/runs/48001863444/artifacts/16142345308
- **Contenido ZIP:** `Prisma-v0.1.0-debug.apk`, `SHA256SUMS.txt` e `INSTALL.txt`
- **Tamaño ZIP:** 18,935,547 bytes.
- **Caducidad:** 8 de marzo de 2027.

Incluye el quinto ciclo de correcciones y herramientas:
- Búsqueda: «¿Qué estás buscando?» aparece bajo la barra siempre que el campo esté vacío, también si ya hay búsquedas recientes; cada reciente se elimina individualmente y se mantiene «Borrar todo».
- Resultados de búsqueda cruzados: tipo e icono, año, título y fragmento de sinopsis a la izquierda; carátula a la derecha.
- Barra de búsqueda y píldora inferior: la aparición/desaparición observa tanto pre-scroll como post-scroll, de modo que el gesto de regreso no depende de que la lista consuma más desplazamiento.
- Ajustes: modo de pruebas explícito, solo disponible en compilación debug.
- Herramientas: crear una ficha manual, añadir diez fichas de demostración (cinco películas y cinco series), cargar muestras para Biblioteca/Perfil/visionados/listas/recientes y restablecer los datos temporales.
- El catálogo del prototipo pasa a ser modificable durante la sesión para que las fichas creadas aparezcan en Inicio, Descubrir, búsqueda y fichas.

**Aislamiento de pruebas:** `PRISMA_DEV_TOOLS=true` en `debug` y `false` en `release`. La opción y la ruta de herramientas no se muestran en la compilación Release. Android genera el valor personalizado de `BuildConfig` desde la configuración del tipo de compilación.

**Límites:** las fichas creadas, biblioteca, notas, visionados, listas y búsquedas siguen siendo datos en memoria; no se conservan al cerrar la aplicación. El catálogo sigue siendo de demostración y no se conecta a TMDB, Room ni DataStore. CI confirma compilación, pruebas unitarias, lint y empaquetado; no se ha instalado ni validado visualmente en el teléfono del propietario.
Incluye este cuarto ciclo de correcciones de UX:
- Búsqueda con X en el extremo izquierdo, invitación centrada que solo aparece si no hay recientes y resultados con texto a la izquierda de la carátula.
- Historial reciente con eliminación individual y «Borrar todo».
- Pila de navegación: al abrir una recomendación dentro de una ficha, Atrás vuelve a la ficha anterior.
- Acción «Visionados» con todos los eventos de ese título y su fecha.
- Clasificación opcional independiente por visionado: añadir, editar o quitar nota sin alterar la nota global.
- Eliminación individual de un visionado con confirmación.
- Clasificación global eliminable desde Clasificar.
- Pendientes reversible desde la ficha.
- Botón «AGREGAR VISIONADO (N)» cuando ya existe historial, con la fecha del último visionado centrada y en pequeño debajo.
- Acciones de ficha centradas cuando caben, manteniendo una fila desplazable si desbordan.
- Rótulos de estado y acciones de Biblioteca en mayúsculas.

El checksum específico del APK está en `SHA256SUMS.txt`. Descarga el ZIP con sesión iniciada en GitHub, extráelo y abre el APK desde el gestor de archivos Android.

**Límites de esta build:** sigue siendo un prototipo de demostración. No integra TMDB, Room ni persistencia; visionados, notas, pendientes, preferencias y búsquedas recientes se pierden al cerrar el proceso. Si se elimina el último visionado, el título deja Vistas y no vuelve automáticamente a Pendientes. El comportamiento definitivo requiere resolver LIB-06 antes de persistir los datos. El APK está compilado por CI; no ha sido instalado ni verificado en el teléfono del propietario.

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
