/**
 * Ej01: MinHeap desde cero (⭐) — SOLUCIÓN
 *
 * Implementación completa de un MinHeap usando arreglo.
 * Cada nodo cumple: padre <= hijos.
 *
 * Operaciones:
 *   - insert: O(log n)
 *   - extractMin: O(log n)
 *   - peek: O(1)
 *   - isEmpty, size: O(1)
 */
public class Ej01_MinHeap {

    private int[] datos;
    private int tam;

    public Ej01_MinHeap(int capacidad) {
        datos = new int[capacidad];
        tam = 0;
    }

    public void insert(int valor) {
        if (tam == datos.length) {
            throw new IllegalStateException("Heap lleno");
        }
        datos[tam] = valor;
        siftUp(tam);
        tam++;
    }

    public int extractMin() {
        if (tam == 0) {
            throw new IllegalStateException("Heap vacío");
        }
        int min = datos[0];
        tam--;
        datos[0] = datos[tam];
        siftDown(0);
        return min;
    }

    public int peek() {
        if (tam == 0) {
            throw new IllegalStateException("Heap vacío");
        }
        return datos[0];
    }

    public boolean isEmpty() {
        return tam == 0;
    }

    public int size() {
        return tam;
    }

    private void siftUp(int i) {
        while (i > 0 && datos[i] < datos[(i - 1) / 2]) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    private void siftDown(int i) {
        while (true) {
            int menor = i;
            int izq = 2 * i + 1;
            int der = 2 * i + 2;

            if (izq < tam && datos[izq] < datos[menor]) menor = izq;
            if (der < tam && datos[der] < datos[menor]) menor = der;

            if (menor == i) break;

            swap(i, menor);
            i = menor;
        }
    }

    private void swap(int i, int j) {
        int tmp = datos[i];
        datos[i] = datos[j];
        datos[j] = tmp;
    }

    // ─── Pruebas ─────────────────────────────────────────────────────────

    public static void main(String[] args) {
        // Caso normal
        Ej01_MinHeap heap = new Ej01_MinHeap(10);
        assert heap.isEmpty();
        assert heap.size() == 0;

        heap.insert(5);
        heap.insert(3);
        heap.insert(8);
        heap.insert(1);
        heap.insert(4);

        assert !heap.isEmpty();
        assert heap.size() == 5;
        assert heap.peek() == 1;

        assert heap.extractMin() == 1;
        assert heap.extractMin() == 3;
        assert heap.extractMin() == 4;
        assert heap.extractMin() == 5;
        assert heap.extractMin() == 8;
        assert heap.isEmpty();

        // Caso borde: heap con un solo elemento
        Ej01_MinHeap h2 = new Ej01_MinHeap(5);
        h2.insert(42);
        assert h2.peek() == 42;
        assert h2.extractMin() == 42;
        assert h2.isEmpty();

        // Caso borde: elementos repetidos
        Ej01_MinHeap h3 = new Ej01_MinHeap(10);
        h3.insert(7);
        h3.insert(7);
        h3.insert(7);
        assert h3.extractMin() == 7;
        assert h3.extractMin() == 7;
        assert h3.extractMin() == 7;
        assert h3.isEmpty();

        // Caso borde: extraer de heap vacío
        try {
            h3.extractMin();
            assert false : "Debió lanzar excepción";
        } catch (IllegalStateException e) {
            // OK
        }

        // Caso borde: peek en heap vacío
        try {
            h3.peek();
            assert false : "Debió lanzar excepción";
        } catch (IllegalStateException e) {
            // OK
        }

        System.out.println("Ej01: MinHeap SOLUCIÓN OK");
    }
}
