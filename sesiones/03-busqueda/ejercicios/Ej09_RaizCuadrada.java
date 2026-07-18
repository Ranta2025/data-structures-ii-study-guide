// Búsqueda binaria en una FUNCIÓN MONÓTONA.
// Encontrar la raíz cuadrada de un número sin usar Math.sqrt.
//
// Dado x >= 0, encontrar el entero r tal que r² <= x < (r+1)².
// Ej: raiz(16) → 4, raiz(17) → 4, raiz(24) → 4, raiz(25) → 5
//
// La función f(m) = m² es monótona creciente para m >= 0.
// Buscar el máximo m tal que m² <= x.

public class Ej09_RaizCuadrada {

    public static int raizCuadrada(int x) {
        // TODO: implementar usando búsqueda binaria
        return -1;
    }

    public static void main(String[] args) {
        int[] pruebas = {0, 1, 4, 8, 9, 15, 16, 17, 24, 25, 99, 100, 1000, 10000};
        for (int x : pruebas) {
            System.out.println("raiz(" + x + ") = " + raizCuadrada(x));
        }
        // Verificar con Math.sqrt
        System.out.println("\n¿Coincide con Math.sqrt?");
        for (int x : pruebas) {
            int esperado = (int) Math.sqrt(x);
            System.out.println(x + ": " + (raizCuadrada(x) == esperado ? "OK" : "ERROR"));
        }
    }
}
