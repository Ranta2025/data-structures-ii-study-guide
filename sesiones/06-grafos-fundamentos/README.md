# Sesión 06 — Grafos: Fundamentos y Recorridos

> **Examen de Suficiencia — Estructura de Datos II**
> Duración estimada: 4–5 sesiones de estudio | Dificultad: ⭐ a ⭐⭐⭐⭐⭐

---

## 📋 Prerrequisitos

Antes de arrancar, deberías tener fresco:

- **Listas en Java** (`ArrayList`, `LinkedList`)
- **Pilas y Colas** (vas a necesitar `Stack`, `Queue`, `Deque`)
- **Recursión** (DFS recursivo es el ejemplo más lindo de backtracking)
- **Complejidad Big-O** (O(V+E), O(V²), etc.)
- **Arreglos multidimensionales** (`boolean[][]`, `int[][]`)

Si alguno de estos te suena a chino, volvé a las sesiones anteriores antes de seguir.

---

## 1.1 — Terminología de Grafos

### ¿Qué es un grafo?

Un **grafo** es un par `G = (V, E)` donde:
- **V** es un conjunto de **vértices** (o nodos)
- **E** es un conjunto de **aristas** (o edges) que conectan pares de vértices

> **Analogía:** Pensá en un grafo como un mapa de rutas. Las ciudades son los vértices, las rutas son las aristas. Podés tener rutas de ida y vuelta (no dirigido) o rutas de un solo sentido (dirigido).

### Vértice (nodo) y arista (edge)

```
  (A) ——— (B)          A y B son VÉRTICES
    \     /            La línea entre A y B es una ARISTA
     \   /
      (C)
```

### Grafo dirigido vs no dirigido

| Tipo | Descripción | Diagrama |
|------|-------------|----------|
| **No dirigido** | Las aristas no tienen dirección. `(u, v) = (v, u)` | `A — B` (ida y vuelta) |
| **Dirigido** (digrafo) | Las aristas tienen dirección. `u → v ≠ v → u` | `A → B` (solo ida) |

```java
// No dirigido: si existe arista entre u y v, ambas direcciones valen
grafo.get(u).add(v);
grafo.get(v).add(u);

// Dirigido: solo u → v
grafo.get(u).add(v);
```

### Grafo ponderado (pesado) vs no ponderado

```
  (A) ——5—— (B)          Arista con peso 5
    \       /
     3     7
      \   /
       (C)
```

En un **grafo ponderado**, cada arista tiene un peso (costo, distancia, etc.).
En un **grafo no ponderado**, todas las aristas pesan 1 (o simplemente no tienen peso).

### Grado (degree)

| Tipo | Definición |
|------|-----------|
| **Grado (no dirigido)** | Cantidad de aristas incidentes a un vértice |
| **Grado de entrada (dirigido)** | Cantidad de aristas que **llegan** al vértice |
| **Grado de salida (dirigido)** | Cantidad de aristas que **salen** del vértice |

```
  Dirigido:
  (A) → (B) ← (C)
   ↓      ↑
  (D)    (E)

  gradoEntrada(B) = 2  (llegan de A y C)
  gradoSalida(A) = 2   (salen a B y D)
```

### Camino (path), ciclo (cycle), lazo (self-loop)

```
  Camino simple: A → B → C → D   (vértices NO repetidos)
  Camino:        A → B → C → A → D   (vértices repetidos, se permite)
  Ciclo:         A → B → C → A   (empieza y termina en el mismo vértice, al menos 3 vértices)
  Lazo:          A — A           (arista de un vértice a sí mismo — raro en grafos simples)
```

### ⚠️ ERROR COMÚN #1: Confundir las definiciones formales de camino simple, ciclo, etc.

Esta es una pregunta teórica CLÁSICA de examen. Acordate:

| Término | Definición formal |
|---------|------------------|
| **Camino (walk)** | Secuencia alternada de vértices y aristas |
| **Camino simple (simple path)** | Camino donde ningún vértice se repite |
| **Camino cerrado (closed walk)** | Camino que empieza y termina en el mismo vértice |
| **Ciclo (cycle)** | Camino cerrado de **longitud ≥ 3** donde NO se repiten vértices (excepto el primero/último) |
| **Lazo (self-loop)** | Arista que conecta un vértice consigo mismo |

> En la mayoría de los exámenes, cuando preguntan "camino" se refieren a **camino simple**. Si preguntan "ciclo" asumen que es simple. No te confíes: si tenés dudas, preguntá qué definición esperan.

### Conectividad

| Concepto | Definición |
|----------|-----------|
| **Grafo conexo** | Para todo par de vértices, existe al menos un camino que los conecta |
| **Grafo fuertemente conexo** (dirigido) | Para todo par de vértices, existe camino en **ambas** direcciones |
| **Componente conexa** | Subgrafo maximal conexo (no dirigido) |
| **Componente fuertemente conexa** | Subgrafo maximal fuertemente conexo (dirigido) |

```
  NO conexo:            CONEXO:
  (A) — (B)   (C) — (D)     (A) — (B)
                              |  /  |
                             (C) — (D)

  Dos componentes conexas: {A, B} y {C, D}
```

---

## 1.2 — Representaciones

Hay DOS formas de representar un grafo en memoria. Elegir la correcta es determinante para la eficiencia.

### Matriz de Adyacencia

```java
boolean[][] adj = new boolean[n][n];
adj[u][v] = true;  // arista u → v
```

| Operación | Complejidad |
|-----------|-------------|
| Consultar si existe arista u→v | O(1) |
| Recorrer vecinos de v | O(V) |
| Espacio | O(V²) |

**¿Cuándo usarla?** Cuando el grafo es **DENSO** (E ≈ V²), o cuando necesitás consultar existencia de aristas MUY rápido.

**Pro tip:** Para grafos ponderados usá `int[][]` o `double[][]` con un valor especial (ej: `Integer.MAX_VALUE / 2`) para indicar "no hay arista".

### Lista de Adyacencia

```java
List<List<Integer>> adj = new ArrayList<>();
for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
adj.get(u).add(v);  // arista u → v
```

| Operación | Complejidad |
|-----------|-------------|
| Consultar si existe arista u→v | O(grado(v)) |
| Recorrer vecinos de v | O(grado(v)) |
| Espacio | O(V + E) |

**¿Cuándo usarla?** Cuando el grafo es **DISPerso** (E ≈ V). Esto es lo más común en la práctica.

### ⚠️ ERROR COMÚN #2: No saber cuándo usar cada representación

**PREGUNTA DIRECTA DE EXAMEN.** La respuesta:

> **Si E ≈ V² → matriz. Si E ≈ V → lista.**

Y la razón es pura complejidad espacial:
- Matriz: O(V²) siempre, aunque tengas 3 aristas
- Lista: O(V + E). Si E ≈ V, es O(V). Si E ≈ V², igual termina siendo O(V²)

```
  Grafo de 1000 vértices:
  ┌──────────────────────┬──────────────┬──────────────┐
  │                      │ Matriz       │ Lista        │
  ├──────────────────────┼──────────────┼──────────────┤
  │ Disperso (E=2000)    │ 1,000,000    │ 1,000 + 2000 │
  │ Denso (E≈500,000)    │ 1,000,000    │ 1,000 + 500K │
  └──────────────────────┴──────────────┴──────────────┘
```

### Código completo de ambas representaciones

```java
// ==========================================
// LISTA DE ADYACENCIA (uso general)
// ==========================================
int n = 5;
List<List<Integer>> grafo = new ArrayList<>();
for (int i = 0; i < n; i++) grafo.add(new ArrayList<>());

// Arista dirigida u → v
grafo.get(u).add(v);

// Arista no dirigida u — v
grafo.get(u).add(v);
grafo.get(v).add(u);

// Recorrer vecinos de v
for (int vecino : grafo.get(v)) {
    // procesar vecino
}

// ==========================================
// MATRIZ DE ADYACENCIA (grafos densos)
// ==========================================
boolean[][] grafoMatriz = new boolean[n][n];

// Arista dirigida u → v
grafoMatriz[u][v] = true;

// Arista no dirigida u — v
grafoMatriz[u][v] = true;
grafoMatriz[v][u] = true;

// Recorrer vecinos de v
for (int i = 0; i < n; i++) {
    if (grafoMatriz[v][i]) {
        // procesar vecino i
    }
}
```

---

## 1.3 — DFS (Depth-First Search)

### ¿Qué es?

DFS explora un grafo yendo **tan profundo como se pueda** por cada camino antes de retroceder (backtracking).

### ⚠️ ERROR COMÚN #3 (GRAVÍSIMO): Olvidar el arreglo `visitado[]`

**Esto es DESCALIFICATORIO en el examen.** Si no marcás los vértices visitados y el grafo tiene un ciclo, entrás en un **bucle infinito**. Siempre, SIEMPRE, tené un `boolean[] visitado` o un mecanismo equivalente.

### Implementación recursiva

```java
void dfs(int v, List<List<Integer>> grafo, boolean[] visitado) {
    visitado[v] = true;
    for (int vecino : grafo.get(v)) {
        if (!visitado[vecino]) {
            dfs(vecino, grafo, visitado);
        }
    }
}
```

### Implementación iterativa (con pila explícita)

```java
void dfsIterativo(int inicio, List<List<Integer>> grafo) {
    boolean[] visitado = new boolean[grafo.size()];
    Stack<Integer> pila = new Stack<>();
    pila.push(inicio);
    
    while (!pila.isEmpty()) {
        int v = pila.pop();
        
        if (!visitado[v]) {
            visitado[v] = true;
            // Procesar v aquí (pre-order)
            
            for (int vecino : grafo.get(v)) {
                if (!visitado[vecino]) {
                    pila.push(vecino);
                }
            }
        }
    }
}
```

> **Importante:** La versión iterativa NO reproduce exactamente el mismo orden que la recursiva (porque la pila explícita invierte el orden de procesamiento de los vecinos). Pero ambos recorren el mismo conjunto de vértices.

### Árbol de DFS

Cuando ejecutás DFS, las aristas se clasifican en:

| Tipo de arista | Definición |
|---------------|-----------|
| **Árbol (tree edge)** | Arista que lleva a un vértice NO visitado |
| **Retroceso (back edge)** | Arista que lleva a un vértice YA visitado (en no dirigido: que no es el padre) |
| **Avance (forward edge)** | En dirigido: lleva a un descendiente en el árbol DFS |
| **Cruce (cross edge)** | En dirigido: lleva a un vértice ya terminado, sin relación de descendencia |

```
  DFS desde A:
  
       (A)
      /   \
    (B)   (C)        Aristas de árbol: A-B, A-C, B-D
    |                 Arista de retroceso: D-B (B ya visitado)
    (D)
     \
      (E)
```

---

## 1.4 — BFS (Breadth-First Search)

### ¿Qué es?

BFS explora un grafo **nivel por nivel**. Primero visita todos los vecinos del vértice inicial, después los vecinos de esos vecinos, y así sucesivamente.

### Implementación

```java
void bfs(int inicio, List<List<Integer>> grafo) {
    boolean[] visitado = new boolean[grafo.size()];
    Queue<Integer> cola = new LinkedList<>();
    
    cola.add(inicio);
    visitado[inicio] = true;
    
    while (!cola.isEmpty()) {
        int v = cola.poll();
        
        for (int vecino : grafo.get(v)) {
            if (!visitado[vecino]) {
                visitado[vecino] = true;
                cola.add(vecino);
            }
        }
    }
}
```

### ⚠️ ERROR COMÚN #4: Usar Dijkstra cuando alcanza con BFS

Si el grafo es **NO PONDERADO**, BFS ya te da el camino más corto. Dijkstra es una sobrada al pedo que agrega complejidad innecesaria. Dijkstra es para grafos **PONDERADOS**.

```
  BFS: O(V + E) con cola
  Dijkstra: O((V + E) log V) con heap
  
  Si el grafo no tiene pesos, BFS es ESTRICTAMENTE SUPERIOR.
```

### Comparación DFS vs BFS

| Aspecto | DFS | BFS |
|---------|-----|-----|
| Estructura | Pila (Stack) | Cola (Queue) |
| Orden de visita | Profundidad primero | Nivel por nivel |
| Camino más corto | NO garantiza | SÍ garantiza (no ponderado) |
| Memoria | O(profundidad) en recursivo | O(ancho) — puede ser grande |
| Detección de ciclos | Excelente | También, pero menos natural |
| Orden topológico | Sí (con DFS) | No directamente |

---

## 1.5 — Aplicaciones de DFS y BFS (PREGUNTAS DE EXAMEN)

| Aplicación | Algoritmo | ¿Cómo? |
|-----------|-----------|--------|
| ¿Es conexo el grafo? | DFS/BFS desde v | Si visitó todos los V vértices → conexo |
| Componentes conexas | DFS/BFS | Contar cuántas veces hay que arrancar DFS |
| Detectar ciclos (no dirigido) | DFS | Si un vecino está visitado Y NO es el padre → ciclo |
| Detectar ciclos (dirigido) | DFS con 3 colores | Blanco=no visitado, Gris=en proceso, Negro=terminado |
| ¿Es bipartito? | BFS/DFS | Colorear con 2 colores alternos; si conflicto → no es bipartito |
| Camino más corto (no ponderado) | BFS con padres | Guardar `padre[]` y reconstruir el camino |
| Orden topológico | DFS | Procesar después de visitar vecinos, apilar al salir |
| Puentes y puntos de articulación | DFS con tiempos | Algoritmo de Tarjan |

### ¿Es conexo?

```java
boolean esConexo(List<List<Integer>> grafo) {
    int n = grafo.size();
    boolean[] visitado = new boolean[n];
    dfs(0, grafo, visitado);  // DFS desde cualquier vértice
    for (boolean v : visitado) {
        if (!v) return false;
    }
    return true;
}
```

### Componentes conexas

```java
int contarComponentes(List<List<Integer>> grafo) {
    int n = grafo.size();
    boolean[] visitado = new boolean[n];
    int componentes = 0;
    for (int i = 0; i < n; i++) {
        if (!visitado[i]) {
            dfs(i, grafo, visitado);
            componentes++;
        }
    }
    return componentes;
}
```

### Detectar ciclos en grafo NO dirigido

```java
boolean tieneCiclo(List<List<Integer>> grafo) {
    int n = grafo.size();
    boolean[] visitado = new boolean[n];
    for (int i = 0; i < n; i++) {
        if (!visitado[i]) {
            if (dfsCiclo(i, -1, grafo, visitado)) return true;
        }
    }
    return false;
}

boolean dfsCiclo(int v, int padre, List<List<Integer>> grafo, boolean[] visitado) {
    visitado[v] = true;
    for (int vecino : grafo.get(v)) {
        if (!visitado[vecino]) {
            if (dfsCiclo(vecino, v, grafo, visitado)) return true;
        } else if (vecino != padre) {
            return true;  // vecino ya visitado Y no es el padre → ciclo
        }
    }
    return false;
}
```

### Detectar ciclos en grafo DIRIGIDO (3 colores)

```java
boolean tieneCicloDirigido(List<List<Integer>> grafo) {
    int n = grafo.size();
    int[] estado = new int[n];  // 0=blanco, 1=gris, 2=negro
    for (int i = 0; i < n; i++) {
        if (estado[i] == 0) {
            if (dfsCicloDirigido(i, grafo, estado)) return true;
        }
    }
    return false;
}

boolean dfsCicloDirigido(int v, List<List<Integer>> grafo, int[] estado) {
    estado[v] = 1;  // gris: en proceso
    for (int vecino : grafo.get(v)) {
        if (estado[vecino] == 1) return true;  // back edge → ciclo
        if (estado[vecino] == 0) {
            if (dfsCicloDirigido(vecino, grafo, estado)) return true;
        }
    }
    estado[v] = 2;  // negro: terminado
    return false;
}
```

### ¿Es bipartito?

```java
boolean esBipartito(List<List<Integer>> grafo) {
    int n = grafo.size();
    int[] color = new int[n];  // 0=sin color, 1=rojo, -1=azul
    Arrays.fill(color, 0);
    
    for (int i = 0; i < n; i++) {
        if (color[i] == 0) {
            color[i] = 1;
            if (!bfsBipartito(i, grafo, color)) return false;
        }
    }
    return true;
}

boolean bfsBipartito(int inicio, List<List<Integer>> grafo, int[] color) {
    Queue<Integer> cola = new LinkedList<>();
    cola.add(inicio);
    
    while (!cola.isEmpty()) {
        int v = cola.poll();
        for (int vecino : grafo.get(v)) {
            if (color[vecino] == 0) {
                color[vecino] = -color[v];  // color opuesto
                cola.add(vecino);
            } else if (color[vecino] == color[v]) {
                return false;  // conflicto
            }
        }
    }
    return true;
}
```

### Camino más corto (no ponderado) con BFS

```java
List<Integer> caminoMasCorto(List<List<Integer>> grafo, int inicio, int destino) {
    int n = grafo.size();
    boolean[] visitado = new boolean[n];
    int[] padre = new int[n];
    Arrays.fill(padre, -1);
    
    Queue<Integer> cola = new LinkedList<>();
    cola.add(inicio);
    visitado[inicio] = true;
    
    while (!cola.isEmpty() && !visitado[destino]) {
        int v = cola.poll();
        for (int vecino : grafo.get(v)) {
            if (!visitado[vecino]) {
                visitado[vecino] = true;
                padre[vecino] = v;
                cola.add(vecino);
            }
        }
    }
    
    if (!visitado[destino]) return null;  // no hay camino
    
    // Reconstruir camino desde destino hasta inicio
    List<Integer> camino = new ArrayList<>();
    for (int v = destino; v != -1; v = padre[v]) {
        camino.add(v);
    }
    Collections.reverse(camino);
    return camino;
}
```

---

## 1.6 — Algoritmo de 3 colores para detección de ciclos en dirigidos

Este es UNO DE LOS ALGORITMOS MÁS PREGUNTADOS en exámenes de grafos dirigidos.

### Estados

| Color | Valor | Significado |
|-------|-------|-------------|
| **Blanco** | 0 | No visitado |
| **Gris** | 1 | En el stack de recursión actual (en proceso) |
| **Negro** | 2 | Procesado completamente (todos sus vecinos ya fueron explorados) |

### La regla de oro

> Si durante DFS encontrás un vecino en estado **GRIS**, hay un ciclo.

¿Por qué? Porque si el vecino está en gris, significa que estamos en medio de explorar su subárbol... y volvimos a él. Eso solo puede pasar si hay un ciclo.

```
  Grafo: A → B → C → A
  
  Paso 1: visitar A (gris)
  Paso 2: visitar B (gris)
  Paso 3: visitar C (gris)
  Paso 4: visitar vecino de C → A → A está en GRIS → CICLO
  
  Estado después del ciclo:
    A: gris, B: gris, C: gris, D: blanco
           ↓
    A está en gris → back edge C→A → ciclo detectado
```

### Diferencia clave: No dirigido vs Dirigido

| Tipo | Detección | Condición |
|------|-----------|-----------|
| **No dirigido** | DFS simple + padre | Vecino visitado Y no es el padre |
| **Dirigido** | DFS con 3 colores | Vecino en estado GRIS |

En no dirigido no necesitás 3 colores porque la arista es bidireccional: cualquier arista que no sea hacia el padre ya implica un ciclo. En dirigido necesitás los 3 colores porque una arista hacia un vértice negro (ya terminado) es perfectamente válida (es una forward o cross edge, no un ciclo).

---

## 1.7 — Orden Topológico

### Definición

Un **orden topológico** de un grafo dirigido es una ordenación lineal de sus vértices tal que para toda arista dirigida `u → v`, el vértice `u` aparece antes que `v` en el orden.

### ⚠️ Requisito: Solo para DAGs

El orden topológico **SOLO existe en grafos dirigidos acíclicos (DAG)**. Si el grafo tiene un ciclo, no hay orden topológico posible.

### Implementación con DFS

```java
List<Integer> ordenTopologico(List<List<Integer>> grafo) {
    int n = grafo.size();
    boolean[] visitado = new boolean[n];
    Deque<Integer> pila = new ArrayDeque<>();  // usamos Deque como pila
    
    for (int i = 0; i < n; i++) {
        if (!visitado[i]) {
            dfsTopologico(i, grafo, visitado, pila);
        }
    }
    
    List<Integer> orden = new ArrayList<>();
    while (!pila.isEmpty()) {
        orden.add(pila.pop());
    }
    return orden;
}

void dfsTopologico(int v, List<List<Integer>> grafo, boolean[] visitado, Deque<Integer> pila) {
    visitado[v] = true;
    for (int vecino : grafo.get(v)) {
        if (!visitado[vecino]) {
            dfsTopologico(vecino, grafo, visitado, pila);
        }
    }
    pila.push(v);  // ← CLAVE: apilar al SALIR, no al entrar
}
```

### ¿Por qué apilar al salir?

Porque cuando salís de un vértice, **todos los que dependen de él (sus descendientes) ya fueron apilados**. Al final, la pila tiene los vértices en orden inverso: los primeros en la pila son los que se terminaron último (los "más profundos"), que son los que dependen de más cosas.

```
  Grafo: A → B → C
         ↓
         D
  
  DFS desde A:
    entrar A → entrar B → entrar C → salir C (push C)
                                   → salir B (push B)
            → entrar D → salir D (push D)
    salir A (push A)
  
  Pila final (de abajo arriba): [C, B, D, A]
  Orden topológico: A, D, B, C
  Verificación: A→B ✓, A→D ✓, B→C ✓
```

### Aplicaciones

- **Planificación de tareas** (Project Management): qué tarea hacer primero
- **Resolución de dependencias** (Make, Maven, Gradle, npm)
- **Compilación de módulos**: compilar los que no dependen de nadie primero
- **Sistemas de prerrequisitos** (cursos universitarios)

---

## 1.8 — Tabla comparativa de complejidades

### Operaciones

| Operación | Matriz Adyacencia | Lista Adyacencia |
|-----------|------------------|-----------------|
| Espacio | O(V²) | O(V + E) |
| Consultar arista u→v | O(1) | O(grado(v)) |
| Recorrer vecinos de v | O(V) | O(grado(v)) |
| Insertar arista | O(1) | O(1) |
| Eliminar arista u→v | O(1) | O(grado(v)) |
| DFS/BFS | O(V²) | O(V + E) |

### Complejidad de algoritmos

| Algoritmo | Complejidad (lista adyacencia) |
|-----------|-------------------------------|
| DFS (recorrer todo) | O(V + E) |
| BFS (recorrer todo) | O(V + E) |
| Componentes conexas | O(V + E) |
| Detectar ciclo (no dirigido) | O(V + E) |
| Detectar ciclo (dirigido, 3 colores) | O(V + E) |
| Es bipartito | O(V + E) |
| Camino más corto (no ponderado, BFS) | O(V + E) |
| Orden topológico | O(V + E) |

---

## Resumen mental para el examen

```
GRAFOS EN 10 SEGUNDOS:
┌──────────────────────────────────────────┐
│  G = (V, E)                               │
│  Representación:                          │
│    Denso → Matriz O(V²)                   │
│    Disperso → Lista O(V+E)                │
│  DFS: pila (recursión o explícita)        │
│  BFS: cola, camino más corto no ponderado │
│  ¡NO OLVIDES visitado[]!                  │
│  3 colores para ciclos en dirigidos       │
│  Orden topológico: apilar al salir        │
└──────────────────────────────────────────┘

PREGUNTAS FRECUENTES:
  ¿Conexo? → DFS desde cualquiera, ¿visitó todos?
  ¿Componentes? → contar DFS desde cada no visitado
  ¿Ciclo no dirigido? → DFS + vecino visitado ≠ padre
  ¿Ciclo dirigido? → DFS + 3 colores
  ¿Bipartito? → BFS coloreando alternado
  ¿Camino más corto? → BFS (no ponderado)
  ¿Orden topológico? → DFS apilando al salir
```

---

## ✅ Checklist de preparación

### Nivel ⭐ (Mínimo para aprobar)
- [ ] Entiendo la notación G = (V, E)
- [ ] Diferencio entre grafo dirigido y no dirigido
- [ ] Sé calcular grado de un vértice
- [ ] Reconozco un camino, ciclo y lazo
- [ ] Implementé un grafo con matriz de adyacencia
- [ ] Implementé un grafo con lista de adyacencia
- [ ] Sé cuándo usar matriz vs lista

### Nivel ⭐⭐
- [ ] Implementé DFS recursivo con visitado[]
- [ ] Implementé DFS iterativo con pila explícita
- [ ] Implementé BFS con cola
- [ ] Sé explicar la diferencia entre DFS y BFS

### Nivel ⭐⭐⭐
- [ ] Determiné si un grafo es conexo
- [ ] Encontré componentes conexas
- [ ] Detecté ciclos en grafo NO dirigido

### Nivel ⭐⭐⭐⭐
- [ ] Detecté ciclos en grafo DIRIGIDO con 3 colores
- [ ] Determiné si un grafo es bipartito
- [ ] Implementé BFS con padres para camino más corto

### Nivel ⭐⭐⭐⭐⭐
- [ ] Implementé orden topológico con DFS
- [ ] Puedo explicar por qué funciona "apilar al salir"
- [ ] Puedo comparar memoria de matriz vs lista para casos concretos
- [ ] Sé clasificar aristas de DFS (tree, back, forward, cross)

---

## 📚 Referencias

- **CLRS** (Introduction to Algorithms, 3rd ed.) — Capítulo 22: Elementary Graph Algorithms
- **Weiss** (Data Structures and Algorithm Analysis in Java) — Capítulo 9: Graph Algorithms
- **Sedgewick & Wayne** (Algorithms, 4th ed.) — Capítulo 4: Graphs
- **Cormen:** Algorithms Unlocked — Capítulo 8: Graph Algorithms

---

> **Siguiente sesión:** Sesión 07 — Grafos: Caminos Mínimos (Dijkstra, Bellman-Ford, Floyd-Warshall)
