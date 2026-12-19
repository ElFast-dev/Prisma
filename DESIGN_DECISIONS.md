# Decisiones de diseño de Prisma

## Producto

- Nombre: Prisma.
- Plataforma inicial: Android.
- Tres destinos principales: Personal, Inicio y Descubrir.
- El producto está dirigido a múltiples usuarios, no a una sola persona.

## Datos y privacidad

- Modelo local-first.
- Sin cuenta de Prisma ni sincronización remota obligatoria en el alcance aprobado.
- Biblioteca, valoraciones, historial y preferencias son personales y locales.
- La portabilidad debe poder realizarse mediante exportación e importación local.

## TMDB

- Cada usuario introduce su propia credencial.
- Se admiten API Read Access Token y API Key v3.
- La credencial solo se guarda tras validar una respuesta satisfactoria.
- La credencial se cifra con AES-GCM y una clave de Android Keystore.
- No se usa una clave compartida incluida en el APK.

## Espectro

- Motor individual de preferencias y recomendación local.
- Aprende de interacciones que ya forman parte del uso normal.
- No exige cuestionarios ni acciones artificiales.
- Distingue señales implícitas de valoraciones explícitas.
- Las predicciones deben mostrar incertidumbre y nunca convertirse automáticamente en valoraciones reales.
- El perfil personal de evaluación sirve para pruebas individuales, no como perfil universal.

## Interfaz

- Obsidiana es el tema oscuro.
- Cuarzo es el tema claro.
- Sistema es la preferencia inicial.
- La paleta no deriva del nombre Prisma.
- La navegación inferior usa una cápsula única, compacta y sin fondos anidados por destino.
- Las pantallas no muestran títulos grandes, nombres de marca ni subtítulos decorativos.
- El texto de interfaz debe ser funcional y directo; no usar eslóganes ni frases promocionales.

## Repositorio

- main es la rama de referencia.
- El desarrollo se realiza en development.
- No se realizan cambios directos en main ni fusiones sin autorización.
