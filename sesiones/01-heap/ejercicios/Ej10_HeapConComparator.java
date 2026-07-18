/**
 * Ej10: Heap genérico con Comparator personalizado (⭐⭐⭐⭐)
 *
 * Implementá un heap genérico que acepte TANTO objetos Comparable
 * como un Comparator externo. Es decir, si el usuario pasa un Comparator,
 * usá ese. Si no, usá el orden natural de Comparable.
 *
 * Esto es exactamente lo que hace java.util.PriorityQueue internamente
 * y es un ejercicio clásico de examen.
 *
 * Firmas de los constructores:
 *   public HeapConComparator()                          // orden natural
 *   public HeapConComparator(Comparator<T> cmp)         // con Comparator
 *   public HeapConComparator(int capacidad)             // orden natural + capacidad
 *   public HeapConComparator(int capacidad, Comparator<T> cmp) // ambos
 *
 * Para la comparación, usá un método auxiliar:
 *   private int comparar(T a, T b) que use cmp si existe, o a.compareTo(b) si no.
 *
 * CASOS BORDE:
 *   - Insertar null (rechazar)
 *   - Comparator que devuelve 0 para elementos distintos (inconsistente)
 *   - Comparables que no implementan Comparable (Error en compilación)
 *   - Comparator que ordena al revés (para max-heap)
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
        // TODO: inicializar datos como (T[]) new Object[capacidad]
        // (o new Comparable[capacidad] si preferís)
    }

    // ─── Métodos públicos ────────────────────────────────────────────────

    public void insert(T valor) {
        // TODO: validar null, insertar y sift-up
    }

    public T extractMin() {
        // TODO: extraer mínimo (raíz), sift-down
        return null;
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
        // TODO: si comparador != null, usarlo
        // Sino, castear a Comparable y comparar
        return 0;
    }

    private void siftUp(int i) {
        // TODO: usando comparar() en vez de < o compareTo directo
    }

    private void siftDown(int i) {
        // TODO: usando comparar()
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
        assert minHeap.extractMin() == 1 : "Min natural";
        assert minHeap.extractMin() == 3 : "Min natural";
        assert minHeap.extractMin() == 5 : "Min natural";

        // Prueba 2: con Comparator inverso (equivale a MaxHeap)
        Ej10_HeapConComparator<Integer> maxHeap = new Ej10_HeapConComparator<>(
            (a, b) -> b - a
        );
        maxHeap.insert(5);
        maxHeap.insert(1);
        maxHeap.insert(3);
        // Con Comparator inverso, extractMin devuelve el MÁS grande
        assert maxHeap.extractMin() == 5 : "Max con comparator";
        assert maxHeap.extractMin() == 3 : "Max con comparator";
        assert maxHeap.extractMin() == 1 : "Max con comparator";

        // Prueba 3: con String (orden natural alfabético)
        Ej10_HeapConComparator<String> strHeap = new Ej10_HeapConComparator<>();
        strHeap.insert("delta");
        strHeap.insert("alfa");
        strHeap.insert("beta");
        assert strHeap.extractMin().equals("alfa") : "String min";

        System.out.println("Ej10: Heap con Comparator OK");
    }
}
