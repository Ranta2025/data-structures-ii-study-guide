/**
 * Ej07_CompararTiempos
 * ⭐⭐⭐⭐ Comparar tiempos reales: medir los 6 algoritmos con
 * System.nanoTime() para n = 100, 1000, 10000, 100000.
 *
 * Instrucciones:
 * 1. Implementar los 6 algoritmos de ordenación (podés copiar de tus
 *    ejercicios anteriores).
 * 2. Generar arreglos aleatorios de distintos tamaños.
 * 3. Medir con System.nanoTime() el tiempo de cada algoritmo.
 * 4. Mostrar resultados en una tabla.
 * 5. Responder: ¿qué algoritmo ganó en cada tamaño? ¿Por qué?
 */
public class Ej07_CompararTiempos {

    // Bubble Sort
    public static void bubbleSort(int[] arr) {
        // TODO
    }

    // Selection Sort
    public static void selectionSort(int[] arr) {
        // TODO
    }

    // Insertion Sort
    public static void insertionSort(int[] arr) {
        // TODO
    }

    // Merge Sort
    public static void mergeSort(int[] arr, int left, int right) {
        // TODO
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        // TODO
    }

    // Quick Sort
    public static void quickSort(int[] arr, int low, int high) {
        // TODO
    }

    public static int partition(int[] arr, int low, int high) {
        return 0; // TODO
    }

    // Heap Sort
    public static void heapSort(int[] arr) {
        // TODO
    }

    public static void heapify(int[] arr, int n, int i) {
        // TODO
    }

    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000, 100000};

        System.out.println("Comparación de tiempos de ordenación (en nanosegundos)");
        System.out.println("=====================================================");
        System.out.printf("%-15s %-15s %-15s %-15s %-15s %-15s %-15s%n",
                "Tamaño", "Bubble", "Selection", "Insertion", "Merge", "Quick", "Heap");
        System.out.println("-".repeat(105));

        for (int n : sizes) {
            // Generar arreglo aleatorio
            int[] base = new int[n];
            for (int i = 0; i < n; i++) base[i] = (int)(Math.random() * n);

            // TODO: copiar base para cada algoritmo, medir con nanoTime(), guardar resultado
            // Si un algoritmo tarda más de 5 segundos, skip con ">5s"

            long tBubble = 0, tSelection = 0, tInsertion = 0, tMerge = 0, tQuick = 0, tHeap = 0;

            // --- Bubble ---
            int[] copy = base.clone();
            long start = System.nanoTime();
            // TODO: llamar algoritmo
            long end = System.nanoTime();
            tBubble = end - start;

            // --- Selection ---
            // TODO: similar

            // --- Insertion ---
            // TODO: similar

            // --- Merge ---
            // TODO: similar

            // --- Quick ---
            // TODO: similar

            // --- Heap ---
            // TODO: similar

            System.out.printf("%-15d %-15d %-15d %-15d %-15d %-15d %-15d%n",
                    n, tBubble, tSelection, tInsertion, tMerge, tQuick, tHeap);
        }
    }
}
