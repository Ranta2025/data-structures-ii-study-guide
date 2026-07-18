# Sesión 05 — Skip Lists

**Estructura de Datos II — Examen de Suficiencia**

---

## 1.1 ¿Qué es una Skip List?

Una **Skip List** es una lista enlazada con **múltiples niveles**. Cada nivel superior "salta" más elementos, permitiendo búsqueda O(log n) esperado **sin necesidad de rebalanceo** como en AVL.

Imaginate una autopista: si querés ir de CABA a Rosario, no parás en cada pueblo. Agarrás la autopista que saltea los pueblos chicos. Eso mismo hace la Skip List: los niveles altos son la autopista, los niveles bajos son las calles locales.

Inventada por **William Pugh en 1989** como alternativa simple a los árboles balanceados.

```
Nivel 3:  cabeza -------------------------------------------------------→ null
Nivel 2:  cabeza --------------------------------→ 42 -----------------→ null
Nivel 1:  cabeza ---------------→ 17 -----------→ 42 -----------→ 78 --→ null
Nivel 0:  cabeza → 5 → 12 → 17 → 25 → 33 → 42 → 55 → 67 → 78 → 89 → null
```

**Propiedades clave:**
- Estructura **probabilística** (usa azar para determinar altura)
- Búsqueda O(log n) **esperado** — no garantizado
- No requiere rotaciones ni rebalanceo
- Implementación más simple que AVL o Red-Black

---

## 1.2 Estructura

### Niveles
- **Nivel 0:** contiene TODOS los elementos (lista enlazada normal)
- **Nivel 1:** tiene aproximadamente la mitad de los elementos
- **Nivel 2:** aproximadamente 1/4 de los elementos
- ... y así siguiendo

Cada nivel superior funciona como "carril express" para el nivel inferior.

### Nodos

Cada nodo tiene:
- Un **valor** (el dato que guarda)
- Un **array de punteros "siguiente"** — uno por nivel hasta su altura

```java
class NodoSkip<T> {
    T valor;
    NodoSkip<T>[] siguiente;  // un puntero por nivel
    int altura;
}
```

### Nodo cabeza
- Tiene altura **máxima** (igual al máximo nivel de la Skip List)
- No contiene valor real (centinela)
- Su array de siguientes empieza todo en null

### Altura de nodos
- Se elige aleatoriamente con distribución geométrica
- Probabilidad de que un nodo tenga altura ≥ k es 1/2^(k-1)
- O sea: `P(altura = k) = 1/2^k`

```
Altura 1: ████████████████████████  (50% de los nodos)
Altura 2: ████████████              (25%)
Altura 3: ██████                    (12.5%)
Altura 4: ███                       (6.25%)
Altura 5: ██                        (3.125%)
...        █                        cada vez menos
```

### Visualización completa

```
cabeza (altura 4)
  [3] ─────────────────────────────────────────────────────────→ null
  [2] ────────────────────────────→ 42 ────────────────────────→ null
  [1] ───────────→ 17 ───────────→ 42 ───────────→ 78 ─────────→ null
  [0] → 5 → 12 → 17 → 25 → 33 → 42 → 55 → 67 → 78 → 89 ─────→ null
```

---

## 1.3 Operaciones

### Búsqueda

El algoritmo recorre desde el nivel más alto hacia el más bajo:

```
buscar(SkipList, objetivo):
   actual = cabeza
   
   // Empezás desde el nivel más alto
   for (nivel = maxNivel; nivel >= 0; nivel--):
       // Avanzás horizontalmente mientras el siguiente sea menor
       while (actual.siguiente[nivel] != null 
              AND actual.siguiente[nivel].valor < objetivo):
           actual = actual.siguiente[nivel]
   
   // Llegaste al nivel 0, verificás
   if (actual.siguiente[0] != null AND actual.siguiente[0].valor == objetivo):
       return actual.siguiente[0]  // encontrado
   else:
       return null  // no existe
```

**Ejemplo visual — buscar 55:**

```
Nivel 3: cabeza ──────────────────────────────────────────→ null  (sig es null, bajo)
Nivel 2: cabeza ───────────────────────→ 42 ─────────────→ null  (42 < 55, avanzo)
                                                     sig es null, bajo
Nivel 1: 42 ───────────→ 78 ──────────→ null                   (78 > 55, bajo)
Nivel 0: 42 → 55 → 67 ...                                       (55 == 55, ENCONTRADO)
```

**Complejidad:** O(log n) esperado, O(n) peor caso (si la probabilidad no coopera).

### Inserción

```
insertar(SkipList, valor):
   altura = elegirAlturaAleatoria()
   nuevo = new NodoSkip(valor, altura)
   
   actual = cabeza
   // Guardamos los nodos donde "bajamos" — ahí hay que insertar
   anterior = array de tamaño maxNivel
   
   for (nivel = maxNivel; nivel >= 0; nivel--):
       while (actual.siguiente[nivel] != null 
              AND actual.siguiente[nivel].valor < valor):
           actual = actual.siguiente[nivel]
       anterior[nivel] = actual  // guardamos dónde bajamos
   
   // Insertamos en cada nivel hasta la altura del nodo
   for (nivel = 0; nivel <= altura; nivel++):
       nuevo.siguiente[nivel] = anterior[nivel].siguiente[nivel]
       anterior[nivel].siguiente[nivel] = nuevo
```

**Importante:** el array `anterior[]` guarda, para cada nivel, el nodo que estaba antes de la posición donde va el nuevo. Es el equivalente a tener el puntero al nodo previo en una lista enlazada simple, pero para cada nivel.

### Eliminación

```
eliminar(SkipList, valor):
   actual = cabeza
   anterior = array de tamaño maxNivel
   
   for (nivel = maxNivel; nivel >= 0; nivel--):
       while (actual.siguiente[nivel] != null 
              AND actual.siguiente[nivel].valor < valor):
           actual = actual.siguiente[nivel]
       anterior[nivel] = actual
   
   // Verificamos que existe en nivel 0
   if (actual.siguiente[0] == null OR actual.siguiente[0].valor != valor):
       return false  // no existe
   
   // Borramos de todos los niveles donde esté
   for (nivel = 0; nivel <= maxNivel; nivel++):
       if (anterior[nivel].siguiente[nivel] != null 
           AND anterior[nivel].siguiente[nivel].valor == valor):
           anterior[nivel].siguiente[nivel] = anterior[nivel].siguiente[nivel].siguiente[nivel]
   
   return true
```

---

## 1.4 Elección de altura

### Distribución geométrica

La altura del nodo se elige con una distribución geométrica:

```java
int elegirAlturaAleatoria() {
    int altura = 0;
    Random rand = new Random();
    while (rand.nextBoolean() && altura < MAX_NIVEL) {
        altura++;
    }
    return altura;
}
```

Cada `nextBoolean()` (o `rand.nextInt(2) == 0`) tiene 50% de probabilidad de ser true.
Esto da: P(altura = 0) = 1/2, P(altura = 1) = 1/4, P(altura = 2) = 1/8, ...

### Altura máxima

Dos estrategias comunes:

1. **Dinámica:** `MAX_NIVEL = (int)(log₂(n)) + 1` donde n es la cantidad de elementos
2. **Fija:** Un límite como 16, 20 o 32 (para n hasta 2^32 ≈ 4 mil millones)

### ⚠️ ERROR COMÚN #1 — Altura fija demasiado baja

Si ponés `MAX_NIVEL = 4` y metés 100.000 elementos, la probabilidad de tener alturas mayores a 4 es baja... PERO los poquitos nodos que deberían tener altura 5+ para mantener O(log n) se quedan sin niveles. La lista degenera a O(n).

Fijate: con MAX_NIVEL = 4 y n = 100.000, esperarías tener algunos nodos con altura 5 (1/32 ≈ 3% de los nodos ≈ 3000 nodos). Son los que mantienen la estructura eficiente. Si forzás altura máxima 4, perdés esos "carriles express".

**Regla:** elegí `MAX_NIVEL = max(16, (int)(log₂(n)) + 1)` o un número fijo generoso como 32.

---

## 1.5 Probabilidad vs Determinismo

### Comparativa con AVL

| Característica | Skip List | AVL Tree |
|---|---|---|
| Búsqueda | O(log n) **esperado** | O(log n) **garantizado** |
| Inserción | O(log n) esperado | O(log n) con rotaciones |
| Eliminación | O(log n) esperado | O(log n) con rotaciones |
| Implementación | ~150 líneas | ~300+ líneas |
| Balanceo | Probabilístico (azar) | Rotaciones (determinístico) |
| Memoria extra | Punteros extras (esperado ~2 por nodo) | Punteros izq/der + factor de balance |

### ¿Por qué usar Skip List y no AVL? (PREGUNTA DE EXAMEN)

1. **Implementación mucho más simple** — sin rotaciones, sin casos, sin recursion
2. **Fácil de paralelizar** — cada nivel se puede modificar independientemente
3. **Operaciones por rango** — es trivial recorrer entre dos valores (están en nivel 0)
4. **Inserción/eliminación concurrente** — más sencillo que en árboles

### ¿Cuándo NO usar Skip List?

- Cuando necesitás **garantías deterministicas** de O(log n)
- Cuando la memoria es muy limitada (cada nodo gasta ~2n punteros extra esperados)

### ⚠️ ERROR COMÚN #2 — Confundir "esperado" con "garantizado"

"O(log n) esperado" NO es lo mismo que "O(log n) amortizado". Esperado = depende del azar. En teoría hay una probabilidad ínfima de que la Skip List sea un desastre, pero en la práctica nunca pasa.

---

## 1.6 Comparación con otras estructuras

| Estructura | Búsqueda | Inserción | Eliminación | Balanceo |
|---|---|---|---|---|
| Lista enlazada | O(n) | O(1)* | O(1)* | No |
| **Skip List** | **O(log n)*** | **O(log n)*** | **O(log n)*** | **Probabilístico** |
| BST (no balanceado) | O(n) | O(n) | O(n) | No |
| AVL | O(log n) | O(log n) | O(log n) | Rotaciones |
| Red-Black | O(log n) | O(log n) | O(log n) | Rotaciones |
| * = esperado | | | | |

* En lista enlazada, inserción/eliminación son O(1) si ya tenés el puntero al nodo anterior.

### Costo de memoria

En una Skip List con n elementos y MAX_NIVEL = 16:
- Cada nodo tiene en promedio ~2 punteros (por la geométrica: 1 + 1/2 + 1/4 + ... ≈ 2)
- Total punteros ≈ 2n + punteros de cabeza (MAX_NIVEL+1)

En AVL:
- Cada nodo tiene 2 punteros (hijos) + 1 entero (balance)
- Total ≈ 3n referencias

Son comparables. La Skip List no es particularmente cara.

---

## 1.7 Implementación completa

```java
import java.util.Random;

public class SkipList<T extends Comparable<T>> {

    private static final int MAX_NIVEL = 16;
    private final NodoSkip<T> cabeza;
    private final Random rand;
    private int tamanio;

    private static class NodoSkip<T> {
        T valor;
        NodoSkip<T>[] siguiente;
        int altura;

        @SuppressWarnings("unchecked")
        NodoSkip(T valor, int altura) {
            this.valor = valor;
            this.altura = altura;
            this.siguiente = new NodoSkip[altura + 1];
        }
    }

    public SkipList() {
        this.cabeza = new NodoSkip<>(null, MAX_NIVEL);
        this.rand = new Random();
        this.tamanio = 0;
    }

    private int elegirAltura() {
        int altura = 0;
        while (altura < MAX_NIVEL && rand.nextBoolean()) {
            altura++;
        }
        return altura;
    }

    public void insertar(T valor) {
        int altura = elegirAltura();
        NodoSkip<T> nuevo = new NodoSkip<>(valor, altura);

        NodoSkip<T> actual = cabeza;
        @SuppressWarnings("unchecked")
        NodoSkip<T>[] anterior = new NodoSkip[MAX_NIVEL + 1];

        for (int nivel = MAX_NIVEL; nivel >= 0; nivel--) {
            while (actual.siguiente[nivel] != null
                    && actual.siguiente[nivel].valor.compareTo(valor) < 0) {
                actual = actual.siguiente[nivel];
            }
            anterior[nivel] = actual;
        }

        for (int nivel = 0; nivel <= altura; nivel++) {
            nuevo.siguiente[nivel] = anterior[nivel].siguiente[nivel];
            anterior[nivel].siguiente[nivel] = nuevo;
        }

        tamanio++;
    }

    public T buscar(T valor) {
        NodoSkip<T> actual = cabeza;

        for (int nivel = MAX_NIVEL; nivel >= 0; nivel--) {
            while (actual.siguiente[nivel] != null
                    && actual.siguiente[nivel].valor.compareTo(valor) < 0) {
                actual = actual.siguiente[nivel];
            }
        }

        if (actual.siguiente[0] != null
                && actual.siguiente[0].valor.compareTo(valor) == 0) {
            return actual.siguiente[0].valor;
        }
        return null;
    }

    public boolean eliminar(T valor) {
        NodoSkip<T> actual = cabeza;
        @SuppressWarnings("unchecked")
        NodoSkip<T>[] anterior = new NodoSkip[MAX_NIVEL + 1];

        for (int nivel = MAX_NIVEL; nivel >= 0; nivel--) {
            while (actual.siguiente[nivel] != null
                    && actual.siguiente[nivel].valor.compareTo(valor) < 0) {
                actual = actual.siguiente[nivel];
            }
            anterior[nivel] = actual;
        }

        actual = actual.siguiente[0];
        if (actual == null || actual.valor.compareTo(valor) != 0) {
            return false;
        }

        for (int nivel = 0; nivel <= MAX_NIVEL; nivel++) {
            if (anterior[nivel].siguiente[nivel] != actual) break;
            anterior[nivel].siguiente[nivel] = actual.siguiente[nivel];
        }

        tamanio--;
        return true;
    }

    public int tamanio() {
        return tamanio;
    }
}
```

---

## ✅ Checklist — ¿Estás listo para el examen?

- [ ] Entiendo la estructura multinivel de una Skip List
- [ ] Puedo explicar por qué los niveles superiores "saltan" elementos
- [ ] Sé cómo funciona la búsqueda: de arriba a abajo, de izquierda a derecha
- [ ] Puedo implementar inserción con el array de anteriores
- [ ] Entiendo la distribución geométrica de alturas
- [ ] Sé por qué O(log n) es "esperado" y no "garantizado"
- [ ] Puedo justificar cuándo usar Skip List vs AVL vs lista enlazada
- [ ] Conozco el error de altura máxima demasiado baja
- [ ] Resolví los ejercicios de la sesión
