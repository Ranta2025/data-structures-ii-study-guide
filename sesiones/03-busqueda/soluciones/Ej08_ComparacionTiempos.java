import java.util.Random;
import java.util.Arrays;

public class Ej08_ComparacionTiempos {

    public static int busquedaLineal(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public static int busquedaBinaria(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static int busquedaInterpolacion(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high && target >= arr[low] && target <= arr[high]) {
            if (low == high) return arr[low] == target ? low : -1;
            int pos = low + ((target - arr[low]) * (high - low))
                     / (arr[high] - arr[low]);
            if (pos < low || pos > high) break;
            if (arr[pos] == target) return pos;
            if (arr[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] tamanos = {100, 1000, 10000, 100000};
        Random rand = new Random(42);

        System.out.println("Comparación de tiempos de búsqueda");
        System.out.println("==================================");
        System.out.printf("%-10s %-15s %-15s %-20s%n", "n", "Lineal (ns)", "Binaria (ns)", "Interpolación (ns)");
        System.out.println("-------------------------------------------------------------");

        for (int n : tamanos) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = rand.nextInt(n * 10);
            }
            Arrays.sort(arr);

            int target = arr[n - 1]; // peor caso para lineal (último elemento)
            int dummy;

            long start = System.nanoTime();
            dummy = busquedaLineal(arr, target);
            long tLineal = System.nanoTime() - start;

            start = System.nanoTime();
            dummy = busquedaBinaria(arr, target);
            long tBinaria = System.nanoTime() - start;

            start = System.nanoTime();
            dummy = busquedaInterpolacion(arr, target);
            long tInterp = System.nanoTime() - start;

            System.out.printf("%-10d %-15d %-15d %-20d%n", n, tLineal, tBinaria, tInterp);
        }
    }
}
