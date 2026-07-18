/**
 * Ej04: Build-Heap desde arreglo desordenado (⭐⭐⭐) — SOLUCIÓN
 *
 * Convierte un arreglo desordenado en un heap en O(n).
 *
 * La clave: heapify desde el último nodo interno (n/2-1) hasta la raíz.
 * NO usar insert() uno por uno (eso da O(n log n)).
 *
 * Demostración de O(n):
 *   - La mayoría de los nodos están cerca de las hojas
 *   - Los nodos en nivel k tienen altura h-k
 *   - Σ 2^k * (h-k) para k=0..h-1 = n * Σ j/2^j ≈ 2n = O(n)
 */
public class Ej04_BuildHeap {

    /**
     * Construye un min-heap a partir del arreglo, IN-PLACE. O(n).
     */
    public static void buildMinHeap(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDownMin(arr, i, n);
        }
    }

    /**
     * Construye un max-heap a partir del arreglo, IN-PLACE. O(n).
     */
    public static void buildMaxHeap(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDownMax(arr, i, n);
        }
    }

    /**
     * Verifica si arr[0..n) es un min-heap válido. O(n).
     */
    public static boolean esMinHeap(int[] arr) {
        int n = arr.length;
        for (int i = 0; i <= n / 2 - 1; i++) {
            int izq = 2 * i + 1;
            int der = 2 * i + 2;
            if (izq < n && arr[i] > arr[izq]) return false;
            if (der < n && arr[i] > arr[der]) return false;
        }
        return true;
    }

    /**
     * Verifica si arr[0..n) es un max-heap válido. O(n).
     */
    public static boolean esMaxHeap(int[] arr) {
        int n = arr.length;
        for (int i = 0; i <= n / 2 - 1; i++) {
            int izq = 2 * i + 1;
            int der = 2 * i + 2;
            if (izq < n && arr[i] < arr[izq]) return false;
            if (der < n && arr[i] < arr[der]) return false;
        }
        return true;
    }

    private static void siftDownMin(int[] arr, int i, int n) {
        while (true) {
            int menor = i;
            int izq = 2 * i + 1;
            int der = 2 * i + 2;
            if (izq < n && arr[izq] < arr[menor]) menor = izq;
            if (der < n && arr[der] < arr[menor]) menor = der;
            if (menor == i) break;
            swap(arr, i, menor);
            i = menor;
        }
    }

    private static void siftDownMax(int[] arr, int i, int n) {
        while (true) {
            int mayor = i;
            int izq = 2 * i + 1;
            int der = 2 * i + 2;
            if (izq < n && arr[izq] > arr[mayor]) mayor = izq;
            if (der < n && arr[der] > arr[mayor]) mayor = der;
            if (mayor == i) break;
            swap(arr, i, mayor);
            i = mayor;
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    public static void main(String[] args) {
        // Caso normal
        int[] arr = {3, 1, 6, 5, 2, 4};
        buildMinHeap(arr);
        assert esMinHeap(arr) : "arr no es min-heap";
        assert arr[0] == 1 : "mínimo debería ser 1 en raíz";

        // Max-heap
        int[] arr2 = {3, 1, 6, 5, 2, 4};
        buildMaxHeap(arr2);
        assert esMaxHeap(arr2) : "arr2 no es max-heap";

        // Arreglo vacío
        int[] vacio = {};
        buildMinHeap(vacio);
        assert esMinHeap(vacio);

        // Un elemento
        int[] uno = {42};
        buildMinHeap(uno);
        assert esMinHeap(uno);
        assert uno[0] == 42;

        // Ya es un heap (no debería cambiar)
        int[] yaHeap = {1, 3, 2, 7, 8, 9};
        buildMinHeap(yaHeap);
        assert esMinHeap(yaHeap);

        // Repetidos
        int[] repetidos = {5, 5, 5, 5, 5};
        buildMinHeap(repetidos);
        assert esMinHeap(repetidos);

        // Arreglo grande para verificar O(n)
        int[] grande = new int[1000];
        for (int i = 0; i < 1000; i++) grande[i] = 1000 - i;
        buildMinHeap(grande);
        assert esMinHeap(grande);

        System.out.println("Ej04: Build-Heap SOLUCIÓN OK");
    }
}
