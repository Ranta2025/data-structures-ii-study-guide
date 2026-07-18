/**
 * Ej12_InsertionVsSelection
 * ⭐⭐ Dado un arreglo casi ordenado, mostrar que Insertion Sort
 * es mucho más rápido que Selection Sort.
 *
 * Instrucciones:
 * 1. Generar un arreglo de n=10000 CASI ordenado (ej: 1..10000
 *    pero con algunos elementos fuera de lugar).
 * 2. Medir el tiempo de Insertion Sort y Selection Sort.
 * 3. Mostrar los tiempos y la diferencia.
 * 4. Explicar con los resultados por qué Insertion Sort es mejor
 *    para datos casi ordenados.
 */
public class Ej12_InsertionVsSelection {

    public static void insertionSort(int[] arr) {
        // TODO
    }

    public static void selectionSort(int[] arr) {
        // TODO
    }

    public static void main(String[] args) {
        int n = 10000;
        int[] arr1 = new int[n];
        int[] arr2 = new int[n];

        // Generar arreglo casi ordenado: 0..n-1 con algunos swaps
        for (int i = 0; i < n; i++) arr1[i] = i;
        // Desordenar un poco: 100 swaps aleatorios
        for (int s = 0; s < 100; s++) {
            int i = (int)(Math.random() * n);
            int j = (int)(Math.random() * n);
            int temp = arr1[i]; arr1[i] = arr1[j]; arr1[j] = temp;
        }
        System.arraycopy(arr1, 0, arr2, 0, n);

        System.out.println("Arreglo casi ordenado: n = " + n + " (100 swaps aleatorios)");
        System.out.println("======================================================");

        // Medir Insertion Sort
        long start = System.nanoTime();
        // TODO: insertionSort(arr1)
        long end = System.nanoTime();
        long tInsertion = end - start;
        System.out.println("Insertion Sort: " + tInsertion + " ns (" + (tInsertion / 1_000_000.0) + " ms)");

        // Medir Selection Sort
        start = System.nanoTime();
        // TODO: selectionSort(arr2)
        end = System.nanoTime();
        long tSelection = end - start;
        System.out.println("Selection Sort: " + tSelection + " ns (" + (tSelection / 1_000_000.0) + " ms)");

        double ratio = (double) tSelection / tInsertion;
        System.out.printf("Diferencia: Selection es %.1f veces más lento que Insertion%n", ratio);
        System.out.println();
        System.out.println("¿Por qué? Insertion Sort casi no hace trabajo cuando los");
        System.out.println("elementos están cerca de su posición final. Selection Sort");
        System.out.println("SIEMPRE recorre completo el resto del arreglo buscando el mínimo.");
    }
}
