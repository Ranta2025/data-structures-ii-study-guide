public class Sol09_ComparacionesSwaps {

    static long comparaciones = 0;
    static long swaps = 0;

    public static void resetCounters() {
        comparaciones = 0;
        swaps = 0;
    }

    public static void bubbleSort(int[] arr) {
        boolean swapped;
        for (int i = 0; i < arr.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                comparaciones++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                comparaciones++;
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            if (minIdx != i) {
                int temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
                swaps++;
            }
        }
    }

    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                comparaciones++;
                arr[j + 1] = arr[j];
                swaps++;
                j--;
            }
            if (j >= 0) comparaciones++;
            arr[j + 1] = key;
        }
    }

    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            comparaciones++;
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];
        for (i = 0; i < temp.length; i++) {
            arr[left + i] = temp[i];
            swaps++;
        }
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int rp = low + (int)(Math.random() * (high - low + 1));
        int tmp = arr[rp]; arr[rp] = arr[high]; arr[high] = tmp;
        swaps++;
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            comparaciones++;
            if (arr[j] <= pivot) {
                i++;
                int sw = arr[i]; arr[i] = arr[j]; arr[j] = sw;
                swaps++;
            }
        }
        int sw = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = sw;
        swaps++;
        return i + 1;
    }

    public static void heapSort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
        for (int i = n - 1; i > 0; i--) {
            int t = arr[0]; arr[0] = arr[i]; arr[i] = t;
            swaps++;
            heapify(arr, i, 0);
        }
    }

    public static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < n) {
            comparaciones++;
            if (arr[left] > arr[largest]) largest = left;
        }
        if (right < n) {
            comparaciones++;
            if (arr[right] > arr[largest]) largest = right;
        }
        if (largest != i) {
            int s = arr[i]; arr[i] = arr[largest]; arr[largest] = s;
            swaps++;
            heapify(arr, n, largest);
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 1, 4, 2, 8, 0, 3, 6, 9, 7, 15, 11, 13, 12, 14};

        System.out.println("Comparación de comparaciones y swaps");
        System.out.println("=====================================");
        System.out.print("Arreglo: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println("\n");

        String[] nombres = {"Bubble", "Selection", "Insertion", "Merge", "Quick", "Heap"};
        Runnable[] sorts = {
            () -> bubbleSort(arr.clone()),
            () -> selectionSort(arr.clone()),
            () -> insertionSort(arr.clone()),
            () -> mergeSort(arr.clone(), 0, arr.length - 1),
            () -> quickSort(arr.clone(), 0, arr.length - 1),
            () -> heapSort(arr.clone())
        };

        System.out.printf("%-12s %-18s %-18s%n", "Algoritmo", "Comparaciones", "Swaps");
        System.out.println("-".repeat(48));

        for (int i = 0; i < nombres.length; i++) {
            resetCounters();
            sorts[i].run();
            System.out.printf("%-12s %-18d %-18d%n", nombres[i], comparaciones, swaps);
        }
    }
}
