/**
 * Ej03: MaxHeap por separado (⭐⭐) — SOLUCIÓN
 *
 * MaxHeap para enteros. Cada nodo cumple: padre >= hijos.
 *
 * La diferencia clave con MinHeap está en las comparaciones:
 *   - siftUp: mientras datos[i] > datos[padre], subir
 *   - siftDown: intercambiar con el MAYOR de los hijos
 */
public class Ej03_MaxHeap {

    private int[] datos;
    private int tam;

    public Ej03_MaxHeap(int capacidad) {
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

    public int extractMax() {
        if (tam == 0) {
            throw new IllegalStateException("Heap vacío");
        }
        int max = datos[0];
        tam--;
        datos[0] = datos[tam];
        siftDown(0);
        return max;
    }

    public int peek() {
        if (tam == 0) throw new IllegalStateException("Heap vacío");
        return datos[0];
    }

    public boolean isEmpty() {
        return tam == 0;
    }

    public int size() {
        return tam;
    }

    private void siftUp(int i) {
        while (i > 0 && datos[i] > datos[(i - 1) / 2]) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    private void siftDown(int i) {
        while (true) {
            int mayor = i;
            int izq = 2 * i + 1;
            int der = 2 * i + 2;

            if (izq < tam && datos[izq] > datos[mayor]) mayor = izq;
            if (der < tam && datos[der] > datos[mayor]) mayor = der;

            if (mayor == i) break;

            swap(i, mayor);
            i = mayor;
        }
    }

    private void swap(int i, int j) {
        int tmp = datos[i];
        datos[i] = datos[j];
        datos[j] = tmp;
    }

    public static void main(String[] args) {
        Ej03_MaxHeap heap = new Ej03_MaxHeap(10);

        heap.insert(5);
        heap.insert(10);
        heap.insert(3);
        heap.insert(7);
        heap.insert(1);

        assert heap.peek() == 10;
        assert heap.size() == 5;

        assert heap.extractMax() == 10;
        assert heap.extractMax() == 7;
        assert heap.extractMax() == 5;
        assert heap.extractMax() == 3;
        assert heap.extractMax() == 1;
        assert heap.isEmpty();

        // Caso borde: elementos iguales
        Ej03_MaxHeap h2 = new Ej03_MaxHeap(10);
        h2.insert(5);
        h2.insert(5);
        assert h2.extractMax() == 5;
        assert h2.extractMax() == 5;
        assert h2.isEmpty();

        System.out.println("Ej03: MaxHeap SOLUCIÓN OK");
    }
}
