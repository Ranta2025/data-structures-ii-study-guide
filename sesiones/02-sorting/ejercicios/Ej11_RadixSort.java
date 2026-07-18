/**
 * Ej11_RadixSort
 * ⭐⭐⭐⭐⭐ Implementar Radix Sort para enteros grandes.
 *
 * Instrucciones:
 * 1. Radix Sort ordena dígito por dígito usando Counting Sort como
 *    subrutina (debe ser ESTABLE).
 * 2. Implementar countingSortByDigit(int[] arr, int exp):
 *    ordena según el dígito en la posición exp (1, 10, 100, ...).
 * 3. Implementar radixSort(int[] arr):
 *    encontrar el máximo, aplicar countingSortByDigit para cada
 *    potencia de 10 hasta superar el máximo.
 *
 * Pista: para obtener el dígito en la posición exp:
 *   (arr[i] / exp) % 10
 */
public class Ej11_RadixSort {

    public static void countingSortByDigit(int[] arr, int exp) {
        // TODO: Counting Sort estable para el dígito (arr[i] / exp) % 10
        // count[10] porque los dígitos son 0..9
        // prefix sums para estabilidad
        // output[] de tamaño arr.length
    }

    public static void radixSort(int[] arr) {
        // TODO: implementar Radix Sort
        // 1. encontrar el máximo
        // 2. for exp = 1; max/exp > 0; exp *= 10
        //    countingSortByDigit(arr, exp)
    }

    public static void main(String[] args) {
        int[] arr = {170, 45, 75, 90, 802, 24, 2, 66, 1234, 5678, 9, 100};

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        radixSort(arr);

        System.out.print("Después: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        // Prueba con números grandes
        int[] big = {9999, 10000, 1, 55555, 888, 77777, 33333, 0};
        radixSort(big);
        System.out.print("Grandes: ");
        for (int n : big) System.out.print(n + " ");
        System.out.println();
    }
}
