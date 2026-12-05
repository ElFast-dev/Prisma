# Seguridad de Prisma

Prisma está diseñada para conservar la biblioteca y el perfil cinematográfico en el dispositivo. La seguridad y la privacidad forman parte de la arquitectura, no son tareas posteriores.

## Información sensible

Nunca publiques ni incluyas en commits:

- API Keys o API Read Access Tokens de TMDB.
- Contraseñas, tokens, cookies o credenciales.
- Archivos de firma Android (*.jks, *.keystore) ni sus contraseñas.
- Copias de la base de datos personal, exportaciones o diagnósticos que identifiquen al usuario.
- Comunicaciones privadas de autorización recibidas de terceros.

Las credenciales de TMDB las introduce cada usuario desde Ajustes. Se cifran con AES-GCM; la clave se genera y almacena en Android Keystore. Las preferencias privadas conservan únicamente el IV y el texto cifrado. No se guardan secretos en BuildConfig, recursos, logs ni archivos del repositorio.

## Diseño de privacidad

- La base de datos local será la fuente de verdad para los datos personales.
- No se introducirá telemetría ni analítica remota sin una decisión expresa.
- Espectro procesará las señales personales en el dispositivo.
- Los registros no deberán imprimir credenciales ni URLs autenticadas.
- Las exportaciones deberán ser explícitas y comprensibles para el usuario.
- La protección del Keystore no garantiza confidencialidad mientras el secreto está descifrado y en uso en un proceso comprometido.

## Reportar una vulnerabilidad

No abras un issue público con credenciales, datos personales o detalles explotables. Utiliza la función privada de reporte de vulnerabilidades de GitHub si está habilitada para el repositorio; de lo contrario, contacta al propietario mediante un canal privado.

No se ha establecido un SLA de seguridad ni un programa de recompensas.
