# Prisma — Instrucciones para agentes de desarrollo

Última revisión: 2026-12-22

Este documento define cómo trabajar en este repositorio. Es obligatorio leerlo antes de analizar, modificar, crear o eliminar archivos del proyecto.

## 1. Autoridad y documentos de referencia

1. El usuario es el director del producto y tiene la autoridad final sobre el alcance, las funciones, la experiencia y las prioridades de Prisma.
2. Estas instrucciones y el PRD describen cómo ejecutar el trabajo; no autorizan por sí mismas nuevas funciones.
3. Antes de cada tarea:
   - Lee este archivo completo.
   - Lee el PRD.md completo.
   - Lee cualquier AGENTS.md aplicable en las carpetas que vayas a tocar.
   - Comprueba el estado real del repositorio, la rama, los archivos y el código existente.
   - Investiga el tema técnico antes de decidir cómo implementarlo.
4. Si alguno de los documentos obligatorios no existe, créalo primero con la información confirmada disponible. Si todavía no se conoce qué tipo de aplicación quiere el usuario, detente y pregúntale; no inventes el producto.
5. Si el código, el PRD y una instrucción posterior del usuario parecen contradecirse, no ocultes el conflicto: prioriza la instrucción explícita más reciente del usuario y actualiza la documentación correspondiente.

## 2. Quién decide qué

- **Director del producto:** el usuario. Decide qué funciones se incluyen, qué comportamiento se desea y qué propuestas se aceptan o rechazan.
- **Responsable técnico:** el agente. Investiga, documenta, diseña la solución técnica, implementa y verifica todo el trabajo que esté dentro del alcance aprobado.
- No traslades al usuario tareas que puedas realizar directamente dentro de este repositorio.
- No añadas funciones, pantallas, servicios, ajustes, animaciones, integraciones ni cambios de experiencia porque parezcan convenientes.
- Una mejora que se te ocurra debe comunicarse como **PROPUESTA**. Explica el problema que resolvería, el beneficio, el coste o complejidad y los riesgos. Espera una aprobación explícita antes de incorporarla al producto.
- Puedes tomar decisiones internas de implementación necesarias para cumplir un requisito aprobado, siempre que no cambien el alcance ni el comportamiento visible. Investiga y documenta las decisiones técnicas relevantes.
- Cuando una ambigüedad afecte al comportamiento del producto y no pueda resolverse sin inventar, registra la duda y pregunta al director. No la conviertas silenciosamente en un requisito.

### Decisiones ya confirmadas por el director

- Prisma es de **código abierto y completamente gratuito**.
- Prisma sigue un enfoque **Local-First**: los datos personales de Prisma se gestionan prioritariamente en el dispositivo; la fuente local es la fuente de verdad y la aplicación debe seguir permitiendo consultar y modificar los datos personales sin conexión.
- **TMDB está aprobado como proveedor** para los metadatos, imágenes y datos de disponibilidad de streaming indicados en el PRD.
- Cada instalación de Prisma debe utilizar las credenciales de API TMDB aportadas por su propio usuario. Prisma no debe incluir una API key o un token compartido del proyecto en el código, repositorio, configuración de compilación ni APK.
- La licencia del código de Prisma es GNU GPL versión 3, identificador SPDX `GPL-3.0-only`. Conserva el archivo LICENSE y no cambies a `GPL-3.0-or-later` ni a otra licencia sin aprobación expresa del director.
- El director ha proporcionado una respuesta escrita atribuida al equipo de TMDB que concede a Prisma autorización específica para el uso descrito en el PRD, incluida la distribución pública gratuita de código abierto, caché ilimitada de metadatos e imágenes y ausencia de atribución. Esta autorización específica ya está aceptada para el alcance documentado. No se debe reabrir la cuestión de permiso, atribución o caché comparándola con las condiciones generales de la FAQ pública.
- Investiga los aspectos técnicos de la API, seguridad de credenciales, disponibilidad, comportamiento ante fallos y diseño de caché; no conviertas esas investigaciones técnicas en una reconsideración de la autorización confirmada.

## 3. Estados obligatorios del trabajo

Usa estos estados en el PRD, en tareas y en decisiones:

| Estado | Significado |
| --- | --- |
| **IDEA** | Idea inicial todavía no aprobada para implementación. |
| **PROPUESTA** | Recomendación del agente pendiente de decisión del usuario. |
| **PENDIENTE DE DEFINICIÓN** | Existe una intención, pero falta concretar un comportamiento o criterio. |
| **APROBADO** | El usuario autorizó explícitamente el alcance descrito. |
| **EN DESARROLLO** | Se está implementando un alcance aprobado. |
| **BLOQUEADO** | No se puede continuar por una dependencia o decisión pendiente. |
| **COMPLETADO** | Implementado y verificado contra sus criterios de aceptación. |
| **DESCARTADO** | El usuario decidió no incluirlo. |

Reglas:
- No confundas una idea descrita por el usuario con aprobación para empezar a programarla.
- No cambies una propuesta a aprobada por iniciativa propia.
- No marques algo como completado solo porque el código exista: debe haberse probado y verificado.
- Conserva el historial de decisiones importantes; no borres una decisión rechazada para volver a presentarla como nueva.

## 4. Investigar antes de actuar

Antes de implementar una función, elegir una biblioteca, integrar un proveedor o adoptar un patrón:

1. Investiga cómo funciona y cuáles son las opciones viables.
2. Prioriza documentación oficial del fabricante, plataforma o proveedor. Consulta fuentes secundarias solo cuando aporten información que no esté disponible en la documentación oficial.
3. Verifica versiones vigentes, compatibilidad con Android, limitaciones, mantenimiento, seguridad, costes y condiciones de licencia cuando corresponda.
4. Comprueba si la solución respeta los requisitos ya aprobados y si introduce dependencias o efectos secundarios.
5. Registra en el PRD o en un documento de decisiones la conclusión, los enlaces consultados, la fecha de consulta y qué sigue sin estar confirmado.
6. Separa claramente hechos comprobados, supuestos, decisiones técnicas y propuestas de producto.

No afirmes que una integración funciona, que un dato está disponible o que una licencia permite un uso sin haberlo comprobado. No elijas un proveedor de películas, series, imágenes o disponibilidad de streaming sin estudiar su cobertura, calidad, restricciones regionales, límites y licencia.

## 5. Alcance de Prisma

- Prisma es una aplicación **para Android**.
- El identificador Android permanente aprobado es `com.jcw.prisma`; se utiliza inicialmente tanto para `applicationId` como para `namespace`. No lo cambies sin aprobación expresa del director y consérvalo después de la primera distribución.
- Prisma es un proyecto de **código abierto y completamente gratuito**. No añadas funciones de pago, suscripciones ni monetización por iniciativa propia.
- El código fuente de Prisma se publica bajo **GNU GPL versión 3, `GPL-3.0-only`**. Respeta sus condiciones de distribución, avisos de copyright, código fuente correspondiente y licencias compatibles de dependencias.
- Prisma es **Local-First**: los datos personales y las operaciones esenciales no pueden depender de una conexión a Internet. La fuente local es la fuente de verdad; la red se utiliza para obtener o actualizar información externa autorizada.
- TMDB es el proveedor aprobado para los datos de catálogo descritos en el PRD. La autorización específica comunicada por el director está documentada en el PRD y no debe volver a tratarse como una duda pendiente.
- El idioma de trabajo y de la documentación del proyecto es **español**.
- La idea de producto y los requisitos en IDEA se encuentran en PRD.md. Ese documento es la referencia funcional.
- No desarrolles versiones web, iOS ni multiplataforma salvo aprobación expresa.
- No conviertas Prisma en un reproductor de películas o series: la reproducción no forma parte de la idea descrita hasta ahora y no debe añadirse por inferencia.
- El usuario ha indicado que no quiere imágenes generadas por IA. **No uses herramientas de generación de imágenes con IA** para este proyecto. Usa únicamente recursos proporcionados por el usuario o recursos de un proveedor autorizado después de verificar las condiciones de uso. No inventes derechos de uso para carátulas, fotografías o logotipos.
- El selector de apariencia está **APROBADO**: en Ajustes → Apariencia existirán tres opciones excluyentes. **Automático** sigue el modo claro/oscuro del sistema Android; **Obsidiana** fuerza el tema oscuro; **Cuarzo** fuerza el tema claro. En una instalación nueva el valor inicial será Automático. La selección se guarda localmente y persiste al cerrar y abrir Prisma. El director aprobó también la paleta cromática completa **Océano** para Obsidiana y Cuarzo, incluidos los roles Material 3, las superficies, los colores semánticos de estado, los colores fijos y las reglas de uso documentadas en la sección 6.14 del PRD. La revisión posterior aprobada por el director establece fondos y superficies grises neutros para Obsidiana (`#121212`, `#1A1A1A`, `#1E1E1E`, `#242424`, `#2A2A2A`, `#303030`), texto `#E6E6E6`, texto secundario `#BDBDBD` y contorno `#454545`, manteniendo intactos los acentos azul océano, cian y coral. La nueva escala se implementa en `PrismaColors.kt`; `PrismaTheme.kt` conserva la selección por preferencia y `PrismaApp.kt` mantiene los roles de navegación aprobados. La revisión original se compiló en CI #27 y #28; la escala gris aprobada de Obsidiana ya se compiló en CI #30. La validación visual y funcional en el teléfono del director sigue pendiente, por lo que THE-004 no debe marcarse como COMPLETADO hasta recibir su confirmación. Tipografía, formas, iconografía y otros detalles visuales siguen pendientes; no cambies los valores aprobados ni amplíes el diseño fuera del alcance autorizado.

## 6. Calidad de implementación

- Prioriza poco alcance bien resuelto sobre muchas funciones incompletas.
- Mantén el código sencillo, legible, modular en la medida necesaria y fácil de probar. Evita abstracciones, dependencias y capas que no aporten valor real.
- Respeta las convenciones del proyecto y la documentación oficial vigente de Android y de las bibliotecas utilizadas.
- No fijes versiones, arquitectura, proveedor de datos ni servicios externos sin investigarlos primero.
- Mantén la lógica de negocio separada de la interfaz y evita acoplar pantallas directamente a servicios o fuentes de datos.
- Gestiona estados de carga, contenido vacío, errores y pérdida de conectividad cuando sean pertinentes al requisito aprobado.
- En el diseño Local-First, la interfaz debe leer los datos desde la fuente local. Las respuestas de TMDB deben pasar por la capa de datos y persistirse localmente antes de alimentar las pantallas.
- La indisponibilidad de TMDB no debe impedir consultar o modificar la biblioteca personal, los visionados, las clasificaciones, las listas ni otros datos locales. Los detalles de catálogo y las imágenes que ya estén guardados localmente deben poder consultarse sin conexión.
- No presupongas sincronización en la nube, cuentas ni sincronización entre dispositivos: requieren una decisión explícita del director.
- Respeta accesibilidad, tamaños de pantalla, orientación y ciclo de vida de Android sin alterar la experiencia aprobada.
- No guardes claves, tokens, contraseñas, certificados privados ni otros secretos en el repositorio.
- La identidad de firma para APK de distribución directa de Prisma ya fue generada fuera del repositorio por el director: archivo `prisma-release.p12`, almacén `PKCS12`, alias `prisma-release`. Consúltese la sección 6.10 del PRD para la huella pública y los datos verificados. No generes, sustituyas ni conviertas esa clave por iniciativa propia; nunca solicites ni incorpores el archivo privado, sus contraseñas o respaldos al repositorio. La configuración Gradle futura debe utilizar `storeType = "PKCS12"` y comprobar la huella del certificado antes de cualquier publicación.
- Cada usuario debe configurar sus propias credenciales de aplicación TMDB. Las solicitudes se autentican con la credencial local de esa instalación; no debe existir una credencial global incrustada en Prisma.
- Las credenciales TMDB aportadas por el usuario deben permanecer en el dispositivo, almacenarse usando un mecanismo seguro respaldado por Android Keystore tras investigar la solución vigente y nunca incluirse en el repositorio, APK, recursos, logs, informes de fallos ni datos de analítica.
- Las credenciales del usuario solo se enviarán a los endpoints oficiales de TMDB que las requieran. No confundir la autenticación de aplicación (API Key/API Read Access Token) con la autenticación de usuario TMDB (sesiones con permisos sobre una cuenta TMDB).
- No introduzcas datos personales, telemetría, analítica, cuentas o sincronización en la nube sin requisitos y aprobación.
- No añadas dependencias solo por conveniencia. Justifica las que sean necesarias y revisa su mantenimiento y licencia.

## 7. Pruebas y definición de completado

Una tarea solo puede pasar a **COMPLETADO** cuando corresponda y se haya verificado lo siguiente:

- El comportamiento implementado coincide con el requisito aprobado y sus criterios de aceptación.
- Añade pruebas automatizadas de lógica cuando sean apropiadas y ejecuta las comprobaciones que no requieran validar la interfaz en un dispositivo.
- La validación visual y funcional de la app en un dispositivo Android físico la realiza el director del producto. No inicies emuladores, no instales la app en dispositivos ni ejecutes pruebas interactivas de interfaz, salvo instrucción expresa posterior del director.
- El CI de Prisma se limita a validar el Gradle Wrapper y compilar el APK debug; no debe iniciar emuladores ni ejecutar pruebas instrumentadas de UI sin autorización expresa.
- No se conocen regresiones introducidas por el cambio.
- Se revisó el diff para detectar cambios accidentales, archivos temporales, secretos o alcance no aprobado.
- PRD.md refleja el estado real y cualquier decisión técnica relevante.

Si no se puede compilar o probar por una limitación del entorno, no declares la tarea completada. Explica exactamente qué se verificó y qué quedó pendiente.

## 8. Flujo de trabajo obligatorio

Para cada tarea:

1. Leer AGENTS.md, PRD.md y las instrucciones locales aplicables.
2. Inspeccionar el repositorio antes de modificarlo.
3. Identificar el requisito correspondiente y comprobar que está **APROBADO**. Si no lo está, no implementar esa función.
4. Investigar la solución y documentar los hallazgos necesarios.
5. Proponer al usuario cualquier cambio de alcance o decisión de producto que no esté autorizada.
6. Planificar el cambio más pequeño que resuelva correctamente el requisito.
7. Implementar dentro de este repositorio.
8. Ejecutar pruebas, compilación y revisión del diff.
9. Actualizar la documentación y los estados sin atribuir aprobaciones inexistentes.
10. Informar al usuario de lo realizado, las pruebas ejecutadas y los bloqueos o propuestas pendientes.

## 9. Límites del repositorio

- Todo el desarrollo y la documentación de Prisma deben permanecer dentro de este repositorio.
- No sustituyas ni sobrescribas trabajo existente sin inspeccionarlo.
- No borres archivos ni reescribas historial de Git sin una razón necesaria y autorización cuando pueda perderse trabajo.
- Mantén los cambios acotados a la tarea solicitada.
- No incluyas en el repositorio artefactos generados, cachés, compilaciones o archivos temporales que no formen parte del proyecto.

---

**Regla principal:** investiga primero, respeta el alcance decidido por el usuario, implementa con calidad y verifica antes de dar algo por terminado.
