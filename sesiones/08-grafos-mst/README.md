# Sesión 08 — Grafos: MST (Árbol de Cubrimiento Mínimo)

> **Examen de Suficiencia — Estructura de Datos II**
> Duración estimada: 2–3 sesiones de estudio | Dificultad: ⭐ a ⭐⭐⭐⭐⭐

---

## 📋 Prerrequisitos

Antes de arrancar, deberías tener fresco:

- **Grafos fundamentales** (representación con listas y matrices de adyacencia)
- **BFS/DFS** (recorridos, detección de ciclos, componentes conexas)
- **Dijkstra** (porque Prim es casi idéntico y la confusión es CONSTANTE en exámenes)
- **Cola de prioridad / Min-Heap** (Sesión 01 — esencial para Prim)
- **Complejidad Big-O** (comparar E log E vs V²)
- **Comparable/Comparator** (para ordenar aristas en Kruskal)

Si no tenés claros grafos fundamentales, volvé a la Sesión 06 antes de seguir.

---

## 1.1 — ¿Qué es un MST (Minimum Spanning Tree)?

### Definición

Un **árbol de cubrimiento mínimo** (MST — Minimum Spanning Tree) de un grafo **conexo, no dirigido y con pesos** es un subconjunto de aristas que:

1. Conecta **TODOS** los vértices
2. No tiene **ciclos** (es un árbol)
3. Minimiza la **suma total de los pesos**

Si el grafo tiene `V` vértices, un MST tiene exactamente **`V - 1`** aristas.

```
Grafo original (V=5):             MST (V-1=4 aristas):
     A ──5── B                        A ──5── B
     |       | \                       |       |
     2       3  1                      2       3
     |       |   \                     |       |
     C ──4── D ── E                    C       D   E
                                      (no, esto no es conexo)

     MST real:
     A ──5── B
     |       |
     2       3
     |       |
     C       D ──1── E
     Peso total: 5+2+3+1 = 11
```

### Propiedades fundamentales

- Para un grafo con `V` vértices, todo MST tiene **exactamente V-1 aristas**
- Si el grafo tiene aristas con el mismo peso, **puede haber múltiples MSTs**
- Si todas las aristas tienen pesos **distintos**, el MST es **único**

### ⚠️ ERROR COMÚN #1: Confundir MST con camino mínimo

| Concepto | MST (Kruskal/Prim) | Camino mínimo (Dijkstra/Floyd) |
|---|---|---|
| Conecta | TODOS los vértices | Dos vértices específicos |
| Resultado | Árbol con V-1 aristas | Una ruta entre origen y destino |
| Peso total | Mínimo POSIBLE para conectar todo | Mínimo entre dos puntos |
| Ejemplo | Red eléctrica de una ciudad | Navegación GPS |

**PREGUNTA DE EXAMEN CLÁSICA:** "Encontrá el camino más corto entre A y B" ≠ "Encontrá la forma más barata de conectar todos los nodos". Si respondés con Dijkstra cuando preguntan MST, perdiste TODO el puntaje.

---

## 1.2 — Propiedades clave (teoremas fundamentales)

### Teorema del Corte (Cut Property)

> Si particionamos los vértices de un grafo en **dos conjuntos** (un corte), la arista de **menor peso** que cruza ese corte pertenece a **algún** MST.

```
     Conjunto S          Conjunto V-S
     ┌─────┐            ┌─────┐
     │ A   │            │   D │
     │   B │──2── C ──3──┤   E │
     │     │ \          │     │
     │  F  │  1         │  G  │
     └─────┘    └───────┘     │
          ─────────4──────────
          
     Cortes posibles:
     S = {A, B, F}  → aristas que cruzan: (A-C)=2, (B-C)=3, (F-C)=4
                       → la menor es (A-C)=2 → pertenece a algún MST
     S = {C}        → aristas que cruzan: (C-A)=2, (C-B)=3, (C-D)=3, (C-F)=4
                       → la menor es (C-A)=2 → pertenece a algún MST
```

**Para qué sirve:** Kruskal y Prim usan esta propiedad implícitamente. Kruskal: cada vértice es su propio conjunto, y cuando agregás la arista más chica que conecta dos componentes, estás aplicando el teorema del corte. Prim: el conjunto S es el árbol actual, y siempre agregás la arista más chica que sale de S.

### Teorema del Ciclo (Cycle Property)

> La arista de **mayor peso** en un ciclo **NO pertenece** a ningún MST.

```
     A ──5── B
     |       |
     2       3
     |       |
     C ──4── D

     Ciclo: A-B-D-C-A
     Aristas del ciclo: (A-B)=5, (B-D)=3, (C-D)=4, (A-C)=2
     La mayor es (A-B)=5 → NO está en ningún MST

     MST:
     A ──2── C ──4── D ──3── B     Peso: 9
```

**Para qué sirve:** podés descartar aristas que son las más pesadas de algún ciclo sin necesidad de procesarlas.

### Resumen de los dos teoremas

| Teorema | Dice | Sirve para |
|---------|------|------------|
| Corte | La arista más CHICA que cruza un corte → SÍ está en algún MST | Justificar por qué Kruskal/Prim funcionan |
| Ciclo | La arista más GRANDE de un ciclo → NO está en ningún MST | Descartar aristas innecesarias (optimización) |

---

## 1.3 — Union-Find (Disjoint Set) — FUNDAMENTAL para Kruskal

### ¿Qué es?

Union-Find (o Disjoint Set Union, DSU) es una estructura que mantiene una colección de **conjuntos disjuntos** y permite dos operaciones muy rápido:

| Operación | ¿Qué hace? | En MST |
|-----------|-----------|--------|
| `find(x)` | ¿A qué conjunto pertenece x? | ¿Están los dos vértices en la misma componente? |
| `union(a, b)` | Fusionar los conjuntos de a y b | Conectar dos componentes agregando una arista al MST |

**Analogía:** pensá en grupos de personas en una fiesta. Al principio cada uno está solo. Cuando dos personas se conocen, forman un grupo. `find(x)` te dice "¿de qué grupo es x?" y `union(a,b)` dice "los grupos de a y b ahora son uno solo".

### Implementación básica (sin optimizaciones)

```java
class UnionFind {
    int[] padre;

    UnionFind(int n) {
        padre = new int[n];
        for (int i = 0; i < n; i++) padre[i] = i;
    }

    int find(int x) {
        while (padre[x] != x)
            x = padre[x];       // subir hasta la raíz
        return x;
    }

    void union(int a, int b) {
        int raizA = find(a);
        int raizB = find(b);
        if (raizA != raizB)
            padre[raizB] = raizA;  // uno debajo del otro
    }
}
```

**Problema:** sin optimizaciones, el árbol puede degenerar en una lista. `find` sería O(n) y Kruskal pasaría a O(E·V) en vez de O(E log E).

### Path Compression

Apenas encontrás la raíz, **actualizás el padre** de todos los nodos del camino para que apunten directamente a la raíz.

```java
int find(int x) {
    if (padre[x] != x)
        padre[x] = find(padre[x]); // path compression
    return padre[x];
}
```

Visualmente:

```
Antes de find(4):          Después de find(4):
    0                        0
    |                     /  |  \
    1                    1   2   4
    |
    2
    |
    3
    |
    4
```

### Union by Rank

Siempre **colgá el árbol más chico debajo del más grande** para mantener la altura controlada.

```java
void union(int a, int b) {
    int raizA = find(a), raizB = find(b);
    if (raizA == raizB) return;
    if (rango[raizA] < rango[raizB])
        padre[raizA] = raizB;
    else if (rango[raizA] > rango[raizB])
        padre[raizB] = raizA;
    else {
        padre[raizB] = raizA;
        rango[raizA]++;
    }
}
```

### Complejidad

| Versión | `find` | `union` |
|---------|--------|---------|
| Sin optimizaciones | O(n) | O(n) |
| Path compression | O(log n) amortizado | O(log n) amortizado |
| Union by rank | O(log n) | O(log n) |
| **Ambas** (estándar) | **O(α(n)) ~ O(1)** | **O(α(n)) ~ O(1)** |

**α(n)** es la función inversa de Ackermann. Crece tan despacio que para cualquier n práctico (menos que el número de átomos del universo), α(n) ≤ 4. Es **esencialmente O(1)**.

### Código completo

```java
class UnionFind {
    int[] padre;
    int[] rango;

    UnionFind(int n) {
        padre = new int[n];
        rango = new int[n];
        for (int i = 0; i < n; i++) padre[i] = i;
    }

    int find(int x) {
        if (padre[x] != x)
            padre[x] = find(padre[x]);
        return padre[x];
    }

    void union(int a, int b) {
        int raizA = find(a), raizB = find(b);
        if (raizA == raizB) return;
        if (rango[raizA] < rango[raizB])
            padre[raizA] = raizB;
        else if (rango[raizA] > rango[raizB])
            padre[raizB] = raizA;
        else {
            padre[raizB] = raizA;
            rango[raizA]++;
        }
    }
}
```

### ⚠️ ERROR COMÚN #2: No implementar path compression

Sin path compression, Kruskal se vuelve lento: `O(E log E + V²)` en vez de `O(E log E)`. Para grafos grandes, la diferencia es brutal. **Siempre** implementá path compression y union by rank.

### ⚠️ ERROR COMÚN (sutileza): find con while vs recursión

```java
// MAL: iterativo sin path compression
int find(int x) {
    while (padre[x] != x) x = padre[x];
    return x;
}

// BIEN: recursivo con path compression
int find(int x) {
    if (padre[x] != x) padre[x] = find(padre[x]);
    return padre[x];
}
```

Si hacés el find iterativo, **no podés aplicar path compression** fácilmente. Necesitás dos pasadas: primero encontrás la raíz, después volvés a recorrer actualizando. La versión recursiva lo hace en una sola pasada.

---

## 1.4 — Algoritmo de Kruskal

### Idea general

Kruskal construye el MST **uniendo componentes**:

1. Empezamos con cada vértice en su propia componente (V componentes)
2. Ordenamos TODAS las aristas por peso ascendente
3. Recorremos las aristas en ese orden
4. Si una arista conecta dos componentes diferentes → la agregamos al MST y unimos las componentes
5. Cuando tenemos V-1 aristas → terminamos

### Visualización paso a paso

```
Grafo:                     Aristas ordenadas:
A ──1── B                  (C-E)=1, (A-B)=1, (A-C)=2, (B-D)=2, (C-D)=3, (D-E)=3
│       │
2       2         Paso 1: (C-E)=1 → componentes: {C,E} ∪ {A,B,D}
│       │                  Paso 2: (A-B)=1 → componentes: {A,B} ∪ {C,E,D}
C ──3── D                  Paso 3: (A-C)=2 → componentes: {A,B,C,E} ∪ {D}
│       │                  Paso 4: (B-D)=2 → componentes: {A,B,C,E,D} = 1 componente
1       3                  PASO 5: (C-D)=3 → misma componente → la DESCARTAMOS
│       │                  Paso 6: (D-E)=3 → misma componente → la DESCARTAMOS
E ──────┘                  
                           MST: (C-E)=1 + (A-B)=1 + (A-C)=2 + (B-D)=2 = 6
```

### Pseudocódigo

```java
List<Arista> kruskal(List<Arista> aristas, int V) {
    Collections.sort(aristas);                          // O(E log E)
    UnionFind uf = new UnionFind(V);                    // O(V)
    List<Arista> mst = new ArrayList<>();

    for (Arista a : aristas) {                          // O(E)
        if (uf.find(a.origen) != uf.find(a.destino)) { // O(α(V))
            mst.add(a);
            uf.union(a.origen, a.destino);              // O(α(V))
            if (mst.size() == V - 1) break;
        }
    }
    return mst;
}
```

### Complejidad

| Paso | Operación | Complejidad |
|------|-----------|-------------|
| Ordenar aristas | `Collections.sort()` | O(E log E) = O(E log V) |
| Inicializar Union-Find | Crear arreglos | O(V) |
| Recorrer aristas | `for` loop | O(E · α(V)) ~ O(E) |
| **Total** | | **O(E log E) = O(E log V)** |

### ⚠️ ERROR COMÚN #3: No ordenar las aristas primero

Kruskal **sin aristas ordenadas** no funciona. Si las aristas no están ordenadas por peso, no hay garantía de que el resultado sea mínimo. El ordenamiento es PARTE DEL ALGORITMO, no una optimización.

### Implementación completa con clase Arista

```java
class Arista implements Comparable<Arista> {
    int origen, destino, peso;

    Arista(int origen, int destino, int peso) {
        this.origen = origen;
        this.destino = destino;
        this.peso = peso;
    }

    @Override
    public int compareTo(Arista otra) {
        return Integer.compare(this.peso, otra.peso);
    }
}
```

---

## 1.5 — Algoritmo de Prim

### Idea general

Prim construye el MST **haciendo crecer un árbol desde un vértice inicial**:

1. Empezamos con un vértice cualquiera como "árbol actual"
2. Siempre agregamos la arista de **menor peso** que conecta el árbol actual con un vértice que todavía no está en el árbol
3. Repetimos hasta tener V vértices en el árbol (V-1 aristas)

### ⚠️ ERROR COMÚN #4: Confundir Prim con Dijkstra

**ESTA es LA confusión más común en el examen de grafos.**

| Aspecto | Prim | Dijkstra |
|---------|------|----------|
| **Propósito** | MST (conectar todos) | Camino mínimo (un origen a todos) |
| **Métrica** | Peso de la **arista** para agregar al árbol | **Distancia acumulada** desde el origen |
| **Qué relaja** | `pesoArista` | `distancia[origen] + pesoArista` |
| **Qué pasa cuando encontrás un vértice** | Ya está en el MST, no lo volvés a procesar | Si encontrás una distancia menor, la actualizás |
| **Resultado** | Árbol con V-1 aristas | Distancias a cada vértice |

```java
// DIJKSTRA: relaja con distancia acumulada
if (distancia[actual] + peso < distancia[vecino])
    distancia[vecino] = distancia[actual] + peso;

// PRIM: fija el peso de la arista (sin acumular)
if (peso < pesoMinimo[vecino])  // o simplemente lo agregás a la PQ
    // no hay "acumulación", solo importa la arista directa
```

**Regla mnemotécnica:** Dijkstra **acumula** (suma distancias), Prim **no acumula** (solo mira la arista).

### Prim con lista de adyacencia + PriorityQueue (grafo disperso)

```java
int prim(List<List<Arista>> grafo, int inicio) {
    int n = grafo.size();
    boolean[] enMST = new boolean[n];
    PriorityQueue<Arista> pq = new PriorityQueue<>((a, b) -> a.peso - b.peso);

    enMST[inicio] = true;
    for (Arista a : grafo.get(inicio))
        pq.offer(a);

    int pesoTotal = 0;
    int aristasAgregadas = 0;

    while (!pq.isEmpty() && aristasAgregadas < n - 1) {
        Arista a = pq.poll();
        if (enMST[a.destino]) continue;

        enMST[a.destino] = true;
        pesoTotal += a.peso;
        aristasAgregadas++;

        for (Arista sig : grafo.get(a.destino))
            if (!enMST[sig.destino])
                pq.offer(sig);
    }
    return pesoTotal;
}
```

### Prim con matriz de adyacencia (grafo denso)

Para grafos densos, la PriorityQueue agrega overhead. La versión con arreglo es más eficiente:

```java
int primMatriz(int[][] grafo, int inicio) {
    int n = grafo.length;
    boolean[] enMST = new boolean[n];
    int[] pesoMinimo = new int[n];
    Arrays.fill(pesoMinimo, Integer.MAX_VALUE);
    pesoMinimo[inicio] = 0;

    for (int i = 0; i < n; i++) {
        // Encontrar el vértice no incluido con menor peso
        int u = -1;
        int minPeso = Integer.MAX_VALUE;
        for (int v = 0; v < n; v++)
            if (!enMST[v] && pesoMinimo[v] < minPeso) {
                minPeso = pesoMinimo[v];
                u = v;
            }

        if (u == -1) break; // grafo disconexo
        enMST[u] = true;

        // Actualizar pesos mínimos de los vecinos
        for (int v = 0; v < n; v++)
            if (!enMST[v] && grafo[u][v] != 0 && grafo[u][v] < pesoMinimo[v])
                pesoMinimo[v] = grafo[u][v];
    }

    int pesoTotal = 0;
    for (int p : pesoMinimo) pesoTotal += p;
    return pesoTotal;
}
```

### Complejidad

| Versión | Complejidad | Cuándo usarla |
|---------|-------------|---------------|
| Matriz de adyacencia (ingenuo) | O(V²) | Grafos DENSOS (E ≈ V²) |
| Lista de adyacencia + Binary Heap | O((V+E) log V) ≈ O(E log V) | Grafos DISPERSOS (E ≈ V) |
| Lista de adyacencia + Fibonacci Heap | O(E + V log V) | Teórica, rara vez en práctica |

---

## 1.6 — Comparación: Prim vs Kruskal

| Aspecto | Prim | Kruskal |
|---------|------|---------|
| **Estrategia** | Crece el árbol desde un vértice | Une componentes separadas |
| **Estructura principal** | Cola de prioridad (o arreglo) | Union-Find (Disjoint Set) |
| **Aristas** | Procesa las del árbol actual | Procesa todas (ordenadas) |
| **Complejidad** | O((V+E) log V) o O(V²) | O(E log E) |
| **Mejor para** | Grafos **DENSOS** (E ≈ V²) | Grafos **DISPERSOS** (E ≈ V) |
| **Orden inicial** | No necesita ordenar | OBLIGATORIO ordenar aristas |
| **Memoria extra** | O(V) (boolean + PQ) | O(E) (ordenar aristas) + O(V) (UF) |
| **Garantía con pesos repetidos** | Puede variar según el orden | Puede variar según el orden |

### Cuadro de decisión

```
¿El grafo tiene cerca de V² aristas?
├── Sí → Usá PRIM con matriz de adyacencia (O(V²))
└── No → ¿Tenés las aristas ya ordenadas o podés ordenarlas?
         ├── Sí → Usá KRUSKAL (O(E log E))
         └── No → Usá PRIM con lista de adyacencia (O(E log V))
```

**PREGUNTA DE EXAMEN:** "¿Cuándo usar Prim vs Kruskal?" → Prim para densos, Kruskal para dispersos. Y sabé JUSTIFICAR por qué (complejidades).

### ⚠️ ERROR COMÚN #5: Pensar que Prim con PQ siempre es mejor

Para un grafo denso (completo), E = V(V-1)/2 ≈ V². La complejidad de Prim con PQ sería O(V² log V), mientras que la versión con arreglo es O(V²). Para V=1000, la versión con arreglo es ~10 veces más rápida.

---

## 1.7 — Second-Best MST (MST alternativo)

### Problema

Dado un grafo, encontrar el segundo MST con el menor peso total posible (estrictamente mayor que el MST, o mayor o igual si hay múltiples MSTs).

### Estrategia

1. Encontrar el MST con Kruskal o Prim (O(E log E))
2. Para cada arista `e` del MST:
   a. **Prohibir** `e` (sacarla temporalmente del grafo)
   b. Ejecutar Kruskal/Prim de nuevo sin usar `e`
   c. Si el resultado es conexo, tenemos un candidato
3. El second-best MST es el mínimo entre todos los candidatos

Complejidad: O(E log E + V · MST) = O(V · E log E) en el peor caso.

### Optimización (concepto)

En vez de recalcular todo desde cero, para cada arista del MST:
- Encontrar la arista de **menor peso** que la reemplazaría formando un ciclo (usando LCA y queries de máximo peso en un camino del MST)
- Esto da O(E log V) en total con preprocesamiento

Para el nivel de esta guía, la versión simple (recalcular) es suficiente. La optimización es tema de algoritmos avanzados.

---

## 1.8 — Aplicaciones reales de MST

| Aplicación | Descripción |
|-----------|-------------|
| **Redes eléctricas** | Conectar todas las casas al tendido con el menor cableado posible |
| **Redes de telecomunicaciones** | Cablear fibra óptica entre ciudades al mínimo costo |
| **Diseño de circuitos** | Conectar pines en un chip minimizando longitud de conexiones |
| **Clustering** | MST-based clustering: cortar las aristas más pesadas del MST para obtener clusters |
| **Aproximación TSP** | El MST sirve como aproximación 2-óptima para el problema del viajante (TSP) |
| **Segmentación de imágenes** | Algoritmo de segmentación basado en MST (ej: algoritmo de Felzenszwalb) |

### Ejemplo: Conectividad de ciudades

```
Problema: conectar todas las ciudades de una provincia con rutas
Cada par de ciudades tiene un costo de construcción estimado
Encontrar la red de rutas más barata que conecte todas las ciudades

  Ciudades: A, B, C, D, E
  Costos: A-B=$10, A-C=$5, B-C=$8, B-D=$3, C-D=$4, C-E=$12, D-E=$6

  Kruskal/Prim encuentra el MST: (B-D)=$3 + (C-D)=$4 + (A-C)=$5 + (D-E)=$6 = $18
```

---

## Resumen mental para el examen

```
MST EN 10 SEGUNDOS:
┌──────────────────────────────────────────┐
│  Conectar TODOS los vértices             │
│  con el PESO TOTAL MÍNIMO                │
│  V-1 aristas, sin ciclos                 │
│                                          │
│  KRUSKAL: ordenar aristas + Union-Find   │
│           O(E log E) — mejor para        │
│           grafos DISPERSOS                │
│                                          │
│  PRIM: crecer desde un vértice + heap    │
│        O((V+E) log V) — mejor para       │
│        grafos DENSOS                     │
│                                          │
│  UNION-FIND: find + union + path comp    │
│              O(α(n)) ~ O(1)              │
└──────────────────────────────────────────┘
```

---

## ✅ Checklist de preparación

### Nivel ⭐ (Mínimo para aprobar)
- [ ] Entiendo qué es un MST y en qué se diferencia de un camino mínimo
- [ ] Sé que un MST tiene exactamente V-1 aristas
- [ ] Puedo identificar si un subconjunto de aristas forma un MST válido
- [ ] Implementé Union-Find básico (sin optimizaciones)

### Nivel ⭐⭐
- [ ] Implementé Union-Find con path compression
- [ ] Implementé Union-Find con union by rank
- [ ] Sé explicar por qué α(n) es ~O(1)

### Nivel ⭐⭐⭐
- [ ] Implementé Kruskal desde cero
- [ ] Implementé Prim con lista de adyacencia y PriorityQueue
- [ ] Sé la diferencia entre Prim y Dijkstra
- [ ] Puedo explicar cuándo usar Prim vs Kruskal

### Nivel ⭐⭐⭐⭐
- [ ] Implementé Prim con matriz de adyacencia (grafo denso)
- [ ] Implementé verificación de MST válido
- [ ] Resolví second-best MST
- [ ] Resolví problema de conectividad de ciudades

### Nivel ⭐⭐⭐⭐⭐
- [ ] Comparé tiempos de Prim vs Kruskal en grafos densos y dispersos
- [ ] Implementé detección de si una arista pertenece a algún MST sin construir todo el MST
- [ ] Puedo explicar las propiedades de corte y ciclo

---

## 📚 Referencias

- **CLRS** (Introduction to Algorithms, 3rd ed.) — Capítulo 23: Minimum Spanning Trees
- **Weiss** (Data Structures and Algorithm Analysis in Java) — Capítulo 9.5: Minimum Spanning Tree
- **Sedgewick & Wayne** (Algorithms, 4th ed.) — Section 4.3: Minimum Spanning Trees
- **Cormen et al.** — "A note on finding the maximum weight edge in a cycle" (para second-best MST)
