/**
 * Ej07: Heap Sort in-place (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Heap Sort completo, in-place, sin usar clases auxiliares.
 *
 * Fases:
 *   1. Build-Max-Heap: O(n)
 *      - Convirtiendo el arreglo en un max-heap desde n/2-1 hasta 0
 *   2. Extracción: O(n log n)
 *      - swap(0, i): mandamos el máximo al final (posición i)
 *      - siftDown(0, i): restauramos heap en arr[0..i)
 *
 * Al final, el arreglo queda ordenado ASCENDENTEMENTE.
 *
 * Características:
 *   - Tiempo: O(n log n) en todos los casos
 *   - Espacio: O(1) in-place
 *   - NO es estable
 */
public class Ej07_HeapSort {

    public static void heapSort(int[] arr) {
        int n = arr.length;

        // Fase 1: Build-Max-Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(arr, i, n);
        }

        // Fase 2: Extraer máximos uno por uno
        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);
            siftDown(arr, 0, i);
        }
    }

    private static void siftDown(int[] arr, int i, int n) {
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

    private static boolean estaOrdenado(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) return false;
        }
        return true;
    }

    // ─── Pruebas ─────────────────────────────────────────────────────────

    public static void main(String[] args) {
        // Caso normal
        int[] arr1 = {4, 10, 3, 5, 1};
        heapSort(arr1);
        assert estaOrdenado(arr1) : "arr1 no quedó ordenado: "
            + java.util.Arrays.toString(arr1);

        // Arreglo vacío
        int[] vacio = {};
        heapSort(vacio);
        assert estaOrdenado(vacio);

        // Un elemento
        int[] uno = {1};
        heapSort(uno);
        assert estaOrdenado(uno);

        // Ya ordenado
        int[] ordenado = {1, 2, 3, 4, 5};
        heapSort(ordenado);
        assert estaOrdenado(ordenado);

        // Inverso
        int[] inverso = {5, 4, 3, 2, 1};
        heapSort(inverso);
        assert estaOrdenado(inverso) : "inverso: " + java.util.Arrays.toString(inverso);

        // Todos iguales
        int[] iguales = {7, 7, 7, 7};
        heapSort(iguales);
        assert estaOrdenado(iguales);

        // Pares e impares
        int[] pares = {2, 4, 6, 8, 1, 3, 5, 7};
        heapSort(pares);
        assert estaOrdenado(pares);

        // Números negativos
        int[] negativos = {-3, 5, -1, 0, -2, 4};
        heapSort(negativos);
        assert estaOrdenado(negativos);

        // Arreglo grande
        int[] grande = new int[1000];
        for (int i = 0; i < 1000; i++) grande[i] = 1000 - i;
        heapSort(grande);
        assert estaOrdenado(grande);

        System.out.println("Ej07: Heap Sort SOLUCIÓN OK");
    }
}
