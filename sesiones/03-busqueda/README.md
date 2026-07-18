# Sesión 03 — Algoritmos de Búsqueda (Searching)

**Estructura de Datos II — Examen de Suficiencia**

---

## 1.1 Búsqueda Lineal (Sequential Search)

El algoritmo más simple que existe: recorrés el arreglo de punta a punta hasta encontrar el elemento. Si terminás y no está, devolvés -1 (o el índice que indique "no encontrado").

```
¿Está el 7 en [3, 1, 4, 1, 5, 9, 2, 7]?
→ 3? no, 1? no, 4? no, 1? no, 5? no, 9? no, 2? no, 7? SÍ → índice 7
```

**Complejidad:** O(n) en peor y promedio. O(1) si tenés suerte y está al inicio.

**Cuándo usarla:**
- El arreglo NO está ordenado
- Hacés una sola búsqueda (el costo de ordenar + binaria no vale la pena)
- Tenés pocos elementos

```java
public class BusquedaLineal {

    public static <T> int buscar(T[] arreglo, T objetivo) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i].equals(objetivo)) {
                return i;
            }
        }
        return -1;
    }

    // Sobrecarga para primitivos (int[])
    public static int buscar(int[] arreglo, int objetivo) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == objetivo) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] datos = {3, 1, 4, 1, 5, 9, 2, 7};
        int idx = buscar(datos, 7);
        System.out.println("Índice del 7: " + idx); // 7

        idx = buscar(datos, 99);
        System.out.println("Índice del 99: " + idx); // -1
    }
}
```

---

## 1.2 Búsqueda Binaria (Binary Search)

**Requisito FUNDAMENTAL:** el arreglo tiene que estar ORDENADO.

Usa la estrategia de **divide y vencerás**: mirás el elemento del medio, si es el que buscás → terminaste. Si es menor, descartás la mitad derecha. Si es mayor, descartás la mitad izquierda. Repetís hasta encontrar o hasta que no quede nada.

```
Buscar 7 en [1, 2, 3, 4, 5, 6, 7, 8, 9]
  low=0, high=8, mid=(0+8)/2=4 → arr[4]=5, 5<7 → descartamos izquierda
  low=5, high=8, mid=(5+8)/2=6 → arr[6]=7, 7==7 → ENCONTRADO
```

**Complejidad:** O(log n) — IMPRESIONANTE contra O(n). Para un arreglo de 1.000.000 de elementos, lineal puede necesitar 1.000.000 de pasos; binaria necesita apenas ~20.

### ⚠️ ERROR COMÚN #1 (GRAVE) — Overflow en el cálculo del medio

```java
int mid = (low + high) / 2; // MAL
```

Si `low + high` supera `Integer.MAX_VALUE` (≈ 2.1×10⁹), **hace overflow** y `mid` se vuelve negativo. Esto pasa en arreglos grandes o en búsquedas binarias sobre rangos numéricos.

**Solución:**

```java
int mid = low + (high - low) / 2; // BIEN
```

En vez de sumar los extremos, sumás el inferior más la mitad de la distancia. Nunca hay overflow.

### ⚠️ ERROR COMÚN #2 — Olvidar ordenar el arreglo

Si el arreglo no está ordenado, la búsqueda binaria **no funciona**. Podés obtener resultados incorrectos sin enterarte.

### ⚠️ ERROR COMÚN #3 — No actualizar correctamente los límites

Si hacés `low = mid` en vez de `low = mid + 1` (o `high = mid` en vez de `high = mid - 1`), entrás en **infinite loop** cuando el elemento no existe.

### Implementación iterativa

```java
public class BusquedaBinariaIterativa {

    public static int buscar(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2; // evita overflow

            if (arr[mid] == target) {
                return mid;
            }

            if (arr[mid] < target) {
                low = mid + 1; // descartamos mitad izquierda
            } else {
                high = mid - 1; // descartamos mitad derecha
            }
        }

        return -1;
    }
}
```

### Implementación recursiva

```java
public class BusquedaBinariaRecursiva {

    public static int buscar(int[] arr, int target, int low, int high) {
        if (low > high) {
            return -1; // caso base: no encontrado
        }

        int mid = low + (high - low) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        if (arr[mid] < target) {
            return buscar(arr, target, mid + 1, high);
        } else {
            return buscar(arr, target, low, mid - 1);
        }
    }

    public static int buscar(int[] arr, int target) {
        return buscar(arr, target, 0, arr.length - 1);
    }
}
```

### Variantes importantes

**Lower bound** (primera ocurrencia): cuando hay elementos repetidos y querés el índice del primero.

```java
public static int lowerBound(int[] arr, int target) {
    int low = 0, high = arr.length;
    while (low < high) {
        int mid = low + (high - low) / 2;
        if (arr[mid] < target) {
            low = mid + 1;
        } else {
            high = mid;
        }
    }
    return low;
}
```

**Upper bound** (siguiente posición después de la última ocurrencia):

```java
public static int upperBound(int[] arr, int target) {
    int low = 0, high = arr.length;
    while (low < high) {
        int mid = low + (high - low) / 2;
        if (arr[mid] <= target) {
            low = mid + 1;
        } else {
            high = mid;
        }
    }
    return low;
}
```

Con estos dos, sacás el rango completo de un valor: `[lowerBound, upperBound)`.

### Búsqueda binaria en respuesta (binary search on answer)

Es una técnica recontra poderosa: en vez de buscar un elemento en un arreglo, **buscás el valor mínimo que satisface una condición**.

Problema clásico: "encontrar la raíz cuadrada de x sin usar Math.sqrt".

Sabés que la raíz está entre 0 y x. Aplicás búsqueda binaria: calculás mid², si es menor que x → necesitás un número más grande, si es mayor → necesitás uno más chico. En O(log x) tenés la respuesta.

---

## 1.3 Búsqueda por Interpolación (Interpolation Search)

Es como la búsqueda binaria pero más inteligente con el punto donde busca. En vez de agarrar siempre el medio, usa una **fórmula de interpolación** para estimar dónde debería estar el elemento.

```
posición ≈ low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low])
```

Pensalo así: si buscás "Zorro" en una guía telefónica, no abrís por la mitad, abrís cerca del final. La interpolación hace eso.

**Requisito:** arreglo ORDENADO + distribución UNIFORME de los datos (si están en progresión aritmética, es letal).

**Complejidad:** O(log log n) promedio — sí, LEÍSTE BIEN, es aún más rápido que binaria. Pero O(n) en el peor caso (datos con distribución muy dispareja).

### ⚠️ ERROR COMÚN: Usar interpolación con datos NO uniformes

Si los datos tienen distribución exponencial o están agrupados, la interpolación da malas estimaciones y degenera a O(n).

### Código completo

```java
public class BusquedaInterpolacion {

    public static int buscar(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high && target >= arr[low] && target <= arr[high]) {
            if (low == high) {
                return arr[low] == target ? low : -1;
            }

            // Fórmula de interpolación
            int pos = low + ((target - arr[low]) * (high - low))
                     / (arr[high] - arr[low]);

            // Clampear por si la fórmula da una posición fuera de rango
            if (pos < low || pos > high) break;

            if (arr[pos] == target) {
                return pos;
            }

            if (arr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        return -1;
    }
}
```

---

## 1.4 Tabla comparativa

| Algoritmo | Requisito | Complejidad promedio | Peor caso |
|---|---|---|---|
| **Lineal** | Ninguno | O(n) | O(n) |
| **Binaria** | Arreglo ordenado | O(log n) | O(log n) |
| **Interpolación** | Ordenado + distribución uniforme | O(log log n) | O(n) |

Regla práctica:
- ¿Una sola búsqueda y datos chicos? → **Lineal**
- ¿Muchas búsquedas y datos ordenados? → **Binaria**
- ¿Datos ordenados CON distribución uniforme y rendimiento extremo? → **Interpolación**

---

## 1.5 Aplicaciones en el examen

### Búsqueda binaria en BST (árbol binario de búsqueda)

En un BST, cada nodo tiene la misma lógica que la búsqueda binaria: si el valor es menor, vas al hijo izquierdo; si es mayor, al derecho. La diferencia es que trabajás con nodos en vez de índices.

### Búsqueda binaria en arreglo rotado

Pregunta CLÁSICA de entrevistas y exámenes.

Tenés un arreglo ordenado que fue rotado: `[4, 5, 6, 1, 2, 3]`. Buscar un elemento en O(log n).

La clave: encontrá el **punto de rotación** (el índice donde el orden se rompe, donde `arr[i] > arr[i+1]`). Después, sabiendo dónde está el inicio real, aplicás dos búsquedas binarias normales.

Otra técnica más elegante: modificás la búsqueda binaria para que detecte qué mitad está ordenada y decidir hacia dónde ir.

### Encontrar el punto de inflexión (pivot)

Dado `[4, 5, 6, 1, 2, 3]`, el pivote está en el índice 3 (el `1`). Con búsqueda binaria en O(log n).

### "Adivinar un número" con mínimo de preguntas

Clásico juego: pensá un número del 1 al 1000. ¿Cuántas preguntas necesitás para adivinarlo? Con búsqueda binaria → siempre 10 (log₂(1000) ≈ 10). Este es el ejemplo más intuitivo de por qué O(log n) es tan poderoso.

---

## ✅ Checklist — ¿Estás listo para el examen?

- [ ] Entiendo por qué O(log n) es mejor que O(n)
- [ ] Puedo implementar búsqueda lineal genérica con `<T>`
- [ ] Puedo implementar búsqueda binaria iterativa y recursiva con los ojos cerrados
- [ ] Sé por qué `low + (high - low) / 2` y no `(low + high) / 2`
- [ ] Conozco lower_bound y upper_bound para elementos repetidos
- [ ] Puedo resolver "búsqueda en arreglo ordenado rotado"
- [ ] Entiendo cuándo usar interpolación y cuándo NO
- [ ] Puedo aplicar búsqueda binaria en respuesta (binary search on answer)
- [ ] Resolví los ejercicios de la sesión
