/**
 * Ej04: Build-Heap desde arreglo desordenado (⭐⭐⭐)
 *
 * Dado un arreglo desordenado, convertilo en un heap en O(n).
 *
 * NO uses insert() uno por uno — eso da O(n log n).
 * Usá heapify (sift-down desde el último nodo interno hasta la raíz).
 *
 * La demostración de que heapify es O(n) está en el README.
 * Acá lo ponés en práctica.
 *
 * CASOS BORDE:
 *   - Arreglo vacío
 *   - Arreglo con un solo elemento
 *   - Arreglo ya es un heap (no debería cambiar)
 *   - Arreglo con elementos repetidos
 */
public class Ej04_BuildHeap {

    /**
     * Construye un min-heap a partir del arreglo, IN-PLACE.
     * Modifica el arreglo original.
     */
    public static void buildMinHeap(int[] arr) {
        // TODO: heapify desde n/2 - 1 hasta 0
    }

    /**
     * Construye un max-heap a partir del arreglo, IN-PLACE.
     */
    public static void buildMaxHeap(int[] arr) {
        // TODO: heapify con comparación inversa (mayor)
    }

    /**
     * Verifica si arr[0..n) es un min-heap válido.
     */
    public static boolean esMinHeap(int[] arr) {
        // TODO: verificar que cada padre <= ambos hijos
        return true;
    }

    private static void siftDownMin(int[] arr, int i, int n) {
        // TODO: sift-down para min-heap sobre el arreglo
    }

    private static void siftDownMax(int[] arr, int i, int n) {
        // TODO: sift-down para max-heap sobre el arreglo
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 6, 5, 2, 4};
        buildMinHeap(arr);
        // Después de heapify, arr debería ser un min-heap válido
        assert esMinHeap(arr) : "No es un min-heap válido";

        // Probar heap vacío y de 1 elemento
        int[] vacio = {};
        buildMinHeap(vacio);
        assert esMinHeap(vacio);

        int[] uno = {42};
        buildMinHeap(uno);
        assert esMinHeap(uno);
        assert uno[0] == 42;

        System.out.println("Ej04: Build-Heap OK");
    }
}
