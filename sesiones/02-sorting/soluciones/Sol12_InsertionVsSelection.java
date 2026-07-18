public class Sol12_InsertionVsSelection {

    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
    }

    public static void main(String[] args) {
        int n = 10000;
        int[] arr1 = new int[n];
        int[] arr2 = new int[n];

        for (int i = 0; i < n; i++) arr1[i] = i;

        for (int s = 0; s < 100; s++) {
            int i = (int)(Math.random() * n);
            int j = (int)(Math.random() * n);
            int temp = arr1[i]; arr1[i] = arr1[j]; arr1[j] = temp;
        }
        System.arraycopy(arr1, 0, arr2, 0, n);

        System.out.println("Arreglo casi ordenado: n = " + n + " (100 swaps aleatorios)");
        System.out.println("======================================================");

        long start = System.nanoTime();
        insertionSort(arr1);
        long tInsertion = System.nanoTime() - start;
        System.out.printf("Insertion Sort: %d ns (%.3f ms)%n", tInsertion, tInsertion / 1_000_000.0);

        start = System.nanoTime();
        selectionSort(arr2);
        long tSelection = System.nanoTime() - start;
        System.out.printf("Selection Sort: %d ns (%.3f ms)%n", tSelection, tSelection / 1_000_000.0);

        double ratio = (double) tSelection / tInsertion;
        System.out.printf("Diferencia: Selection es %.1f veces más lento que Insertion%n", ratio);
        System.out.println();
        System.out.println("¿Por qué? Insertion Sort casi no hace trabajo cuando los");
        System.out.println("elementos están cerca de su posición final. Selection Sort");
        System.out.println("SIEMPRE recorre completo el resto del arreglo buscando el mínimo.");
    }
}
