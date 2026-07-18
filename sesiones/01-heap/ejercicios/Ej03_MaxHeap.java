/**
 * Ej03: MaxHeap por separado (⭐⭐)
 *
 * Implementá un MaxHeap que funcione para enteros.
 * Cada nodo debe cumplir: padre >= hijos.
 *
 * La diferencia con MinHeap está en las comparaciones de sift-up y sift-down:
 *   - siftUp: mientras datos[i] > datos[padre], subir
 *   - siftDown: mientras datos[i] < algún hijo, bajar hacia el MAYOR hijo
 *
 * Esto te va a parecer trivial después de los dos anteriores,
 * pero es importante tenerlo separado porque en aplicaciones como
 * "mediana dinámica" necesitás AMBOS tipos de heap.
 */
public class Ej03_MaxHeap {

    private int[] datos;
    private int tam;

    public Ej03_MaxHeap(int capacidad) {
        datos = new int[capacidad];
        tam = 0;
    }

    public void insert(int valor) {
        // TODO: insertar con sift-up de max-heap
    }

    public int extractMax() {
        // TODO: devolver máximo (raíz) y restaurar heap
        return 0;
    }

    public int peek() {
        if (tam == 0) throw new IllegalStateException("Heap vacío");
        return datos[0];
    }

    public boolean isEmpty() {
        return tam == 0;
    }

    private void siftUp(int i) {
        // TODO: mientras i > 0 y datos[i] > datos[padre], intercambiar
    }

    private void siftDown(int i) {
        // TODO: intercambiar con el MAYOR hijo (opuesto al MinHeap)
        // CUIDADO: elegir el mayor de los dos hijos, no el menor
    }

    public static void main(String[] args) {
        Ej03_MaxHeap heap = new Ej03_MaxHeap(10);
        heap.insert(5);
        heap.insert(10);
        heap.insert(3);
        heap.insert(7);
        assert heap.extractMax() == 10;
        assert heap.extractMax() == 7;
        assert heap.extractMax() == 5;
        assert heap.extractMax() == 3;
        System.out.println("Ej03: MaxHeap OK");
    }
}
