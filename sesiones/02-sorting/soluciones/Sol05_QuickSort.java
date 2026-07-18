public class Sol05_QuickSort {

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int randomPivot = low + (int)(Math.random() * (high - low + 1));
        int temp = arr[randomPivot];
        arr[randomPivot] = arr[high];
        arr[high] = temp;

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int swap = arr[i];
                arr[i] = arr[j];
                arr[j] = swap;
            }
        }

        int swap = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = swap;

        return i + 1;
    }

    public static void main(String[] args) {
        int[] arr = {10, 7, 8, 9, 1, 5, 3, 2, 4, 6};

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        quickSort(arr, 0, arr.length - 1);

        System.out.print("Después: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        int[] sorted = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        quickSort(sorted, 0, sorted.length - 1);
        System.out.print("Sorted: ");
        for (int n : sorted) System.out.print(n + " ");
        System.out.println();
    }
}
