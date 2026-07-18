// Dado un arreglo ORDENADO con elementos repetidos,
// encontrar el PRIMER y ÚLTIMO índice de un valor.
// Si no existe, devolver [-1, -1].
// Ej: arr = [1, 2, 2, 2, 3, 4, 4, 5], target = 2 → [1, 3]
// Usar lower_bound y upper_bound con búsqueda binaria.

public class Ej05_PrimerUltimoIndice {

    public static int[] buscarRango(int[] arr, int target) {
        // TODO: devolver [primerIndice, ultimoIndice]
        return new int[]{-1, -1};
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
