# Sesión 00 — Prerrequisitos y Fundamentos

> **Duración estimada:** 2 días (teoría + ejercicios)
> **Objetivo:** Asegurarte de que tenés TODO firme antes de meterte con Heaps, Sorting, Hash Tables y Grafos.

Si esto te resulta trillado, joya — repasalo rápido y pasá a la Sesión 01. Si algo te hace dudar, **pará acá y practicá hasta que te salga dormido**. Todo lo que viene después asume que esto lo manejás.

---

## Tabla de Contenidos

1. [Genéricos en Java](#11-genéricos-en-java)
2. [Comparable vs Comparator](#12-comparable-vs-comparator)
3. [Recursión](#13-recursión)
4. [Pilas (Stacks)](#14-pilas-stacks)
5. [Colas (Queues)](#15-colas-queues)
6. [Árboles Binarios](#16-árboles-binarios)
7. [Notación Big-O](#17-notación-big-o)
8. [Autoevaluación](#18-autoevaluación)

---

## 1.1 Genéricos en Java

### ¿Qué son?

Los genéricos permiten que tus clases y métodos trabajen con **tipos parametrizados**. En vez de escribir una clase para `Entero`, otra para `String`, otra para `Persona`, escribís UNA clase que funciona con cualquier tipo.

```java
// Sin genéricos — horrible
class Caja {
    private Object contenido;  // cast en cada uso
    public void guardar(Object o) { this.contenido = o; }
    public Object obtener() { return contenido; }
}

// Con genéricos — limpio y type-safe
class Caja<T> {
    private T contenido;
    public void guardar(T valor) { this.contenido = valor; }
    public T obtener() { return contenido; }
}

// Uso:
Caja<String> c = new Caja<>();
c.guardar("hola");
String s = c.obtener();  // sin cast!
```

### Sintaxis básica `<T>`

La letra `T` es convención (Tipo), pero podés usar cualquier identificador:

| Símbolo | Significado |
|---------|-------------|
| `<T>` | Type parameter |
| `<E>` | Element (colecciones) |
| `<K, V>` | Key, Value (mapas) |
| `<R>` | Return type |
| `<N>` | Number |

### Clases genéricas

```java
public class Par<K, V> {
    private K clave;
    private V valor;
    
    public Par(K clave, V valor) {
        this.clave = clave;
        this.valor = valor;
    }
    
    public K getClave() { return clave; }
    public V getValor() { return valor; }
}

// Uso:
Par<Integer, String> p = new Par<>(1, "uno");
```

### Métodos genéricos

El parámetro de tipo va ANTES del return type:

```java
public class Util {
    // Método genérico — el <T> va antes del return type
    public static <T> void intercambiar(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    // También funciona con tipos acotados
    public static <T extends Comparable<T>> T maximo(T a, T b) {
        return a.compareTo(b) > 0 ? a : b;
    }
}
```

**Dato importante:** el `<T>` del método NO es el mismo que el `<T>` de la clase. Son independientes.

### Wildcards: `?`, `? extends T`, `? super T`

Los wildcards resuelven el problema de la **invarianza** de los genéricos en Java.

```java
// Sin wildcard — esto NO compila
List<Integer> enteros = new ArrayList<>();
List<Number> numeros = enteros;  // ERROR: List<Integer> NO es subclase de List<Number>
```

| Wildcard | Significado | Se lee | Ejemplo |
|----------|-------------|--------|---------|
| `?` | Cualquier tipo | "unknown" | `List<?>` |
| `? extends T` | T o subtipo de T | "covarianza" | `List<? extends Number>` |
| `? super T` | T o supertipo de T | "contravarianza" | `List<? super Integer>` |

```java
// ? extends T — puedo LEER (get), no puedo ESCRIBIR (add)
public static double sumar(List<? extends Number> lista) {
    double suma = 0;
    for (Number n : lista) suma += n.doubleValue();
    return suma;
}
// Leo Number, no puedo hacer lista.add(42) porque el compilador no sabe qué es ?

// ? super T — puedo ESCRIBIR, no puedo LEER con garantía
public static void llenar(List<? super Integer> lista) {
    lista.add(1);
    lista.add(2);
    // Integer x = lista.get(0);  // ERROR: podría ser Object
}
```

**Regla mnemotécnica PECS:** *Producer Extends, Consumer Super*
- Si **producís** valores (los sacás), usás `? extends T`
- Si **consumís** valores (los metés), usás `? super T`

### Type Erasure

Java implementa genéricos con **borrado de tipos** (type erasure). Esto significa que la información genérica SOLO existe en tiempo de compilación. El compilador borra los parámetros de tipo y los reemplaza por `Object` (o el bound).

```java
// En código fuente:
Caja<String> c = new Caja<>();
// Después de type erasure:
Caja c = new Caja();  // T → Object
```

**Consecuencias del type erasure:**

```java
// ❌ No se puede: new T()
public class Caja<T> {
    private T contenido = new T();  // ERROR: type parameter no se puede instanciar
    
    // ❌ No se puede: new T[]
    private T[] arr = new T[10];    // ERROR
    
    // ❌ No se puede: instanceof con tipo parametrizado
    if (obj instanceof Caja<String>)  // ERROR
    
    // ✅ Alternativa para arreglos genéricos:
    @SuppressWarnings("unchecked")
    private T[] arr = (T[]) new Object[10];
}
```

### Restricciones y buenas prácticas

| ✅ Hacé esto | ❌ No hagas esto |
|---|---|
| Usá `List<T>` en APIs públicas | Usar arreglos genéricos directamente |
| Usá wildcards en parámetros | Usar raw types (`List` sin `<>`) |
| Aplicá PECS para wildcards | Crear `new T()` o `new T[]` |
| Usá `@SuppressWarnings("unchecked")` localizado | Hacer cast sin verificar |

### Error común de examen

```java
// MAL:
List<? extends Number> nums = new ArrayList<Integer>();
nums.add(3.14);  // ❌ NO compila — no podés agregar nada (excepto null)

// Justificación: el compilador no sabe si ? es Integer, Double, etc.
// Solo sabe que es ALGÚN subtipo de Number.

// BIEN:
List<? super Integer> nums = new ArrayList<Number>();
nums.add(42);  // ✅ compila — Integer es subtipo de ?
```

### Truco de examen

Si ves un método que recibe `Collection<?>` y querés agregar algo, **no podés** — salvo `null`. El único `?` que permite escribir es `? super T`. Recordá PECS en el examen y la vas a tener clara.

---

## 1.2 Comparable vs Comparator

### Comparable<T> — orden natural

`Comparable` define el **orden natural** de una clase. Una sola implementación, la que tiene más sentido para el dominio.

```java
public class Persona implements Comparable<Persona> {
    private String nombre;
    private int edad;
    
    @Override
    public int compareTo(Persona otra) {
        return this.edad - otra.edad;  // orden por edad
    }
}

// Uso:
Persona[] personas = {...};
Arrays.sort(personas);  // usa compareTo
```

El contrato de `compareTo`:
- **Negativo:** this es menor que el otro
- **Cero:** son iguales
- **Positivo:** this es mayor que el otro

### ⚠️ ERROR GRAVE: `a - b` da overflow

```java
// MAL:
public int compareTo(Persona otra) {
    return this.edad - otra.edad;  // si edades son negativas o muy grandes, OVERFLOW
}

// BIEN:
public int compareTo(Persona otra) {
    return Integer.compare(this.edad, otra.edad);
    // También: Double.compare(), Long.compare(), etc.
}
```

| Método | Evita overflow | Corto-circuito en null |
|--------|---------------|----------------------|
| `a - b` | ❌ | ❌ |
| `Integer.compare(a, b)` | ✅ | ❌ |
| `Objects.compare(a, b, c)` | ✅ | ✅ |
| `Comparator.comparing(...)` | ✅ | ❌ |

### Comparator<T> — orden personalizado

`Comparator` permite definir MÚLTIPLES órdenes diferentes para una misma clase.

```java
// Forma clásica (clase separada):
class ComparadorPorNombre implements Comparator<Persona> {
    @Override
    public int compare(Persona a, Persona b) {
        return a.getNombre().compareTo(b.getNombre());
    }
}

// Con lambda (Java 8+):
Comparator<Persona> porEdad = (a, b) -> Integer.compare(a.getEdad(), b.getEdad());
Comparator<Persona> porNombre = (a, b) -> a.getNombre().compareTo(b.getNombre());

// Con method reference y Comparator.comparing:
Comparator<Persona> porEdad2 = Comparator.comparingInt(Persona::getEdad);
Comparator<Persona> porNombre2 = Comparator.comparing(Persona::getNombre);
```

### Comparación encadenada (thenComparing)

```java
Comparator<Persona> comparador = Comparator
    .comparing(Persona::getApellido)
    .thenComparing(Persona::getNombre)
    .thenComparingInt(Persona::getEdad);
```

### Cuándo usar cada uno

| Usá `Comparable` | Usá `Comparator` |
|---|---|
| Hay UN orden natural obvio | Necesitás MÚLTIPLES formas de ordenar |
| La clase es tuya y podés modificarla | No podés modificar la clase (ej: `String`, `Integer`) |
| Querés que `Collections.sort()` funcione sin parámetros extra | Querés orden temporal o específico para un caso de uso |

### Truco de examen

- `Comparable` está en `java.lang` (no hace falta importarlo)
- `Comparator` está en `java.util` (hay que importarlo)
- `a.compareTo(b)` → Comparable
- `c.compare(a, b)` → Comparator

Cuando te pidan ordenar por múltiples criterios en el examen, usá `thenComparing()`.

---

## 1.3 Recursión

### Concepto fundamental

Una función recursiva es una función que **se llama a sí misma**. Toda función recursiva tiene dos partes:

1. **Caso base:** la condición que detiene la recursión (el "salvavidas")
2. **Caso recursivo:** la llamada a sí misma (acercándose al caso base)

```java
public int factorial(int n) {
    // Caso base: 0! = 1
    if (n == 0 || n == 1) return 1;
    // Caso recursivo: n! = n * (n-1)!
    return n * factorial(n - 1);
}
```

### Call stack — el árbol de llamadas

Cada llamada recursiva se apila en el **call stack**. Cuando una función llama a otra, la primera queda "congelada" esperando que la segunda termine.

```
factorial(4)
  │
  └─► 4 * factorial(3)
         │
         └─► 3 * factorial(2)
                │
                └─► 2 * factorial(1)
                       │
                       └─► return 1
                       ◄─┘
                  return 2 * 1 = 2
                ◄─┘
          return 3 * 2 = 6
        ◄─┘
  return 4 * 6 = 24
```

### Tipos de recursión

**Recursión directa:** la función se llama a sí misma (ej: factorial).

**Recursión indirecta:** A llama a B, B llama a A.

**Recursión de cola (tail recursion):** la llamada recursiva es la **última operación** que ejecuta la función. No hay operaciones pendientes después.

```java
// Recursión NORMAL (no tail)
public int factorial(int n) {
    if (n == 0) return 1;
    return n * factorial(n - 1);  // tiene que multiplicar DESPUÉS de la llamada
}

// Tail RECURSION
public int factorialTail(int n, int acum) {
    if (n == 0) return acum;
    return factorialTail(n - 1, n * acum);  // última operación = llamada recursiva
}

// El compilador (y algunos runtimes) pueden optimizar tail recursion eliminando
// el stack frame anterior → evita stack overflow
```

⚠️ **Java NO optimiza tail recursion.** El JVM no hace TCO (Tail Call Optimization). El límite del stack es el mismo para recursión normal que para tail recursion. En lenguajes como Scala o Kotlin sí hay soporte, pero en Java no.

### Ventajas vs Desventajas

| ✅ Ventajas | ❌ Desventajas |
|---|---|
| Código elegante y conciso | Stack overflow si la profundidad es grande |
| Sigue naturalmente la definición matemática | Difícil de debuguear |
| Más fácil de entender (con práctica) | Overhead de llamadas a función |
| Recorridos de árboles MUY naturales | Puede ser ineficiente si no se memoiza |

### Ejemplo clásico: Fibonacci

```java
// Fibonacci recursivo — ¡MUY ineficiente!
public static long fib(int n) {
    if (n <= 1) return n;
    return fib(n - 1) + fib(n - 2);
}
// Complejidad: O(2ⁿ) — cada llamada genera 2, que generan 2 cada una, etc.
// fib(50) ni lo sueñes; no termina nunca

// Fibonacci con memoización — O(n)
public static long fibMemo(int n, long[] memo) {
    if (n <= 1) return n;
    if (memo[n] != 0) return memo[n];
    memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
    return memo[n];
}

// Fibonacci iterativo — el mejor
public static long fibIter(int n) {
    if (n <= 1) return n;
    long a = 0, b = 1;
    for (int i = 2; i <= n; i++) {
        long c = a + b;
        a = b;
        b = c;
    }
    return b;
}
```

### MCD por Euclides

```java
public static int mcd(int a, int b) {
    if (b == 0) return a;
    return mcd(b, a % b);
}
// Elegante, O(log min(a,b)), y es tail recursion
```

### Torres de Hanoi

```java
public static void hanoi(int n, char origen, char destino, char auxiliar) {
    if (n == 1) {
        System.out.println("Mover disco 1 de " + origen + " a " + destino);
    } else {
        hanoi(n - 1, origen, auxiliar, destino);
        System.out.println("Mover disco " + n + " de " + origen + " a " + destino);
        hanoi(n - 1, auxiliar, destino, origen);
    }
}
// Complejidad: O(2ⁿ) — mover n discos requiere 2ⁿ - 1 movimientos
```

### Error común de examen

```java
// ERROR: caso base después de la llamada recursiva
public int factorial(int n) {
    return n * factorial(n - 1);  // ¡NUNCA llega al caso base!
    if (n == 0) return 1;         // ❌ código muerto — nunca se ejecuta
}

// Otro error: olvidar el return en el caso base
public int factorial(int n) {
    if (n == 0) return 1;
    factorial(n - 1) * n;  // ❌ falta return! → compila como void y da error
}
```

### Truco de examen

Para pensar recursivamente: **asumí que el método ya funciona para casos más chicos**. No traces toda la recursión mentalmente.

```java
// Pensá: "si ya sé contar hojas en subárboles chicos,
//        contar hojas en el árbol grande es:"
int contarHojas(Nodo raiz) {
    if (raiz == null) return 0;
    if (raiz.izq == null && raiz.der == null) return 1;
    return contarHojas(raiz.izq) + contarHojas(raiz.der);
}
```

---

## 1.4 Pilas (Stacks)

### TAD Pila — LIFO

Una pila es una estructura lineal donde el **último en entrar es el primero en salir** (Last In, First Out).

```
     │   │
     │ C │ ← top (último en entrar, primero en salir)
     │ B │
     │ A │ ← base (primero en entrar, último en salir)
     └───┘
```

### Operaciones fundamentales

| Operación | Descripción | Complejidad |
|-----------|-------------|-------------|
| `push(x)` | Agrega x al tope | O(1) |
| `pop()` | Elimina y devuelve el tope | O(1) |
| `peek()` | Devuelve el tope sin eliminarlo | O(1) |
| `isEmpty()` | ¿Está vacía? | O(1) |
| `size()` | Cantidad de elementos | O(1) |

### Implementación con arreglo dinámico

```java
public class PilaArreglo<T> {
    private T[] elementos;
    private int tope;
    private static final int CAPACIDAD_INICIAL = 10;
    
    @SuppressWarnings("unchecked")
    public PilaArreglo() {
        elementos = (T[]) new Object[CAPACIDAD_INICIAL];
        tope = -1;  // vacía
    }
    
    public void push(T valor) {
        if (tope == elementos.length - 1) {
            redimensionar(elementos.length * 2);
        }
        elementos[++tope] = valor;
    }
    
    public T pop() {
        if (isEmpty()) throw new EmptyStackException();
        T valor = elementos[tope];
        elementos[tope--] = null;  // evitar memory leak
        return valor;
    }
    
    public T peek() {
        if (isEmpty()) throw new EmptyStackException();
        return elementos[tope];
    }
    
    public boolean isEmpty() { return tope == -1; }
    public int size() { return tope + 1; }
    
    @SuppressWarnings("unchecked")
    private void redimensionar(int nuevaCapacidad) {
        T[] nuevo = (T[]) new Object[nuevaCapacidad];
        System.arraycopy(elementos, 0, nuevo, 0, elementos.length);
        elementos = nuevo;
    }
}
```

### Implementación con lista enlazada

```java
public class PilaLista<T> {
    private static class Nodo<T> {
        T valor;
        Nodo<T> siguiente;
        Nodo(T valor) { this.valor = valor; }
    }
    
    private Nodo<T> cima;
    private int tamano;
    
    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.siguiente = cima;
        cima = nuevo;
        tamano++;
    }
    
    public T pop() {
        if (isEmpty()) throw new EmptyStackException();
        T valor = cima.valor;
        cima = cima.siguiente;
        tamano--;
        return valor;
    }
    
    public T peek() {
        if (isEmpty()) throw new EmptyStackException();
        return cima.valor;
    }
    
    public boolean isEmpty() { return cima == null; }
    public int size() { return tamano; }
}
```

### Aplicaciones de pilas

#### 1. Paréntesis balanceados

```java
public static boolean estanBalanceados(String expr) {
    Deque<Character> pila = new ArrayDeque<>();
    Map<Character, Character> pares = Map.of(
        ')', '(', ']', '[', '}', '{'
    );
    
    for (char c : expr.toCharArray()) {
        if ("({[".contains(String.valueOf(c))) {
            pila.push(c);
        } else if (")}]".contains(String.valueOf(c))) {
            if (pila.isEmpty() || pila.pop() != pares.get(c)) {
                return false;
            }
        }
    }
    return pila.isEmpty();
}
```

#### 2. Notación polaca inversa (postfija)

```
Infija:   (3 + 4) * 5
Postfija: 3 4 + 5 *

Evaluación:
  push(3)
  push(4)
  pop 4, pop 3 → 3+4=7 → push(7)
  push(5)
  pop 5, pop 7 → 7*5=35 → push(35)
  resultado: 35
```

#### 3. Undo/Redo

```java
Deque<Accion> undoStack = new ArrayDeque<>();
Deque<Accion> redoStack = new ArrayDeque<>();

void ejecutar(Accion a) {
    a.ejecutar();
    undoStack.push(a);
    redoStack.clear();  // nueva acción invalida redo
}

void undo() {
    if (!undoStack.isEmpty()) {
        Accion a = undoStack.pop();
        a.deshacer();
        redoStack.push(a);
    }
}

void redo() {
    if (!redoStack.isEmpty()) {
        Accion a = redoStack.pop();
        a.ejecutar();
        undoStack.push(a);
    }
}
```

### Error común de examen

```java
// MAL: memory leak en pop
public T pop() {
    return elementos[tope--];  // el elemento sigue en el arreglo
}

// BIEN:
public T pop() {
    T valor = elementos[tope];
    elementos[tope--] = null;  // GC puede limpiar
    return valor;
}
```

### Truco de examen

En Java moderno, **no uses `Stack<T>`** (está deprecated). Usá `ArrayDeque<T>` como pila:

```java
Deque<Integer> pila = new ArrayDeque<>();
pila.push(1);    // addFirst
pila.pop();      // removeFirst
pila.peek();     // peekFirst
```

`ArrayDeque` es más rápido que `Stack` (que es sincronizado) y más completo.

---

## 1.5 Colas (Queues)

### TAD Cola — FIFO

Una cola es una estructura lineal donde el **primero en entrar es el primero en salir** (First In, First Out).

```
  SALIDA ← [A] [B] [C] ← ENTRADA
            ↑           ↑
          frente     final
```

### Operaciones fundamentales

| Operación | Descripción | Complejidad |
|-----------|-------------|-------------|
| `enqueue(x)` | Agrega x al final | O(1) |
| `dequeue()` | Elimina y devuelve el frente | O(1) |
| `peek()` | Devuelve el frente sin eliminarlo | O(1) |
| `isEmpty()` | ¿Está vacía? | O(1) |
| `size()` | Cantidad de elementos | O(1) |

### Implementación con arreglo circular

El problema de una cola con arreglo simple es que, después de varios dequeue, tenés espacios libres al principio que no podés usar. La solución es un **arreglo circular**.

```java
public class ColaCircular<T> {
    private T[] elementos;
    private int frente, final_, tamano;
    private static final int CAPACIDAD_INICIAL = 10;
    
    @SuppressWarnings("unchecked")
    public ColaCircular() {
        elementos = (T[]) new Object[CAPACIDAD_INICIAL];
        frente = 0;
        final_ = -1;
        tamano = 0;
    }
    
    public void enqueue(T valor) {
        if (tamano == elementos.length) {
            redimensionar(elementos.length * 2);
        }
        final_ = (final_ + 1) % elementos.length;
        elementos[final_] = valor;
        tamano++;
    }
    
    public T dequeue() {
        if (isEmpty()) throw new NoSuchElementException();
        T valor = elementos[frente];
        elementos[frente] = null;
        frente = (frente + 1) % elementos.length;
        tamano--;
        return valor;
    }
    
    public T peek() {
        if (isEmpty()) throw new NoSuchElementException();
        return elementos[frente];
    }
    
    public boolean isEmpty() { return tamano == 0; }
    public int size() { return tamano; }
    
    @SuppressWarnings("unchecked")
    private void redimensionar(int nuevaCapacidad) {
        T[] nuevo = (T[]) new Object[nuevaCapacidad];
        for (int i = 0; i < tamano; i++) {
            nuevo[i] = elementos[(frente + i) % elementos.length];
        }
        elementos = nuevo;
        frente = 0;
        final_ = tamano - 1;
    }
}
```

### Implementación con lista enlazada

```java
public class ColaLista<T> {
    private static class Nodo<T> {
        T valor;
        Nodo<T> siguiente;
        Nodo(T valor) { this.valor = valor; }
    }
    
    private Nodo<T> frente, final_;
    private int tamano;
    
    public void enqueue(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (final_ != null) {
            final_.siguiente = nuevo;
        } else {
            frente = nuevo;  // cola vacía
        }
        final_ = nuevo;
        tamano++;
    }
    
    public T dequeue() {
        if (isEmpty()) throw new NoSuchElementException();
        T valor = frente.valor;
        frente = frente.siguiente;
        if (frente == null) final_ = null;
        tamano--;
        return valor;
    }
    
    public T peek() {
        if (isEmpty()) throw new NoSuchElementException();
        return frente.valor;
    }
    
    public boolean isEmpty() { return frente == null; }
    public int size() { return tamano; }
}
```

### Cola con dos pilas (ejercicio clásico de entrevista)

```java
public class ColaConDosPilas<T> {
    private Deque<T> pilaEntrada = new ArrayDeque<>();
    private Deque<T> pilaSalida = new ArrayDeque<>();
    
    public void enqueue(T valor) {
        pilaEntrada.push(valor);
    }
    
    public T dequeue() {
        if (pilaSalida.isEmpty()) {
            while (!pilaEntrada.isEmpty()) {
                pilaSalida.push(pilaEntrada.pop());
            }
        }
        if (pilaSalida.isEmpty()) throw new NoSuchElementException();
        return pilaSalida.pop();
    }
}
```

Complejidad: `enqueue` es O(1), `dequeue` es O(1) amortizado (cada elemento se mueve de una pila a la otra exactamente una vez).

### Aplicaciones

| Aplicación | Descripción |
|---|---|
| **BFS en grafos** | Cola para recorrer por niveles |
| **Buffers** | Cola de impresión, buffer de teclado |
| **Scheduling** | Round-robin, colas de procesos |
| **Cache LRU** | Con cola + hash map |

### Error común de examen

Confundir `add()` vs `offer()` y `remove()` vs `poll()`:

| Método | Cola llena/vacía |
|--------|------------------|
| `add(e)` | Lanza `IllegalStateException` |
| `offer(e)` | Devuelve `false` |
| `remove()` | Lanza `NoSuchElementException` |
| `poll()` | Devuelve `null` |
| `element()` | Lanza `NoSuchElementException` |
| `peek()` | Devuelve `null` |

Para estructuras de datos propias, usá el comportamiento que tenga sentido; pero si estás usando `Queue<T>` de Java, conocé la diferencia.

### Truco de examen

```java
// En Java, Queue es una interfaz. Las implementaciones comunes:
Queue<Integer> cola = new LinkedList<>();         // cola con lista enlazada
Queue<Integer> cola2 = new ArrayDeque<>();         // cola con arreglo
Deque<Integer> deque = new ArrayDeque<>();         // cola + pila en uno

// Deque se puede usar como cola TAMBIÉN:
deque.addLast(1);    // enqueue
deque.removeFirst(); // dequeue
deque.peekFirst();   // peek
```

---

## 1.6 Árboles Binarios

### Terminología

```
                    ┌──────┐
                    │  10  │ ← raíz
                    └──┬───┘
                   /    \
               ┌──┴──┐ ┌┴──┐
               │  5  │ │ 20│
               └──┬──┘ └───┘
              /    \
          ┌─┴─┐  ┌─┴─┐
          │ 3 │  │ 7 │ ← hojas (nodos sin hijos)
          └───┘  └───┘
```

| Término | Definición | Ejemplo |
|---------|-----------|---------|
| **Raíz** | Nodo superior del árbol | 10 |
| **Hoja** | Nodo sin hijos | 3, 7, 20 |
| **Nodo interno** | Nodo con al menos un hijo | 5 |
| **Padre** | Nodo que tiene hijos conectados | 10 es padre de 5 y 20 |
| **Hijo** | Nodo descendiente directo | 5 y 20 son hijos de 10 |
| **Hermano** | Nodos con el mismo padre | 5 y 20 son hermanos |
| **Altura** | Distancia máxima de un nodo a una hoja (la de la raíz = altura del árbol) | Altura(árbol) = 2 |
| **Profundidad** | Distancia desde la raíz hasta el nodo | Profundidad(7) = 2 |
| **Nivel** | Conjunto de nodos con la misma profundidad | Nivel 0: {10}, Nivel 1: {5, 20}, Nivel 2: {3, 7} |

**Dato de examen:** altura y profundidad suelen definirse con 0-based o 1-based según el autor. En esta guía usamos:
- Altura de un nodo = máximo número de aristas hasta una hoja (hoja tiene altura 0)
- Profundidad = número de aristas desde la raíz (raíz tiene profundidad 0)

### Tipos de árboles binarios

| Nombre | Definición | Imagen |
|--------|-----------|--------|
| **Completo** (complete) | Todos los niveles están llenos excepto quizás el último, que se llena de izquierda a derecha | ![complete] |
| **Lleno** (full / strict) | Cada nodo tiene 0 o 2 hijos (nunca 1) | ![full] |
| **Perfecto** (perfect) | Todos los niveles están completamente llenos | ![perfect] |

```
COMPLETO (complete):                     LLENO (full):
       ┌─────┐                              ┌─────┐
       │  1  │                              │  1  │
       └──┬──┘                              └──┬──┘
      /      \                              /      \
  ┌──┴──┐  ┌──┴──┐                      ┌──┴──┐  ┌──┴──┐
  │  2  │  │  3  │                      │  2  │  │  3  │
  └──┬──┘  └─────┘                      └──┬──┘  └──┬──┘
    /   \                                  /   \    /   \
 ┌─┴─┐ ┌─┴─┐                           ┌─┴─┐ ┌─┴─┐ ┌─┴─┐ ┌─┴─┐
 │ 4 │ │ 5 │                           │ 4 │ │ 5 │ │ 6 │ │ 7 │
 └───┘ └───┘                           └───┘ └───┘ └───┘ └───┘

PERFECTO:
       ┌─────┐
       │  1  │
       └──┬──┘
      /      \
  ┌──┴──┐  ┌──┴──┐
  │  2  │  │  3  │
  └──┬──┘  └──┬──┘
    /   \    /   \
 ┌─┴─┐ ┌─┴─┐ ┌─┴─┐ ┌─┴─┐
 │ 4 │ │ 5 │ │ 6 │ │ 7 │
 └───┘ └───┘ └───┘ └───┘
```

### ⚠️ Error GRAVE de examen: NO CONFUNDIR estos tres

Los estudiantes suelen confundir "completo" con "lleno" o "perfecto". Memorizá:

```
Completo  = todos los niveles llenos excepto quizás el último (izq → der)
Lleno     = cada nodo tiene 0 o 2 hijos
Perfecto  = todos los niveles completamente llenos (es completo + lleno)
```

Un árbol **perfecto** siempre es **completo** y **lleno**. Pero un árbol **completo** no necesariamente es **lleno**.

### Nodo de un árbol binario

```java
public class Nodo<T> {
    T valor;
    Nodo<T> izquierdo;
    Nodo<T> derecho;
    
    public Nodo(T valor) {
        this.valor = valor;
    }
}
```

### Recorridos

#### Inorder (izquierdo → raíz → derecho)

```
Recorrido inorder del ejemplo anterior: 3, 5, 7, 10, 20
```

```java
public void inOrder(Nodo<T> nodo) {
    if (nodo == null) return;
    inOrder(nodo.izquierdo);
    System.out.print(nodo.valor + " ");
    inOrder(nodo.derecho);
}
```

#### Preorder (raíz → izquierdo → derecho)

```
Recorrido preorder: 10, 5, 3, 7, 20
```

```java
public void preOrder(Nodo<T> nodo) {
    if (nodo == null) return;
    System.out.print(nodo.valor + " ");
    preOrder(nodo.izquierdo);
    preOrder(nodo.derecho);
}
```

#### Postorder (izquierdo → derecho → raíz)

```
Recorrido postorder: 3, 7, 5, 20, 10
```

```java
public void postOrder(Nodo<T> nodo) {
    if (nodo == null) return;
    postOrder(nodo.izquierdo);
    postOrder(nodo.derecho);
    System.out.print(nodo.valor + " ");
}
```

#### BFS (por niveles)

```
Recorrido BFS: 10, 5, 20, 3, 7
```

```java
public void bfs(Nodo<T> raiz) {
    if (raiz == null) return;
    Queue<Nodo<T>> cola = new LinkedList<>();
    cola.offer(raiz);
    
    while (!cola.isEmpty()) {
        Nodo<T> actual = cola.poll();
        System.out.print(actual.valor + " ");
        if (actual.izquierdo != null) cola.offer(actual.izquierdo);
        if (actual.derecho != null) cola.offer(actual.derecho);
    }
}
```

### Árbol Binario de Búsqueda (BST)

Propiedad fundamental: para cada nodo, todos los valores del subárbol **izquierdo** son **menores** y todos los del subárbol **derecho** son **mayores**.

#### Insertar

```java
public Nodo<Integer> insertar(Nodo<Integer> raiz, int valor) {
    if (raiz == null) return new Nodo<>(valor);
    
    if (valor < raiz.valor) {
        raiz.izquierdo = insertar(raiz.izquierdo, valor);
    } else if (valor > raiz.valor) {
        raiz.derecho = insertar(raiz.derecho, valor);
    }
    // si es igual, no hacemos nada (o manejamos duplicados según la consigna)
    return raiz;
}
```

#### Buscar

```java
public boolean buscar(Nodo<Integer> raiz, int valor) {
    if (raiz == null) return false;
    if (valor == raiz.valor) return true;
    return valor < raiz.valor
        ? buscar(raiz.izquierdo, valor)
        : buscar(raiz.derecho, valor);
}
```

#### Eliminar (3 casos)

```java
public Nodo<Integer> eliminar(Nodo<Integer> raiz, int valor) {
    if (raiz == null) return null;
    
    if (valor < raiz.valor) {
        raiz.izquierdo = eliminar(raiz.izquierdo, valor);
    } else if (valor > raiz.valor) {
        raiz.derecho = eliminar(raiz.derecho, valor);
    } else {
        // Caso 1: hoja
        if (raiz.izquierdo == null && raiz.derecho == null) return null;
        
        // Caso 2: un hijo
        if (raiz.izquierdo == null) return raiz.derecho;
        if (raiz.derecho == null) return raiz.izquierdo;
        
        // Caso 3: dos hijos — reemplazar con el mínimo del subárbol derecho
        raiz.valor = minValor(raiz.derecho);
        raiz.derecho = eliminar(raiz.derecho, raiz.valor);
    }
    return raiz;
}

private int minValor(Nodo<Integer> raiz) {
    int min = raiz.valor;
    while (raiz.izquierdo != null) {
        min = raiz.izquierdo.valor;
        raiz = raiz.izquierdo;
    }
    return min;
}
```

### Error común de examen

```java
// MAL: comparar con == en lugar de compareTo en BST genérico
public <T> void insertar(Nodo<T> raiz, T valor) {
    if (valor < raiz.valor) // ❌ NO compila con genéricos
}

// BIEN: usar Comparable
public <T extends Comparable<T>> void insertar(Nodo<T> raiz, T valor) {
    if (valor.compareTo(raiz.valor) < 0) { ... }
}
```

### Truco de examen

Para el examen, recordá estas propiedades:

- **Inorder de un BST** = elementos ordenados de menor a mayor
- **Preorder de un BST** se usa para serializar
- **Postorder** se usa para borrar/liberar (primero hijos, después el nodo)
- **Altura de un BST** en el peor caso (insertar ordenados) = O(n) → parece una lista enlazada

---

## 1.7 Notación Big-O

### ¿Qué es Big-O?

Describe el **límite superior** del tiempo de ejecución de un algoritmo en función del tamaño de entrada. Nos importa el **comportamiento asintótico**: qué pasa cuando `n` se hace MUY grande.

### Las complejidades más comunes

| Notación | Nombre | Ejemplo | Lo reconocés porque... |
|----------|--------|---------|----------------------|
| O(1) | Constante | Acceder a un índice de arreglo | No depende de `n` en absoluto |
| O(log n) | Logarítmica | Búsqueda binaria, heap | Cada paso descarta una fracción |
| O(n) | Lineal | Recorrer un arreglo | Un solo bucle hasta `n` |
| O(n log n) | Cuasi-lineal | Merge Sort, Heap Sort | Divide y vencerás |
| O(n²) | Cuadrática | Bubble Sort, Selection Sort | Dos bucles anidados |
| O(n³) | Cúbica | Multiplicación de matrices naïve | Tres bucles anidados |
| O(2ⁿ) | Exponencial | Fibonacci recursivo | Cada paso duplica el trabajo |
| O(n!) | Factorial | TSP fuerza bruta | Todas las permutaciones |

### Crecimiento visual

```
n      | O(1)  | O(log n) | O(n) | O(n log n) | O(n²)   | O(2ⁿ)      | O(n!)
-------+-------+----------+------+------------+---------+------------+--------
10     | 1     | 3        | 10   | 33         | 100     | 1.024      | 3.6M
100    | 1     | 7        | 100  | 664        | 10.000  | 1.3e30     | 9.3e157
1.000  | 1     | 10       | 1K   | 9.966      | 1.000K  | olvidalo   | olvidalo
10.000 | 1     | 13       | 10K  | 132.877    | 100M    | olvidalo   | olvidalo
```

### Análisis de bucles

#### Bucle simple

```java
for (int i = 0; i < n; i++) {      // n iteraciones
    System.out.println(i);          // O(1) cada una
}
// Complejidad: O(n)
```

#### Bucle anidado

```java
for (int i = 0; i < n; i++) {          // n
    for (int j = 0; j < n; j++) {      // n
        System.out.println(i + j);     // O(1)
    }
}
// Complejidad: n * n = O(n²)
```

#### Bucle que se reduce a la mitad

```java
for (int i = n; i > 0; i /= 2) {   // log₂(n) iteraciones
    System.out.println(i);          // O(1)
}
// Complejidad: O(log n)
```

#### Bucle anidado con variable dependiente

```java
for (int i = 0; i < n; i++) {          // n
    for (int j = 0; j < i; j++) {      // i (0 + 1 + 2 + ... + n-1)
        System.out.println(i + j);     // O(1)
    }
}
// Complejidad: 0 + 1 + 2 + ... + (n-1) = n(n-1)/2 = O(n²)
```

### Regla de la suma

```java
public void metodo(int[] arr) {
    for (int i = 0; i < arr.length; i++) { ... }  // O(n)
    for (int i = 0; i < arr.length; i++) {         // O(n)
        for (int j = 0; j < arr.length; j++) { ... }
    }
}
// Complejidad: O(n) + O(n²) = O(n²)  ← la dominante
```

**La regla:** si tenés dos partes secuenciales, la complejidad total es la de la parte **más lenta**.

### Regla del producto

```java
for (int i = 0; i < n; i++) {       // n
    metodoQueEsO(n);                // n cada vez
}
// Complejidad: n * O(n) = O(n²)
```

**La regla:** si tenés un bucle que llama a un método O(f(n)), la complejidad total es O(n × f(n)).

### Análisis de recursión

#### Método Maestro

Para recurrencias de la forma:
```
T(n) = a·T(n/b) + f(n)
```
donde:
- `a` = número de subproblemas
- `b` = factor de reducción
- `f(n)` = costo de dividir y combinar

**Caso 1:** Si `f(n) = O(n^(log_b(a) - ε))` → `T(n) = Θ(n^(log_b(a)))`
**Caso 2:** Si `f(n) = Θ(n^(log_b(a) · log^k n))` → `T(n) = Θ(n^(log_b(a)) · log^(k+1) n)`
**Caso 3:** Si `f(n) = Ω(n^(log_b(a) + ε))` → `T(n) = Θ(f(n))`

Ejemplos:
- Merge Sort: `T(n) = 2·T(n/2) + O(n)` → a=2, b=2, f(n)=O(n), log_b(a)=1 → Caso 2 → O(n log n)
- Búsqueda binaria: `T(n) = T(n/2) + O(1)` → a=1, b=2, f(n)=O(1), log_b(a)=0 → Caso 2 → O(log n)
- Fibonacci: `T(n) = T(n-1) + T(n-2) + O(1)` → NO aplica método maestro → O(2ⁿ)

#### Árbol de recursión

Para Fibonacci recursivo sin memoización:

```
                    fib(4)
                  /        \
             fib(3)         fib(2)
            /      \        /     \
        fib(2)    fib(1)  fib(1)  fib(0)
        /     \
    fib(1)  fib(0)

Cada nivel duplica el número de llamadas → O(2ⁿ)
```

### Complejidad temporal vs espacial

| Tipo | Mide | Ejemplo |
|------|------|---------|
| **Temporal** | Tiempo de ejecución | O(n²) significa que el tiempo crece al cuadrado de n |
| **Espacial** | Memoria usada | O(n) significa que la memoria es proporcional a n |

**Ejemplo:** Merge Sort tiene O(n log n) temporal y O(n) espacial (necesita arreglo auxiliar).

### Peor caso, mejor caso, caso promedio

| Algoritmo | Mejor caso | Caso promedio | Peor caso |
|-----------|-----------|--------------|-----------|
| Búsqueda lineal | O(1) — el elemento está al inicio | O(n) | O(n) — no está o está al final |
| Búsqueda binaria | O(1) — el elemento está en el medio | O(log n) | O(log n) |
| Quick Sort | O(n log n) | O(n log n) | O(n²) — pivote siempre es min/max |
| Insertar en BST | O(1) — raíz es el lugar | O(log n) | O(n) — datos ordenados |

### Análisis paso a paso

```java
public static void ejemplo(int[] arr) {
    int n = arr.length;
    int suma = 0;                         // O(1)
    
    for (int i = 0; i < n; i++) {         // n veces
        suma += arr[i];                   // O(1)
    }
    // Hasta acá: O(1) + O(n) = O(n)
    
    for (int i = 0; i < n; i++) {         // n veces
        for (int j = i + 1; j < n; j++) { // (n-1) + (n-2) + ... + 1 = n(n-1)/2 veces
            if (arr[i] > arr[j]) {        // O(1)
                int temp = arr[i];        // O(1)
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }
    // Hasta acá: O(n²)
    
    // Total: O(n) + O(n²) = O(n²)
}
```

### Ejercicio integrador de Big-O

Analizá estos fragmentos y determiná su complejidad (las soluciones están al final del checklist):

```java
// Fragmento 1
for (int i = 0; i < n; i++)
    for (int j = 0; j < n; j *= 2)
        System.out.println(i + j);

// Fragmento 2
for (int i = n; i > 0; i--)
    for (int j = 0; j < i; j++)
        System.out.println(i + j);

// Fragmento 3
for (int i = 0; i < n; i++)
    for (int j = 0; j < n; j++)
        for (int k = 0; k < n; k *= 2)
            System.out.println(i + j + k);

// Fragmento 4
int i = n;
while (i > 0) {
    System.out.println(i);
    i /= 2;
}

// Fragmento 5
for (int i = 0; i < n; i++)
    for (int j = i; j < n; j++)
        for (int k = 0; k < 100; k++)
            System.out.println(i + j + k);

// Fragmento 6
public int fibonacci(int n) {
    if (n <= 1) return n;
    return fibonacci(n - 1) + fibonacci(n - 2);
}

// Fragmento 7
public int buscar(int[] arr, int x) {
    for (int i = 0; i < arr.length; i++)
        if (arr[i] == x) return i;
    return -1;
}

// Fragmento 8
for (int i = 1; i < n; i *= 2)
    for (int j = 0; j < i; j++)
        System.out.println(i + j);

// Fragmento 9
int r = 0;
for (int i = 0; i < n; i++)
    for (int j = i; j < i * i && j < n; j++)
        for (int k = 0; k < n; k++)
            r++;

// Fragmento 10
public void metodo(int[] a, int[] b) {
    for (int i = 0; i < a.length; i++) {
        a[i] += b[i];  // O(1)
    }
    Arrays.sort(a);  // O(n log n)
}
```

---

## 1.8 Autoevaluación

### Checklist de prerrequisitos

Marcá con honestidad:

**Genéricos:**
- [ ] Puedo explicar qué son los genéricos y por qué existen
- [ ] Puedo escribir una clase genérica con `<T>`
- [ ] Puedo escribir un método genérico
- [ ] Entiendo la diferencia entre `<T>`, `<?>`, `<? extends T>`, `<? super T>`
- [ ] Sé qué es type erasure y sus consecuencias (no `new T()`, no `new T[]`)
- [ ] Sé aplicar PECS (Producer Extends, Consumer Super)

**Comparable vs Comparator:**
- [ ] Puedo implementar `Comparable<T>` en mis clases
- [ ] Puedo crear `Comparator<T>` con lambdas y method references
- [ ] Puedo encadenar comparaciones con `thenComparing()`
- [ ] Sé por qué NO usar `a - b` y usar `Integer.compare()` en su lugar
- [ ] Sé cuándo usar Comparable vs Comparator

**Recursión:**
- [ ] Puedo identificar caso base y caso recursivo
- [ ] Puedo dibujar el call stack de una función recursiva
- [ ] Sé qué es tail recursion
- [ ] Puedo implementar factorial, Fibonacci (con y sin memo), MCD y Hanoi
- [ ] Entiendo las ventajas (código elegante) y desventajas (stack overflow) de la recursión

**Pilas:**
- [ ] Puedo explicar el comportamiento LIFO
- [ ] Puedo implementar una pila con arreglo dinámico
- [ ] Puedo implementar una pila con lista enlazada
- [ ] Puedo resolver paréntesis balanceados
- [ ] Puedo evaluar una expresión en notación postfija
- [ ] Entiendo por qué `ArrayDeque` es mejor que `Stack`

**Colas:**
- [ ] Puedo explicar el comportamiento FIFO
- [ ] Puedo implementar una cola con arreglo circular
- [ ] Puedo implementar una cola con lista enlazada
- [ ] Puedo implementar una cola con dos pilas
- [ ] Entiendo la diferencia entre `add/offer`, `remove/poll`, `element/peek`

**Árboles Binarios:**
- [ ] Puedo explicar los términos: raíz, hoja, altura, profundidad, nivel
- [ ] Distingo entre árbol completo, lleno y perfecto
- [ ] Puedo implementar los 4 recorridos (in, pre, post, BFS)
- [ ] Puedo implementar un BST con insertar, buscar, eliminar
- [ ] Sé que el inorder de un BST da elementos ordenados

**Big-O:**
- [ ] Puedo ordenar complejidades: O(1) < O(log n) < O(n) < O(n log n) < O(n²) < O(2ⁿ) < O(n!)
- [ ] Puedo analizar bucles simples y anidados
- [ ] Puedo analizar recursión con el método maestro o árbol de recursión
- [ ] Distingo entre complejidad temporal y espacial
- [ ] Puedo analizar 10 fragmentos de código y determinar su Big-O

### Preguntas de autoevaluación

1. **¿Qué imprime este código?**
   ```java
   Caja<String> c = new Caja<>();
   c.guardar("hola");
   String s = c.obtener();
   System.out.println(s);
   ```

2. **¿Cuál es la diferencia entre `List<? extends Number>` y `List<? super Integer>`?**

3. **¿Por qué `a - b` está mal para comparar enteros en `compareTo`?**

4. **¿Cuántas llamadas hace `fibonacci(5)` sin memoización?** (Fibonacci recursivo)

5. **¿Qué complejidad tiene la búsqueda binaria?**

6. **¿Cuál es la principal ventaja de una cola circular sobre una cola con arreglo lineal?**

7. **¿Qué recorrido de un BST devuelve los elementos ordenados?**

8. **¿Qué es type erasure y cómo afecta a `new T[]`?**

9. **¿Qué complejidad tiene el peor caso de Quick Sort y por qué ocurre?**

10. **¿Cómo implementarías una cola usando solo dos pilas?**

11. **¿Qué es tail recursion y por qué Java no la optimiza?**

12. **¿Cuál es la diferencia entre un árbol binario completo y uno perfecto?**

### Soluciones al ejercicio integrador de Big-O

| Fragmento | Complejidad | Explicación |
|-----------|-------------|-------------|
| 1 | O(n log n) | Bucle externo n, interno va *2 → log n |
| 2 | O(n²) | Sumatoria de 1 a n = n(n+1)/2 |
| 3 | O(n² log n) | Externo n, medio n, interno log n |
| 4 | O(log n) | Se divide por 2 cada vez |
| 5 | O(n²) | n × n/2 promedio × 100 constante = O(n²) |
| 6 | O(2ⁿ) | Cada llamada genera 2 llamadas |
| 7 | O(n) | Peor caso: recorre todo el arreglo |
| 8 | O(n) | i = 1, 2, 4, 8... suma de potencias < 2n |
| 9 | O(n²) | El triple bucle se corta por j < n |
| 10 | O(n log n) | Bucle O(n) + sort O(n log n) = O(n log n) |

---

Con esto cerrás la Sesión 00. Si marcaste todos los checklists con honestidad, estás listo para pasar a la **Sesión 01 — Heaps**. Si algo te quedó dudando, **volvé atrás y practicá**. No hay vergüenza en repasar bases; la vergüenza es llegar a Heaps sin entender Pilas.
