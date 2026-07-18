public class Ej04_BusquedaInterpolacion {

    public static int buscar(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high && target >= arr[low] && target <= arr[high]) {
            if (low == high) {
                return arr[low] == target ? low : -1;
            }

            int pos = low + ((target - arr[low]) * (high - low))
                     / (arr[high] - arr[low]);
            if (pos < low || pos > high) break;

            if (arr[pos] == target) {
                return pos;
            }

            if (arr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        System.out.println(buscar(arr, 10));   // 0
        System.out.println(buscar(arr, 100));  // 9
        System.out.println(buscar(arr, 50));   // 4
        System.out.println(buscar(arr, 55));   // -1

        int[] disparejo = {1, 2, 3, 4, 5, 100, 200, 300, 400, 500};
        System.out.println(buscar(disparejo, 100)); // 5
    }
}
