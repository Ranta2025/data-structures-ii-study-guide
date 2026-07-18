/**
 * Ej10: Arreglos disjuntos (⭐⭐⭐⭐⭐)
 *
 * Dados dos arreglos de enteros, determinar si tienen ALGÚN elemento
 * en común. Devolver el primer elemento común, o -1 si son disjuntos.
 *
 * Métodos a implementar:
 *   - int primerElementoComun(int[] a, int[] b): devuelve el primer
 *     elemento de 'a' que también está en 'b', o -1 si no hay
 *   - boolean sonDisjuntos(int[] a, int[] b): true si NO comparten
 *     ningún elemento
 *
 * Pistas:
 *   - Poné todos los elementos de 'a' en un HashSet<Integer>
 *   - Recorré 'b' y verificá contains() → O(n + m)
 *   - Sin HashSet sería O(n*m) — ¡enorme diferencia!
 *
 * CASOS BORDE:
 *   - Arreglo(s) vacío(s)
 *   - Un solo elemento en común
 *   - Todos los elementos en común
 *   - Elementos repetidos dentro del mismo arreglo
 *   - Arreglos muy grandes vs muy chicos
 */
public class Ej10_ArreglosDisjuntos {

    public static int primerElementoComun(int[] a, int[] b) {
        // TODO
        return -1;
    }

    public static boolean sonDisjuntos(int[] a, int[] b) {
        // TODO
        return true;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // TODO: probar con casos conocidos
        // Ej: a = {1, 2, 3}, b = {4, 5, 6} → disjuntos
        // Ej: a = {1, 2, 3}, b = {3, 4, 5} → común = 3
        // Ej: a = {}, b = {1, 2} → disjuntos
        // Ej: a = {5, 5, 5}, b = {1, 5} → común = 5
        System.out.println("Ej10: Arreglos disjuntos");
    }
}
