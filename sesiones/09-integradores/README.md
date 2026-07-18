# Sesión 09 — Ejercicios Integradores y Simulacros de Examen

> **Examen de Suficiencia — Estructura de Datos II**
> Duración estimada: toda la semana | Dificultad: ⭐⭐⭐ a ⭐⭐⭐⭐⭐

---

Esta es la **última sesión** de la guía. No hay teoría nueva acá. Esto es un campo de entrenamiento intensivo para el examen real.

**¿Qué vas a encontrar?**
- Estrategias para resolver problemas en el examen
- Cómo elegir la estructura correcta
- 10 problemas integradores que combinan TODOS los temas
- Un simulacro de examen completo (teórico + práctico + oral)
- Tips para la defensa oral

Si llegaste hasta acá, ya tenés los fundamentos. Ahora se trata de **aplicarlos bajo presión**.

---

## 1. Cómo prepararse para el examen

### Estrategia de resolución en 4 pasos

Cuando te paren frente a un problema de examen, **NO** te mandes a codificar. Seguí este proceso:

1. **Leé TODO el problema** — de principio a fin, dos veces. Mucha gente pierde puntos por no leer que "el grafo es dirigido" o que "los índices empiezan en 1".

2. **Identificá las estructuras** — subrayá las palabras clave: "prioridad" → heap, "camino más corto" → Dijkstra/BFS, "conectar todos" → MST, "búsqueda rápida" → hash, "ordenar" → sorting.

3. **Planificá en papel** — escribí los pasos del algoritmo en lenguaje natural. Mark the complexity of each step.

4. **Implementá** — ahora sí, código. Pero primero la firma de los métodos, después el cuerpo.

### ¿Te quedaste bloqueado?

- **Pasá al siguiente problema.** El tiempo es tu recurso más valioso. Un problema que no te sale después de 15 minutos, dejamelo para el final.
- **Volvé con la mente fresca.** Cuando volvés, muchas veces el bloqueo se destrabó solo.
- **Hablá con el examinador.** En la defensa oral, el examinador te va a dar pistas si mostrás que estás en el camino correcto.
- **No te quedes en silencio.** Este es el ERROR MÁS COMÚN y el que más puntos resta. Si no sabés, decí "lo que sé con seguridad es... lo que no termino de recordar es...". Eso muestra que tenés una base sólida.

### Gestión del tiempo en el examen

| Tipo de examen | Duración | Estrategia |
|---|---|---|
| Teórico (multiple choice / V/F) | 30 min | Respondé rápido, marcá las dudas y volvé |
| Práctico (codificar) | 2-3 horas | 10 min de lectura, 30 min de planificación, el resto codificar |
| Oral (defensa) | 15-30 min | 5 min para explicar tu solución, el resto preguntas |

Regla de oro: **no te enamores de un problema**. Si un ejercicio te está llevando más del 30% del tiempo total, pasá al siguiente.

---

## 2. Árbol de decisión: ¿qué estructura usar?

```
Problema: ¿QUÉ NECESITO HACER?
│
├─ ¿Necesito prioridad / el más grande / el más chico?
│   └─ HEAP (PriorityQueue)
│
├─ ¿Necesito búsqueda rápida por clave exacta?
│   └─ HASH TABLE (HashMap / HashSet)
│
├─ ¿Necesito búsqueda por rango o predecesor/sucesor?
│   └─ BST balanceado / SKIP LIST
│
├─ ¿Necesito ORDENAR datos?
│   └─ SORTING ALGORITHM
│       ├─ ¿Datos pequeños o casi ordenados? → Insertion Sort
│       ├─ ¿Garantía O(n log n)? → Merge Sort / Heap Sort
│       ├─ ¿Promedio rápido? → Quick Sort
│       └─ ¿Rango acotado de valores? → Counting Sort / Radix Sort
│
├─ ¿Tengo RELACIONES entre elementos (grafos)?
│   └─ GRAFO
│       ├─ ¿Recorrer / explorar? → DFS o BFS
│       ├─ ¿Camino más corto, ponderado? → DIJKSTRA
│       ├─ ¿Camino más corto, todos los pares? → FLOYD-WARSHALL
│       ├─ ¿Conectar todo con mínimo costo? → PRIM o KRUSKAL
│       └─ ¿Componentes conexas? → DFS / UNION-FIND
│
└─ ¿Múltiples necesidades?
    └─ COMBINAR ESTRUCTURAS → ver abajo
```

---

## 3. Problemas que combinan múltiples temas

### "Encontrar el camino más barato que pase por los k vértices más importantes"
- **Estructuras:** Grafo (Dijkstra) + Heap (para mantener los k vértices)
- **Estrategia:** 1) Usá un max-heap para encontrar los k vértices con mayor "importancia" (grado, centralidad, etc.). 2) Ejecutá Dijkstra desde cada uno hacia los demás. 3) Combiná los caminos. Complejidad: O(k × (V+E) log V).

### "Sistema de recomendación: encontrar los k vecinos más cercanos"
- **Estructuras:** Hash (HashMap con perfiles) + Heap (top k)
- **Estrategia:** 1) Cargá los perfiles en un HashMap (id → perfil). 2) Para un usuario dado, calculá la similitud con todos los demás (comparando sets con intersección de HashSets). 3) Usá un min-heap de tamaño k para mantener los más similares. Complejidad: O(n × m) donde m es el tamaño del perfil.

### "Detectar comunidades en una red social"
- **Estructuras:** Grafo (DFS para componentes) + Union-Find
- **Estrategia:** 1) Construí el grafo de amistades. 2) Ejecutá DFS para encontrar componentes conexas (comunidades). 3) Opcional: usá Union-Find para uniones rápidas si el grafo se actualiza dinámicamente. Complejidad: O(V+E).

### "Ordenar tareas con dependencias y prioridades"
- **Estructuras:** Orden topológico (Grafos) + Heap
- **Estrategia:** 1) Construí el grafo de dependencias (arista de A→B si A debe hacerse antes que B). 2) Usá un min-heap por prioridad para determinar qué tarea hacer primero entre las que no tienen dependencias pendientes. 3) Procesá en orden topológico. Complejidad: O(V+E + V log V).

### "Sistema de votación con detección de fraude"
- **Estructuras:** HashSet + HashMap + Heap + QuickSort
- **Estrategia:** 1) HashSet para detectar votantes duplicados (fraude). 2) HashMap para contar votos por candidato. 3) PriorityQueue o QuickSort para ranking. Complejidad: O(n) promedio.

### "Compresión Huffman"
- **Estructuras:** HashMap + MinHeap + Árbol binario
- **Estrategia:** 1) HashMap<Character, Integer> para frecuencias. 2) MinHeap de nodos de árbol. 3) Construcción del árbol extrayendo los dos de menor frecuencia. 4) DFS para generar códigos. Complejidad: O(n + m log m) donde m es la cantidad de símbolos distintos.

---

## 4. Qué esperar en la defensa oral

### Preguntas típicas sobre complejidad

- "¿Por qué tu algoritmo es O(n log n)?"
- "¿Se puede hacer más rápido? ¿Qué sacrificás si lo hacés?"
- "¿Cuánto espacio usa tu solución?"
- "¿Qué pasa si la entrada es enorme? ¿Sigue funcionando?"

**Cómo responder:** "Mi algoritmo tiene un loop principal que recorre n elementos y dentro hace una operación O(log n) sobre un heap, entonces la complejidad total es O(n log n). En espacio estoy usando O(n) para almacenar el heap."

### Preguntas sobre por qué un algoritmo funciona (o no)

- "¿Por qué Dijkstra no funciona con pesos negativos?"
- "¿Por qué build-heap es O(n) y no O(n log n)?"
- "¿Por qué Quick Sort es O(n²) en el peor caso?"

**La clave:** no memorices. Entendé la demostración. Si entendés por qué, podés reconstruirla en el momento.

### Cómo explicar código en voz alta

**No** leas el código línea por línea. Hacé así:

1. **Vista general:** "Este método resuelve X usando Y estructura."
2. **Flujo principal:** "Primero cargo los datos en el HashMap, después itero sobre las claves y las meto en un heap, después extraigo de a una."
3. **Detalles importantes:** "Fijate acá que uso un Comparator personalizado porque necesito ordenar por frecuencia descendente."
4. **Casos borde:** "Y después del while, verifico que el heap no esté vacío por si acaso la entrada era vacía."

### Técnica de pizarra

Si tenés que dibujar en un pizarrón (físico o virtual):

1. **Dibujá la estructura grande** primero (ej: el grafo).
2. **Señalá las partes clave** (ej: "este nodo es la fuente").
3. **Mostrá el estado paso a paso** de tu algoritmo.
4. **No borres todo** cuando avances — dejá visible el estado anterior para que el examinador pueda seguir el razonamiento.

### ERROR COMÚN: Quedarse en silencio

El error MÁS GRAVE en la defensa oral es **quedarse en silencio**. El examinador no puede leer tu mente. Si te callás, asume que no sabés.

**En cambio:** "Lo que sé con seguridad es que Dijkstra usa un heap de distancias y garantiza encontrar el camino mínimo en grafos con pesos positivos. Lo que no estoy 100% seguro es cómo se comporta la implementación con decrease-key vs insertar de nuevo. ¿Me podés dar una pista de por dónde va la pregunta?"

Esto muestra:
- Que sabés el tema principal (Dijkstra, heap)
- Que identificaste tu punto débil (decrease-key vs re-insert)
- Que estás dispuesto a recibir ayuda del examinador

Te juro que esto salva más notas que saberse todo perfecto.

---

## 5. Repaso rápido de complejidades (cheat sheet final)

### Estructuras de datos

| Estructura | Buscar | Insertar | Eliminar | Extraer min |
|-----------|--------|----------|----------|-------------|
| Heap | O(n) | O(log n) | O(log n) | O(log n) |
| Hash Table | O(1)* | O(1)* | O(1)* | - |
| Skip List | O(log n)* | O(log n)* | O(log n)* | O(1) |
| BST (balanceado) | O(log n) | O(log n) | O(log n) | O(log n) |
| * = esperado/promedio | | | | |

### Algoritmos de ordenamiento

| Algoritmo | Mejor | Promedio | Peor | Espacio | Estable |
|-----------|-------|----------|------|---------|---------|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) | ✅ |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) | ❌ |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) | ✅ |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | ✅ |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) | ❌ |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) | O(1) | ❌ |
| Counting Sort | O(n+k) | O(n+k) | O(n+k) | O(k) | ✅ |
| Radix Sort | O(d·n) | O(d·n) | O(d·n) | O(n) | ✅ |

### Algoritmos sobre grafos

| Algoritmo | Complejidad | Espacio | Requisitos |
|-----------|-------------|---------|------------|
| DFS | O(V+E) | O(V) | - |
| BFS | O(V+E) | O(V) | - |
| Dijkstra | O((V+E) log V) | O(V) | Pesos ≥ 0 |
| Floyd-Warshall | O(V³) | O(V²) | Sin ciclos negativos |
| Kruskal | O(E log E) | O(V) | - |
| Prim | O((V+E) log V) | O(V) | - |
| Union-Find | O(α(V)) | O(V) | - |
| Orden topológico | O(V+E) | O(V) | Grafo DAG |

### Fórmulas que no te podés olvidar

```
Heap 0-based: padre(i) = (i-1)/2, hijoIzq = 2i+1, hijoDer = 2i+2
Último nodo interno en build-heap: n/2 - 1
Build-heap: O(n) porque Σ j/2^j = 2 (serie convergente)

Dijkstra: relax de aristas con peso w:
  if (dist[v] > dist[u] + w) dist[v] = dist[u] + w

Floyd-Warshall: probar todos los k como intermediarios:
  if (dist[i][j] > dist[i][k] + dist[k][j]) dist[i][j] = dist[i][k] + dist[k][j]

Kruskal: ordenar aristas por peso + Union-Find
Prim: empezar desde un nodo, agregar arista más barata que conecte un nodo visitado con uno no visitado

Hash: load factor = n/m, rehashing cuando supera 0.75
Skip List: probabilidad 1/2 para promover de nivel
```

---

## 6. Checklist final para el examen

### Lo que SÍ tenés que llevar

- [ ] Entendimiento profundo de heap (build-heap O(n), sift-up, sift-down)
- [ ] Implementar hash table desde cero con manejo de colisiones
- [ ] Recorridos DFS y BFS sobre grafos
- [ ] Dijkstra con heap
- [ ] Kruskal con Union-Find
- [ ] Los 3 algoritmos de sorting principales (Merge, Quick, Heap Sort)
- [ ] Saber identificar qué estructura usar para cada problema

### Lo que podés dejar para último momento

- [ ] Floyd-Warshall (es útil pero menos frecuente en exámenes prácticos)
- [ ] Prim (Kruskal suele ser más pedagógico)
- [ ] Radix/Counting Sort (casos específicos nomás)

### Lo que NO tenés que hacer

- [ ] **No** confíes solo en `java.util.PriorityQueue` — sabé implementar heap desde cero
- [ ] **No** confíes solo en `java.util.HashMap` — sabé cómo funciona por abajo
- [ ] **No** te olvides del caso borde (grafo vacío, un solo nodo, etc.)
- [ ] **No** dejés TODO el espacio auxiliar sin usar — las soluciones in-place suman puntos

---

> **Siguiente paso:** Resolvé los 10 ejercicios integradores. Después, dale al simulacro de examen en SIMULACRO.md. Cronometrate. Sin distracciones. Como si fuera el examen real.

> **Recordatorio:** La guía termina cuando podés resolver los 10 ejercicios sin mirar las soluciones, en menos tiempo del que te tomó la primera vez.
