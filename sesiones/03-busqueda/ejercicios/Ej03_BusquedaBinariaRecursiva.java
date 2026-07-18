// Implementar búsqueda binaria RECURSIVA.
// Caso base: low > high → no encontrado.
// Llamada recursiva: descartar mitad izquierda o derecha.

public class Ej03_BusquedaBinariaRecursiva {

    public static int buscar(int[] arr, int target, int low, int high) {
        // TODO: implementar búsqueda binaria recursiva
        return -1;
    }

    public static int buscar(int[] arr, int target) {
        return buscar(arr, target, 0, arr.length - 1);
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};
        System.out.println(buscar(arr, 8));   // 3
        System.out.println(buscar(arr, 2));   // 0
        System.out.println(buscar(arr, 20));  // 9
        System.out.println(buscar(arr, 7));   // -1
        System.out.println(buscar(arr, 99));  // -1
    }
}
