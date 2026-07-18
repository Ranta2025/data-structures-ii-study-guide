/**
 * Ej02: Heap genérico <T extends Comparable<T>> (⭐⭐)
 *
 * Convertí el MinHeap del ejercicio anterior a una versión genérica
 * que funcione con cualquier tipo que implemente Comparable.
 *
 * El método extractMin() debe devolver T en vez de int.
 *
 * CASOS BORDE:
 *   - Insertar null (lanzar NullPointerException)
 *   - Comparación usando compareTo en vez de <
 *   - El arreglo debe ser T[] (cast con (T[]) new Comparable[capacidad])
 */
public class Ej02_HeapGenerico<T extends Comparable<T>> {

    private T[] datos;
    private int tam;

    @SuppressWarnings("unchecked")
    public Ej02_HeapGenerico(int capacidad) {
        // TODO: inicializar datos como (T[]) new Comparable[capacidad]
    }

    public void insert(T valor) {
        // TODO: validar null, insertar al final, sift-up
    }

    public T extractMin() {
        // TODO: genérico, devolver T
        return null;
    }

    public T peek() {
        // TODO: devolver raíz
        return null;
    }

    public boolean isEmpty() {
        return tam == 0;
    }

    public int size() {
        return tam;
    }

    private void siftUp(int i) {
        // TODO: usar compareTo en vez de <
    }

    private void siftDown(int i) {
        // TODO: genérico con compareTo
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // TODO: probar con Integer, String, etc.
        System.out.println("Ej02: Heap genérico");
    }
}
