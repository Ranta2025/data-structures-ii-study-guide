public class Sol07_CompararTiempos {

    public static void bubbleSort(int[] arr) {
        boolean swapped;
        for (int i = 0; i < arr.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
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
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
    }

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
            if (arr[i] <= arr[j]) temp[k++] = arr[i++];
            else temp[k++] = arr[j++];
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];
        for (i = 0; i < temp.length; i++) arr[left + i] = temp[i];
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
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int sw = arr[i]; arr[i] = arr[j]; arr[j] = sw;
            }
        }
        int sw = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = sw;
        return i + 1;
    }

    public static void heapSort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
        for (int i = n - 1; i > 0; i--) {
            int t = arr[0]; arr[0] = arr[i]; arr[i] = t;
            heapify(arr, i, 0);
        }
    }

    public static void heapify(int[] arr, int n, int i) {
        int largest = i, left = 2 * i + 1, right = 2 * i + 2;
        if (left < n && arr[left] > arr[largest]) largest = left;
        if (right < n && arr[right] > arr[largest]) largest = right;
        if (largest != i) {
            int s = arr[i]; arr[i] = arr[largest]; arr[largest] = s;
            heapify(arr, n, largest);
        }
    }

    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000, 100000};

        System.out.println("Comparación de tiempos de ordenación (en nanosegundos)");
        System.out.println("=====================================================");
        System.out.printf("%-10s %-15s %-15s %-15s %-15s %-15s %-15s%n",
                "Tamaño", "Bubble", "Selection", "Insertion", "Merge", "Quick", "Heap");
        System.out.println("-".repeat(100));

        for (int n : sizes) {
            int[] base = new int[n];
            for (int i = 0; i < n; i++) base[i] = (int)(Math.random() * n);

            long tBubble = 0, tSelection = 0, tInsertion = 0;
            long tMerge = 0, tQuick = 0, tHeap = 0;

            int[] copy;

            copy = base.clone();
            long start = System.nanoTime();
            bubbleSort(copy);
            tBubble = System.nanoTime() - start;

            copy = base.clone();
            start = System.nanoTime();
            selectionSort(copy);
            tSelection = System.nanoTime() - start;

            copy = base.clone();
            start = System.nanoTime();
            insertionSort(copy);
            tInsertion = System.nanoTime() - start;

            copy = base.clone();
            start = System.nanoTime();
            mergeSort(copy, 0, copy.length - 1);
            tMerge = System.nanoTime() - start;

            copy = base.clone();
            start = System.nanoTime();
            quickSort(copy, 0, copy.length - 1);
            tQuick = System.nanoTime() - start;

            copy = base.clone();
            start = System.nanoTime();
            heapSort(copy);
            tHeap = System.nanoTime() - start;

            System.out.printf("%-10d %-15d %-15d %-15d %-15d %-15d %-15d%n",
                    n, tBubble, tSelection, tInsertion, tMerge, tQuick, tHeap);
        }
    }
}
