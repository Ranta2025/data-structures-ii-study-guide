public class Sol10_CountingSort {

    public static void countingSort(int[] arr, int k) {
        int[] count = new int[k];
        for (int num : arr) count[num]++;

        for (int i = 0, idx = 0; i < k; i++) {
            while (count[i] > 0) {
                arr[idx++] = i;
                count[i]--;
            }
        }
    }

    public static void countingSortStable(int[] arr, int k) {
        int n = arr.length;
        int[] count = new int[k];
        int[] output = new int[n];

        for (int num : arr) count[num]++;

        for (int i = 1; i < k; i++) count[i] += count[i - 1];

        for (int i = n - 1; i >= 0; i--) {
            output[count[arr[i]] - 1] = arr[i];
            count[arr[i]]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 8, 3, 3, 1, 0, 5, 7, 6, 9, 2, 1, 4};
        int k = 10;

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        countingSortStable(arr, k);

        System.out.print("Después (estable): ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        int[] arr2 = {12, 5, 8, 12, 3, 5, 8, 1, 12, 3};
        int k2 = 13;
        countingSortStable(arr2, k2);
        System.out.print("Test 2: ");
        for (int n : arr2) System.out.print(n + " ");
        System.out.println();
    }
}
