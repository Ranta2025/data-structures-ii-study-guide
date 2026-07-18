/**
 * Ej07: Heap Sort in-place (⭐⭐⭐⭐)
 *
 * Implementá Heap Sort completo SIN usar ninguna clase auxiliar.
 * Todo in-place, directamente sobre el arreglo.
 *
 * Fases:
 *   1. Build-Max-Heap: O(n)
 *   2. Por cada elemento desde n-1 hasta 1:
 *      - swap(0, i) → mandamos el máximo al final
 *      - siftDown(0, i) → restauramos heap en arr[0..i)
 *
 * Al final, el arreglo queda ordenado ASCENDENTEMENTE.
 *
 * CASOS BORDE:
 *   - Arreglo vacío
 *   - Arreglo con un solo elemento
 *   - Arreglo ya ordenado
 *   - Arreglo con todos los elementos iguales
 *   - Arreglo ordenado inversamente
 */
public class Ej07_HeapSort {

    public static void heapSort(int[] arr) {
        // TODO: Fase 1 — Build-Max-Heap
        // TODO: Fase 2 — Extraer máximos uno por uno
    }

    private static void siftDown(int[] arr, int i, int n) {
        // TODO: sift-down para max-heap sobre arr[0..n)
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    // ─── Pruebas ─────────────────────────────────────────────────────────

    public static void main(String[] args) {
        // Caso normal
        int[] arr1 = {4, 10, 3, 5, 1};
        heapSort(arr1);
        assert estaOrdenado(arr1) : "arr1 no quedó ordenado";

        // Arreglo vacío
        int[] vacio = {};
        heapSort(vacio);
        assert estaOrdenado(vacio) : "vacio mal";

        // Un elemento
        int[] uno = {1};
        heapSort(uno);
        assert estaOrdenado(uno) : "uno mal";

        // Ya ordenado
        int[] ordenado = {1, 2, 3, 4, 5};
        heapSort(ordenado);
        assert estaOrdenado(ordenado) : "ordenado mal";

        // Inverso
        int[] inverso = {5, 4, 3, 2, 1};
        heapSort(inverso);
        assert estaOrdenado(inverso) : "inverso mal";

        // Todos iguales
        int[] iguales = {7, 7, 7, 7};
        heapSort(iguales);
        assert estaOrdenado(iguales) : "iguales mal";

        System.out.println("Ej07: Heap Sort OK");
    }

    private static boolean estaOrdenado(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) return false;
        }
        return true;
    }
}
