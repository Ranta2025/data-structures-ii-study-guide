# Sesión 04 — Tablas Hash (Hash Tables)

> **Examen de Suficiencia — Estructura de Datos II**
> Duración estimada: 3–4 sesiones de estudio | Dificultad: ⭐ a ⭐⭐⭐⭐⭐

---

## 📋 Prerrequisitos

Antes de arrancar, deberías tener fresco:

- **Arreglos y listas enlazadas** (manejo de índices, recorrido de listas)
- **Complejidad Big-O** (O(1), O(n), y por qué el promedio != peor caso)
- **`equals()` y `hashCode()` en Java** (contrato entre ambos)
- **Genéricos de Java** (`<K, V>`, clases parametrizadas)
- **Operador módulo** (`%`) y cómo funciona con números negativos

Si alguno de estos te suena a chino, volvé a la Sesión 00 antes de seguir.

---

## 1.1 — Concepto de Tabla Hash

### ¿Qué es?

Una **tabla hash** (o mapa hash / diccionario) es una estructura de datos que **mapea claves a valores** usando una **función hash**. Es como un arreglo con superpoderes: en vez de índices numéricos secuenciales (0, 1, 2...), podés usar **cualquier objeto como clave**.

### Analogía: El vestuario del gimnasio

Imaginate un vestuario con 100 casilleros numerados. Cuando llegás al gimnasio, te dan una pulsera con un número. Ponés tus cosas en el casillero con ese número.

- **Arreglo común**: necesitás que te den el número de casillero y lo recordás
- **Tabla hash**: te dan tu **nombre** y una función mágica lo convierte al número de casillero

La "función mágica" que transforma tu nombre en un número de casillero es la **función hash**.

### Operaciones fundamentales

| Operación | Arreglo común | Tabla hash (promedio) | Tabla hash (peor caso) |
|-----------|--------------|----------------------|----------------------|
| Insertar | O(1) (al final) | **O(1)** | O(n) |
| Buscar por índice | O(1) | **O(1)** | O(n) |
| Buscar por valor | O(n) | O(n) | O(n) |
| Eliminar | O(n) (por valor) | **O(1)** | O(n) |

### ⚠️ ERROR COMÚN #1: "Las tablas hash son siempre O(1)"

**NO.** Son O(1) en promedio, asumiendo una buena función hash y factor de carga razonable. En el **peor caso** (TODAS las claves tienen el mismo hash), una tabla hash degenera a O(n). Java 8+ mitiga esto convirtiendo listas en árboles cuando hay muchas colisiones, pero el principio se mantiene.

```java
// Peor caso: todas las claves tienen el mismo hashCode
// Digamos que hashCode() siempre devuelve 42
// HashMap degenera a lista enlazada -> O(n)
```

---

## 1.2 — Función Hash

### ¿Qué hace?

Una función hash `h(k)` transforma una clave `k` en un índice dentro del arreglo subyacente:

```
índice = h(k) % tamaño_del_arreglo
```

### Propiedades de una buena función hash

| Propiedad | Significado |
|-----------|-------------|
| **Determinista** | Misma clave → siempre el mismo hash |
| **Uniforme** | Distribuye las claves uniformemente en el rango |
| **Rápida** | Se calcula en O(1) o cerca |
| **Eficiente** | No desperdicia rangos del arreglo |

### Hash para enteros

La forma más simple: `hash(k) = k % tamaño`

```java
int hash(int clave, int tamano) {
    return Math.abs(clave) % tamano;  // OJO: Math.abs(Integer.MIN_VALUE) es negativo!
}
```

**Cuidado con negativos:** en Java, `-7 % 5 = -2`. Siempre necesitás el valor absoluto o un ajuste:

```java
int hash(int clave, int tamano) {
    return ((clave % tamano) + tamano) % tamano;
}
```

### Hash para strings

Java usa esta fórmula para `String.hashCode()`:

```
hash = s[0]*31^(n-1) + s[1]*31^(n-2) + ... + s[n-1]
```

```java
public int hashString(String s) {
    int hash = 0;
    for (int i = 0; i < s.length(); i++) {
        hash = 31 * hash + s.charAt(i);
    }
    return hash;
}
```

**¿Por qué 31?** Es un número primo impar. La multiplicación por un primo impariene propiedades de distribución. 31 es chico (`31 * hash` se optimiza a `(hash << 5) - hash`), lo que lo hace rápido.

### Hash para objetos personalizados

```java
public class Persona {
    private String nombre;
    private int edad;
    private String dni;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Persona)) return false;
        Persona p = (Persona) o;
        return edad == p.edad && nombre.equals(p.nombre) && dni.equals(p.dni);
    }

    @Override
    public int hashCode() {
        int result = 17;  // número primo semilla
        result = 31 * result + nombre.hashCode();
        result = 31 * result + edad;
        result = 31 * result + dni.hashCode();
        return result;
    }
}
```

### ⚠️ ERROR COMÚN #2: Implementar `hashCode()` sin `equals()`

El **contrato** de Java dice:

> Si `a.equals(b)`, entonces `a.hashCode() == b.hashCode()`.  
> Si `a.hashCode() == b.hashCode()`, NO necesariamente `a.equals(b)`.

Si implementás `hashCode()` pero no `equals()`, dos objetos "iguales" según tu lógica de negocio van a terminar en distintas casillas → **duplicados en la tabla**. Y viceversa: si implementás `equals()` pero no `hashCode()`, las búsquedas en HashMap van a fallar porque el hash por defecto de Object está basado en la dirección de memoria.

```java
// MAL: falta hashCode()
public class Cliente {
    private String email;

    public boolean equals(Object o) {
        // ...
    }
    // ❌ Si no hay hashCode(), dos Cliente con el mismo email
    //    terminan en buckets diferentes en el HashMap
}

// BIEN:
public class Cliente {
    private String email;

    @Override
    public boolean equals(Object o) { /* ... */ }

    @Override
    public int hashCode() {
        return email.hashCode();
    }
}
```

---

## 1.3 — Factor de Carga (Load Factor)

### ¿Qué es?

El **factor de carga** `λ` (lambda) mide qué tan llena está la tabla:

```
λ = (número de elementos) / (tamaño del arreglo)
```

### Interpretación

| λ | Significado |
|---|-------------|
| λ = 0 | Tabla vacía |
| λ = 0.5 | La mitad de las casillas están ocupadas |
| λ = 0.75 | 75% ocupado — **umbral típico para rehashing** |
| λ = 1 | Todas las casillas ocupadas (en teoría) |
| λ > 1 | Más elementos que casillas (posible con chaining) |

### Rehashing

Cuando `λ` supera un umbral (típicamente 0.75):

1. Crear un arreglo nuevo (el doble de grande, o el siguiente primo)
2. Recalcular el hash para CADA elemento existente
3. Reinsertar TODOS los elementos en la nueva tabla

```java
private void rehash() {
    Nodo<K, V>[] viejo = buckets;
    buckets = new Nodo[viejo.length * 2];
    tamaño = 0;  // reiniciamos, vamos a reinsertar

    for (Nodo<K, V> nodo : viejo) {
        while (nodo != null) {
            put(nodo.clave, nodo.valor);  // reinserta con nuevo hash
            nodo = nodo.siguiente;
        }
    }
}
```

**Costo del rehashing:** O(n) — parece caro, pero como ocurre poco seguido, el **costo amortizado** sigue siendo O(1).

### ⚠️ ERROR COMÚN #3: No redimensionar la tabla

Si nunca redimensionás la tabla, el factor de carga crece sin control. Con chaining, las listas se alargan y las operaciones pasan de O(1) a O(n). Con open addressing, la tabla se llena y no podés insertar más elementos.

```java
// MAL: tabla que nunca crece
class TablaHash implements Map<K,V> {
    private Nodo<K,V>[] buckets = new Nodo[16];
    // ... pero NUNCA se redimensiona
    // Después de 20 inserciones, las listas tienen ~1.25 elementos promedio
    // Después de 1000 inserciones, las listas tienen ~62.5 elementos promedio
    // Para 1000 inserciones, buscar ya no es O(1), es O(62) → O(n)
}
```

---

## 1.4 — Manejo de Colisiones: Encadenamiento (Separate Chaining)

### ¿Qué es?

Cada casilla del arreglo contiene una **lista enlazada** (o árbol) con todos los elementos que tienen el mismo índice.

```
Arreglo:
[0] → ("Ana", 85) → ("Luis", 23)   ← colisión
[1] → null
[2] → ("Pedro", 42)
[3] → null
...
```

### Operaciones

```java
public void put(K clave, V valor) {
    int idx = hash(clave);
    Nodo<K, V> actual = buckets[idx];

    // Buscar si la clave ya existe → actualizar
    while (actual != null) {
        if (actual.clave.equals(clave)) {
            actual.valor = valor;
            return;
        }
        actual = actual.siguiente;
    }

    // No existe → insertar al frente
    Nodo<K, V> nuevo = new Nodo<>(clave, valor);
    nuevo.siguiente = buckets[idx];
    buckets[idx] = nuevo;
    tamaño++;
}
```

```java
public V get(K clave) {
    int idx = hash(clave);
    Nodo<K, V> actual = buckets[idx];

    while (actual != null) {
        if (actual.clave.equals(clave)) {
            return actual.valor;
        }
        actual = actual.siguiente;
    }
    return null;  // no encontrado
}
```

```java
public V remove(K clave) {
    int idx = hash(clave);
    Nodo<K, V> actual = buckets[idx];
    Nodo<K, V> previo = null;

    while (actual != null) {
        if (actual.clave.equals(clave)) {
            if (previo == null) {
                buckets[idx] = actual.siguiente;  // eliminar primero
            } else {
                previo.siguiente = actual.siguiente;
            }
            tamaño--;
            return actual.valor;
        }
        previo = actual;
        actual = actual.siguiente;
    }
    return null;
}
```

### Ventajas y desventajas

| Ventajas | Desventajas |
|----------|-------------|
| Simple de implementar | Memoria extra por punteros |
| Tolerante a λ alto | Mala localidad de caché (nodos dispersos en memoria) |
| Eliminación sencilla | Performance puede empeorar si las listas crecen mucho |

---

## 1.5 — Manejo de Colisiones: Direccionamiento Abierto (Open Addressing)

### ¿Qué es?

En vez de listas enlazadas, **todos los elementos se guardan directamente en el arreglo**. Si una casilla está ocupada, se busca la siguiente disponible según una estrategia.

### Linear Probing

```
probando: (hash(k) + i) % tamaño, para i = 0, 1, 2, 3...
```

```java
public void put(K clave, V valor) {
    int idx = hash(clave);
    int i = 0;
    while (buckets[idx] != null && !buckets[idx].esTombstone()) {
        if (buckets[idx].clave.equals(clave)) {
            buckets[idx].valor = valor;  // actualizar
            return;
        }
        i++;
        idx = (hash(clave) + i) % buckets.length;
    }
    buckets[idx] = new Entrada<>(clave, valor);
    tamaño++;
}
```

**Problema: CLUSTERING PRIMARIO.** Cuando varias claves consecutivas colisionan, se forman "racimos" (clusters). Una inserción nueva tiende a caer al final del cluster, haciéndolo crecer.

```
Inserción: k1 → hash = 3, k2 → hash = 3, k3 → hash = 3, k4 → hash = 4

[0]  [1]  [2]  [3]   [4]   [5]  [6]
              k1    k2    k3   k4
                    ↑ cluster enorme
```

### Quadratic Probing

```
probando: (hash(k) + i²) % tamaño, para i = 0, 1, 2, 3...
```

```java
int idx = (hash(clave) + i * i) % buckets.length;
```

**Ventaja:** Reduce el clustering primario (los racimos no se forman tan fácilmente).

**Problema:** Puede no encontrar una casilla vacía aunque haya espacio, si no se elige bien el tamaño del arreglo (debe ser primo).

**Clustering secundario:** Diferentes claves con el mismo hash siguen la misma secuencia de saltos.

### Double Hashing

```
probando: (hash(k) + i * hash₂(k)) % tamaño, para i = 0, 1, 2, 3...
```

```java
int idx = (hash1(clave) + i * hash2(clave)) % buckets.length;
```

Donde `hash2(k)` debe ser:
- Distinto de 0
- Independiente de `hash1(k)`
- Típicamente: `hash2(k) = primo - (k % primo)`

**Ventaja:** Mejor distribución de todas — dos claves con mismo `hash1` probablemente tengan distinto `hash2`, así que siguen secuencias diferentes.

### ⚠️ ERROR COMÚN #4: Eliminar dejando la casilla vacía

```java
// MAL:
public void remove(K clave) {
    int idx = hash(clave);
    while (buckets[idx] != null) {
        if (buckets[idx].clave.equals(clave)) {
            buckets[idx] = null;  // ❌ ROMPE las búsquedas
            return;
        }
    }
}
```

Si dejás una casilla vacía (`null`) después de eliminar, las búsquedas de elementos que colisionaron con el eliminado se van a detener antes de encontrarlos. **Solución: usar TOMBSTONE** (marcador de "estuvo ocupado, seguí buscando").

```java
// BIEN:
public void remove(K clave) {
    // ...
    buckets[idx] = TOMBSTONE;  // ✅ marca, no borra
}
```

El tombstone se cuenta como ocupado para búsquedas (seguís iterando), pero como vacío para inserciones (podés insertar ahí).

---

## 1.6 — Comparación: Chaining vs Open Addressing

| Aspecto | Chaining | Open Addressing |
|---------|----------|----------------|
| Memoria extra | Punteros por nodo (≈8 bytes c/u) | Sin punteros, pero tombstones |
| Rendimiento con λ bajo (~0.5) | Excelente | Excelente |
| Rendimiento con λ alto (~0.9) | Aceptable | Degrada RÁPIDO |
| Eliminación | Simple (desenlazar nodo) | Compleja (tombstones, rehashing periódico) |
| Localidad de caché | Mala (nodos dispersos) | Buena (arreglo contiguo) |
| λ puede superar 1 | Sí | No (máximo λ = 1) |
| Implementación | Más simple | Más compleja |
| Peor caso | O(n) — lista larga | O(n) — cluster/arreglo lleno |

### Regla práctica

- **Usá chaining** si no sabés cuántos elementos vas a tener o si la tabla va a estar muy llena
- **Usá open addressing** si tenés memoria limitada y esperás λ bajo

---

## 1.7 — Java: `HashMap<K,V>` y `HashSet<T>`

### Implementación interna

En Java 8+, `HashMap` usa:

1. **Arreglo de buckets** (tamaño inicial 16, siempre potencia de 2)
2. Cada bucket es: **lista enlazada** (cuando hay ≤ 8 elementos) o **árbol rojo-negro** (cuando hay > 8 elementos)
3. **Factor de carga por defecto:** 0.75
4. **Rehashing:** cuando λ > 0.75, duplica el tamaño

```
HashMap interno:

bucket[0] → null
bucket[1] → Nodo_A → Nodo_B → Nodo_C    (lista, ≤8)
bucket[2] → null
bucket[3] → Nodo_X                       (lista, 1 elemento)
bucket[4] → Nodo_P → Nodo_Q → Nodo_R → Nodo_S → Nodo_T → Nodo_U → Nodo_V → Nodo_W → Nodo_Z    (árbol, >8)
...
bucket[15] → null
```

La conversión de lista a árbol es una optimización de Java 8 para mitigar ataques de colisión (cuando alguien deliberadamente envía claves con el mismo hash para degradar el rendimiento a O(n)).

### Cálculo del índice

Java no usa `hashCode() % tamaño` directamente. Hace esto:

```java
int hash(Object clave) {
    int h = clave.hashCode();
    return h ^ (h >>> 16);  // XOR con los bits altos desplazados
}

int index(int hash, int capacidad) {
    return hash & (capacidad - 1);  // equivalente a % capacidad PERO más rápido
}
```

Usa `& (capacidad - 1)` en vez de `% capacidad` porque la capacidad siempre es potencia de 2, y para potencias de 2: `x & (n-1)` == `x % n` (pero muchísimo más rápido).

### `HashMap` vs `LinkedHashMap` vs `TreeMap`

| Característica | `HashMap` | `LinkedHashMap` | `TreeMap` |
|---------------|-----------|-----------------|-----------|
| Orden de iteración | No garantizado | Orden de inserción (o acceso) | Orden natural (Comparable/Comparator) |
| Implementación interna | Arreglo + listas/árboles | HashMap + lista doblemente enlazada | Árbol rojo-negro |
| Complejidad | O(1) promedio | O(1) promedio | O(log n) |
| Null keys | 1 permitida | 1 permitida | No permite (NPE con orden natural) |
| Cuándo usarlo | 95% de los casos | Cache LRU, iteración predecible | Rango de claves, ordenado |

### `HashSet<T>` internamente

`HashSet<T>` es un **`HashMap<T, Boolean>`** donde los valores son siempre `PRESENT` (una constante `Boolean.TRUE`):

```java
public class HashSet<E> {
    private static final Object PRESENT = new Object();
    private transient HashMap<E, Object> map;

    public boolean add(E e) {
        return map.put(e, PRESENT) == null;
    }

    public boolean contains(Object o) {
        return map.containsKey(o);
    }

    public boolean remove(Object o) {
        return map.remove(o) == PRESENT;
    }
}
```

No reinventa la rueda: delega TODO en `HashMap`.

---

## 1.8 — Aplicaciones y Preguntas de Examen

### Contar frecuencias de elementos

```java
int[] arr = {1, 2, 2, 3, 3, 3, 4};
Map<Integer, Integer> freq = new HashMap<>();

for (int n : arr) {
    freq.put(n, freq.getOrDefault(n, 0) + 1);
}
// {1=1, 2=2, 3=3, 4=1}
```

Complejidad: O(n) tiempo, O(k) espacio (k = valores únicos).

### Detectar duplicados en O(n)

```java
public boolean tieneDuplicados(int[] arr) {
    Set<Integer> vistos = new HashSet<>();
    for (int n : arr) {
        if (!vistos.add(n)) return true;  // add() devuelve false si ya existe
    }
    return false;
}
```

Complejidad: O(n) tiempo, O(n) espacio.

### Two-sum problem

Dado un arreglo y un target, encontrar dos números que sumen target.

```java
public int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> map = new HashMap<>();  // valor → índice
    for (int i = 0; i < nums.length; i++) {
        int complemento = target - nums[i];
        if (map.containsKey(complemento)) {
            return new int[]{map.get(complemento), i};
        }
        map.put(nums[i], i);
    }
    return new int[]{-1, -1};  // no encontrado
}
```

Complejidad: O(n) tiempo, O(n) espacio.

### Cache LRU (HashMap + lista doblemente enlazada)

Una de las preguntas más clásicas de entrevistas. Requiere O(1) en get y put.

```
HashMap:          clave → Nodo
Lista doble:      orden de acceso (más reciente al frente, más viejo al final)

get(k):  si existe, mover nodo al frente → O(1)
put(k,v): si existe, actualizar y mover al frente.
          si no existe, crear nodo, poner al frente.
          si tamaño > capacidad, eliminar el último nodo (y su entrada en HashMap) → O(1)
```

**Implementación:** ver Ejercicio 11.

### Verificar si dos arreglos son disjuntos

```java
public boolean sonDisjuntos(int[] a, int[] b) {
    Set<Integer> set = new HashSet<>();
    for (int n : a) set.add(n);
    for (int n : b) {
        if (set.contains(n)) return false;
    }
    return true;
}
```

Complejidad: O(n + m) tiempo, O(n) espacio.

---

## ✅ Checklist de Autoevaluación

Marcá los que puedas responder sin dudar:

- [ ] 1. Explicar qué es una tabla hash y cuándo usarla
- [ ] 2. Explicar por qué NO siempre es O(1) (dar ejemplo de peor caso)
- [ ] 3. Diseñar una función hash para enteros, strings y objetos personalizados
- [ ] 4. Explicar el contrato entre `equals()` y `hashCode()` en Java
- [ ] 5. Explicar qué es el factor de carga y cómo afecta al rendimiento
- [ ] 6. Explicar qué es rehashing y cuándo ocurre
- [ ] 7. Implementar una tabla hash con encadenamiento (separate chaining)
- [ ] 8. Implementar inserción, búsqueda y eliminación en chaining
- [ ] 9. Explicar linear probing y su problema de clustering primario
- [ ] 10. Explicar quadratic probing y en qué mejora a linear probing
- [ ] 11. Explicar double hashing y por qué es el mejor de los tres
- [ ] 12. Explicar qué es un tombstone y por qué es necesario en open addressing
- [ ] 13. Comparar chaining vs open addressing (ventajas y desventajas)
- [ ] 14. Explicar cómo funciona `HashMap` internamente en Java 8+
- [ ] 15. Explicar cuándo `HashMap` convierte una lista en árbol (Java 8+)
- [ ] 16. Resolver two-sum con HashMap en O(n)
- [ ] 17. Detectar duplicados en un arreglo en O(n)
- [ ] 18. Contar frecuencias de elementos con HashMap
- [ ] 19. Explicar cómo funciona un cache LRU (HashMap + lista doble)
- [ ] 20. Implementar un `HashSet` propio usando un `HashMap` internamente
- [ ] 21. Explicar por qué Java usa `& (capacidad - 1)` en vez de `% capacidad`

---

## 📚 Ejercicios

| #  | Ejercicio | Dificultad | Tema |
|----|-----------|------------|------|
| 01 | Función hash para strings | ⭐ | Funciones hash |
| 02 | Tabla hash con encadenamiento | ⭐⭐ | Chaining |
| 03 | Tabla hash con linear probing | ⭐⭐ | Open addressing |
| 04 | Tabla hash con quadratic probing | ⭐⭐⭐ | Open addressing |
| 05 | Tabla hash con double hashing | ⭐⭐⭐ | Open addressing |
| 06 | Rehashing automático | ⭐⭐⭐⭐ | Factor de carga |
| 07 | HashSet propio | ⭐⭐⭐⭐ | HashSet |
| 08 | Frecuencia de palabras | ⭐⭐⭐⭐ | HashMap aplicado |
| 09 | Two-sum problem | ⭐⭐⭐⭐⭐ | HashMap aplicado |
| 10 | Arreglos disjuntos | ⭐⭐⭐⭐⭐ | HashSet aplicado |
| 11 | Cache LRU | ⭐⭐⭐⭐⭐ | HashMap + lista doble |
| 12 | Load factor empírico | ⭐⭐ | Análisis experimental |

---

> **Siguiente:** [Sesión 05 — Skip Lists](../05-skip-lists/README.md)
