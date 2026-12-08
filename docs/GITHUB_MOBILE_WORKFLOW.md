# Desarrollo y pruebas de Prisma desde el teléfono mediante GitHub

**Estado:** procedimiento operativo  
**Restricción:** el propietario solo dispone de un teléfono Android.  
**Repositorio público:** https://github.com/ElFast-dev/Prisma

## 1. Regla

El propietario no necesita un ordenador ni herramientas locales de desarrollo. El código, PRD, documentación, historial, revisiones y entregas están en GitHub. GitHub Actions compila el APK.

El teléfono se utiliza para consultar el repositorio, descargar el artefacto, extraer el APK, instalarlo, probar los flujos y compartir feedback en este chat.

No pedir Android Studio, PC, Gradle, Java, ADB ni compilación local.

## 2. Ciclo de desarrollo

1. Consultar PRD.md e identificar IDs afectados.
2. Revisar el registro de descubrimiento y la especificación relacionada.
3. Elegir un incremento pequeño con mejora visible o funcional.
4. Implementar en rama GitHub y actualizar el PRD si cambia alcance o comportamiento.
5. GitHub Actions ejecuta compilación, unit tests y lint.
6. Para un hito funcional evaluable, generar APK con checksum e instrucciones.
7. Compartir aquí ejecución, commit, APK y qué probar.
8. Recibir feedback del propietario; registrar los cambios aceptados y continuar.

No se requiere aprobación separada para cada corrección técnica compatible con un requisito confirmado.

## 3. Descargar e instalar APK desde Android

El artefacto de GitHub Actions se descarga como ZIP. En el teléfono:

1. Abrir el enlace de la ejecución de Actions compartido en el chat.
2. Descargar el artefacto de Prisma.
3. Abrir el ZIP con el gestor de archivos y extraer el APK.
4. Abrir el APK e instalarlo. Android puede pedir autorización para instalar desde el navegador o gestor de archivos: habilitarla solo para la fuente utilizada.
5. Abrir Prisma y recorrer los puntos de prueba indicados en la entrega.

El enlace de la ejecución identifica commit, resultado y artefacto. Los artefactos son temporales; el workflow debe retenerlos el máximo permitido para el repositorio público. No presentar un artefacto temporal como descarga permanente.

## 4. Firma y actualizaciones

Un APK debug está firmado para poder instalarse. No se debe asumir que la clave debug de una ejecución de CI coincide con la de otra. Si Android detecta conflicto de firma, puede ser necesario desinstalar la versión anterior antes de instalar otra debug. La desinstalación borra los datos locales.

Mientras el prototipo no gestione datos personales persistentes, esto es aceptable para builds de evaluación. Antes de distribuir versiones cuyos datos deban conservarse entre actualizaciones, se configurará una clave de firma estable y protegida, fuera del repositorio. Nunca se incluirá esa clave en un artefacto público.

Las primeras builds de evaluación no se deben presentar como Releases estables.

## 5. Pruebas proporcionadas, no infinitas

**Comprobaciones automáticas habituales:** compilar, unit tests relevantes y lint.

**Comprobación manual en teléfono cuando el cambio lo requiera:**
- instala y abre;
- flujo principal afectado;
- Atrás/navegación si cambió;
- persistencia tras cerrar/abrir si cambió almacenamiento;
- breve regresión en la pantalla directamente relacionada.

No repetir todo el plan manual por cada cambio menor. No dejar abierto un ciclo por detalles marginales que no impiden evaluar el siguiente incremento.

Una ronda termina cuando el APK instala y abre, el flujo afectado funciona, las reglas de datos relacionadas pasan y no aparece una regresión importante. Si falla, corregir y volver a probar solo el área afectada más su regresión necesaria.

## 6. Cada entrega funcional al propietario debe incluir

- ejecución de GitHub Actions;
- versión o identificador del build;
- commit fuente;
- resultado de build, unit tests y lint;
- checksum SHA-256 del APK;
- instrucciones breves para instalación móvil;
- cambios visibles y flujos que conviene probar;
- limitaciones conocidas.

Una entrega solo documental no requiere APK. Un hito de código que cambie la app y merezca evaluación debe producirlo.

## 7. Actions y Releases

- Los artefactos Actions sirven para probar builds intermedias y caducan.
- GitHub Releases sirve para versiones estables y sus adjuntos son públicos.
- Release: versión, changelog, APK firmado, SHA-256 y revisión.
- Primera publicación de distribución y operaciones públicas sensibles requieren aprobación expresa.
