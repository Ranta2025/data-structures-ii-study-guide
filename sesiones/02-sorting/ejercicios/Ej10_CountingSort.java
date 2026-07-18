/**
 * Ej10_CountingSort
 * ⭐⭐⭐⭐⭐ Implementar Counting Sort para rangos limitados (O(n+k)).
 *
 * Instrucciones:
 * 1. Counting Sort NO compara elementos, cuenta ocurrencias.
 * 2. Implementar countingSort(int[] arr) para números entre 0 y k-1.
 * 3. Si el arreglo tiene números hasta k, crear count[] de tamaño k.
 * 4. Contar ocurrencias de cada valor.
 * 5. Reconstruir el arreglo ordenado.
 *
 * Importante: Counting Sort NO es in-place, necesita O(k) extra.
 * Es estable si se implementa con prefix sums.
 *
 * Extra: implementar la versión ESTABLE con prefix sums.
 */
public class Ej10_CountingSort {

    public static void countingSort(int[] arr, int k) {
        // TODO: implementar Counting Sort
        // 1. count = new int[k]
        // 2. contar frecuencias: count[arr[i]]++
        // 3. (opcional) prefix sums para estabilidad
        // 4. reconstruir arreglo ordenado
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 8, 3, 3, 1, 0, 5, 7, 6, 9, 2, 1, 4};

        int k = 10; // valores entre 0 y 9

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        countingSort(arr, k);

        System.out.print("Después: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        // Prueba con valores más grandes
        int[] arr2 = {12, 5, 8, 12, 3, 5, 8, 1, 12, 3};
        int k2 = 13;
        countingSort(arr2, k2);
        System.out.print("Test 2: ");
        for (int n : arr2) System.out.print(n + " ");
        System.out.println();
    }
}
