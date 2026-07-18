/**
 * Ej06_HeapSort
 * ⭐⭐⭐ Implementar Heap Sort usando MaxHeap.
 *
 * Instrucciones:
 * 1. Implementar heapSort(int[] arr).
 * 2. Implementar heapify(int[] arr, int n, int i).
 * 3. buildMaxHeap: heapify desde n/2-1 hasta 0.
 * 4. Extraer n-1 veces: swap(0, i), heapify(arr, i, 0).
 * 5. Mostrar el arreglo después de construir el heap y después de
 *    cada extracción.
 */
public class Ej06_HeapSort {

    public static void heapSort(int[] arr) {
        // TODO: implementar Heap Sort
    }

    public static void heapify(int[] arr, int n, int i) {
        // TODO: heapify como max-heap
        // largest = i, left = 2*i+1, right = 2*i+2
        // si left < n y arr[left] > arr[largest]: largest = left
        // si right < n y arr[right] > arr[largest]: largest = right
        // si largest != i: swap, heapify recursivo
    }

    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7, 1, 9, 3, 2};

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        heapSort(arr);

        System.out.print("Después: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        // Prueba con valores repetidos
        int[] dup = {4, 2, 4, 1, 3, 2, 5, 1, 3};
        heapSort(dup);
        System.out.print("Con repetidos: ");
        for (int n : dup) System.out.print(n + " ");
        System.out.println();
    }
}
