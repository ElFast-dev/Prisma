# Prisma — diseño propuesto de Espectro v1 y evaluación local

**Estado:** propuesta de algoritmo de referencia; no se han aprobado pesos, umbrales ni modelo predictivo.  
**Fecha de investigación:** 6 de diciembre de 2026.  
**Alcance:** una persona usuaria, perfiles locales independientes para Películas y Series, sin telemetría remota ni entrenamiento obligatorio.

Este documento convierte el objetivo de Espectro en un plan técnico evaluable. No selecciona un modelo complejo por anticipado: establece señales, límites de interpretación, una línea base explicable y criterios con los que decidir si una versión posterior realmente mejora.

## 1. Qué debe conseguir Espectro

Espectro tiene cuatro responsabilidades distintas:
1. Construir un perfil local de preferencias de películas y otro de series.
2. Ordenar descubrimientos útiles según ese perfil.
3. introducir diversidad y descubrimientos valiosos fuera de las preferencias más evidentes.
4. estimar una posible clasificación personal de 1 a 10 cuando existan suficientes datos para sostenerla.

No debe confundirse:
- el catálogo de TMDB con el perfil personal;
- la popularidad pública con el gusto del propietario;
- el consumo con satisfacción;
- el volumen de actividad con la certeza de una inferencia;
- una recomendación con una promesa de que gustará.

## 2. Principios no negociables

- **Aprendizaje pasivo:** la aplicación aprende de acciones naturales. No crea cuestionarios, rachas de clasificación ni misiones obligatorias.
- **Local:** eventos, perfil, inferencias, modelo y evaluación permanecen en el dispositivo.
- **Separación por tipo:** las características y preferencias de películas no se trasladan automáticamente a series, ni al revés.
- **Evidencia graduada:** una clasificación personal es una señal más directa que añadir a Pendientes; abrir una ficha es una señal muy débil.
- **Ausencia no es rechazo:** un título sin interacción no representa una nota baja.
- **Tiempo sin borrado:** reconocer interés reciente sin olvidar el patrón de largo plazo.
- **Explicabilidad:** cada recomendación o inferencia debe poder justificarse con atributos y eventos reconocibles.
- **Medición real:** no afirmar mejora sin comparar contra una línea base y datos que no se utilizaron para ajustar el modelo.

## 3. Señales y semántica

| Señal local | Qué observa | Interpretación permitida | Lo que no demuestra |
|---|---|---|---|
| Rating personal 1–10 | Evaluación explícita | Señal principal de satisfacción positiva/negativa | Que el usuario siempre puntuará igual en el futuro |
| WatchEvent | Visionado registrado | Exposición/consumo confirmado; señal de interés mayor que una apertura | Satisfacción inequívoca |
| Repetición | Más de un WatchEvent del mismo título | Interés sostenido o valor de revisita; evidencia adicional | Que todas las repeticiones sean por gusto |
| Pendientes | Intención de ver | Interés o intención débil | Que se haya visto o que guste |
| Abrir ficha | Consulta de detalles | Curiosidad débil | Agrado |
| Buscar un título | Intención de localizarlo | Interés contextual | Satisfacción |
| Quitar de Pendientes | Retirar una intención | La intención ya no está activa | Desagrado, salvo que el usuario lo indique expresamente |
| Sin interacción | No hay señal | Desconocido | Nota 1/10 o rechazo |

Una señal debe incluir su tipo de contenido y fecha. No incrementar artificialmente la confianza por registrar muchas aperturas consecutivas de la misma ficha.

## 4. Modelo de datos lógico

No implica crear todavía estas tablas o clases exactas; son límites semánticos para el diseño de Room.

### InteractionEvent

Atributos conceptuales:
- identificador interno único;
- identificador de MediaItem y tipo (MOVIE/TV);
- acción normalizada (DETAIL_OPENED, SEARCHED, ADDED_PENDING, WATCHED, RATED, etc.);
- fecha/hora del evento y fecha local de calendario cuando corresponda;
- origen de interacción (Inicio, Descubrir, Biblioteca, ficha);
- datos mínimos de contexto necesarios para reconstruir el significado.

Evitar registrar texto sensible que no sea necesario. La actividad de búsqueda no necesita almacenar cada carácter escrito; es suficiente el tipo de evento y, cuando corresponda, el identificador del título seleccionado.

### ProfileSignal

Se deriva de eventos y ratings:
- fuente y evento de origen;
- valor normalizado;
- fuerza/categoría semántica de la señal;
- fecha;
- tipo de contenido;
- estado de reversión si se corrige o elimina el evento original.

### TasteProfile

Dos perfiles separados:
- MovieTasteProfile.
- TvTasteProfile.

Cada perfil contiene:
- preferencias observadas por característica;
- afinidades inferidas;
- preferencia de largo plazo;
- interés reciente;
- volumen y diversidad de evidencia;
- limitaciones y explicaciones;
- versión del algoritmo que produjo el resultado.

### Prediction

Debe conservar:
- título y tipo;
- valor previsto si existe;
- versión del modelo;
- fecha de cálculo;
- confianza/estado cualitativo de suficiencia;
- componentes explicables que influyeron en la estimación.

Una predicción anterior no se debe mostrar como si fuese una nota personal posterior. Cuando el usuario emite una calificación, esa nota real prevalece y permite evaluar la predicción guardada.

## 5. Representación del contenido

La primera versión puede utilizar atributos de TMDB que ya están disponibles localmente:
- género;
- década/año;
- país de producción/origen;
- idioma original;
- directoría/creadores y reparto cuando el crédito esté disponible;
- colección/franquicia para películas cuando corresponda;
- atributos propios de televisión, como cadenas, temporadas o estructura episódica, solo cuando sean útiles y completos.

No todos los atributos deben tener el mismo peso. Los metadatos incompletos no deben convertirse en un atributo negativo. Una película sin país registrado no es una película «sin afinidad con tu país».

Los identificadores canónicos de TMDB se conservan para desduplicar títulos. Los nombres traducidos sirven para mostrar; no para crear características distintas de una misma entidad.

## 6. Perfil: largo plazo y actualidad

Mantener dos vistas temporales:
- **Preferencias habituales:** evidencia acumulada, estable y corregible.
- **Interés reciente:** actividad y valoraciones recientes con una ventana temporal o decaimiento controlado.

La actualidad puede alterar el orden de una recomendación, pero no debe borrar la preferencia histórica. Una pausa de uso no reduce el conocimiento ya reunido. La ausencia de eventos recientes puede bajar la certeza de «lo que te interesa ahora», no el conocimiento de toda tu trayectoria.

## 7. Línea base recomendada

No comenzar con redes neuronales, modelos generativos ni entrenamiento complejo. Para una sola persona y un historial inicialmente pequeño, conviene implementar primero una línea base interpretable.

### 7.1 Perfil por características

Para cada atributo (por ejemplo, género o década), calcular:
- cuántos títulos distintos aportan evidencia;
- cuántos ratings personales existen;
- distribución de puntuaciones personales;
- visionados confirmados y repeticiones;
- evidencia reciente y de largo plazo;
- incertidumbre por muestra pequeña.

Las clasificaciones son las señales directas de satisfacción, pero mantienen su contexto: MediaRating expresa una valoración global del título; WatchEvent.ratingScore expresa la valoración de un visionado concreto. El segundo no se copia al primero ni se promedian a ciegas. Los visionados informan exposición, las repeticiones indican revisita, y Pendientes/aperturas siguen siendo señales de interés, no ratings positivos. Un WatchEvent sin rating no es una nota cero.

### 7.2 Evitar conclusiones por muestras pequeñas

No elegir «género favorito» por el conteo bruto de títulos. La regla debe considerar MediaRating, notas por WatchEvent, número de títulos independientes, consistencia y comparación con la media personal, sin contar dos veces una misma clasificación como dos títulos independientes.

Una media de 9 basada en un único título debe mostrarse como observación, no como preferencia estable. Una muestra de muchas películas vistas pero sin ratings puede describir hábitos de consumo, no un gusto probado.

### 7.3 Estimación de calificación

Propuesta técnica a validar:
- partir de la media personal de calificaciones del tipo correspondiente;
- ajustar la estimación mediante características del título (géneros, década, idioma, país y otros atributos con evidencia);
- aplicar regularización o contracción hacia la media personal cuando una característica tenga pocos ejemplos;
- no emitir una cifra cuando la muestra sea insuficiente;
- guardar la predicción antes de que el usuario califique el título, para que la evaluación posterior no utilice información futura.

No fijar aquí coeficientes ni umbrales. Deben ajustarse con validación temporal, compararse con la media personal constante y comprobarse en perfiles escasos, variados y sesgados.

Cuando no sea fiable, la interfaz debe mostrar «Todavía no tengo suficiente información para estimar tu nota» o una explicación similar, en lugar de inventar 7,4/10.

## 8. Recomendación y ordenación

Separar el proceso en etapas:

1. **Recuperación de candidatos:** consultar TMDB con el tipo activo y los filtros; completar con metadatos guardados. No mezclar películas y series.
2. **Exclusiones personales:** evitar resultados duplicados y aplicar reglas acordadas para títulos ya vistos, pendientes o descartados. La política exacta de reaparición queda pendiente.
3. **Afinidad personal:** puntuar la coincidencia con las preferencias observadas, sin confundir popularidad con afinidad.
4. **Calidad y disponibilidad de datos:** tratar de forma prudente valores TMDB y metadatos incompletos. La puntuación de TMDB no debe convertirse en una predicción personal.
5. **Reordenación por diversidad:** evitar una página dominada por un solo género, década o franquicia.
6. **Exploración controlada:** reservar espacio para propuestas nuevas pero razonables, apoyadas por alguna señal de relevancia.
7. **Explicación:** mostrar el motivo solo cuando haya una señal real que lo sostenga.

### Relevancia, diversidad y serendipia

Una buena lista no debe ser una repetición exacta del historial. La investigación reciente sobre serendipia en recomendadores sintetiza el objetivo como equilibrio entre relevancia, novedad e inesperado valioso, y advierte que las métricas automáticas no sustituyen la experiencia subjetiva.

Para Prisma, la política recomendada es una combinación conservadora:
- la mayor parte de las sugerencias debe mantener afinidad plausible;
- una parte menor puede explorar géneros, países, décadas o creadores menos conocidos por el perfil;
- no incluir rarezas por el mero hecho de ser raras;
- alternar atributos para que el carrusel no parezca clonado;
- no afirmar que una recomendación es «sorprendente» sin que haya un contraste explicable con el historial.

La proporción exacta entre familiaridad y exploración se calibrará; no fijar porcentajes sin revisar resultados.

## 9. Evaluación local de Espectro

### 9.1 Separar dos problemas

**Predicción de rating:** ¿qué tan cerca queda la estimación de la calificación que el propietario terminó asignando?

**Ordenación:** ¿los títulos con mejor señal posterior de satisfacción aparecen suficientemente arriba en las recomendaciones?

No usar una sola métrica para declarar que Espectro «funciona».

### 9.2 Validación temporal

No mezclar aleatoriamente eventos antiguos y futuros sin considerar sus fechas. Para simular lo que Espectro habría sabido en cada momento:
1. ordenar ratings y eventos por fecha;
2. utilizar solo el tramo anterior para construir el perfil;
3. predecir títulos posteriores que el propietario acabó calificando;
4. avanzar el punto temporal y repetir;
5. separar películas de series.

Este esquema evita que el modelo utilice inadvertidamente datos futuros para predecir el pasado. La investigación sobre evaluación offline señala que la estrategia de partición temporal, los datos sin rating y el sesgo de exposición pueden alterar significativamente el resultado.

### 9.3 Métricas a observar

| Objetivo | Métricas candidatas | Precaución |
|---|---|---|
| Predecir 1–10 | MAE y RMSE | Un error medio pequeño no garantiza recomendaciones útiles |
| Priorizar títulos bien valorados | Precision@K, Recall@K, NDCG@K | Solo se conocen los resultados que llegaron a recibir una nota |
| Diversidad | Cobertura de géneros/atributos e intra-list diversity | La diversidad sin relevancia se convierte en ruido |
| Descubrimiento | Novedad y proxies de serendipia | Una métrica de novedad no demuestra satisfacción |
| Calidad del perfil | Estabilidad de preferencias, calibración de suficiencia y correcciones | No castigar falta de actividad ni áreas desconocidas |

### 9.4 Datos sin calificación

Un título sin nota no es un rating cero ni negativo. Puede significar que el usuario no lo vio, no tuvo oportunidad de calificarlo o simplemente no quiso hacerlo.

Por tanto:
- no entrenar títulos desconocidos como desagrados;
- no contar impresiones como preferencias;
- considerar sesgos por exposición y posición dentro del feed;
- reportar la proporción de recomendaciones que luego recibieron una nota, en lugar de asumir que el resto fracasó;
- evitar afirmar que una mejora offline representa automáticamente una mejora subjetiva.

### 9.5 Pruebas de robustez

Antes de considerar válido el perfil, comprobar al menos estos escenarios:
- muy pocos ratings;
- muchos visionados pero casi ninguna nota;
- muchas notas pero de un único género;
- historial amplio y variado;
- gusto reciente distinto del histórico;
- metadatos incompletos;
- muchas repeticiones de pocos títulos;
- largos periodos sin actividad;
- cambios retroactivos o eliminación de un visionado/nota;
- películas con evidencia abundante y series con evidencia escasa, y viceversa.

No usar una predicción de rating como sustituto de la opinión real ni como señal de éxito sin evaluación.

## 10. Explicaciones en la interfaz

Ejemplos de formulación, solo cuando los datos lo sostengan:

- «Te la recomendamos porque has valorado muy bien otras películas de misterio».
- «Podría interesarte: combina ciencia ficción con drama, dos géneros que has disfrutado en varias ocasiones».
- «Es una propuesta distinta: todavía conoces poco el cine de esta década».
- «Aún no puedo estimar tu nota; tienes pocos títulos valorados en este tipo de contenido».

Evitar:
- «Te encantará»;
- «Tu género favorito es…» con evidencia insuficiente;
- «No te gusta…» solo porque nunca lo has visto;
- una cifra de confianza como 93 % sin calibración probabilística.

Cada explicación debe poder rastrearse hasta atributos concretos y señales locales, y desaparecer si esas señales se corrigen o eliminan. La jerarquía y el tratamiento visual de observaciones, inferencias y sugerencias están propuestos en `FILTERS_LIBRARY_PROFILE_DESIGN.md`.

## 11. Privacidad, rendimiento y operación

- No subir InteractionEvent, ratings, historial ni TasteProfile a servidores.
- No añadir analítica remota ni SDK de seguimiento.
- El cálculo del perfil debe ser incremental cuando sea posible y recalculable desde eventos locales.
- Versionar la lógica/modelo para poder invalidar y reconstruir perfiles tras cambios.
- No ejecutar cálculos pesados en el hilo de UI.
- Usar tareas de fondo solo si el volumen real lo requiere; no introducir un servicio remoto.
- Poder reconstruir inferencias y agregados a partir de los eventos y metadatos guardados.
- Corregir/borrar eventos debe invalidar resultados derivados que dependan de ellos.

## 12. Secuencia de implementación propuesta

1. Definir y guardar eventos locales y ratings, sin algoritmo complejo.
2. Construir perfiles observados (conteos, distribuciones y atributos explorados) separados por tipo.
3. Mostrar explicaciones observadas y patrones descriptivos.
4. Añadir la línea base de afinidad y ordenación.
5. Crear conjunto de pruebas de validación temporal.
6. Añadir la predicción numérica solo cuando supere a la línea base en evidencia suficiente y tenga un criterio claro de abstención.
7. Introducir diversidad/serendipia de forma conservadora y medirla por separado.
8. Comparar versiones del algoritmo sin subir los datos personales fuera del dispositivo.

## 13. Decisiones pendientes

1. Aprobar las señales exactas que se registran (especialmente búsqueda y apertura de fichas) y su retención local.
2. Definir las reglas exactas para eliminar, ocultar o volver a recomendar títulos vistos/pendientes.
3. Definir cuándo una clasificación basta para generar una predicción numérica.
4. Validar las características de contenido que deben influir en Espectro v1.
5. Definir el conjunto de pruebas locales y los umbrales de calidad después de conocer el volumen real de ratings.
6. Decidir si la explicación de recomendación será una frase única o varias razones ordenadas.

Las entidades de eventos, perfiles, predicciones y datos derivados se integran con el modelo de Room descrito en `DATA_MODEL_PROPOSAL.md`. El estado de aprobación de las señales y demás decisiones se mantiene en `DECISIONS_AND_OPEN_ITEMS.md`.

## 14. Investigación y referencias

### Recomendación y evaluación
- Najafabadi, Chen y Zhao (20 de noviembre de 2026), revisión sistemática de serendipia en recomendadores (147 estudios): https://doi.org/10.1007/s10462-026-11762-9
- «Evaluating Recommender Systems: Survey and Framework», ACM Computing Surveys: https://doi.org/10.1145/3556536
- «Offline evaluation options for recommender systems»: https://doi.org/10.1007/s10791-020-09371-3
- «Offline recommender system evaluation: Challenges and new directions»: https://onlinelibrary.wiley.com/doi/full/10.1002/aaai.12051
- De Pessemier, Willems y Martens (8 de julio de 2025), active learning/cold start; útil como contraste, aunque Prisma no adoptará cuestionarios obligatorios: https://www.nature.com/articles/s41598-025-09708-2

### Fuente del catálogo
- TMDB — cómo encontrar contenido mediante búsqueda, Discover y Find: https://developer.themoviedb.org/docs/finding-data
- TMDB — criterios de popularidad y tendencias: https://developer.themoviedb.org/docs/popularity-and-trending

### Android
- Arquitectura offline-first: https://developer.android.com/topic/architecture/data-layer/offline-first
- Room y Paging desde red y base local: https://developer.android.com/topic/libraries/architecture/paging/v3-network-db
