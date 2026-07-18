// Implementar búsqueda por INTERPOLACIÓN.
// Fórmula: pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low])
// Requiere arreglo ordenado.
// CUIDADO: validar que target esté entre arr[low] y arr[high].

public class Ej04_BusquedaInterpolacion {

    public static int buscar(int[] arr, int target) {
        // TODO: implementar búsqueda por interpolación
        return -1;
    }

    public static void main(String[] args) {
        // Datos uniformemente distribuidos
        int[] arr = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        System.out.println(buscar(arr, 10));   // 0
        System.out.println(buscar(arr, 100));  // 9
        System.out.println(buscar(arr, 50));   // 4
        System.out.println(buscar(arr, 55));   // -1

        // Datos NO uniformes (la interpolación se vuelve más lenta)
        int[] disparejo = {1, 2, 3, 4, 5, 100, 200, 300, 400, 500};
        System.out.println(buscar(disparejo, 100)); // 5
    }
}
