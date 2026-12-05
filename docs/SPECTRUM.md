# Espectro — especificación del motor de preferencias

## Objetivo

Espectro modela el gusto cinematográfico individual y estima la valoración que el usuario podría dar a una película o serie que todavía no ha valorado.

La puntuación predicha es una estimación personal, no una nota objetiva sobre la calidad de la obra.

## Señales de aprendizaje

### Señales explícitas principales

- Valoración personal de 1 a 10.
- Correcciones o cambios de valoración.
- Revaloraciones, si se decide que deben tener un efecto distinto.
- Preferencias expresas del usuario, si en el futuro se habilitan.

### Señales contextuales

- Tipo de obra: película o serie.
- Géneros y subgéneros disponibles.
- Palabras clave y temas.
- Dirección, guion y reparto.
- Década, año, país e idioma original.
- Duración y número de episodios/temporadas cuando proceda.
- Franquicia, colección y relaciones entre títulos.

Los metadatos son descriptores imperfectos. No deben confundirse con una explicación causal de por qué una persona disfruta una obra.

## Lo que NO debe interpretarse como valoración

- Pendiente no es positivo ni negativo.
- Vista sin puntuación no es una puntuación neutral.
- Añadir a una lista no es necesariamente una señal de gusto.
- Una predicción anterior no debe reutilizarse como si fuera una valoración real.
- Un título recomendado y no abierto no expresa rechazo.

## Modelo incremental propuesto

### Etapa 1 — Perfil interpretable

Calcular distribución de puntuaciones, afinidad por atributos y nivel de evidencia disponible. Usar regularización o suavizado para evitar conclusiones extremas con pocos ejemplos.

### Etapa 2 — Representación de obras

Construir vectores de características a partir de metadatos normalizados. Evitar que atributos de alta cardinalidad, como actores o palabras clave, dominen por frecuencia accidental.

### Etapa 3 — Predicción híbrida

Combinar:
- Afinidad agregada por atributos.
- Similitud con títulos valorados.
- Un predictor supervisado ligero cuando haya suficientes valoraciones.
- Señales de popularidad únicamente como contexto de descubrimiento, nunca sustituyendo el gusto personal.

La mezcla exacta se decidirá tras tener datos de ejemplo y una evaluación reproducible. No se fijarán pesos arbitrarios como si estuvieran demostrados.

### Etapa 4 — Confianza y explicaciones

Cada predicción debe mostrar:
- Puntuación estimada.
- Confianza o intervalo de incertidumbre.
- Cantidad y calidad de evidencia disponible.
- Factores relevantes que han contribuido a la estimación.

Si la evidencia es insuficiente, mostrar “Todavía no hay datos suficientes” en vez de una cifra engañosamente precisa.

## Frío inicial

Al principio habrá pocas valoraciones. En ese estado:
- Usar un perfil provisional y de baja confianza.
- Priorizar diversidad de recomendaciones para aprender de gustos diferentes.
- No inferir aversiones a partir de ausencia de valoraciones.
- Comunicar que la predicción mejora con el historial.

## Evaluación

Espectro debe evaluarse antes de declarar que predice bien.

- Separar entrenamiento y validación por tiempo cuando sea posible.
- No entrenar con una valoración que luego se use como objetivo de evaluación.
- Medir MAE y RMSE para error de puntuación.
- Medir cobertura y calibración de confianza.
- Comparar contra baselines simples (media personal, media por género y similitud básica).
- Registrar la versión del algoritmo utilizada para cada evaluación.
- Comprobar si las recomendaciones generan diversidad y no repiten siempre el mismo perfil.

No se deben presentar métricas sin datos reales ni fabricar resultados experimentales.

## Privacidad y control

Todo el perfil se procesa localmente. El usuario debe poder inspeccionar, reiniciar o reconstruir el perfil sin perder su biblioteca. La información derivada debe poder recalcularse desde datos personales de origen.

## Evolución del modelo

El motor tendrá una versión explícita y migraciones para su representación interna. Los cambios de algoritmo se compararán con la versión anterior en un conjunto de evaluación antes de convertirse en predeterminados.
