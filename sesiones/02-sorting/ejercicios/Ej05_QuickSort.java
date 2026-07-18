/**
 * Ej05_QuickSort
 * ⭐⭐⭐ Implementar Quick Sort con pivote aleatorio.
 *
 * Instrucciones:
 * 1. Implementar quickSort(int[] arr, int low, int high).
 * 2. Implementar partition(int[] arr, int low, int high) con Lomuto.
 * 3. ANTES de particionar, elegir un índice aleatorio entre low y high,
 *    intercambiarlo con arr[high] (para que sea el pivote).
 * 4. Mostrar cómo queda el arreglo después de cada partición.
 */
public class Ej05_QuickSort {

    public static void quickSort(int[] arr, int low, int high) {
        // TODO: si low < high, hacer partition y recursión
    }

    public static int partition(int[] arr, int low, int high) {
        // TODO: partición de Lomuto con arr[high] como pivote
        // i = low - 1
        // j desde low hasta high-1: si arr[j] <= pivot, i++, swap
        // swap arr[i+1] con arr[high], return i+1
        return 0;
    }

    public static void main(String[] args) {
        int[] arr = {10, 7, 8, 9, 1, 5, 3, 2, 4, 6};

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        quickSort(arr, 0, arr.length - 1);

        System.out.print("Después: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        // Prueba con arreglo ya ordenado (caso problemático sin pivote aleatorio)
        int[] sorted = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        quickSort(sorted, 0, sorted.length - 1);
        System.out.print("Sorted: ");
        for (int n : sorted) System.out.print(n + " ");
        System.out.println();
    }
}
