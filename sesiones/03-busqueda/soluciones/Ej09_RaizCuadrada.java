public class Ej09_RaizCuadrada {

    public static int raizCuadrada(int x) {
        if (x < 0) throw new IllegalArgumentException("No soportamos imaginarios (todavía)");
        if (x == 0 || x == 1) return x;

        int low = 0, high = x;
        int resultado = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // mid * mid puede hacer overflow con ints grandes
            // usamos long o dividimos para evitarlo
            if (mid <= x / mid) {
                resultado = mid;      // mid es candidato válido
                low = mid + 1;        // probamos con uno más grande
            } else {
                high = mid - 1;       // mid² es muy grande, bajamos
            }
        }

        return resultado;
    }

    public static void main(String[] args) {
        int[] pruebas = {0, 1, 4, 8, 9, 15, 16, 17, 24, 25, 99, 100, 1000, 10000};
        for (int x : pruebas) {
            System.out.println("raiz(" + x + ") = " + raizCuadrada(x));
        }

        System.out.println("\n¿Coincide con Math.sqrt?");
        boolean todosOk = true;
        for (int x : pruebas) {
            int esperado = (int) Math.sqrt(x);
            boolean ok = raizCuadrada(x) == esperado;
            System.out.println(x + ": " + (ok ? "OK" : "ERROR (esperado " + esperado + ")"));
            if (!ok) todosOk = false;
        }
        System.out.println("\n" + (todosOk ? "TODO OK" : "HAY ERRORES"));
    }
}
