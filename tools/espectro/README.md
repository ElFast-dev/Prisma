# Perfil de evaluación de Espectro

## Propósito

Este directorio contiene un perfil cinematográfico personal real autorizado para ayudar a desarrollar, probar y evaluar Espectro.

## Archivo

- `evaluation-profile.json`: perfil normalizado con identidad de catálogo TMDB, listas personales, historial de episodios y valoraciones válidas.

## Uso permitido dentro del proyecto

- Analizar preferencias a partir de interacciones reales.
- Probar modelos locales de recomendación.
- Evaluar predicciones de valoración.
- Comparar resultados y detectar regresiones.
- Diseñar particiones temporales de entrenamiento y evaluación.

## Reglas

1. No tratar este perfil como las preferencias predeterminadas de Prisma.
2. No utilizarlo como perfil inicial para otros usuarios.
3. No incorporarlo a recursos, bases de datos precargadas ni paquetes de producción.
4. No registrar datos personales innecesarios en logs.
5. Excluir los registros sin identidad de catálogo verificable del aprendizaje.
6. Mantener las valoraciones explícitas separadas de las señales implícitas.
7. Separar cronológicamente los datos de entrenamiento y evaluación para evitar fuga de información.

## Integridad del conjunto

El archivo utiliza el esquema propio `prisma.personal-cinema-profile`. Los identificadores de catálogo deben ser positivos; las fechas desconocidas se expresan como `null`; los episodios se enlazan mediante identificadores de serie y episodio diferenciados; las temporadas especiales con número cero se conservan.

## Límites de interpretación

Este conjunto representa una sola persona. Permite evaluación individual, pero no demuestra por sí solo la precisión general de Espectro ni representa a la población de usuarios de Prisma.
