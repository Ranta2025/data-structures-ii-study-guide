# Sesión 01 — Heap / Colas de Prioridad

> **Examen de Suficiencia — Estructura de Datos II**
> Duración estimada: 3–4 sesiones de estudio | Dificultad: ⭐ a ⭐⭐⭐⭐⭐

---

## 📋 Prerrequisitos

Antes de arrancar con esta guía, deberías tener fresco:

- **Arreglos estáticos y dinámicos** (manejo de índices, redimensión)
- **Recursión** (sift-up y sift-down son recursivos o iterativos)
- **Árboles binarios** (nodo, raíz, hoja, altura, profundidad)
- **Complejidad Big-O** (vas a necesitar entender por qué heapify es O(n) y no O(n log n))
- **Genéricos de Java** (`<T extends Comparable<T>>`, `Comparator<T>`)

Si alguno de estos te suena a chino, volvé a la Sesión 00 antes de seguir.

---

## 1.1 — Cola de Prioridad (Priority Queue)

### ¿Qué es?

Una **cola de prioridad** es un TAD (Tipo Abstracto de Datos) que se parece a una cola común, pero con una diferencia FUNDAMENTAL:

| Operación | Cola común (Queue) | Cola de prioridad |
|---|---|---|
| Extracción | FIFO (el primero que entró) | El de **mayor (o menor) prioridad** |
| Inserción | Al final | En cualquier lugar (se reordena internamente) |
| Peek | Mira el frente | Mira el tope (el de mayor/menor prioridad) |

### Analogía: Sala de emergencias

Pensá en un hospital:

- **Cola común**: los pacientes se atienden por orden de llegada. Si llegó un tipo con un yeso roto antes que una señora con un paro cardíaco, el tipo con el yeso se atiende primero. Esto sería un DESASTRE.
- **Cola de prioridad**: cada paciente tiene una urgencia (prioridad). El paro cardíaco se atiende primero, aunque haya llegado después. Cuando dos pacientes tienen la misma urgencia, podés definir un desempate (ej: orden de llegada).

### Operaciones del TAD Priority Queue

```
TAD PriorityQueue<T>:
    insertar(T elemento, int prioridad) → void
    extraerMax() → T          // o extraerMin() según el caso
    peek() → T                // ver el tope sin sacarlo
    estaVacia() → boolean
    tamaño() → int
```

### ⚠️ ERROR COMÚN #1: Pensar que PriorityQueue ordena todo

Una PriorityQueue **NO mantiene el arreglo completamente ordenado**. Solo garantiza que el primer elemento (la raíz) sea el de mayor prioridad. Si iterás sobre ella con un for-each, los elementos NO van a salir ordenados. Para obtenerlos en orden tenés que ir extrayendo uno por uno.

---

## 1.2 — El Heap (Montículo)

### ¿Qué es un heap?

Un **heap** es la estructura de datos más común para implementar una cola de prioridad. Es un **árbol binario con dos propiedades**:

### Propiedad #1: Árbol binario CASI completo

> Un árbol binario es **casi completo** (complete binary tree) cuando todos los niveles están llenos excepto tal vez el último, y el último nivel se llena de **izquierda a derecha**.

```
          10          ← nivel 0 (completo)
        /    \
       9      8       ← nivel 1 (completo)
      / \    / \
     7   6  5   4     ← nivel 2 (completo)
    /
   3                 ← nivel 3 (incompleto, pero lleno de izq a der)
```

Esto es un árbol CASI completo.

```
          10
        /    \
       9      8
      / \    / \
     7   6  5   4
               /
              3     ← ¡NO! El último nivel no está lleno de izquierda a derecha
```

Esto NO es casi completo (hay un hueco a la izquierda del último nivel).

### ¿Por qué es importante esta propiedad?

Porque nos permite representar el árbol con un **arreglo** sin necesidad de punteros. Cada posición del arreglo se corresponde con un nodo del árbol de manera determinística.

### Propiedad #2: Propiedad de heap (heap property)

Hay dos sabores:

| Tipo | Propiedad | Raíz | Uso típico |
|---|---|---|---|
| **Max-Heap** | `padre ≥ hijos` | El MÁXIMO del arreglo | Cola de prioridad que extrae el más grande |
| **Min-Heap** | `padre ≤ hijos` | El MÍNIMO del arreglo | Cola de prioridad que extrae el más chico |

### ⚠️ ERROR COMÚN #2: Confundir Heap con BST (Binary Search Tree)

Esta es UNA DE LAS PREGUNTAS MÁS COMUNES en los exámenes.

| Propiedad | Heap | BST |
|---|---|---|
| Relación padre-hijo | Padre ≥ hijos (en max-heap) | Izquierdo < Padre < Derecho |
| Relación entre hermanos | **NO HAY** orden definido | Hermano izq < hermano der |
| Búsqueda de un valor | O(n) — no sirve para buscar | O(log n) promedio |
| Objetivo | Extraer máximo/mínimo rápido | Buscar valores rápido |

En un heap, **los hermanos no tienen orden**. Podés tener esto:

```
        10
       /  \
      9    7     ← 9 y 7: el 9 es mayor que el 7 y eso está BIEN
```

Y también esto:

```
        10
       /  \
      7    9     ← 7 y 9: también es válido
```

Ambos son max-heaps válidos. En un BST esto sería imposible.

### ⚠️ ERROR COMÚN #3: Representación índice 0-based vs 1-based

Los libros de texto suelen usar representación **1-based** (el primer elemento está en índice 1) porque las fórmulas quedan más lindas:

```
1-based: padre(i) = i/2, hijoIzq(i) = 2i, hijoDer(i) = 2i + 1
```

Pero **Java usa arreglos 0-based**. Si el índice 1-based de tu cabeza no coincide con el 0-based de Java, los cálculos te van a dar mal. Las fórmulas correctas en 0-based son:

```
0-based: padre(i) = (i-1)/2, hijoIzq(i) = 2*i + 1, hijoDer(i) = 2*i + 2
```

---

## 1.3 — Representación con arreglo

### La magia del árbol casi completo

Como el árbol es casi completo, podemos "aplanarlo" en un arreglo recorriéndolo por niveles (BFS). La posición de cada nodo en el arreglo nos dice todo lo que necesitamos sobre sus relaciones:

```
Índice:    0   1   2   3   4   5   6   7   8
Arreglo: [10,  9,  8,  7,  6,  5,  4,  3,  2]

Árbol correspondiente:
          10 (0)
        /      \
      9 (1)     8 (2)
     /    \    /    \
   7 (3) 6 (4)5 (5) 4 (6)
  /  \
3 (7) 2 (8)
```

### Fórmulas fundamentales (0-based)

```java
int padre(int i) {
    return (i - 1) / 2;
}

int hijoIzquierdo(int i) {
    return 2 * i + 1;
}

int hijoDerecho(int i) {
    return 2 * i + 2;
}
```

### ¿Arreglo o nodos?

¿Por qué no usar nodos con referencias como en un árbol normal?

| Aspecto | Arreglo | Nodos con punteros |
|---|---|---|
| Memoria | Contigua, cache-friendly | Dispersa, cache-unfriendly |
| Espacio extra | Solo el arreglo | Punteros izquierdo/derecho (2 por nodo) |
| Calcular padre | O(1) con fórmula | Necesitás referencia al padre o recorrer |
| Acceso a cualquier elemento | O(1) | O(n) para encontrar el último nivel |
| Redimensión | Hay que copiar | Sencilla (se agregan nodos sueltos) |

Para un heap, el arreglo es **casi siempre la mejor opción**. La localidad de referencia (cache locality) hace que las operaciones sean mucho más rápidas en la práctica.

### Dibujando el heap a mano

Saber dibujar un heap a partir de un arreglo (y viceversa) es una habilidad fundamental para el examen.

**Arreglo → Árbol:**
1. El primer elemento es la raíz
2. Para cada elemento en posición `i`, sus hijos están en `2i+1` y `2i+2`
3. Dibujá nivel por nivel

**Árbol → Arreglo:**
1. Hacé un recorrido por niveles (BFS)
2. Poné cada nodo en una posición del arreglo
3. Si falta un hijo (porque el árbol no está completo), dejás ese lugar vacío (aunque en heap nunca falta un hijo sin que falten todos los de la derecha)

---

## 1.4 — Operaciones fundamentales

Todas las operaciones se bancan sobre la **propiedad de heap**. Las operaciones violan esta propiedad temporalmente, y después la restauran moviendo elementos.

### `insertar(x)` — O(log n)

```
1. Poné x al final del arreglo (próxima posición disponible)
2. Mientras x sea mayor que su padre:
     a. Intercambiá x con su padre
     b. Subí a la posición del padre
```

Esto se llama **sift-up**, **bubble-up**, **swim** o **heapify-up**.

```
Insertar 15 en [10, 9, 8, 7, 6, 5, 4, 3]

Paso 1: [10, 9, 8, 7, 6, 5, 4, 3, 15]
                                      ↑
Paso 2: 15 > 8? Sí → swap
        [10, 9, 15, 7, 6, 5, 4, 3, 8]
                    ↑
Paso 3: 15 > 10? Sí → swap
        [15, 9, 10, 7, 6, 5, 4, 3, 8]
         ↑
Paso 4: 15 es raíz → FIN
```

### `extraerMax()` — O(log n)

```
1. Guardá la raíz (es el máximo)
2. Poné el último elemento en la raíz
3. Reducí el tamaño del heap en 1
4. Hacé sift-down desde la raíz
5. Devolvé el máximo guardado
```

Esto se llama **sift-down**, **bubble-down**, **sink** o **heapify-down**.

```
Extraer de [15, 9, 10, 7, 6, 5, 4, 3]

Paso 1: max = 15 (guardar)
Paso 2: raíz = 3 (último elemento)
        [3, 9, 10, 7, 6, 5, 4]
         ↑
Paso 3: sift-down(0):
        3 vs hijos 9 y 10 → 10 es el mayor de los 3
        10 > 3 → swap con 10
        [10, 9, 3, 7, 6, 5, 4]
                 ↑
        3 vs hijos 5 y 4 → 5 es el mayor
        5 > 3 → swap con 5
        [10, 9, 5, 7, 6, 3, 4]
                          ↑
        3 no tiene más hijos → FIN
Paso 4: devolver 15
```

### `peek()` — O(1)

```java
T peek() {
    if (estaVacia()) throw new NoSuchElementException();
    return arreglo[0];  // La raíz
}
```

### ⚠️ ERROR COMÚN #4: Sift-down mal implementado

El error más común en sift-down es **no considerar el caso en que solo existe el hijo izquierdo** (porque el derecho está fuera del tamaño del heap). Siempre verificá que `hijoDer < tamaño` antes de comparar.

---

## 1.5 — Build-Heap (Heapify) — LA GRAN PREGUNTA DE EXAMEN

### ¿Qué es?

Dado un arreglo **desordenado**, convertirlo en un heap **en tiempo O(n)**.

### El algoritmo

```java
void construirHeap(T[] arr) {
    int n = arr.length;
    // Empezamos desde el ÚLTIMO nodo que NO es hoja
    for (int i = n/2 - 1; i >= 0; i--) {
        siftDown(i, n);
    }
}
```

¿Por qué `n/2 - 1`? Porque los nodos desde `n/2` hasta `n-1` son **hojas**. Las hojas ya cumplen la propiedad de heap (no tienen hijos), así que no hace falta procesarlas.

### ¿Por qué O(n) y no O(n log n)?

**ESTA ES LA PREGUNTA MÁS IMPORTANTE DE TODO EL TEMA.**

Si pensás "hago sift-down de n nodos, cada sift-down es O(log n), entonces es O(n log n)", estás en lo correcto... pero SOLO si todos los nodos estuvieran en la raíz.

**La clave:** el sift-down de un nodo cuesta **proporcional a su altura**, no a la altura total del árbol. Y la mayoría de los nodos están cerca de las hojas (altura chica).

Hagamos las cuentas:

| Nivel | Cantidad de nodos | Altura (nodos hacia abajo) | Trabajo total |
|---|---|---|---|
| 0 (raíz) | 1 | h | 1 × h |
| 1 | 2 | h-1 | 2 × (h-1) |
| 2 | 4 | h-2 | 4 × (h-2) |
| ... | ... | ... | ... |
| k | 2^k | h-k | 2^k × (h-k) |
| ... | ... | ... | ... |
| h-1 | 2^{h-1} | 1 | 2^{h-1} × 1 |

El trabajo total es:

```
T(n) = Σ 2^k × (h - k)   para k = 0 hasta h-1
```

Haciendo el cambio de variable `j = h - k`:

```
T(n) = Σ 2^{h-j} × j   para j = 1 hasta h
     = 2^h × Σ j / 2^j   para j = 1 hasta h
```

Sabemos que `Σ j/2^j` para j=1 hasta ∞ converge a **2** (es una serie conocida).

Y `2^h ≈ n` (porque en un árbol casi completo de altura h hay entre 2^h y 2^{h+1}-1 nodos).

Por lo tanto:

```
T(n) ≈ n × 2 = O(n)
```

### En lenguaje humano

> La mayoría de los nodos de un árbol están cerca de las hojas. Los nodos cerca de las hojas hacen sift-down muy corto (pocos niveles). Los nodos que hacen sift-down largo (como la raíz) son muy pocos. El balance entre cantidad de nodos y altura da O(n).

### Build-Heap secuencial vs Heapify

| Método | Código | Complejidad |
|---|---|---|
| Insertar uno por uno | `for (x: arr) heap.insertar(x)` | O(n log n) |
| Heapify (build-heap) | `for (i=n/2-1; i>=0; i--) siftDown(i)` | O(n) |

En un examen típico te pueden preguntar: *"Implementá un método que reciba un arreglo desordenado y lo convierta en un heap en O(n)"*. Si respondés con el loop de insertar uno por uno, perdés puntos. La respuesta correcta es heapify.

### ⚠️ ERROR COMÚN #5: Hacer sift-up en build-heap en vez de sift-down

Si recorrés el arreglo de izquierda a derecha haciendo sift-up, obtenés O(n log n). Para obtener O(n), tenés que ir de derecha a izquierda con sift-down.

---

## 1.6 — Pseudocódigo COMPLETO

Este es el código que tenés que poder escribir **sin mirar** en un examen.

### Max-Heap (iterativo)

```java
void siftUp(int i) {
    while (i > 0 && arr[padre(i)] < arr[i]) {
        swap(padre(i), i);
        i = padre(i);
    }
}

void siftDown(int i, int n) {
    while (true) {
        int mayor = i;
        int izq = 2 * i + 1;
        int der = 2 * i + 2;
        
        if (izq < n && arr[izq] > arr[mayor]) mayor = izq;
        if (der < n && arr[der] > arr[mayor]) mayor = der;
        
        if (mayor == i) break;
        
        swap(i, mayor);
        i = mayor;
    }
}

void insertar(int x) {
    if (tam == arr.length) redimensionar();
    arr[tam++] = x;
    siftUp(tam - 1);
}

int extraerMax() {
    if (tam == 0) throw new NoSuchElementException();
    int max = arr[0];
    arr[0] = arr[--tam];
    siftDown(0, tam);
    return max;
}

void construirHeap(int[] arr, int n) {
    for (int i = n / 2 - 1; i >= 0; i--) {
        siftDown(i, n);
    }
}
```

### Max-Heap (recursivo — el que más le gusta a los profesores)

```java
void siftDown(int i, int n) {
    int mayor = i;
    int izq = 2 * i + 1;
    int der = 2 * i + 2;
    
    if (izq < n && arr[izq] > arr[mayor]) mayor = izq;
    if (der < n && arr[der] > arr[mayor]) mayor = der;
    
    if (mayor != i) {
        swap(i, mayor);
        siftDown(mayor, n);
    }
}
```

La versión recursiva es más elegante y suele ser la que los profesores esperan. La versión iterativa es más eficiente en la práctica (evita el overhead de recursión). Sabé las dos.

---

## 1.7 — Heap Sort

### El algoritmo

Heap Sort combina dos ideas:
1. Build-Heap O(n)
2. Extraer el máximo n veces, cada extracción O(log n)

```java
void heapSort(int[] arr) {
    int n = arr.length;
    
    // Fase 1: construir max-heap O(n)
    for (int i = n / 2 - 1; i >= 0; i--) {
        siftDown(arr, i, n);
    }
    
    // Fase 2: extraer uno por uno O(n log n)
    for (int i = n - 1; i > 0; i--) {
        swap(arr, 0, i);      // mandamos el máximo al final
        siftDown(arr, 0, i);  // restauramos heap en arr[0..i)
    }
}
```

### ¿Por qué funciona in-place?

Porque cuando extraemos el máximo, el arreglo se achica de derecha a izquierda. El "hueco" que queda a la derecha (donde antes estaba el último elemento) lo usamos para poner el máximo extraído. Al final, el arreglo queda ordenado de menor a mayor.

```
Arreglo original: [4, 10, 3, 5, 1]
Fase 1 (build-heap): [10, 5, 3, 4, 1]
Fase 2 (extracción):
  swap(0,4): [1, 5, 3, 4, | 10]  siftDown(0,4) → [5, 4, 3, 1, | 10]
  swap(0,3): [1, 4, 3, | 5, 10]  siftDown(0,3) → [4, 1, 3, | 5, 10]
  swap(0,2): [3, 1, | 4, 5, 10]  siftDown(0,2) → [3, 1, | 4, 5, 10]
  swap(0,1): [1, | 3, 4, 5, 10]  siftDown(0,1) → [1, | 3, 4, 5, 10]
Resultado: [1, 3, 4, 5, 10]
```

### Complejidad

| Caso | Complejidad |
|---|---|
| Mejor caso | O(n log n) |
| Caso promedio | O(n log n) |
| Peor caso | O(n log n) |
| Espacio | O(1) in-place |

### ¿Por qué NO es estable?

La **estabilidad** significa que elementos iguales mantienen su orden relativo original. En Heap Sort, cuando hacés sift-down, elementos iguales pueden intercambiarse, rompiendo el orden relativo.

### Comparación con otros algoritmos

| Algoritmo | Mejor | Promedio | Peor | Espacio | Estable | Característica |
|---|---|---|---|---|---|---|
| **Heap Sort** | O(n log n) | O(n log n) | O(n log n) | O(1) | ❌ | Garantías matemáticas, in-place |
| **Merge Sort** | O(n log n) | O(n log n) | O(n log n) | O(n) | ✅ | Estable, pero usa memoria extra |
| **Quick Sort** | O(n log n) | O(n log n) | O(n²) | O(log n) | ❌ | El más rápido en la práctica |

### ⚠️ ERROR COMÚN #6: Usar una PriorityQueue auxiliar para Heap Sort

Si en el examen decís "Heap Sort es fácil: meto todo en un PriorityQueue y después lo vacío", estás mostrando que no entendiste la gracia. Heap Sort es **in-place**. Si usás una estructura auxiliar, ya no es Heap Sort, es "ordenar con cola de prioridad" y estás usando O(n) memoria extra.

### ⚠️ ERROR COMÚN #7: Confundir el orden final

Si construís un **max-heap** y después extraés el máximo poniéndolo al final del arreglo, obtenés **orden ascendente**. Si querés orden descendente, usá min-heap. Esto confunde a todo el mundo al principio.

---

## 1.8 — Aplicaciones clásicas (preguntas típicas de examen)

### K elementos más grandes (o más chicos)

**Problema:** Dado un arreglo de n elementos, encontrar los K elementos más grandes.

**Solución naïf:** Ordenar el arreglo O(n log n) y tomar los primeros K.

**Solución con heap (O(n log K)):**
1. Crear un min-heap
2. Insertar los primeros K elementos
3. Para cada elemento restante:
   - Si es mayor que el mínimo del heap, extraer el mínimo e insertar el nuevo
4. Al final, el heap contiene los K más grandes

```java
int[] kMasGrandes(int[] arr, int k) {
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    for (int i = 0; i < k; i++) minHeap.add(arr[i]);
    for (int i = k; i < arr.length; i++) {
        if (arr[i] > minHeap.peek()) {
            minHeap.poll();
            minHeap.add(arr[i]);
        }
    }
    return minHeap.stream().mapToInt(Integer::intValue).toArray();
}
```

**Complejidad:** O(n log K) en vez de O(n log n). Si K es chico, la diferencia es enorme.

### Variante: Quick Select (O(n) en promedio)

Para este problema también existe Quick Select, que da O(n) en promedio pero O(n²) en el peor caso. El heap es más predecible.

### Combinar K listas ordenadas

**Problema:** Tenés K listas ordenadas. Querés mergearlas en una sola lista ordenada.

**Solución con heap (O(n log K)):**
1. Crear un min-heap
2. Insertar el primer elemento de cada lista (K elementos)
3. Mientras el heap no esté vacío:
   - Extraer el mínimo y agregarlo al resultado
   - De la lista de donde vino ese elemento, insertar el siguiente

```java
List<Integer> combinarListas(List<List<Integer>> listas) {
    // heap de pares (valor, índiceDeLista, índiceEnLista)
    PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
    
    for (int i = 0; i < listas.size(); i++) {
        if (!listas.get(i).isEmpty()) {
            heap.add(new int[]{listas.get(i).get(0), i, 0});
        }
    }
    
    List<Integer> resultado = new ArrayList<>();
    while (!heap.isEmpty()) {
        int[] menor = heap.poll();
        resultado.add(menor[0]);
        int sig = menor[2] + 1;
        if (sig < listas.get(menor[1]).size()) {
            heap.add(new int[]{listas.get(menor[1]).get(sig), menor[1], sig});
        }
    }
    return resultado;
}
```

### Mediana dinámica

**Problema:** Tenés un flujo de números. En cualquier momento te pueden preguntar la mediana.

**Solución con dos heaps:**
1. Max-heap para la mitad inferior de los números
2. Min-heap para la mitad superior
3. La mediana es la raíz del max-heap (si cantidad impar) o el promedio de ambas raíces (si par)

```java
class MedianFinder {
    PriorityQueue<Integer> maxHeap; // mitad inferior
    PriorityQueue<Integer> minHeap; // mitad superior
    
    public MedianFinder() {
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        minHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
            maxHeap.add(num);
        } else {
            minHeap.add(num);
        }
        // Balancear: maxHeap puede tener a lo sumo 1 elemento más
        if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.add(maxHeap.poll());
        } else if (minHeap.size() > maxHeap.size()) {
            maxHeap.add(minHeap.poll());
        }
    }
    
    public double findMedian() {
        if (maxHeap.size() == minHeap.size()) {
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
        }
        return maxHeap.peek();
    }
}
```

### Planificación de procesos (CPU Scheduling)

Los sistemas operativos suelen usar colas de prioridad para decidir qué proceso ejecutar:

- **Prioridad fija:** cada proceso tiene una prioridad estática
- **Prioridad dinámica:** la prioridad cambia con el tiempo (ej: aging para evitar starvation)

### Dijkstra y Prim

Ambos algoritmos de teoría de grafos usan un heap internamente:

- **Dijkstra** (camino mínimo): usa un min-heap de distancias. La operación `decrease-key` es crítica aquí para actualizar distancias.
- **Prim** (árbol de expansión mínima): usa un min-heap de aristas.

La implementación ingenua de Dijkstra sin heap es O(V²). Con heap es O((V+E) log V).

---

## 1.9 — Java: `java.util.PriorityQueue`

### Concepto básico

En Java, `java.util.PriorityQueue` es una implementación de **min-heap** por defecto. El elemento con menor prioridad (según el orden natural o un Comparator) sale primero.

### Constructores principales

```java
// Min-heap (orden natural: el más chico tiene prioridad)
PriorityQueue<Integer> minHeap = new PriorityQueue<>();

// Max-heap (usando reverseOrder)
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

// Con capacidad inicial y Comparator
PriorityQueue<Tarea> pq = new PriorityQueue<>(capacidad, comparator);

// A partir de una colección
PriorityQueue<Tarea> pq = new PriorityQueue<>(lista);
```

### Métodos principales

```java
// Insertar (encola)
pq.add(elemento);
pq.offer(elemento);    // igual que add, pero no lanza excepción

// Ver el tope sin sacar
pq.peek();              // null si está vacío

// Extraer (desencola)
pq.poll();              // null si está vacío
pq.remove();            // lanza NoSuchElementException si está vacío

// Otros
pq.size();
pq.isEmpty();
pq.clear();
```

### Usando Comparator personalizado

```java
// Con lambda
PriorityQueue<Tarea> pq = new PriorityQueue<>((a, b) -> b.prioridad - a.prioridad);

// Con clase anónima
PriorityQueue<Tarea> pq = new PriorityQueue<>(new Comparator<Tarea>() {
    @Override
    public int compare(Tarea a, Tarea b) {
        return Integer.compare(b.prioridad, a.prioridad);
    }
});
```

### ⚠️ ERROR COMÚN #8: PriorityQueue con objetos mutables

Si modificás un objeto después de insertarlo en la PriorityQueue, el heap **NO se reordena automáticamente**. La PriorityQueue no sabe que el objeto cambió. Tenés que sacarlo, modificarlo, y volverlo a insertar.

```java
// MAL:
Tarea t = new Tarea("baja", 1);
pq.add(t);
t.prioridad = 10;  // ¡La PriorityQueue no se entera!

// BIEN:
pq.remove(t);
t.prioridad = 10;
pq.add(t);
```

### ⚠️ ERROR COMÚN #9: La PriorityQueue no es sincronizada

`PriorityQueue` no es thread-safe. Si necesitás acceso concurrente, usá `PriorityBlockingQueue`.

### Peligro de examen: implementar DESDE CERO

En los exámenes de estructuras de datos, **es muy probable que te pidan implementar el heap vos mismo** sin usar `java.util.PriorityQueue`. Las razones:

1. Quieren ver que entendés cómo funciona por abajo
2. Quieren ver que sabés manejar arreglos
3. Quieren ver que podés implementar sift-up y sift-down sin ayuda

**No te confíes solo en saber usar la API de Java.** Practicá implementando desde cero todos los ejercicios de esta guía.

---

## 1.10 — Tabla comparativa de complejidades

### Operaciones del heap

| Operación | Complejidad | Explicación |
|---|---|---|
| `peek()` | O(1) | Solo leemos la raíz |
| `insertar(x)` | O(log n) | Sift-up desde la última posición |
| `extraerMax/Min()` | O(log n) | Sift-down desde la raíz |
| `construirHeap()` | O(n) | Heapify desde el último nodo interno |
| `eliminar(x)` | O(n) primero para encontrar x, O(log n) para re-heapificar |
| `disminuirClave(i, v)` | O(log n) | Cambiar valor y sift-up/sift-down |

### Heap vs otras estructuras

| Operación | Heap | BST balanceado | Arreglo ordenado | Lista enlazada |
|---|---|---|---|---|
| Insertar | O(log n) | O(log n) | O(n) | O(1) o O(n) |
| Extraer min | O(log n) | O(log n) (o min) | O(1) | O(n) |
| Peek min | O(1) | O(log n) | O(1) | O(n) |
| Buscar | O(n) | O(log n) | O(log n) | O(n) |
| Memoria extra | O(1) | O(n) punteros | 0 | O(n) punteros |

---

## Resumen mental para el examen

```
HEAP EN 10 SEGUNDOS:
┌──────────────────────────────────────┐
│  Árbol binario CASI COMPLETO          │
│  Representado en ARREGLO              │
│  Max-Heap: raíz es el MÁXIMO          │
│  Min-Heap: raíz es el MÍNIMO          │
│  Sift-up al insertar (↑)              │
│  Sift-down al extraer (↓)            │
│  Build-Heap: O(n), de abajo arriba    │
│  Heap Sort: build-heap + n extracciones│
└──────────────────────────────────────┘

FÓRMULAS (0-based):
  padre(i) = (i-1)/2
  hijoIzq(i) = 2*i + 1
  hijoDer(i) = 2*i + 2
  último nodo interno = n/2 - 1
```

---

## ✅ Checklist de preparación

### Nivel ⭐ (Mínimo para aprobar)
- [ ] Entiendo qué es una cola de prioridad y en qué se diferencia de una cola común
- [ ] Sé la diferencia entre Max-Heap y Min-Heap
- [ ] Puedo dibujar un heap a partir de un arreglo y viceversa
- [ ] Conozco las fórmulas padre/hijo en 0-based
- [ ] Implementé un MinHeap desde cero con insert, extractMin y peek
- [ ] Analicé la complejidad de cada operación

### Nivel ⭐⭐
- [ ] Implementé un heap genérico con `<T extends Comparable<T>>`
- [ ] Implementé MaxHeap por separado
- [ ] Sé explicar por qué build-heap es O(n)

### Nivel ⭐⭐⭐
- [ ] Implementé build-heap desde un arreglo desordenado
- [ ] Resolví "K elementos más grandes" con heap de tamaño K
- [ ] Resolví "Combinar K listas ordenadas"
- [ ] Implementé Heap Sort in-place

### Nivel ⭐⭐⭐⭐
- [ ] Implementé mediana dinámica con dos heaps
- [ ] Implementé decrease-key
- [ ] Implementé heap con Comparator personalizado (Comparable + Comparator)

### Nivel ⭐⭐⭐⭐⭐
- [ ] Implementé heap con redimensión automática
- [ ] Puedo implementar Dijkstra y entender por qué necesita decrease-key
- [ ] Puedo explicar la diferencia entre heap, BST y arreglo ordenado en términos de complejidades

---

## 📚 Referencias

- **CLRS** (Introduction to Algorithms, 3rd ed.) — Capítulo 6: Heapsort
- **Weiss** (Data Structures and Algorithm Analysis in Java) — Capítulo 6: Priority Queues (Heaps)
- **Sedgewick & Wayne** (Algorithms, 4th ed.) — Section 2.4: Priority Queues
- Documentación oficial de Java: [java.util.PriorityQueue](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html)

---

> **Siguiente sesión:** Sesión 02 — Árboles AVL y Rotaciones
