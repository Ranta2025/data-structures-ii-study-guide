import java.util.*;

/**
 * Ej10: Arreglos disjuntos (⭐⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Determina si dos arreglos comparten algún elemento.
 * Usa HashSet para lograr O(n + m).
 */
public class Ej10_ArreglosDisjuntos {

    public static int primerElementoComun(int[] a, int[] b) {
        if (a == null || b == null || a.length == 0 || b.length == 0) {
            return -1;
        }

        Set<Integer> set = new HashSet<>();
        for (int n : a) set.add(n);

        for (int n : b) {
            if (set.contains(n)) return n;
        }

        return -1;
    }

    public static boolean sonDisjuntos(int[] a, int[] b) {
        return primerElementoComun(a, b) == -1;
    }

    public static void main(String[] args) {
        // Caso 1: arreglos disjuntos
        assert sonDisjuntos(new int[]{1, 2, 3}, new int[]{4, 5, 6});
        assert primerElementoComun(new int[]{1, 2, 3}, new int[]{4, 5, 6}) == -1;

        // Caso 2: tienen elemento común
        assert !sonDisjuntos(new int[]{1, 2, 3}, new int[]{3, 4, 5});
        assert primerElementoComun(new int[]{1, 2, 3}, new int[]{3, 4, 5}) == 3;

        // Caso 3: primer arreglo vacío
        assert sonDisjuntos(new int[]{}, new int[]{1, 2});
        assert primerElementoComun(new int[]{}, new int[]{1, 2}) == -1;

        // Caso 4: segundo arreglo vacío
        assert sonDisjuntos(new int[]{1, 2}, new int[]{});
        assert primerElementoComun(new int[]{1, 2}, new int[]{}) == -1;

        // Caso 5: repetidos en 'a'
        assert primerElementoComun(new int[]{5, 5, 5}, new int[]{1, 5}) == 5;

        // Caso 6: repetidos en 'b'
        assert primerElementoComun(new int[]{1, 2}, new int[]{3, 2, 2, 2}) == 2;

        // Caso 7: todos comunes
        assert !sonDisjuntos(new int[]{1, 2, 3}, new int[]{1, 2, 3});
        assert primerElementoComun(new int[]{1, 2, 3}, new int[]{1, 2, 3}) == 1;

        // Caso 8: números negativos
        assert primerElementoComun(new int[]{-1, -2, -3}, new int[]{-3, 0, 5}) == -3;

        // Caso 9: null
        assert sonDisjuntos(null, new int[]{1, 2});
        assert primerElementoComun(null, new int[]{1, 2}) == -1;

        System.out.println("Ej10: Arreglos disjuntos SOLUCIÓN OK");
    }
}
