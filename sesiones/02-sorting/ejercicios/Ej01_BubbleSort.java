/**
 * Ej01_BubbleSort
 * ⭐ Implementar Bubble Sort con la optimización de bandera.
 *
 * Instrucciones:
 * 1. Completar el método bubbleSort(int[] arr) con la optimización de bandera.
 * 2. Si en una pasada completa no hubo intercambios, el arreglo ya está ordenado.
 * 3. Mostrar el arreglo antes y después de ordenar.
 */
public class Ej01_BubbleSort {

    public static void bubbleSort(int[] arr) {
        // TODO: implementar Bubble Sort con bandera
    }

    public static void main(String[] args) {
        int[] arr = {5, 1, 4, 2, 8, 0, 3, 6, 9, 7};

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        bubbleSort(arr);

        System.out.print("Después: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        // Prueba con arreglo ya ordenado (mejor caso)
        int[] sorted = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.print("Ya ordenado: ");
        bubbleSort(sorted);
        for (int n : sorted) System.out.print(n + " ");
        System.out.println();
    }
}
