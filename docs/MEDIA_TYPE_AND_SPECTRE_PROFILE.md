# Prisma — separación de Películas y Series y evolución del perfil Espectro

**Estado:** propuesta funcional derivada de las decisiones del propietario. La separación de tipos de contenido y la existencia de un indicador de evolución del perfil están confirmadas; los detalles de diseño, dimensiones y cálculo todavía requieren revisión.  
**Plataforma:** Android nativo exclusivamente para teléfonos.  
**Identidad:** Cine nocturno editorial.  
**Principios:** Local-First, aprendizaje pasivo, privacidad y claridad.

## 1. Separación por destino de Películas y Series

Películas y Series son dos áreas de contenido distintas en toda Prisma. No se deben mezclar por defecto en la misma cuadrícula, carrusel, biblioteca, resultado de búsqueda o lista de recomendaciones.

### Selectores independientes por destino

La acción **Filtros** tendrá un control principal de selección única:

```text
Tipo de contenido
[ Películas ] [ Series ]
```

- Seleccionar Películas muestra únicamente películas.
- Seleccionar Series muestra únicamente series.
- Cada destino conserva su propia selección: Inicio, Descubrir, Biblioteca, Calendario y Perfil no comparten la selección (FIL-06). Cambiar Películas/Series en uno no altera los demás.
- Los filtros de género, año, país e idioma se conservan dentro del destino y tipo correspondientes; no se traslada un conjunto de filtros incompatible a otro tipo.
- La búsqueda de Inicio y Descubrir es una excepción deliberada: encuentra tanto películas como series, aunque el destino de origen tenga un tipo seleccionado (NAV-03).
- El detalle de cada lista muestra todos los títulos añadidos, películas y series, de acuerdo con LIST-04.
- Los filtros adicionales (género, año, país, idioma, etc.) se adaptan al tipo seleccionado. Las listas de géneros de películas y series se mantienen separadas, aunque sus nombres sean iguales.
- La búsqueda combina resultados de películas y series y etiqueta cada resultado con su tipo; no queda limitada por el selector local del destino.
- Las fichas y recomendaciones respetan el tipo de origen: películas recomiendan películas; series recomiendan series.

No se añadirá una opción «Ambos» como comportamiento predeterminado. La separación es parte de la estructura del producto, no solo una preferencia estética.

### Biblioteca

Biblioteca tiene dos niveles claros:

1. **Tipo:** Películas / Series.
2. **Estado:** Todo / Vistas / Pendientes.

«Todo» significa todos los títulos del tipo elegido, no una mezcla de películas y series.

La selección Películas/Series es independiente en cada destino. Dentro de Biblioteca también se conserva por separado el estado Todo/Vistas/Pendientes, la posición de desplazamiento y la ordenación de cada vista.

### Otras áreas

- **Inicio y Descubrir:** muestran el tipo seleccionado en cada destino, con filtros independientes; la búsqueda activa encuentra ambos tipos.
- **Biblioteca:** separa Películas y Series antes de mostrar Vistas/Pendientes; conserva su selección sin afectar a otras áreas.
- **Listas:** el detalle de una lista muestra todos los títulos añadidos, películas y series, sin filtro por el tipo seleccionado en otros destinos.
- **Calendario:** separa el tipo de contenido de la clase de acontecimiento. Sus filtros distinguen Visionados, Estrenos y Planes, y también Películas/Series. El Calendario puede mostrar los dos tipos en una agenda combinada solo cuando el propietario seleccione «Todo» expresamente.
- **Perfil:** mantiene su propio selector Películas/Series y Espectro conserva modelos de gusto diferenciados para cine y televisión. Una preferencia fuerte por un género en películas no se debe trasladar automáticamente al mismo género en series.

## 2. Perfil: qué significa que Espectro conozca mejor tus gustos

El indicador del Perfil no debe significar que Prisma conoce toda la personalidad del propietario ni que existe un 100 % objetivo de preferencias posibles. Debe representar cuánto conocimiento audiovisual útil ha podido construir Espectro a partir de la actividad normal dentro de Prisma.

Nombre recomendado del indicador: **Conocimiento de Espectro**.

Subtítulo explicativo: «Cuánta información útil ha reunido Espectro para entender tus gustos. Tu perfil sigue evolucionando con lo que ves y valoras».

### Presentación visual propuesta

- Una barra de progreso destacada y fácil de entender.
- Un estado descriptivo: «Empezando», «En desarrollo», «Conociéndote», «Perfil bien definido».
- Debajo, una sugerencia opcional de exploración, por ejemplo: «Aún no has explorado el cine documental».
- Acceso a un desglose sencillo para entender por qué el indicador está en ese nivel.

No mostrar una cifra porcentual hasta que la fórmula esté probada con datos reales. Una barra visual puede ser útil sin insinuar una precisión matemática que aún no tenemos. Si más adelante se presenta un porcentaje, debe denominarse índice interno de conocimiento de Espectro y explicar qué mide.

## 3. Dimensiones del conocimiento de Espectro

La propuesta utiliza cuatro dimensiones complementarias.

### A. Amplitud de exploración
Qué áreas del catálogo conoce Espectro a partir del uso:
- Géneros.
- Décadas.
- Países y regiones cinematográficas.
- Idiomas originales.
- Tipos de historias o temas, cuando los metadatos sean suficientemente fiables.
- Directores, intérpretes y otras características del contenido.

No es necesario explorar todo. La dimensión mide la variedad de información que existe, no si el propietario ha cumplido una lista obligatoria.

### B. Profundidad de las señales
Qué tan bien puede inferir satisfacción, no solo exposición:
- Clasificaciones personales de 1 a 10.
- Visionados registrados.
- Repeticiones.
- Títulos que se abandonaron o se retiraron de Pendientes, si el propietario realiza explícitamente esa acción.
- Otras interacciones, con su nivel de señal adecuado.

Las clasificaciones personales y los visionados confirmados son señales más fuertes que abrir una ficha. Una visita a una página por sí sola no debe interpretarse como gusto positivo.

### C. Consistencia
Si una preferencia aparece repetidamente en diferentes títulos y contextos.

Un solo título no basta para declarar que un género es el favorito. Espectro debe esperar evidencia suficiente y distinguir una observación aislada de un patrón estable.

### D. Actualidad y evolución
Los gustos pueden cambiar. Espectro debe poder reconocer preferencias recientes sin borrar la historia anterior. El perfil puede mostrar «Últimamente estás disfrutando…» separado de «Tus preferencias habituales».

La evolución temporal no debe hacer que la barra castigue al propietario por dejar de usar Prisma. El conocimiento acumulado y la confianza en una conclusión son conceptos distintos.

## 4. Qué puede aprender Espectro y cómo debe expresarlo

Cada conclusión pertenece a una de estas clases:

- **Dato observado:** «Has visto 18 películas de ciencia ficción».
- **Patrón calculado:** «El género que más has visto es Drama».
- **Inferencia de gusto:** «Parece que disfrutas especialmente del misterio».
- **Predicción:** «Espectro estima que esta película podría gustarte».

No confundir:
- Más visto ≠ favorito.
- Pendiente ≠ gusta.
- Abrir una ficha ≠ disfrutar de un título.
- Una nota de TMDB ≠ una nota personal.
- Una predicción de Espectro ≠ una valoración ya emitida.

Las afirmaciones de gusto deben basarse principalmente en clasificaciones personales y señales de satisfacción suficientemente claras. La exposición y el interés se utilizan como contexto, no como prueba de agrado.

## 5. Ayuda de Espectro para ampliar el perfil

El Perfil puede incluir un bloque **«Aún por explorar»** o **«Espectro podría conocerte mejor en…»**.

Ejemplos:
- «Aún no has explorado el cine documental».
- «Has visto pocas películas de animación».
- «Todavía conozco poco tus gustos en cine de terror».
- «No tengo suficientes valoraciones de series para identificar tu género favorito».

Cada sugerencia debe explicar en una frase por qué esa área ayudaría a comprender mejor las preferencias. Cuando sea útil, Prisma puede ofrecer una recomendación de ese tipo de contenido, sin obligar a verla ni calificarla.

No se debe:
- presentar un género no explorado como una carencia personal;
- insinuar que un usuario tiene gustos incompletos o peores;
- exigir una cantidad de valoraciones;
- generar tareas de entrenamiento;
- repetir sugerencias que el usuario ya descartó;
- enviar notificaciones insistentes por tener un perfil con poca información.

El aprendizaje seguirá siendo pasivo. Las sugerencias son invitaciones opcionales, no deberes.

## 6. Perfiles separados de cine y televisión

Espectro debe aprender, como mínimo, dos perfiles relacionados pero independientes:

- **Tus gustos en películas.**
- **Tus gustos en series.**

Cada uno puede tener un género favorito distinto, patrones de duración distintos y señales propias. Una vista general del Perfil puede resumir ambos, pero no debe mezclar los datos para afirmar una preferencia que solo existe en uno de los medios.

La clasificación personal de 1 a 10 sigue siendo una señal especialmente útil. Si faltan clasificaciones, Espectro puede continuar aprendiendo de los visionados y otras señales disponibles, pero debe expresar menor certeza.

## 7. Logros y crecimiento

Los logros son independientes de la barra de conocimiento. Un usuario puede tener muchos logros de visionado y aun así tener áreas del perfil sin explorar.

Los hitos se calculan localmente y se actualizan al añadir, corregir o borrar eventos. No deben incentivar un consumo excesivo ni hacer que una pausa parezca un fracaso.

Ejemplos:
- Primera película.
- 10, 50, 100 y 250 películas distintas vistas.
- Una película al día durante siete días naturales consecutivos.
- Explorar cinco géneros diferentes.
- Dar una primera clasificación personal.
- Completar una colección de películas.

Las series tendrán logros propios. Los hitos de episodios, temporadas o tiempo exacto de televisión requieren seguimiento de episodios, no solo marcar una serie completa.

## 8. Cálculo y validación del indicador

No fijar pesos arbitrarios de amplitud, profundidad, consistencia y actualidad sin probarlos. La primera versión debe utilizar métricas comprensibles y calibrarse con el historial de prueba.

Antes de mostrar un porcentaje:
1. Definir qué señal cuenta y qué peso tiene.
2. Separar datos de películas y series.
3. Evitar que muchas aperturas de fichas simulen conocimiento profundo.
4. Probar perfiles con actividad escasa, variada, repetitiva y antigua.
5. Comprobar que el índice no sube mucho solo por añadir numerosos títulos sin señales de satisfacción.
6. Revisar que un usuario no reciba afirmaciones de gusto contradictorias.
7. Mostrar una explicación de las áreas que aportan conocimiento y las que faltan explorar.

La barra será un indicador de cobertura y calidad del perfil de Espectro, no una evaluación del propietario.

## 9. Privacidad y almacenamiento

- Las señales, el conocimiento de Espectro, los logros y las métricas permanecen localmente.
- No se enviará el perfil de gustos a un servidor para calcular el progreso.
- Las explicaciones se pueden reconstruir a partir de eventos y metadatos locales.
- El propietario deberá poder corregir una clasificación o eliminar un visionado y que el perfil se actualice en consecuencia. La línea base del algoritmo, las señales y la evaluación propuesta se detallan en `SPECTRE_V1_DESIGN.md`.

## 10. Investigación y referencias

- Li, Smets y Ranaivoson (2026), revisión sistemática sobre preferencias del usuario en sistemas de recomendación audiovisual, que analiza preferencias multidimensionales, evolución temporal y limitaciones de modelos centrados solo en los atributos del contenido: https://doi.org/10.1016/j.ijhcs.2026.103741
- Najafabadi, Chen y Zhao (20 de noviembre de 2026), revisión sistemática sobre serendipia en recomendadores; plantea equilibrar relevancia, novedad e inesperado valioso y advierte de las limitaciones de métricas computacionales como sustituto de experiencia real: https://doi.org/10.1007/s10462-026-11762-9
- De Pessemier, Willems y Martens (8 de julio de 2025), investigación sobre active learning para cold-start. Prisma toma el aprendizaje pasivo como principio y evita copiar enfoques que exijan cuestionarios o valoraciones obligatorias: https://www.nature.com/articles/s41598-025-09708-2

## 11. Decisiones pendientes

1. Aprobar el nombre visible «Conocimiento de Espectro» y su diseño de barra.
2. Afinar las dimensiones y la explicación de «Aún por explorar».
3. Definir cuándo existe evidencia suficiente para declarar un género favorito.
4. Validar el índice antes de mostrar un porcentaje numérico.
5. Seleccionar los logros de la primera versión y sus umbrales.
