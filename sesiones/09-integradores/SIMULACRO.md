# SIMULACRO DE EXAMEN — Estructura de Datos II

> **Duración total:** 3 horas
> **Instrucciones:** Respondé en hoja aparte. Parte práctica = codificar en Java. Parte oral = preparate para defender.

---

## Parte I — Teórica (30 puntos — 45 minutos)

### Pregunta 1 (3 pts) — Verdadero o Falso (justificá)

1a. "Build-Heap sobre un arreglo de n elementos cuesta O(n log n) porque hay que hacer sift-down de n nodos."
→ **Falso.** Build-Heap cuesta O(n) porque la mayoría de los nodos están cerca de las hojas y hacen sift-down corto. Demostración: Σ 2^k × (h-k) ≈ 2n.

1b. "Dijkstra funciona correctamente con pesos negativos si no hay ciclos negativos."
→ **Falso.** Dijkstra asume que al extraer un nodo del heap, su distancia es definitiva. Con pesos negativos, podrías encontrar un camino más corto después de haberlo extraído. Para pesos negativos se necesita Bellman-Ford.

1c. "Quick Sort siempre es más rápido que Merge Sort en la práctica."
→ **Falso/Matizable.** Quick Sort tiene mejor localidad de referencia (cache) y menos overhead, por lo que suele ser más rápido en el caso promedio. Pero en el peor caso (arreglo ya ordenado con pivote mal elegido) es O(n²), mientras que Merge Sort garantiza O(n log n).

1d. "Una Skip List con probabilidad p=0.5 tiene altura esperada O(log n)."
→ **Verdadero.** La probabilidad de que un nodo tenga altura k es (1-p)·p^{k-1}. Con p=0.5, la altura esperada es log_{1/p}(n) = log₂(n).

1e. "Union-Find con compresión de caminos y unión por rango tiene complejidad O(α(n)) por operación."
→ **Verdadero.** La función α(n) es la inversa de Ackermann, que crece tan lento que para cualquier n práctico es ≤ 4.

### Pregunta 2 (5 pts) — Completá la tabla de complejidades

| Estructura | Buscar | Insertar | Eliminar | Extraer min | Espacio extra |
|-----------|--------|----------|----------|-------------|---------------|
| Heap | | | | | |
| Hash Table | | | | — | |
| Skip List | | | | | |
| BST balanceado | | | | | |

**Respuesta:**

| Estructura | Buscar | Insertar | Eliminar | Extraer min | Espacio extra |
|-----------|--------|----------|----------|-------------|---------------|
| Heap | O(n) | O(log n) | O(log n) | O(log n) | O(1) |
| Hash Table | O(1)* | O(1)* | O(1)* | — | O(n) |
| Skip List | O(log n)* | O(log n)* | O(log n)* | O(1) | O(n log n)* |
| BST balanceado | O(log n) | O(log n) | O(log n) | O(log n) | O(n) |

* = esperado/promedio

### Pregunta 3 (4 pts) — Pregunta conceptual

**Explicá por qué PriorityQueue no mantiene los elementos completamente ordenados y cómo se obtienen en orden.**

**Respuesta modelo:**
PriorityQueue está implementada como un heap, que solo garantiza que la raíz (primer elemento) sea el mínimo (en un min-heap). Los hermanos no tienen orden entre sí. Para obtener los elementos en orden, hay que extraerlos uno por uno con `poll()`, que va devolviendo el mínimo en cada paso (O(n log n)). Si iterás con `iterator()` o `for-each`, no garantiza orden.

### Pregunta 4 (4 pts) — Análisis de complejidad

**Dado el siguiente código, analizá la complejidad temporal y espacial:**

```java
int problema(int[] arr) {
    int n = arr.length;
    PriorityQueue<Integer> heap = new PriorityQueue<>();
    for (int i = 0; i < n; i++) {
        heap.add(arr[i]);
    }
    int suma = 0;
    while (heap.size() > 1) {
        int a = heap.poll();
        int b = heap.poll();
        int c = a + b;
        suma += c;
        heap.add(c);
    }
    return suma;
}
```

**Respuesta modelo:**
- Primer loop: n inserciones en heap → O(n log n)
- While loop: en cada iteración extraemos 2 e insertamos 1, reduciendo el tamaño en 1. Se ejecuta n-1 veces. Cada operación es O(log n). Total: O(n log n)
- Complejidad total: O(n log n)
- Espacio: O(n) para el heap

### Pregunta 5 (4 pts) — Elección de estructura

**Tenés que implementar un sistema que:**

1. Almacene información de estudiantes (legajo, nombre, promedio)
2. Permita buscar un estudiante por legajo en O(1)
3. Permita obtener los 10 estudiantes con mejor promedio
4. Permita actualizar el promedio de un estudiante

**¿Qué estructuras usarías? Justificá.**

**Respuesta modelo:**
- HashMap<Integer, Estudiante> para búsqueda por legajo O(1)
- Para los top 10: dos alternativas:
  a) PriorityQueue de tamaño 10 (min-heap) que mantenga los de mayor promedio → O(n log 10) para obtenerlos
  b) Si la consulta es frecuente, mantener un MaxHeap con todos los estudiantes y extraer 10 cuando se necesite
- Para actualizar promedio: buscar en HashMap O(1), actualizar. El heap requeriría reinsertar el elemento (sacarlo y volverlo a meter).

**Mejor opción:** HashMap + PriorityQueue acotada a 10 para top-k.

### Pregunta 6 (4 pts) — Grafos

**¿En qué casos usarías DFS en vez de BFS? ¿Y BFS en vez de Dijkstra?**

**Respuesta modelo:**
- **DFS vs BFS:** DFS cuando necesitás explorar a profundidad (detección de ciclos, orden topológico, backtracking, componentes conexas). BFS cuando necesitás la distancia MÍNIMA en grafos NO ponderados (o con aristas de peso unitario).
- **BFS vs Dijkstra:** BFS para caminos mínimos en grafos no ponderados (O(V+E)). Dijkstra para caminos mínimos en grafos con pesos positivos (O((V+E) log V)). Si los pesos son todos iguales, BFS es más eficiente.

### Pregunta 7 (3 pts) — Floyd-Warshall

**Explicá por qué Floyd-Warshall funciona y por qué el orden de los bucles es importante.**

**Respuesta modelo:**
Floyd-Warshall usa programación dinámica: `d[i][j]` es la distancia mínima de i a j usando vértices {1..k} como intermediarios. La recurrencia es:
`d_k[i][j] = min(d_{k-1}[i][j], d_{k-1}[i][k] + d_{k-1}[k][j])`

Si el bucle de k es el más externo, cada iteración actualiza la matriz usando la información de la iteración anterior. Si pusieras k en otro orden, el algoritmo no funciona porque usarías distancias que ya incluyen al vértice k actual.

### Pregunta 8 (3 pts) — MST

**Compará Kruskal y Prim. ¿Cuándo usarías cada uno?**

**Respuesta modelo:**
- **Kruskal:** ordena todas las aristas y las agrega si conectan componentes distintas (Union-Find). Mejor para grafos con pocas aristas (E ≈ V), o cuando las aristas ya están ordenadas.
- **Prim:** crece desde un nodo, siempre agrega la arista más barata que conecta un nodo visitado con uno no visitado. Mejor para grafos densos (E ≈ V²).
- Kruskal: O(E log E), Prim: O((V+E) log V) o O(V²) para densos.

---

## Parte II — Práctica (60 puntos — 2 horas)

### Problema 1 (15 pts) — Implementar un MaxHeap genérico

**Consigna:** Implementá un MaxHeap genérico desde cero usando arreglo. Debe soportar operaciones insert, extractMax, peek, size, isEmpty y buildHeap a partir de un arreglo. Hacelo con genéricos `<T extends Comparable<T>>`.

```java
public class MaxHeap<T extends Comparable<T>> {
    // TODO: implementar
}
```

**Requisitos:**
- Sift-up y sift-down correctos (fórmulas 0-based)
- Build-heap en O(n)
- Manejar casos borde (heap vacío, un elemento)
- Redimensionar el arreglo si se llena

### Problema 2 (20 pts) — Dijkstra sobre un grafo real

**Consigna:** Dado un grafo que representa ciudades argentinas conectadas por rutas con peajes (costos), implementá Dijkstra para encontrar los costos mínimos desde Buenos Aires a todas las demás ciudades.

El grafo se carga desde un archivo con el formato:
```
Cantidad de nodos
nodo1 nodo2 costo
...
```

**Entrada de ejemplo:**
```
5
BuenosAires Rosario 300
BuenosAires LaPlata 60
Rosario Cordoba 400
Rosario SantaFe 160
Cordoba Mendoza 500
LaPlata MarDelPlata 400
SantaFe Cordoba 200
```

**Salida esperada:**
```
Distancia desde Buenos Aires a:
  Rosario: 300 (BA → Rosario)
  LaPlata: 60 (BA → LaPlata)
  Cordoba: 700 (BA → Rosario → Cordoba)
  SantaFe: 460 (BA → Rosario → SantaFe)
  Mendoza: 1200 (BA → Rosario → Cordoba → Mendoza)
  MarDelPlata: 460 (BA → LaPlata → MarDelPlata)
```

**Además de las distancias, mostrá el camino completo (reconstrucción con arreglo de predecesores).**

### Problema 3 (25 pts) — Sistema de gestión de pedidos (INTEGRADOR)

**Consigna:** Un servicio de delivery tiene pedidos con los siguientes atributos:
- ID del pedido (String)
- Prioridad (1-5, donde 5 es urgente)
- Tiempo estimado de preparación (minutos)
- Dependencias: lista de IDs de pedidos que deben completarse antes

Implementá un sistema que:

1. **(5 pts)** Cargue los pedidos desde un arreglo o archivo.
2. **(5 pts)** Verifique que no haya dependencias circulares (usando DFS o Kahn).
3. **(5 pts)** Ordene los pedidos respetando dependencias (orden topológico).
4. **(5 pts)** Entre los pedidos sin dependencias pendientes, procese primero los de mayor prioridad (heap).
5. **(5 pts)** Muestre el orden de procesamiento final y el tiempo total estimado.

**Requisitos específicos:**
- Si dos pedidos tienen la misma prioridad, se procesa el de menor tiempo estimado.
- Si hay un ciclo de dependencias, mostrá un error y no proceses.
- El sistema debe devolver una lista de pedidos en orden de procesamiento.

**Ejemplo:**
```
Pedido A (prio 4, 30min, depende de: C)
Pedido B (prio 5, 10min, depende de: A)
Pedido C (prio 3, 20min, sin dependencias)
Pedido D (prio 5, 15min, sin dependencias)

Orden de procesamiento: C (20min), D (15min), A (30min), B (10min)
Tiempo total estimado: 75 minutos
```

**Pista:** usá un grafo dirigido para dependencias, Kahn para orden topológico, y una PriorityQueue para prioridades.

---

## Parte III — Oral (30 puntos — 15-30 minutos por alumno)

### Pregunta 1 — Sobre la implementación del MaxHeap

**Pregunta del examinador:** "¿Por qué tu build-heap va de n/2-1 hasta 0 y no de 0 hasta n-1?"

**Respuesta correcta:** "Porque los nodos desde n/2 hasta n-1 son hojas. Las hojas ya cumplen la propiedad de heap (no tienen hijos), entonces no hace falta procesarlas. Si voy de 0 a n-1, estaría haciendo sift-up, que me daría O(n log n). Al ir de abajo arriba con sift-down, cada nodo hace un trabajo proporcional a su altura, y como la mayoría están cerca de las hojas, el total es O(n)."

**ERROR TÍPICO:** Decir "no sé, lo vi en el código de ejemplo". No sirve.

### Pregunta 2 — Sobre Dijkstra

**Pregunta del examinador:** "¿Por qué Dijkstra no funciona con aristas de peso negativo?"

**Respuesta correcta:** "Dijkstra asume que cuando extraemos un nodo del heap, su distancia es definitiva porque ya encontramos el camino más corto hacia él. Con pesos negativos, podría existir un camino más corto que incluya una arista negativa y pase por un nodo que todavía no visitamos, haciendo que la distancia de ese nodo extraído no sea la definitiva. Para pesos negativos se necesita Bellman-Ford, que relaja todas las aristas V-1 veces."

**ERROR TÍPICO:** "Eh... porque negativo es malo?" — Fundamentá técnicamente.

### Pregunta 3 — Sobre el sistema de pedidos

**Pregunta del examinador:** "En el sistema de pedidos, ¿cómo detectaste dependencias circulares y qué complejidad tiene esa detección?"

**Respuesta correcta:** "Usé el algoritmo de Kahn para orden topológico: cuento los grados de entrada, proceso los nodos con grado 0, y reduzco el grado de sus vecinos. Si al final del proceso hay nodos sin procesar, es porque hay un ciclo. La complejidad es O(V+E) porque cada nodo y cada arista se procesan una vez."

**ERROR TÍPICO:** "Usé un HashSet para detectar ciclos y no funcionó" — Sin justificación técnica.

### Pregunta 4 — Sobre complejidad

**Pregunta del examinador:** "Tu solución del problema 3 tiene varias fases. Analizame la complejidad total."

**Respuesta correcta:** "Fase 1 (carga de datos): O(n) itero sobre los pedidos. Fase 2 (detección de ciclos con Kahn): O(V+E). Fase 3 (procesamiento con heap): en el peor caso, todos los pedidos son independientes, los cargo en el heap en O(n log n) y los extraigo en O(n log n). También hay que considerar que cada vez que un pedido se completa, reviso sus dependientes y los agrego al heap. En total: O(n log n + V+E). Como V = n y E = n en promedio, queda O(n log n)."

**ERROR TÍPICO:** "Es O(n) porque uso hash" — Sin considerar el heap.

### Pregunta 5 — Pregunta sorpresa

**Pregunta del examinador:** "¿Cómo harías para que tu sistema de pedidos funcione en tiempo real, donde pueden llegar nuevos pedidos mientras se están procesando otros?"

**Respuesta correcta:** "Agregaría un hilo productor que recibe nuevos pedidos y los inserta en una PriorityBlockingQueue (thread-safe). El hilo consumidor procesa los pedidos del heap. Para las dependencias, mantendría un grafo concurrente (ConcurrentHashMap) y un contador de dependencias pendientes. Cuando un pedido se completa, el consumidor notifica a los dependientes (decrementa su contador) y si llegó a 0, los agrega al heap. También necesitaría un mecanismo para re-planificar si un pedido urgente llega después."

**ERROR TÍPICO:** "Lo haría con threads pero no sé cómo" — Sin especificar mecanismos concretos.

---

## Criterios de evaluación

### Puntaje total: 120 puntos

| Parte | Puntaje | Tiempo sugerido |
|-------|---------|-----------------|
| Teórica | 30 pts | 45 min |
| Práctica | 60 pts | 120 min |
| Oral | 30 pts | 15-30 min |

### Notas

| Rango | Nota | Concepto |
|-------|------|----------|
| 0-35 | 1 (Insuficiente) | No alcanza los mínimos |
| 36-59 | 2 (Regular) | Algunos conceptos pero sin solidez |
| 60-79 | 3 (Bueno) | Aprobado, conoce lo básico y algo más |
| 80-95 | 4 (Distinguido) | Sólido, implementa correctamente |
| 96-120 | 5 (Sobresaliente) | Excelente, resuelve integradores y defiende |

### Para aprobar (mínimo 60 puntos) necesitás:

- **Parte teórica:** al menos 15/30 (demostrar que conocés los conceptos)
- **Parte práctica:** al menos 30/60 (implementar AL MENOS 2 de los 3 problemas completos)
- **Parte oral:** al menos 15/30 (defender tu solución, aunque con ayuda)

### Para la máxima nota (96+):

- **Teórica:** 25+/30 (sin errores graves, justificaciones completas)
- **Práctica:** 50+/60 (los 3 problemas resueltos correctamente, casos borde cubiertos)
- **Oral:** 21+/30 (defensa fluida, preguntas difíciles respondidas)

### Qué te hace perder puntos en la práctica

| Error | Penalización |
|-------|-------------|
| Código que no compila | -10 pts |
| No manejar casos borde | -5 pts c/u |
| No usar genéricos cuando corresponde | -5 pts |
| Usar librería externa no permitida | -15 pts |
| Algoritmo incorrecto (no resuelve el problema) | -20 pts |
| Complejidad innecesariamente alta | -5 pts |

### Qué te hace perder puntos en la oral

| Error | Penalización |
|-------|-------------|
| Quedarse en silencio | -10 pts |
| No poder explicar tu propio código | -10 pts |
| No saber justificar la elección de estructura | -5 pts |
| Decir "no sé" sin intentarlo | -5 pts |
| Contradecirte sin darte cuenta | -5 pts |
| No poder identificar la complejidad | -5 pts |

---

## ❗ INSTRUCCIONES FINALES

1. **Cronometrate.** Poné un timer y NO lo pauses. En el examen real no podés pausar el tiempo.
2. **Sin distractions.** Teléfono en silencio, pantallas de redes cerradas.
3. **Leé TODO antes de arrancar.** Sabé qué esperar de cada parte.
4. **Si te trabás en un problema, pasá al siguiente.** No hay puntos extra por sufrir.
5. **Revisá antes de entregar.** Buscá errores de sintaxis, nombres de variables mal escritos, casos borde no cubiertos.
6. **En lo oral: hablá.** Aunque no estés seguro. "Lo que sé es..." vale más que el silencio.

---

> **¡Suerte!** Si podés resolver este simulacro completo y defenderlo, estás listo para el examen real.
