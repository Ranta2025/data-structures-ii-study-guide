/**
 * Ej04_MergeSort
 * ⭐⭐⭐ Implementar Merge Sort COMPLETO (método merge + mergeSort).
 *
 * Instrucciones:
 * 1. Implementar mergeSort(int[] arr, int left, int right).
 * 2. Implementar merge(int[] arr, int left, int mid, int right).
 * 3. merge() debe crear un arreglo temporal, mezclar las dos mitades
 *    ordenadas y copiar el resultado sobre el original.
 * 4. Mostrar el estado del arreglo después de cada mezcla.
 */
public class Ej04_MergeSort {

    public static void mergeSort(int[] arr, int left, int right) {
        // TODO: implementar mergeSort recursivo
        // Si left < right: mid = left + (right - left) / 2
        // llamar mergeSort en cada mitad
        // llamar merge
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        // TODO: implementar merge
        // 1. Crear temp de tamaño right-left+1
        // 2. i=left, j=mid+1, k=0
        // 3. mientras i<=mid y j<=right: copiar el menor a temp[k++]
        // 4. copiar resto de izquierda
        // 5. copiar resto de derecha
        // 6. copiar temp sobre arr[left..right]
    }

    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10, 1, 50, 32};

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        mergeSort(arr, 0, arr.length - 1);

        System.out.print("Después: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        // Prueba con arreglo de tamaño impar
        int[] odd = {3, 1, 4, 1, 5, 9, 2, 6, 5};
        mergeSort(odd, 0, odd.length - 1);
        System.out.print("Impar: ");
        for (int n : odd) System.out.print(n + " ");
        System.out.println();
    }
}
