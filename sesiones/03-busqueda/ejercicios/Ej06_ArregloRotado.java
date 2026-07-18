// Búsqueda binaria en un arreglo ORDENADO ROTADO.
// Ej: [4, 5, 6, 1, 2, 3] — está ordenado pero fue rotado.
// Encontrar un elemento en O(log n).
// Estrategia: encontrar el pivote (punto de rotación) con binaria,
// después hacer binaria en la mitad correspondiente.

public class Ej06_ArregloRotado {

    public static int buscar(int[] arr, int target) {
        // TODO: implementar búsqueda en arreglo rotado
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 1, 2, 3};
        System.out.println(buscar(arr, 4)); // 0
        System.out.println(buscar(arr, 6)); // 2
        System.out.println(buscar(arr, 1)); // 3
        System.out.println(buscar(arr, 2)); // 4
        System.out.println(buscar(arr, 7)); // -1

        int[] arr2 = {1, 2, 3, 4, 5}; // sin rotación
        System.out.println(buscar(arr2, 3)); // 2

        int[] arr3 = {1}; // un solo elemento
        System.out.println(buscar(arr3, 1)); // 0
        System.out.println(buscar(arr3, 2)); // -1
    }
}
