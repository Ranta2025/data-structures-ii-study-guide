public class Ej05_PrimerUltimoIndice {

    public static int lowerBound(int[] arr, int target) {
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

    public static int upperBound(int[] arr, int target) {
        int low = 0, high = arr.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    public static int[] buscarRango(int[] arr, int target) {
        int primero = lowerBound(arr, target);
        if (primero == arr.length || arr[primero] != target) {
            return new int[]{-1, -1};
        }
        int ultimo = upperBound(arr, target) - 1;
        return new int[]{primero, ultimo};
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 3, 4, 4, 5};

        int[] r1 = buscarRango(arr, 2);
        System.out.println("Rango del 2: [" + r1[0] + ", " + r1[1] + "]"); // [1, 3]

        int[] r2 = buscarRango(arr, 4);
        System.out.println("Rango del 4: [" + r2[0] + ", " + r2[1] + "]"); // [5, 6]

        int[] r3 = buscarRango(arr, 6);
        System.out.println("Rango del 6: [" + r3[0] + ", " + r3[1] + "]"); // [-1, -1]
    }
}
