/**
 * Ej03: Dijkstra Genérico con tipos numéricos (⭐⭐⭐⭐)
 *
 * Implementar Dijkstra de forma genérica para que funcione con
 * cualquier tipo de peso numérico (int, long, double).
 *
 * La idea es que el algoritmo sea exactamente el mismo, pero usando
 * genéricos de Java con <T extends Number & Comparable<T>>.
 *
 * Restricciones:
 *   - Los pesos deben ser comparables (para la PriorityQueue)
 *   - Se necesita un valor "infinito" y un "cero" del tipo T
 *   - La suma debe funcionar (hay que usar .doubleValue() o similar)
 *
 * NOTA: En Java no podés sumar genéricamente con T. Una solución
 * práctica es que el método reciba un operador de suma o que
 * internamente convierta a double. Acá vas a usar Double internamente
 * para no complicar con NumberUtils raros.
 *
 * Pistas:
 *   - PriorityQueue<Vertex<T>> donde Vertex<T> implementa Comparable
 *   - dist[] como arreglo de Double (o T[])
 *   - El método recibe un java.util.function.BinaryOperator<T> para sumar
 *
 * CASOS BORDE:
 *   - Peso muy grande (cercano a infinito)
 *   - Overflow al sumar (usá double para mitigar)
 *   - Vértice aislado (grado 0)
 */
public class Ej03_DijkstraGenerico<T extends Number & Comparable<T>> {

    static class Arista<T> {
        int destino;
        T peso;

        Arista(int destino, T peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    /**
     * Dijkstra genérico. Recibe un BinaryOperator<T> para sumar pesos.
     * Retorna Double[] para simplificar (evita problemas de arreglos genéricos).
     * Pista: usá PriorityQueue<double[]> adentro.
     */
    public static <T extends Number & Comparable<T>> Double[] dijkstra(
            int origen,
            java.util.List<java.util.List<Arista<T>>> grafo,
            java.util.function.BinaryOperator<T> sumador) {

        int n = grafo.size();
        // TODO: implementar Dijkstra genérico
        return null;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // Probar con Integer
        int n = 4;
        java.util.List<java.util.List<Arista<Integer>>> grafoInt = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) grafoInt.add(new java.util.ArrayList<>());

        grafoInt.get(0).add(new Arista<>(1, 3));
        grafoInt.get(0).add(new Arista<>(2, 5));
        grafoInt.get(1).add(new Arista<>(2, 1));
        grafoInt.get(1).add(new Arista<>(3, 7));
        grafoInt.get(2).add(new Arista<>(3, 2));

        Double[] distInt = dijkstra(0, grafoInt, (a, b) -> a + b);

        System.out.println("=== Ej03: Dijkstra Genérico ===");
        for (int i = 0; i < n; i++) {
            String d = (distInt[i] == Double.MAX_VALUE) ? "INF" : String.valueOf(distInt[i]);
            System.out.println("dist[0→" + i + "] = " + d);
        }

        boolean ok = distInt[0] == 0 && distInt[1] == 3
                && distInt[2] == 4 && distInt[3] == 6;
        System.out.println(ok ? "✓ OK" : "✗ ERROR");

        // Probar con Double
        java.util.List<java.util.List<Arista<Double>>> grafoDouble = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) grafoDouble.add(new java.util.ArrayList<>());

        grafoDouble.get(0).add(new Arista<>(1, 2.5));
        grafoDouble.get(0).add(new Arista<>(2, 1.3));
        grafoDouble.get(1).add(new Arista<>(3, 4.2));
        grafoDouble.get(2).add(new Arista<>(3, 3.1));

        Double[] distDouble = dijkstra(0, grafoDouble, (a, b) -> a + b);
        System.out.println("\nCon Double:");
        for (int i = 0; i < n; i++) {
            String d = (distDouble[i] == Double.MAX_VALUE) ? "INF" : String.valueOf(distDouble[i]);
            System.out.println("dist[0→" + i + "] = " + d);
        }
    }
}
