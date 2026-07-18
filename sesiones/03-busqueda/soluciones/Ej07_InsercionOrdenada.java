public class Ej07_InsercionOrdenada {

    public static int buscarIndiceInsercion(int[] arr, int target) {
        int low = 0, high = arr.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 6};
        System.out.println(buscarIndiceInsercion(arr, 5)); // 2
        System.out.println(buscarIndiceInsercion(arr, 2)); // 1
        System.out.println(buscarIndiceInsercion(arr, 7)); // 4
        System.out.println(buscarIndiceInsercion(arr, 0)); // 0

        int[] arr2 = {1};
        System.out.println(buscarIndiceInsercion(arr2, 0)); // 0
        System.out.println(buscarIndiceInsercion(arr2, 2)); // 1
    }
}
