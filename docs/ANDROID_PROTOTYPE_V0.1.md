# Prototipo Android 0.1.0

**Rama:** \`feature/android-prototype-v0.1\`  
**Estado:** primera versión navegable en construcción; aún no validada por CI ni probada en un teléfono real.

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

Requiere JDK 17 y Android SDK 36.

\`\`\`bash
./gradlew testDebugUnitTest lintDebug assembleDebug
\`\`\`

El APK de depuración se genera en:

\`app/build/outputs/apk/debug/app-debug.apk\`

GitHub Actions intenta compilar, ejecutar pruebas y adjuntar el APK como artefacto de CI. No se crea ningún GitHub Release ni se publica un APK público sin autorización expresa.

## Próximas iteraciones

1. Conseguir una compilación verde y corregir errores del compilador/lint.
2. Sustituir el arte vectorial de demostración por imágenes de TMDB y metadatos reales.
3. Implementar Room y persistencia real de Biblioteca, Visionados, Listas y preferencias.
4. Añadir almacenamiento de la clave TMDB cifrado con Android Keystore y un cliente que pueda fallar sin bloquear la aplicación.
5. Implementar la pantalla Filtros completa y el comportamiento de fecha de estreno global.
6. Conectar los flujos reales de crédito, colección, vídeo, disponibilidad y recomendaciones.
7. Implementar Espectro incrementalmente y validar sus predicciones.
