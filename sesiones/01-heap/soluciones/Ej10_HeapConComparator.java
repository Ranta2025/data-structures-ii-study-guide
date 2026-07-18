/**
 * Ej10: Heap genérico con Comparator personalizado (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Heap que acepta TANTO objetos Comparable como Comparator externo.
 * Si se pasa un Comparator, se usa ese. Si no, se usa el orden natural.
 *
 * Esto es exactamente lo que hace java.util.PriorityQueue internamente.
 *
 * Estrategia:
 *   - Si comparador != null, usamos comparador.compare(a, b)
 *   - Si no, asumimos que T es Comparable y usamos ((Comparable<T>) a).compareTo(b)
 *
 * El método privado comparar() abstrae la lógica de comparación.
 */
import java.util.Comparator;

public class Ej10_HeapConComparator<T> {

    private T[] datos;
    private int tam;
    private Comparator<T> comparador;

    // ─── Constructores ───────────────────────────────────────────────────

    @SuppressWarnings("unchecked")
    public Ej10_HeapConComparator() {
        this(10, null);
    }

    @SuppressWarnings("unchecked")
    public Ej10_HeapConComparator(Comparator<T> cmp) {
        this(10, cmp);
    }

    @SuppressWarnings("unchecked")
    public Ej10_HeapConComparator(int capacidad) {
        this(capacidad, null);
    }

    @SuppressWarnings("unchecked")
    public Ej10_HeapConComparator(int capacidad, Comparator<T> cmp) {
        datos = (T[]) new Object[capacidad];
        this.comparador = cmp;
        tam = 0;
    }

    // ─── Métodos públicos ────────────────────────────────────────────────

    public void insert(T valor) {
        if (valor == null) {
            throw new NullPointerException("No se permiten nulls en el heap");
        }
        if (tam == datos.length) {
            throw new IllegalStateException("Heap lleno");
        }
        datos[tam] = valor;
        siftUp(tam);
        tam++;
    }

    public T extractMin() {
        if (tam == 0) {
            throw new IllegalStateException("Heap vacío");
        }
        T min = datos[0];
        tam--;
        datos[0] = datos[tam];
        datos[tam] = null;
        siftDown(0);
        return min;
    }

    public T peek() {
        if (tam == 0) return null;
        return datos[0];
    }

    public boolean isEmpty() {
        return tam == 0;
    }

    public int size() {
        return tam;
    }

    // ─── Métodos privados ────────────────────────────────────────────────

    @SuppressWarnings("unchecked")
    private int comparar(T a, T b) {
        if (comparador != null) {
            return comparador.compare(a, b);
        }
        return ((Comparable<T>) a).compareTo(b);
    }

    private void siftUp(int i) {
        while (i > 0 && comparar(datos[i], datos[(i - 1) / 2]) < 0) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    private void siftDown(int i) {
        while (true) {
            int menor = i;
            int izq = 2 * i + 1;
            int der = 2 * i + 2;

            if (izq < tam && comparar(datos[izq], datos[menor]) < 0) menor = izq;
            if (der < tam && comparar(datos[der], datos[menor]) < 0) menor = der;

            if (menor == i) break;

            swap(i, menor);
            i = menor;
        }
    }

    private void swap(int i, int j) {
        T tmp = datos[i];
        datos[i] = datos[j];
        datos[j] = tmp;
    }

    // ─── Pruebas ─────────────────────────────────────────────────────────

    public static void main(String[] args) {
        // Prueba 1: orden natural (Integer)
        Ej10_HeapConComparator<Integer> minHeap = new Ej10_HeapConComparator<>();
        minHeap.insert(5);
        minHeap.insert(1);
        minHeap.insert(3);
        minHeap.insert(8);
        minHeap.insert(0);
        assert minHeap.extractMin() == 0;
        assert minHeap.extractMin() == 1;
        assert minHeap.extractMin() == 3;
        assert minHeap.extractMin() == 5;
        assert minHeap.extractMin() == 8;

        // Prueba 2: con Comparator inverso (se comporta como MaxHeap)
        Ej10_HeapConComparator<Integer> maxHeap = new Ej10_HeapConComparator<>(
            (a, b) -> b - a
        );
        maxHeap.insert(5);
        maxHeap.insert(1);
        maxHeap.insert(3);
        assert maxHeap.extractMin() == 5; // con el comparator inverso, el "min" es 5
        assert maxHeap.extractMin() == 3;
        assert maxHeap.extractMin() == 1;

        // Prueba 3: con String (orden natural alfabético)
        Ej10_HeapConComparator<String> strHeap = new Ej10_HeapConComparator<>();
        strHeap.insert("perro");
        strHeap.insert("gato");
        strHeap.insert("abeja");
        assert strHeap.extractMin().equals("abeja");
        assert strHeap.extractMin().equals("gato");
        assert strHeap.extractMin().equals("perro");

        // Prueba 4: String con Comparator por longitud
        Ej10_HeapConComparator<String> strLenHeap = new Ej10_HeapConComparator<>(
            (a, b) -> a.length() - b.length()
        );
        strLenHeap.insert("elefante");
        strHeap.insert("sol");
        strHeap.insert("mariposa");
        strLenHeap.insert("sol");
        strLenHeap.insert("mariposa");
        strLenHeap.insert("elefante");
        // El más corto es "sol" (3 letras)
        assert strLenHeap.extractMin().equals("sol");
        assert strLenHeap.extractMin().equals("elefante");
        assert strLenHeap.extractMin().equals("mariposa");

        // Prueba 5: sin Comparable (usando solo Comparator)
        // Usamos Object (que no implementa Comparable) con Comparator
        Ej10_HeapConComparator<Object> objHeap = new Ej10_HeapConComparator<>(
            (a, b) -> a.hashCode() - b.hashCode()
        );
        objHeap.insert("test");
        objHeap.insert(42);
        assert objHeap.extractMin() != null;

        // Prueba 6: heap vacío
        Ej10_HeapConComparator<Integer> vacio = new Ej10_HeapConComparator<>();
        assert vacio.peek() == null;
        assert vacio.isEmpty();

        System.out.println("Ej10: Heap con Comparator SOLUCIÓN OK");
    }
}
