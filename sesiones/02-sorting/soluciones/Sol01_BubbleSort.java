public class Sol01_BubbleSort {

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

    public static void main(String[] args) {
        int[] arr = {5, 1, 4, 2, 8, 0, 3, 6, 9, 7};

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        bubbleSort(arr);

        System.out.print("Después: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        int[] sorted = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        bubbleSort(sorted);
        System.out.print("Ya ordenado: ");
        for (int n : sorted) System.out.print(n + " ");
        System.out.println();
    }
}
