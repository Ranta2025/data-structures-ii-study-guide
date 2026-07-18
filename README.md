# 📚 Guía Completa de Estudio — Estructura de Datos II

> **Público objetivo:** Junior que se prepara para el examen de suficiencia de Estructura de Datos II.
> **Lenguaje:** Java
> **Objetivo:** Dominar TODOS los temas del programa y obtener la máxima puntuación.

---

## ⚠️ Antes de empezar

Un examen de suficiencia asume que YA dominás el contenido, no que lo estás viendo por primera vez. Cada sesión de esta guía está diseñada para que **primero entiendas el concepto, después lo implementes, y finalmente lo puedas explicar en voz alta**.

**Regla de oro:** Si no podés explicar un algoritmo con palabras SIN mirar código, todavía no lo sabés. No avances hasta que puedas.

---

## 📑 Estructura de la Guía

Cada sesión contiene:

| Carpeta | Contenido |
|---------|-----------|
| `README.md` | Teoría completa explicada paso a paso, con ejemplos, errores comunes, y trucos para el examen |
| `ejercicios/` | Ejercicios prácticos numerados, con dificultad progresiva |
| `soluciones/` | Soluciones completas de los ejercicios |

---

## 🗺️ Índice de Sesiones

### 🔰 FUNDAMENTOS (Sesión 0)

| Sesión | Tema | Descripción |
|--------|------|-------------|
| [00](./sesiones/00-prerrequisitos) | Prerrequisitos | Genéricos, Comparable vs Comparator, Recursión, Pilas, Colas, Árboles Binarios, Big-O |

### 🏗️ ESTRUCTURAS DE DATOS (Sesiones 1, 4, 5)

| Sesión | Tema | Descripción |
|--------|------|-------------|
| [01](./sesiones/01-heap) | Heap / Colas de Prioridad | Priority Queue, Max-Heap, Min-Heap, sift-up, sift-down, build-heap, heap sort |
| [04](./sesiones/04-hash) | Tablas Hash | Función hash, colisiones, chaining, open addressing, rehashing |
| [05](./sesiones/05-skip-lists) | Skip Lists | Listas por niveles, búsqueda probabilística O(log n) |

### 🔄 ALGORITMOS (Sesiones 2, 3)

| Sesión | Tema | Descripción |
|--------|------|-------------|
| [02](./sesiones/02-sorting) | Ordenación | Bubble, Selection, Insertion, Merge, Quick, Heap Sort — implementación, complejidad, estabilidad |
| [03](./sesiones/03-busqueda) | Búsqueda | Lineal, Binaria, por Interpolación — implementación y análisis |

### 🕸️ GRAFOS (Sesiones 6, 7, 8)

| Sesión | Tema | Descripción |
|--------|------|-------------|
| [06](./sesiones/06-grafos-fundamentos) | Grafos: Fundamentos | Terminología, matriz/lista de adyacencia, DFS, BFS, componentes, ciclos, bipartito |
| [07](./sesiones/07-grafos-caminos) | Grafos: Caminos Mínimos | Dijkstra, Floyd-Warshall, caminos mínimos |
| [08](./sesiones/08-grafos-mst) | Grafos: MST | Prim, Kruskal, Union-Find, árbol de cubrimiento mínimo |

### 🎯 INTEGRACIÓN (Sesión 9)

| Sesión | Tema | Descripción |
|--------|------|-------------|
| [09](./sesiones/09-integradores) | Integración y Simulacros | Problemas que mezclan temas, simulacros de examen, defensa oral |

---

## 📊 Mapa de Dependencias

```
                      ┌──────────────────┐
                      │  00 PRERREQUIS.  │
                      │  (Generics, Rec,  │
                      │   Pilas, Colas,   │
                      │   Árboles, Big-O) │
                      └────────┬─────────┘
                               │
              ┌────────────────┼────────────────┐
              ▼                ▼                 ▼
      ┌───────────────┐ ┌────────────┐ ┌────────────────┐
      │ 01 HEAP       │ │02 SORTING  │ │06 GRAFOS       │
      │ (Colas de     │ │(Bubble,    │ │(DFS, BFS,      │
      │  Prioridad)   │ │ Merge, QS, │ │  representac.)  │
      └───────┬───────┘ │ HS, etc.)  │ └────────┬───────┘
              │         └──────┬─────┘          │
              ▼                ▼                 ▼
      ┌───────────────┐ ┌────────────┐ ┌────────────────┐
      │04 HASH TABLES │ │03 BÚSQUEDA │ │07 CAMINOS      │
      │(Chaining,     │ │(Lineal,    │ │(Dijkstra,      │
      │ OpenAddress,  │ │ Binaria,   │ │ Floyd-Warshall) │
      │ Rehashing)    │ │ Interpol.) │ └────────┬───────┘
      └───────┬───────┘ └──────┬──────┘         │
              │                │                 ▼
              ▼                ▼         ┌────────────────┐
      ┌───────────────┐ ┌────────────┐   │08 MST          │
      │05 SKIP LISTS  │ │            │   │(Prim, Kruskal, │
      │               │ │            │   │ Union-Find)    │
      └───────────────┘ └────────────┘   └────────────────┘
                                                  │
              ┌────────────────────────────────────┘
              ▼
      ┌────────────────────────────────────────────────┐
      │          09 EJERCICIOS INTEGRADORES             │
      │         + SIMULACROS DE EXAMEN                  │
      └────────────────────────────────────────────────┘
```

---

## 🎯 Cómo usar esta guía

### Plan de estudio recomendado (14 días)

| Día | Sesión | Actividad |
|-----|--------|-----------|
| 1 | 00 | Prerrequisitos: teoría + autoevaluación. Si fallas algo, NO AVANCES |
| 2 | 00 | Prerrequisitos: todos los ejercicios |
| 3 | 01 | Heap: teoría + implementar desde cero |
| 4 | 01 | Heap: ejercicios 1-5 + aplicaciones |
| 5 | 02 | Sorting: teoría + implementar los 6 algoritmos |
| 6 | 02 | Sorting: mediciones reales + ejercicios |
| 7 | 03 | Búsqueda: teoría + implementar los 3 algoritmos |
| 8 | 04 | Hash: teoría + implementar chaining + open addressing |
| 9 | 04-05 | Hash ejercicios + Skip Lists |
| 10 | 06 | Grafos: teoría + DFS/BFS + aplicaciones |
| 11 | 07 | Dijkstra + Floyd-Warshall + ejercicios |
| 12 | 08 | Prim + Kruskal + Union-Find + ejercicios |
| 13 | 09 | Ejercicios integradores |
| 14 | 09 | Simulacro completo cronometrado |

### Metodología para CADA sesión

1. **Leé la teoría** completa del README (no saltees nada)
2. **Dibujá a mano** las estructuras mientras leés
3. **Explicá en voz alta** el algoritmo sin mirar el código
4. **Hacé los ejercicios** en orden (✅ fáciles → ⭐⭐⭐ difícil)
5. **Verificá** con las soluciones SOLO después de intentarlos
6. **Medí tiempos** de ejecución cuando el ejercicio lo pida
7. **Marcá** en el checklist al final de la sesión

---

## ✅ Checklist general de preparación

- [ ] Puedo implementar `Comparable` y `Comparator` sin dudas
- [ ] Puedo escribir funciones recursivas y trazar el call stack a mano
- [ ] Puedo implementar Pila y Cola desde cero en 10 minutos
- [ ] Puedo recorrer un árbol binario en inorder/preorder/postorder
- [ ] Puedo determinar Big-O de cualquier código sin dudar
- [ ] Puedo implementar Heap (min/max) desde cero en <15 min
- [ ] Sé por qué build-heap es O(n) y no O(n log n)
- [ ] Puedo implementar los 6 algoritmos de ordenación de memoria
- [ ] Sé cuándo Quick Sort es O(n²) y cómo evitarlo
- [ ] Puedo implementar búsqueda binaria sin errores de overflow
- [ ] Puedo implementar tabla hash con chaining Y open addressing
- [ ] Sé explicar qué es el load factor y cómo funciona rehashing
- [ ] Puedo implementar una Skip List básica
- [ ] Puedo representar grafos con matriz y lista de adyacencia
- [ ] **NUNCA** olvido el arreglo de `visitados` en DFS/BFS
- [ ] Puedo implementar Dijkstra con PriorityQueue
- [ ] Puedo implementar Floyd-Warshall de memoria
- [ ] Puedo implementar Union-Find con path compression
- [ ] Puedo implementar Kruskal y Prim completos
- [ ] Puedo explicar TODO en voz alta sin mirar el código

**Si no podés marcar todas estas casillas con honestidad, todavía no estás listo. Volvé a la sesión correspondiente.**

---

## 🛠️ Herramientas Java que NECESITÁS dominar

| Clase/Interfaz | Para qué | Lo tenés que saber |
|----------------|----------|-------------------|
| `T[]` (arreglo genérico) | Implementar heap, hash table | Crear, redimensionar, copiar |
| `Comparable<T>` | Orden natural | `compareTo()` |
| `Comparator<T>` | Orden personalizado | Lambdas: `(a,b) -> a-b` |
| `ArrayList<T>` | Crecimiento dinámico | `add, get, remove, size` |
| `Stack<T>` / `Deque<T>` | Pilas explícitas | `push, pop, peek` |
| `Queue<T>` / `Deque<T>` | Colas (BFS) | `offer, poll, peek` |
| `PriorityQueue<T>` | Cola de prioridad built-in | Constructor con Comparator |
| `HashMap<K,V>` | Hash table built-in | Entender su implementación interna |
| `Arrays.sort()` | Ordenar arreglos | Dual-Pivot QuickSort (primitivos), TimSort (objetos) |
| `System.nanoTime()` | Medir rendimiento | `long inicio = System.nanoTime()` |

---

## 📐 Notación asintótica — referencia rápida

| Símbolo | Nombre | Significado |
|---------|--------|-------------|
| O(1) | Constante | Tiempo independiente del tamaño de entrada |
| O(log n) | Logarítmica | Cada paso descarta una fracción (binary search, heap) |
| O(n) | Lineal | Recorrer todos los elementos una vez |
| O(n log n) | Cuasi-lineal | Divide y vencerás (Merge Sort, Heap Sort) |
| O(n²) | Cuadrática | Dos bucles anidados (Bubble Sort, Selection Sort) |
| O(2ⁿ) | Exponencial | Cada paso duplica el trabajo (Fibonacci recursivo sin memo) |
| O(n!) | Factorial | Todas las permutaciones (TSP fuerza bruta) |

**Pregunta típica de examen:** "¿Cuál es la complejidad de este código?" — practicá con la sesión 00 hasta que te salga automático.

---

## 🔥 Errores que DESCALIFICAN en el examen

Estos son los errores que los examinadores detectan al instante y que te hacen perder MUCHOS puntos:

| # | Error | Por qué es grave | Sesión |
|---|-------|------------------|--------|
| 1 | Olvidar `visitados` en DFS/BFS | Bucle infinito → algoritmo nunca termina | 06 |
| 2 | Decir que build-heap es O(n log n) | Muestra que no entendés el análisis | 01 |
| 3 | Confundir Heap con BST | Son estructuras radicalmente diferentes | 01 |
| 4 | Decir que Quick Sort es siempre O(n log n) | Falso, su peor caso es O(n²) | 02 |
| 5 | Decir que Merge Sort es in-place | Necesita O(n) espacio extra | 02 |
| 6 | Overflow en binary search: `(low+high)/2` | Falla en arreglos grandes | 03 |
| 7 | Borrar en open addressing sin tombstones | Rompe búsquedas futuras | 04 |
| 8 | Aplicar Dijkstra con pesos negativos | Resultados incorrectos | 07 |
| 9 | Union-Find sin path compression | Degrada rendimiento de Kruskal | 08 |
| 10 | Índices 0-based vs 1-based en heap | Bugs de off-by-one en cada operación | 01 |
| 11 | No saber cuándo usar matriz vs lista de adyacencia | Respuesta incorrecta a pregunta directa | 06 |
| 12 | Poner caso base recursivo después de la llamada | Stack overflow | 00 |

---

## 📖 Convenciones de código en esta guía

Todos los ejercicios usan **Java** y siguen estas convenciones:

```java
// Nombres de clases: PascalCase
class MiClase { }

// Nombres de métodos: camelCase
public void miMetodo() { }

// Genéricos: letras T, K, V (Tipo, Key, Value)
class Nodo<T> { }

// Constantes: UPPER_SNAKE_CASE
private static final int CAPACIDAD_INICIAL = 10;

// Arreglo genérico (con supress warnings)
@SuppressWarnings("unchecked")
T[] arr = (T[]) new Object[tamano];
```

---

## 🚀 ¡Empezá!

Tu viaje empieza acá: **[Sesión 00 — Prerrequisitos](./sesiones/00-prerrequisitos/README.md)**

No saltees ninguna sesión. Cada una construye sobre la anterior. Si algo no te sale, parás, practicás, y recién después seguís.

**No hay atajos. Pero con esta guía, no necesitás atajos.**
