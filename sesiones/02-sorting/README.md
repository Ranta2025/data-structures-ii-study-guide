# Sesión 02 — Algoritmos de Ordenación (Sorting)

> **Examen de Suficiencia — Estructura de Datos II (Java)**

---

## 1. Conceptos Fundamentales

### ¿Qué es ordenar?

Ordenar es reorganizar elementos en una secuencia según un criterio de orden (numérico, lexicográfico, etc.).

### ¿Por qué importa?

- Búsqueda binaria requiere datos ordenados
- Muchos algoritmos (ej: fusionar listas, detectar duplicados) son triviales con datos ordenados
- Los humanos consumen mejor la información ordenada
- Es prerrequisito para estructuras avanzadas (B-Trees, merges)

### Estabilidad

Un algoritmo es **estable** si preserva el orden relativo de elementos con clave igual.

```
Ej: Ordenar personas por apellido y luego por fecha de nacimiento
                                ↓ estable
[("Pérez", 1990), ("Pérez", 1985)] → [("Pérez", 1985), ("Pérez", 1990)]
```

Si el segundo sort es estable, el orden del primero se conserva. Si NO es estable, perdés la ordenada anterior.

⚠️ **ERROR COMÚN:** Pensar que estabilidad no importa. Importa un montón cuando encadenás criterios de ordenación.

### In-place

Un algoritmo es **in-place** si usa O(1) espacio extra (independiente del tamaño del arreglo). Modifica la estructura original.

- In-place: Bubble, Selection, Insertion, Quick, Heap
- NO in-place: Merge (necesita O(n) extra), Counting, Radix

### Comparaciones vs Intercambios (Swaps)

- **Comparaciones:** determinan el orden entre elementos
- **Swaps:** cantidad de veces que movés elementos de posición
- Algunos algoritmos minimizan comparaciones (Quick), otros minimizan swaps (Selection)

---

## 2. Tabla Comparativa

| Algoritmo    | Peor       | Promedio    | Mejor       | Espacio | Estable | In-place |
|--------------|------------|-------------|-------------|---------|---------|----------|
| Bubble       | O(n²)      | O(n²)       | O(n)        | O(1)    | Sí      | Sí       |
| Selection    | O(n²)      | O(n²)       | O(n²)       | O(1)    | No      | Sí       |
| Insertion    | O(n²)      | O(n²)       | O(n)        | O(1)    | Sí      | Sí       |
| Merge        | O(n log n) | O(n log n)  | O(n log n)  | O(n)    | Sí      | No       |
| Quick        | O(n²)      | O(n log n)  | O(n log n)  | O(log n)| No      | Sí       |
| Heap         | O(n log n) | O(n log n)  | O(n log n)  | O(1)    | No      | Sí       |

⚠️ **ERROR COMÚN #3:** Decir que Quick Sort es _siempre_ O(n log n). **FALSO.** Su peor caso es O(n²).

---

## 3. Cada Algoritmo en Detalle

---

### 3.1 Bubble Sort

**Cómo funciona:** Recorré el arreglo comparando pares adyacentes. Si están invertidos, intercambialos. El elemento más grande "burbujea" hasta el final. Repetí sin el último.

**Analogía:** Como las burbujas en una gaseosa — las más livianas suben.
**Analogía 2:** Como ordenar cartas en la mano moviendo de a pares, muy lentamente.

**Optimización:** Agregá una bandera. Si en una pasada completa no hubo intercambios, ya está ordenado.

```java
void bubbleSort(int[] arr) {
    boolean swapped;
    for (int i = 0; i < arr.length - 1; i++) {
        swapped = false;
        for (int j = 0; j < arr.length - 1 - i; j++) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
                swapped = true;
            }
        }
        if (!swapped) break;
    }
}
```

**Por qué es el peor:** Muchos swaps innecesarios. Selection hace menos swaps. Insertion hace menos comparaciones en datos casi ordenados.

**Animación mental con [5, 1, 4, 2, 8]:**

```
Pasada 1:
[5, 1, 4, 2, 8] → 5>1, swap → [1, 5, 4, 2, 8]
[1, 5, 4, 2, 8] → 5>4, swap → [1, 4, 5, 2, 8]
[1, 4, 5, 2, 8] → 5>2, swap → [1, 4, 2, 5, 8]
[1, 4, 2, 5, 8] → 5<8, no swap

Pasada 2:
[1, 4, 2, 5, 8] → 1<4, no swap
[1, 4, 2, 5, 8] → 4>2, swap → [1, 2, 4, 5, 8]
[1, 2, 4, 5, 8] → 4<5, no swap

Pasada 3:
[1, 2, 4, 5, 8] → 1<2, no swap
[1, 2, 4, 5, 8] → 2<4, no swap → swapped=false → break
```

---

### 3.2 Selection Sort

**Cómo funciona:** Buscá el mínimo en la parte desordenada del arreglo. Intercambialo con el primer elemento desordenado. Repetí.

**Analogía:** Como seleccionar la carta más chica de un mazo y ponerla al principio.

```java
void selectionSort(int[] arr) {
    for (int i = 0; i < arr.length - 1; i++) {
        int minIdx = i;
        for (int j = i + 1; j < arr.length; j++) {
            if (arr[j] < arr[minIdx]) minIdx = j;
        }
        int temp = arr[i];
        arr[i] = arr[minIdx];
        arr[minIdx] = temp;
    }
}
```

**Por qué siempre O(n²):** SIEMPRE recorre completo el resto del arreglo buscando el mínimo. No hay forma temprana de cortar.

**Ventaja:** Hace O(n) swaps — el mínimo posible entre los cuadráticos.

**Animación mental con [5, 1, 4, 2, 8]:**

```
[5, 1, 4, 2, 8] → mínimo en índice 1 (1), swap con índice 0 → [1, 5, 4, 2, 8]
[1, 5, 4, 2, 8] → mínimo en índice 3 (2), swap con índice 1 → [1, 2, 4, 5, 8]
[1, 2, 4, 5, 8] → mínimo en índice 2 (4), swap consigo mismo → [1, 2, 4, 5, 8]
[1, 2, 4, 5, 8] → mínimo en índice 3 (5), swap consigo mismo → [1, 2, 4, 5, 8]
```

---

### 3.3 Insertion Sort

**Cómo funciona:** Tomá un elemento de la parte desordenada. Insertalo en la posición correcta de la parte ordenada, desplazando elementos hacia la derecha.

**Analogía:** Como ordenar cartas en la mano — tomás una carta y la insertás en su lugar entre las que ya tenés ordenadas.

```java
void insertionSort(int[] arr) {
    for (int i = 1; i < arr.length; i++) {
        int key = arr[i];
        int j = i - 1;
        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = key;
    }
}
```

**Excelente para arreglos casi ordenados:** Si cada elemento está a O(1) posiciones de su lugar, el while interno recorre pocas veces → O(n).

**Dato clave:** TimSort, el algoritmo que Java usa para `Arrays.sort()` con objetos, es una mezcla de Merge Sort + Insertion Sort. Usa Insertion Sort para sub-arreglos chicos.

**Animación mental con [5, 1, 4, 2, 8]:**

```
i=1, key=1: [5, >, 4, 2, 8] → 5>1, desplazo → [1, 5, 4, 2, 8]
i=2, key=4: [1, 5, >, 2, 8] → 5>4, desplazo → [1, 4, 5, 2, 8]
i=3, key=2: [1, 4, 5, >, 8] → 5>2, desplazo → [1, 4, 2, 5, 8]
                                      4>2, desplazo → [1, 2, 4, 5, 8]
i=4, key=8: [1, 2, 4, 5, >] → 5<8, queda
```

---

### 3.4 Merge Sort

**Cómo funciona:** Dividí el arreglo en dos mitades, ordená cada una recursivamente, mezclalas.

**Analogía:** Como mezclar dos pilas de cartas ya ordenadas — siempre agarrás la más chica de las dos puntas.

```java
void mergeSort(int[] arr, int left, int right) {
    if (left < right) {
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }
}

void merge(int[] arr, int left, int mid, int right) {
    int[] temp = new int[right - left + 1];
    int i = left, j = mid + 1, k = 0;
    while (i <= mid && j <= right) {
        if (arr[i] <= arr[j]) temp[k++] = arr[i++];
        else temp[k++] = arr[j++];
    }
    while (i <= mid) temp[k++] = arr[i++];
    while (j <= right) temp[k++] = arr[j++];
    for (i = 0; i < temp.length; i++) arr[left + i] = temp[i];
}
```

⚠️ **ERROR COMÚN #1:** Olvidar que necesita O(n) espacio extra para mezclar. Cada llamada recursiva crea un arreglo temporal.

⚠️ **ERROR COMÚN #2:** Decir que es in-place. **NO.** El arreglo temporal `temp` hace que sea O(n) extra.

**Es estable:** La condición `arr[i] <= arr[j]` (con `<` inestable, con `<=` estable) preserva el orden de elementos iguales.

**Animación mental con [5, 1, 4, 2, 8]:**

```
                    [5, 1, 4, 2, 8]
                   /                \
            [5, 1, 4]           [2, 8]
           /        \           /     \
        [5, 1]     [4]       [2]    [8]
        /     \
      [5]    [1]
        \    /
       merge → [1, 5]
           \  /
     merge → [1, 4, 5]
               \       /
           merge → [1, 2, 4, 5, 8]
```

---

### 3.5 Quick Sort

**Cómo funciona:** Elegí un pivote. Particioná el arreglo: todos los menores al pivote a la izquierda, todos los mayores a la derecha. Aplicá recursivamente en cada partición.

**Analogía:** Como dividir un grupo de personas por altura: poné a alguien como referencia, los más bajos a un lado, los más altos al otro. Repetí en cada grupo.

```java
void quickSort(int[] arr, int low, int high) {
    if (low < high) {
        int pi = partition(arr, low, high);
        quickSort(arr, low, pi - 1);
        quickSort(arr, pi + 1, high);
    }
}

int partition(int[] arr, int low, int high) {
    int pivot = arr[high];
    int i = low - 1;
    for (int j = low; j < high; j++) {
        if (arr[j] <= pivot) {
            i++;
            int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
        }
    }
    int temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
    return i + 1;
}
```

#### Partición de Lomuto vs Hoare

| Característica | Lomuto | Hoare |
|----------------|--------|-------|
| Pivote | Último elemento | Primer/medio elemento |
| Swaps | Más swaps | Menos swaps |
| Implementación | Simple | Un poco más compleja |
| Rendimiento | Peor en datos repetidos | Mejor en datos repetidos |

Usamos Lomuto porque es más fácil de recordar para el examen.

⚠️ **ERROR COMÚN #3:** Decir que Quick Sort es _siempre_ O(n log n). **FALSO.** Si el pivote es siempre el mínimo o máximo (arreglo ya ordenado con pivote en el extremo), la partición queda de 0 y n-1 → O(n²).

#### ¿Por qué el peor caso es O(n²)?

```
Arreglo ya ordenado: [1, 2, 3, 4, 5]
Pivote = último = 5 → partición: [1,2,3,4] | [5]
Pivote = último = 4 → partición: [1,2,3] | [4]
... siempre una partición de 1 elemento y otra de n-1
→ n + (n-1) + (n-2) + ... + 1 = O(n²)
```

#### ¿Cómo mitigarlo?

- **Pivote aleatorio:** elegí un índice al azar entre low y high, swapealo al final, y usalo como pivote
- **Mediana de tres:** tomá arr[low], arr[mid], arr[high], ordenalos, usá el del medio como pivote

```java
// Pivote aleatorio
int randomPivot = low + (int)(Math.random() * (high - low + 1));
int temp = arr[randomPivot]; arr[randomPivot] = arr[high]; arr[high] = temp;
// después seguís con partición normal
```

**Animación mental con [5, 1, 4, 2, 8] (pivote = último = 8):**

```
Partición: pivote=8, i=-1
  j=0: 5<8 → i=0, swap [5,1,4,2,8]
  j=1: 1<8 → i=1, swap [5,1,4,2,8]
  j=2: 4<8 → i=2, swap [5,1,4,2,8]
  j=3: 2<8 → i=3, swap [5,1,4,2,8]
  j=4: 8≤8, salta
  → swap arr[4] con arr[4] → pivote en índice 4
  → izquierda: [5,1,4,2], derecha: [8]

quickSort([5,1,4,2]):
  partición: pivote=2, i=-1
  j=0: 5>2 → no swap
  j=1: 1<2 → i=0, swap → [1,5,4,2]
  j=2: 4>2 → no swap
  → swap arr[2] con arr[3] → [1,2,4,5], pivote en índice 1
  → izquierda: [1], derecha: [4,5]
... hasta ordenar todo
```

---

### 3.6 Heap Sort

**Cómo funciona:** Construí un max-heap con el arreglo (O(n)). Extraé el máximo (raíz), ponelo al final, reducí el heap, heapify (O(log n)). Repetí n veces.

**Analogía:** Como sacar siempre la persona más alta de un grupo, ponerla al final de la fila, y reacomodar el grupo.

**Conexión directa con la Sesión 01 (Heaps):**
- `buildMaxHeap()` → versión iterativa/floyd del heapify desde arr.length/2 hasta 0
- `extractMax()` → swap raíz con último, heapify sobre el resto

```java
void heapSort(int[] arr) {
    int n = arr.length;
    for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
    for (int i = n - 1; i > 0; i--) {
        int temp = arr[0]; arr[0] = arr[i]; arr[i] = temp;
        heapify(arr, i, 0);
    }
}

void heapify(int[] arr, int n, int i) {
    int largest = i;
    int left = 2 * i + 1;
    int right = 2 * i + 2;
    if (left < n && arr[left] > arr[largest]) largest = left;
    if (right < n && arr[right] > arr[largest]) largest = right;
    if (largest != i) {
        int swap = arr[i]; arr[i] = arr[largest]; arr[largest] = swap;
        heapify(arr, n, largest);
    }
}
```

**In-place, NO estable:** El heapify mueve elementos sin considerar su orden original.

**Animación mental con [5, 1, 4, 2, 8]:**

```
Build max-heap:
        5                          8
      /   \                      /   \
     1     4    → heapify →     5     4
    / \                        / \
   2   8                      2   1

Extracción:
  swap(8,1) → [1,5,4,2, | 8] heapify sobre [1,5,4,2]
        5
      /   \
     1     4    → heapify(0) → 5 es mayor
    /
   2

  swap(5,2) → [2,1,4, | 5,8] heapify sobre [2,1,4]
        4
      /   \
     2     1

  swap(4,1) → [1,2, | 4,5,8] heapify sobre [1,2]
        2
      /
     1

  swap(2,1) → [1, | 2,4,5,8]
  → [1, 2, 4, 5, 8]
```

---

## 4. Comparación y Cuándo Usar Cada Uno

| Situación | Algoritmo recomendado |
|-----------|----------------------|
| Arreglo casi ordenado | Insertion Sort (O(n) en mejor caso) |
| Necesito estabilidad | Merge Sort |
| Poca memoria disponible | Heap Sort (O(1) extra) |
| Datos aleatorios, no importa estabilidad | Quick Sort (promedio O(n log n)) |
| Enseñanza / aprendizaje | Bubble Sort (fácil de entender) |
| Java `Arrays.sort()` primitivos | Dual-Pivot Quick Sort |
| Java `Arrays.sort()` objetos | TimSort (Merge Sort + Insertion Sort hybrid) |

### Preguntas típicas de examen

**1. ¿Cuál es el único algoritmo de la lista que es NO in-place?** → Merge Sort

**2. ¿Cuál tiene el mejor caso O(n)?** → Bubble (con bandera) e Insertion Sort

**3. ¿Cuál tiene el peor caso O(n²) pero en promedio O(n log n)?** → Quick Sort

**4. ¿Cuál es estable y O(n log n) en todos los casos?** → Merge Sort

**5. ¿Cuál es in-place, O(n log n) en todos los casos, pero NO estable?** → Heap Sort

---

## 5. Checklist — ¿Qué tenés que saber para el examen?

- [ ] Explicar qué es estabilidad y dar un ejemplo concreto
- [ ] Explicar qué significa in-place
- [ ] Reconocer las complejidades de cada algoritmo en cada caso
- [ ] Implementar Bubble Sort con optimización de bandera
- [ ] Implementar Selection Sort
- [ ] Implementar Insertion Sort
- [ ] Implementar Merge Sort completo (merge + mergeSort)
- [ ] Implementar Quick Sort con partición de Lomuto
- [ ] Implementar Heap Sort usando heapify
- [ ] Explicar por qué Quick Sort puede ser O(n²) y cómo mitigarlo
- [ ] Explicar por qué Merge Sort no es in-place
- [ ] Elegir el algoritmo correcto según la situación
- [ ] Rastrear paso a paso cada algoritmo en un arreglo chico
- [ ] Comparar cantidad de comparaciones y swaps entre algoritmos
- [ ] Conocer los híbridos que usa Java: Dual-Pivot Quick Sort y TimSort
