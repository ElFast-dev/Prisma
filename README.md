# Prisma

Aplicación Android de código abierto y gratuita. El repositorio contiene la navegación principal y el acceso a Ajustes → Apariencia, con compilación de depuración automatizada. La revisión visual y funcional final corresponde al director en su teléfono.

## Identidad Android

- Nombre: **Prisma**
- `applicationId`: `com.jcw.prisma`
- `namespace`: `com.jcw.prisma`
- Primera versión configurada: `0.1.0-alpha.1`
- `versionCode` inicial: `1`

El identificador Android fue aprobado por el director y debe conservarse después de la primera distribución.

## Herramientas

- JDK 17
- Android SDK Platform 37.2 (Android 17 QPR2)
- Android SDK Build Tools 37.0.0
- Gradle Wrapper 9.8.1
- Android Gradle Plugin 9.4.1
- Kotlin 2.5.0
- Jetpack Compose
- Persistencia local: Room 2.8.5 con KSP 2.3.15 para datos estructurados; Preferences DataStore para preferencias; almacenamiento privado para imágenes y credenciales cifradas con Android Keystore.
- Integración de catálogo: OkHttp 5.5.1 para HTTP y Moshi 1.15.2 con KSP para JSON sin reflexión.

Las versiones se mantienen dentro de la matriz de compatibilidad publicada por Kotlin para Kotlin 2.5.0 y Android Gradle Plugin 9.4.1.

## Compilación local

Con JDK 17 y Android SDK instalados:

```sh
./gradlew :app:assembleDebug
```

El APK de depuración se genera en:

```
app/build/outputs/apk/debug/app-debug.apk
```

## Descargar el APK de depuración para probar en tu teléfono

Cada compilación correcta de GitHub Actions sube el archivo `app-debug.apk` como artefacto temporal con el nombre `Prisma-debug-<commit>`. Se conserva durante **14 días** y no es un GitHub Release.

1. Abre [GitHub Actions — Android CI](https://github.com/ElFast-dev/Prisma/actions/workflows/android-ci.yml).
2. Selecciona la ejecución más reciente que haya terminado correctamente en `main`.
3. En la sección **Artifacts**, descarga `Prisma-debug-<commit>`.
4. Descomprime el ZIP y localiza `app-debug.apk`.
5. Copia el APK al teléfono e instálalo. Android puede pedir autorización para instalar aplicaciones desde el origen que hayas utilizado para abrirlo.

Este APK utiliza la firma de depuración automática de Android. Sirve para la revisión personal del director; no es el APK oficial firmado con la clave privada de publicación y no debe tratarse como una versión distribuible.

## SDK de compilación y compatibilidad mínima

`compileSdk` usa Android 17 QPR2 (API 37.2), porque las versiones actuales de Compose seleccionadas exigen compilar contra API 37 o posterior. `targetSdk = 36` permanece en Android 16; QPR2 no añade cambios de comportamiento condicionados por target SDK, aunque sí tiene algunos cambios de ejecución que se aplican a todas las apps y deberán revisarse antes de publicar.

El `minSdk = 23` actual es **provisional** y responde al requisito de AndroidX Compose Animation 1.12.1, que declara mínimo API 23. No es todavía una decisión de soporte del producto. La versión mínima de Android y los dispositivos soportados permanecen pendientes en DEC-021 del PRD. No se debe rebajar el valor de minSdk sin cambiar antes a versiones de dependencias compatibles y verificar el resultado.

## Firma y publicaciones

La clave de publicación PKCS12 del director permanece fuera del repositorio. Esta base todavía no configura firma de release ni publica APK firmados. El workflow de CI solo compila el APK debug; no recibe secretos y no utiliza la clave privada.

La firma de release y la automatización de GitHub Releases permanecen como propuesta TEC-002, pendiente de aprobación y de su implementación posterior.

## Estado funcional

La navegación principal entre **Personal**, **Inicio** y **Descubrir** está implementada y fue validada manualmente por el director en su teléfono. En **Personal** ya existe la entrada **Biblioteca**, sin un encabezado redundante de Personal. Biblioteca usa una píldora flotante Películas/Series idéntica a la navegación principal, anclada abajo y centrada; los controles compactos Vistas/Pendientes permanecen bajo la búsqueda, cuya barra continua integra el campo y las acciones. Los estados vacíos son contextuales y la cuadrícula adaptable está preparada para recibir carátulas. **Inicio**, **Biblioteca** y **Descubrir** comparten el campo de búsqueda y el acceso a Ajustes; Filtros aparece solo en Biblioteca y Descubrir y permanece deshabilitado hasta definir BUS-004. La píldora de navegación inferior se oculta al desplazar el contenido hacia abajo y reaparece al desplazarlo hacia arriba. La capa Room v1 contiene siete tablas, DAO y repositorio transaccional. Biblioteca ya observa Room y muestra títulos que tengan datos locales, respetando las secciones Películas/Series y Vistas/Pendientes. Ajustes → TMDB permite guardar la credencial personal cifrada con Android Keystore. El cliente de búsqueda autenticado se conecta a las tres barras compartidas y consulta TMDB únicamente cuando el usuario pulsa **Buscar/Enter**; no realiza peticiones por cada carácter. Descarta resultados de personas y guarda los metadatos resumidos de películas/series en Room. Los resultados se muestran inicialmente en una lista vertical con título y tipo de medio, conservando el orden recibido de TMDB e incluyendo estados básicos de carga, error y lista vacía. La presentación definitiva, las carátulas, la paginación visible y la apertura de la ficha siguen pendientes de BUS-002/DEC-028 y DEC-029. La ficha básica, los carruseles de Inicio y el idioma/fallback siguen pendientes de sus decisiones respectivas.

En **Buscar**, el icono de engranaje de la zona superior abre **Ajustes**. La pantalla principal de Ajustes muestra únicamente la entrada **Apariencia**; al abrirla se accede a su propia pantalla, con tres opciones excluyentes: Automático (sigue el tema de Android), Obsidiana (oscuro) y Cuarzo (claro). Automático es el valor inicial; la preferencia se guarda localmente con Preferences DataStore. La pantalla de inicio de Android se mantiene visible hasta cargar esa preferencia, para que la primera interfaz ya aparezca con el tema guardado. El director confirmó el 2026-12-22 que instaló y validó esta versión en su teléfono, incluida la ausencia del destello negro al iniciar con Cuarzo. La nueva identidad de color utiliza un azul moderado centrado en `#76B5F0` como color de selección en Obsidiana y Cuarzo. Los secundarios y terciarios son azules grisáceos; se sustituyó la combinación de acentos azul petróleo, cian y coral. Se mantienen los fondos neutrales de Cuarzo y la escala gris de Obsidiana con fondo `#121212`. El director instaló la compilación CI #32 y confirmó que el resultado visual está correcto; THE-004 está COMPLETADO. Tipografía, formas, iconografía y estilo de componentes siguen pendientes de definición.

## Validación funcional

La validación visual y funcional la realiza el director del producto en su propio dispositivo Android. El agente no inicia emuladores ni instala la app para probar su interfaz.

Comprobaciones de navegación y Apariencia realizadas y confirmadas por el director:
1. Se verificó que una instalación nueva abre en **Inicio** y conserva la píldora inferior con **Personal**, **Inicio** y **Descubrir**.
2. Se comprobó que el engranaje aparece en la zona superior de **Buscar**.
3. El engranaje abre la pantalla principal de **Ajustes**, con la entrada **Apariencia**.
4. Al abrir **Apariencia**, aparecen Automático, Obsidiana y Cuarzo dentro de su propia pantalla.
5. Las tres opciones aplican el modo correspondiente y la selección se conserva al reiniciar.
6. Con Cuarzo seleccionado, Prisma vuelve a abrir directamente en tema claro, sin destello negro.
7. Automático sigue los cambios del tema claro/oscuro de Android.
8. Atrás desde Apariencia regresa a Ajustes y Atrás desde Ajustes regresa a Buscar.

Validación de la paleta azul moderada: el director instaló el APK de CI #32 y confirmó que el resultado visual general está correcto. THE-004 está COMPLETADO.
La validación visual del incremento de paleta queda confirmada por el director. No se atribuyen comprobaciones individuales adicionales que no se hayan reportado.


El CI valida el Gradle Wrapper, compila el APK debug con `./gradlew :app:assembleDebug` y lo sube como artefacto descargable por 14 días; no arranca emuladores ni ejecuta pruebas instrumentadas.

La firma de release y la publicación siguen fuera del alcance de este incremento.
