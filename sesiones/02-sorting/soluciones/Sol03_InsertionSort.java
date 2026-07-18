public class Sol03_InsertionSort {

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

    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7, 1, 9, 3, 2};

        System.out.print("Antes: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        insertionSort(arr);

        System.out.print("Después: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        int[] casiOrdenado = {1, 2, 3, 5, 4, 6, 7, 8, 10, 9};
        insertionSort(casiOrdenado);
        System.out.print("Casi ordenado: ");
        for (int n : casiOrdenado) System.out.print(n + " ");
        System.out.println();
    }
}
