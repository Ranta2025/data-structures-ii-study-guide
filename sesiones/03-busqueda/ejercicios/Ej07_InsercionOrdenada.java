// Dado un arreglo ORDENADO y un target, encontrar el ÍNDICE
// donde debería insertarse para mantener el orden.
// Si el target ya existe, devolver el índice donde está.
// Ej: arr = [1, 3, 5, 6], target = 5 → 2
// Ej: arr = [1, 3, 5, 6], target = 2 → 1
// Ej: arr = [1, 3, 5, 6], target = 7 → 4
// Pista: es equivalente a lower_bound.

public class Ej07_InsercionOrdenada {

    public static int buscarIndiceInsercion(int[] arr, int target) {
        // TODO: implementar búsqueda de índice de inserción
        return -1;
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
