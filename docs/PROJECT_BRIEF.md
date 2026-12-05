# Prisma — definición del producto

## Visión

Prisma es una aplicación Android cinematográfica de uso personal que combina una biblioteca privada, un catálogo de descubrimiento y un modelo local que aprende las preferencias del usuario.

No es solamente un registro de títulos vistos. Su propuesta central es que el historial de decisiones del usuario se convierta en una representación cada vez más útil de su gusto cinematográfico.

## Usuarios y contexto

- Usuario principal: propietario de la biblioteca.
- Distribución: repositorio público y versiones gratuitas mediante GitHub Releases.
- Monetización: no prevista.
- Plataforma inicial: Android.
- Cuenta o backend propio: no necesarios para el alcance inicial.

## Necesidades que cubre

1. Recordar qué películas y series se han visto.
2. Mantener una lista de obras pendientes.
3. Valorar cada obra en una escala personal de 1 a 10.
4. Registrar varios visionados de una misma obra.
5. Descubrir obras y consultar sus detalles.
6. Organizar el contenido en listas y consultar actividad.
7. Comprender patrones personales de preferencia.
8. Obtener recomendaciones y predicciones explicables.

## Navegación principal

La navegación persistente tiene tres destinos, de izquierda a derecha:

- **Personal:** biblioteca, calendario, listas, perfil cinematográfico y estadísticas.
- **Inicio:** búsqueda y resumen útil de actividad, sugerencias y Espectro.
- **Descubrir:** búsqueda, filtros, selector Películas/Series y cuadrícula visual de carátulas.

Inicio ocupa el centro visual de la píldora inferior mediante un botón circular.

## Alcance funcional inicial

### Biblioteca

- Agregar una película o serie.
- Estado Pendiente o Vista.
- Valoración personal de 1 a 10.
- Fecha y registro de cada visionado.
- Notas personales opcionales.
- Acceso a la biblioteca sin conexión.

### Descubrir

- Buscar títulos en el catálogo TMDB.
- Cambiar entre películas y series.
- Filtrar resultados.
- Ver detalles y créditos principales.
- Agregar a la biblioteca desde resultados o detalles.

### Personal

- Biblioteca con filtros por estado y tipo.
- Calendario de visionados.
- Listas personalizadas.
- Perfil cinematográfico derivado de valoraciones.
- Estadísticas de actividad y distribución de puntuaciones.

### Espectro

- Perfil de preferencias incremental.
- Similitud y afinidad por atributos.
- Predicción de puntuación para títulos no valorados.
- Confianza e incertidumbre.
- Evaluación local del rendimiento del modelo.

## Fuera del alcance inicial

- Backend propio.
- Registro de usuarios.
- Sincronización entre dispositivos.
- Feed social, seguidores o comentarios públicos.
- Streaming o reproducción de películas.
- Suscripciones y monetización.
- Recomendaciones impulsadas únicamente por popularidad.
- Entrenamiento remoto con datos personales.

Estas funciones no quedan prohibidas para siempre; simplemente no son necesarias para validar el producto principal.

## Criterios de aceptación del producto

- La biblioteca se abre sin conexión.
- Una valoración se conserva después de cerrar y reabrir la aplicación.
- Un refresco de TMDB no altera información personal.
- La ausencia temporal de TMDB no inutiliza la aplicación.
- El usuario puede exportar y recuperar sus datos.
- Espectro diferencia los títulos pendientes de las valoraciones explícitas.
- Las predicciones muestran incertidumbre y pueden evaluarse contra valoraciones reales.
