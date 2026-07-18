public class Ej06_ArregloRotado {

    public static int buscar(int[] arr, int target) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            // La mitad izquierda está ordenada
            if (arr[low] <= arr[mid]) {
                if (target >= arr[low] && target < arr[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            // La mitad derecha está ordenada
            else {
                if (target > arr[mid] && target <= arr[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 1, 2, 3};
        System.out.println(buscar(arr, 4)); // 0
        System.out.println(buscar(arr, 6)); // 2
        System.out.println(buscar(arr, 1)); // 3
        System.out.println(buscar(arr, 2)); // 4
        System.out.println(buscar(arr, 7)); // -1

        int[] arr2 = {1, 2, 3, 4, 5};
        System.out.println(buscar(arr2, 3)); // 2

        int[] arr3 = {1};
        System.out.println(buscar(arr3, 1)); // 0
        System.out.println(buscar(arr3, 2)); // -1
    }
}
