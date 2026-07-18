/**
 * Ej03_InsertionSort
 * ⭐⭐ Implementar Insertion Sort.
 *
 * Instrucciones:
 * 1. Completar el método insertionSort(int[] arr).
 * 2. Tomar un elemento de la parte desordenada e insertarlo en su
 *    posición correcta desplazando los mayores a la derecha.
 * 3. Mostrar el estado del arreglo después de CADA inserción.
 */
public class Ej03_InsertionSort {

    public static void insertionSort(int[] arr) {
        // TODO: implementar Insertion Sort
        // Pista: i desde 1 hasta n-1, key = arr[i], j = i-1
        // mientras j>=0 y arr[j] > key: arr[j+1] = arr[j]; j--
    }

    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7, 1, 9, 3, 2};

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        insertionSort(arr);

        System.out.print("Después: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        // Probar con arreglo casi ordenado
        int[] casiOrdenado = {1, 2, 3, 5, 4, 6, 7, 8, 10, 9};
        insertionSort(casiOrdenado);
        System.out.print("Casi ordenado: ");
        for (int n : casiOrdenado) System.out.print(n + " ");
        System.out.println();
    }
}
