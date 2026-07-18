/**
 * Ej02_SelectionSort
 * ⭐ Implementar Selection Sort.
 *
 * Instrucciones:
 * 1. Completar el método selectionSort(int[] arr).
 * 2. Por cada posición i, buscar el mínimo en [i+1, n) e intercambiar.
 * 3. Mostrar cada pasada para entender cómo funciona.
 */
public class Ej02_SelectionSort {

    public static void selectionSort(int[] arr) {
        // TODO: implementar Selection Sort
        // Pista: dos loops anidados, buscar minIdx, intercambiar
    }

    public static void main(String[] args) {
        int[] arr = {29, 10, 14, 37, 13, 33, 48, 22};

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        selectionSort(arr);

        System.out.print("Después: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        // Verificar que funciona con arreglo de un solo elemento
        int[] single = {42};
        selectionSort(single);
        System.out.println("Único elemento: " + single[0]);
    }
}
