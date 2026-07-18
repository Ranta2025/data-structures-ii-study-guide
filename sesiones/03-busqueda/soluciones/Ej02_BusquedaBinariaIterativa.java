public class Ej02_BusquedaBinariaIterativa {

    public static int buscar(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};
        System.out.println(buscar(arr, 7));   // 3
        System.out.println(buscar(arr, 1));   // 0
        System.out.println(buscar(arr, 19));  // 9
        System.out.println(buscar(arr, 2));   // -1
        System.out.println(buscar(arr, 20));  // -1
    }
}
