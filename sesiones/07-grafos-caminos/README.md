# Sesión 07 — Grafos: Caminos Mínimos

> **Examen de Suficiencia — Estructura de Datos II**
> Duración estimada: 4–5 sesiones de estudio | Dificultad: ⭐ a ⭐⭐⭐⭐⭐

---

## 📋 Prerrequisitos

Antes de arrancar, deberías tener fresco:

- **Grafos: representaciones y recorridos** (Sesión 06) — lista de adyacencia, matriz de adyacencia, DFS, BFS
- **Cola de prioridad / Heap** (Sesión 01) — PriorityQueue de Java, complejidad O(log n) por operación
- **Programación dinámica** — el concepto de subestructura óptima (Floyd-Warshall usa esto)
- **Complejidad Big-O** — vas a comparar O((V+E) log V) vs O(V³) vs O(V·E)

Si no tenés claros los recorridos BFS/DFS o no sabés qué es un heap, volvé a las sesiones anteriores.

---

## 1.1 — El problema de caminos mínimos

### ¿Qué es?

Dado un **grafo ponderado** (cada arista tiene un peso o costo), encontrar el **camino de menor costo total** entre dos vértices.

```
     (A)───3───(B)
      |\        |
      | \       |
      2  5      1
      |   \     |
      |    \    |
     (C)───4───(D)

  Camino mínimo de A a D:
  ¿A → B → D? costo = 3 + 1 = 4
  ¿A → C → D? costo = 2 + 4 = 6
  ¿A → D? costo = 5
  ∴ Mínimo: A → B → D con costo 4
```

### Variantes del problema

| Variante | Descripción | Algoritmo |
|----------|-------------|-----------|
| **Origen único** | Camino mínimo desde un vértice a TODOS los demás | Dijkstra, Bellman-Ford |
| **Todos los pares** | Camino mínimo entre TODOS los pares de vértices | Floyd-Warshall |
| **No ponderado** | Todas las aristas pesan 1 | BFS (¡ya lo vimos!) |

### ⚠️ ERROR COMÚN #0 (Conceptual): No reconocer que BFS ya resuelve caminos mínimos en no ponderados

Si el grafo no tiene pesos, **NO necesitás Dijkstra**. BFS con un arreglo de padres te da el camino más corto en O(V+E), que es estrictamente mejor que O((V+E) log V). Mucha gente se confía y aplica Dijkstra donde sobra.

---

## 1.2 — Dijkstra: Camino mínimo desde un origen

### ¿Qué es?

Dijkstra es un algoritmo **greedy** que encuentra el camino más corto desde un vértice origen a **todos** los demás vértices del grafo.

### Requisito FUNDAMENTAL

**Los pesos deben ser NO NEGATIVOS.** Esta condición no es negociable para Dijkstra.

### Intuición

1. Mantené una distancia estimada a cada vértice (`dist[v]`), inicializada en infinito para todos, excepto el origen (distancia 0).
2. Usá una **cola de prioridad** (min-heap) para expandir siempre el vértice con menor distancia conocida.
3. Cuando "cerrás" un vértice (lo extraés del heap), su distancia es **definitiva**.
4. Para cada vecino, chequeá si pasando por el vértice actual obtenés un camino mejor (**relajación**).

### ⚠️ ERROR COMÚN #1 (GRAVE): Aplicar Dijkstra con pesos negativos

Dijkstra **NO FUNCIONA** con pesos negativos. ¿Por qué? Porque asume que una vez que un vértice se extrae del heap (se "cierra"), su distancia es óptima y no se vuelve a considerar. Con pesos negativos, podría aparecer un camino MEJOR después de haber cerrado un vértice, y Dijkstra no lo reconsidera.

```
Ejemplo clásico:

    (A) ──5──> (B)
     |          ^
     |          |
     └───2──> (C) ──(-10)──┘

Dijkstra desde A:
1. dist[A]=0, expande A → dist[B]=5, dist[C]=2
2. Extrae C (dist=2, es el menor) → CIERRA C
3. Relaja arista C→B: 2 + (-10) = -8 → dist[B] = -8
4. Extrae B (dist=-8) → CIERRA B
5. ✓ dist[B] = -8 → ¡correcto!

PERO con otro orden:

    (A) ──3──> (B)
     |          ^
     |          |
     └───2──> (C) ──(-2)──┘

Dijkstra desde A:
1. dist[A]=0, expande A → dist[B]=3, dist[C]=2
2. Extrae C (dist=2) → CIERRA C
3. Relaja C→B: 2 + (-2) = 0 → dist[B]=0 (mejor que 3)
4. Extrae B (dist=0) → CIERRA B
5. ✓ dist[B] = 0 → ¡sigue andando... pero no es general!

¿CUÁNDO FALLA?

    (A) ──2──> (B) ──1──> (D)
     |                    ^
     └─────(-10)──> (C) ──┘

1. dist[A]=0, expande A → dist[B]=2, dist[C]=-10
2. Extrae C (dist=-10) → CIERRA C
3. Relaja: C→A no existe, C→? nada más
4. Extrae B (dist=2) → CIERRA B
5. Relaja B→D: 2+1=3 → dist[D]=3
6. FIN → dist[D]=3

PERO el camino A→C no lleva a D... y A→B→D = 3 ES el mínimo.
El problema aparece así:

    (A) ──3──> (C) ──(-2)──> (B) ──1──> (D)
     |                                   ^
     └───────────10──────────────────────┘

1. dist[A]=0, expande A → dist[C]=3, dist[B]=10
2. Extrae C (dist=3) → CIERRA C
3. Relaja C→B: 3+(-2)=1 → dist[B]=1 (mejor que 10)
4. Extrae B (dist=1) → CIERRA B → ¡dist[B]=1 ES DEFINITIVO!
5. Relaja B→D: 1+1=2 → dist[D]=2
6. FIN

PERO... ¿qué pasa si desde B hay una arista negativa a otro vértice? No pasa nada.
El problema REAL es que la asunción de "una vez cerrado, es definitivo" se rompe si
un vértice CERRADO podría mejorar su distancia después.

    (A) ──5──> (B) ──(-6)──> (C)
     |                       ^
     └───────────2───────────┘

1. dist[A]=0, expande A → dist[B]=5, dist[C]=2
2. Extrae C (dist=2) → CIERRA C. ¡Pero desde C no hay más aristas!
3. Extrae B (dist=5) → CIERRA B
4. Relaja B→C: 5+(-6)=-1 → dist[C]=-1
5. PERO YA CERRAMOS C! → dist[C] quedó en 2, debería ser -1

¿RESUMEN? Dijkstra con negativos NO GARANTIZA resultado correcto.
Usá Bellman-Ford si tenés pesos negativos.
```

### Código

```java
void dijkstra(int origen, List<List<Arista>> grafo) {
    int n = grafo.size();
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[origen] = 0;

    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
    pq.offer(new int[]{origen, 0});

    while (!pq.isEmpty()) {
        int[] actual = pq.poll();
        int v = actual[0], d = actual[1];

        if (d > dist[v]) continue; // poda: entrada obsoleta

        for (Arista arista : grafo.get(v)) {
            int nuevo = d + arista.peso;
            if (nuevo < dist[arista.destino]) {
                dist[arista.destino] = nuevo;
                pq.offer(new int[]{arista.destino, nuevo});
            }
        }
    }
}
```

**Explicación línea por línea:**

| Línea | Qué hace |
|-------|----------|
| `dist[v]` | Mejor distancia conocida hasta el vértice v |
| `Arrays.fill(dist, INF)` | Inicializar todo en "infinito" (no visitado / inalcanzable) |
| `pq.offer(new int[]{origen, 0})` | El origen tiene distancia 0 |
| `pq.poll()` | Siempre expandir el vértice con **menor distancia actual** |
| `if (d > dist[v]) continue;` | **Poda**: ignorar entradas obsoletas en la cola |
| `nuevo = d + arista.peso` | Calcular distancia alternativa pasando por v |
| `if (nuevo < dist[destino])` | Si encontramos un camino MEJOR... |
| `pq.offer(...)` | Metemos la nueva mejor distancia a la cola |

### ⚠️ ERROR COMÚN #2: Olvidar la poda `if (d > dist[v]) continue;`

Sin la poda, cada vez que encontrás una distancia mejor metés una entrada nueva al heap. El vértice se procesa muchas veces (potencialmente una por cada arista que llega a él). Con la poda, las entradas viejas se ignoran. Sin la poda, el algoritmo **funciona pero es ineficiente**: podés terminar procesando cada vértice muchísimas veces.

```
Sin poda: peor caso O(V² log V)
Con poda: O((V+E) log V) garantizado
```

### Complejidad

| Componente | Complejidad |
|------------|-------------|
| Cada vértice se procesa una vez | O(V) pops del heap → O(V log V) |
| Cada arista se relaja una vez | O(E) actualizaciones → O(E log V) |
| **Total** | **O((V+E) log V)** |

Con un heap de Fibonacci se puede bajar a O(E + V log V), pero en la práctica el binario es suficiente.

---

## 1.3 — Dijkstra con reconstrucción del camino

Además de `dist[]`, mantené un arreglo `padre[]` que guarda el predecesor de cada vértice en el camino mínimo.

```java
int[] padre = new int[n];
Arrays.fill(padre, -1);

// Cuando relajás:
if (nuevo < dist[arista.destino]) {
    dist[arista.destino] = nuevo;
    padre[arista.destino] = v;
    pq.offer(new int[]{arista.destino, nuevo});
}
```

Para reconstruir el camino desde el origen hasta un destino:

```java
List<Integer> reconstruirCamino(int destino, int[] padre) {
    List<Integer> camino = new ArrayList<>();
    for (int v = destino; v != -1; v = padre[v]) {
        camino.add(v);
    }
    Collections.reverse(camino);
    return camino;
}
```

### ⚠️ ERROR COMÚN de reconstrucción: No reversar la lista

Si recorrés desde el destino hacia atrás, obtenés los vértices al revés. No te olvides de hacer `reverse()` o apilarlos para dar vuelta el orden.

---

## 1.4 — Floyd-Warshall: Todos los pares de caminos mínimos

### ¿Qué es?

Floyd-Warshall encuentra el **camino mínimo entre TODOS los pares de vértices** en un solo algoritmo. Usa **programación dinámica**.

### Idea

`dist[i][j]` = distancia mínima entre i y j usando vértices intermedios en `{0, 1, ..., k-1}`. Para cada k, preguntamos: ¿es mejor pasar por k?

```
dist_k[i][j] = min(dist_{k-1}[i][j], dist_{k-1}[i][k] + dist_{k-1}[k][j])
```

En criollo: para cada par (i, j), fijate si yendo de i a k y después de k a j sale más barato que tu mejor distancia actual.

### Código

```java
void floydWarshall(int[][] dist) {
    int n = dist.length;
    for (int k = 0; k < n; k++)
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (dist[i][k] != INF && dist[k][j] != INF)
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
}
```

El orden de los bucles es **k → i → j**. ¡No te confundas! Si ponés i o j afuera, el algoritmo da resultados incorrectos.

### Pesos negativos

Floyd-Warshall **soporta pesos negativos**, a diferencia de Dijkstra. Pero **NO soporta ciclos negativos** (un ciclo cuya suma total sea negativa).

### ⚠️ ERROR COMÚN #3: Aplicar Floyd-Warshall cuando solo necesitás un origen

Floyd-Warshall es O(V³) — te da TODOS los pares. Si solo te interesa un origen, usá Dijkstra (o Bellman-Ford si hay negativos). Vas a pagar O(V³) al pedo.

```
V = 1000:
  Dijkstra: O((V+E) log V) ≈ O(1000² log 1000) ≈ 10⁷
  Floyd: O(V³) = 10⁹ → dos órdenes de magnitud más lento
```

### ⚠️ ERROR COMÚN #4: No detectar ciclos negativos

Después de ejecutar Floyd-Warshall, revisá la diagonal de la matriz:

```java
boolean hayCicloNegativo(int[][] dist) {
    for (int i = 0; i < dist.length; i++)
        if (dist[i][i] < 0) return true;
    return false;
}
```

Si `dist[i][i] < 0`, hay un ciclo negativo alcanzable desde i. Esto significa que podés dar vueltas indefinidamente haciendo el camino cada vez más corto → no existe camino mínimo finito.

---

## 1.5 — Bellman-Ford (mención)

> 💡 Para examen teórico, no necesitás implementarlo (aunque el Ej10 lo pide como desafío).

Bellman-Ford:
- Origen único, como Dijkstra
- **Soporta pesos negativos**
- **Detecta ciclos negativos**
- Complejidad: O(V·E) → más lento que Dijkstra

```java
// Idea (no es código completo):
for (int i = 0; i < V - 1; i++)
    for (cada arista (u, v, peso))
        if (dist[u] != INF && dist[u] + peso < dist[v])
            dist[v] = dist[u] + peso;
```

---

## 1.6 — ¿Cuándo usar qué?

| Situación | Algoritmo | Complejidad | ¿Pesos negativos? |
|-----------|-----------|-------------|-------------------|
| Un origen, pesos ≥ 0 | **Dijkstra** | O((V+E) log V) | ❌ No |
| Un origen, sin pesos | **BFS** | O(V+E) | ❌ (no aplica) |
| Un origen, pesos negativos | **Bellman-Ford** | O(V·E) | ✅ Sí, detecta ciclos |
| Todos los pares | **Floyd-Warshall** | O(V³) | ✅ Sí, pero no ciclos negativos |
| Todos los pares, V chico | Floyd-Warshall | O(V³) | ✅ |
| Todos los pares, V grande | Dijkstra V veces | O(V(V+E) log V) | ❌ No |

### PREGUNTA DE EXAMEN: "¿Por qué Dijkstra no funciona con pesos negativos?"

**Respuesta:** Porque Dijkstra asume que una vez que un vértice se extrae de la cola de prioridad (se "cierra"), su distancia es óptima y no puede mejorar. Con pesos negativos, podría existir un camino que pase por un vértice cerrado y que, gracias a una arista negativa, ofrezca una distancia mejor. Como Dijkstra no reconsidera vértices cerrados, el resultado puede ser incorrecto.

---

## 1.7 — Aplicaciones

| Aplicación | Algoritmo |
|------------|-----------|
| **GPS / Mapas** (Waze, Google Maps) | Dijkstra optimizado (A* es una extensión) |
| **Redes de computadoras** (OSPF, RIP) | Dijkstra (OSPF), Bellman-Ford (RIP) |
| **Planificación de rutas** (logística, delivery) | Dijkstra con variantes |
| **Análisis de redes sociales** | BFS (separa de 6 grados), Floyd-Warshall (diámetro de la red) |
| **Detección de arbitraje** (finanzas) | Bellman-Ford para detectar ciclos negativos |
| **Compiladores** (grafos de dependencias) | DFS / orden topológico + Dijkstra |

---

## ✅ Checklist — ¿Qué deberías saber después de esta sesión?

- [ ] Entender el problema de caminos mínimos y sus variantes
- [ ] Implementar Dijkstra con cola de prioridad (PriorityQueue)
- [ ] Explicar por qué Dijkstra no funciona con pesos negativos
- [ ] Agregar la poda de entradas obsoletas a Dijkstra
- [ ] Reconstruir el camino usando el arreglo de padres
- [ ] Implementar Floyd-Warshall
- [ ] Detectar ciclos negativos después de Floyd-Warshall
- [ ] Elegir el algoritmo correcto según la situación (Dijkstra vs Floyd vs BFS vs Bellman-Ford)
- [ ] Resolver caminos mínimos en grafos NO ponderados con BFS
- [ ] (Desafío) Implementar Bellman-Ford

---

## 📚 Referencias

- **CLRS** — Introduction to Algorithms (3ra ed), caps. 24-25
- **Sedgewick & Wayne** — Algorithms, 4ta ed (el código Java de Dijkstra está en el libro)
- **Documentación de Java:** `java.util.PriorityQueue`, `java.util.Arrays`
- **Coursera:** Algoritmos de Princeton (Parte II) — Dijkstra, Floyd-Warshall
