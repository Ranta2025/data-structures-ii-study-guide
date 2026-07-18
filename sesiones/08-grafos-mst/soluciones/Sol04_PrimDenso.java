/**
 * Ej04 — Prim para grafo DENSO (con matriz de adyacencia) — SOLUCION
 */
public class Sol04_PrimDenso {

    public static int primMST(int[][] grafo, int inicio) {
        int n = grafo.length;
        boolean[] enMST = new boolean[n];
        int[] pesoMinimo = new int[n];
        java.util.Arrays.fill(pesoMinimo, Integer.MAX_VALUE);
        pesoMinimo[inicio] = 0;

        for (int i = 0; i < n; i++) {
            int u = -1;
            int min = Integer.MAX_VALUE;
            for (int v = 0; v < n; v++) {
                if (!enMST[v] && pesoMinimo[v] < min) {
                    min = pesoMinimo[v];
                    u = v;
                }
            }

            if (u == -1) return -1;
            enMST[u] = true;

            for (int v = 0; v < n; v++) {
                if (!enMST[v] && grafo[u][v] != 0 && grafo[u][v] < pesoMinimo[v]) {
                    pesoMinimo[v] = grafo[u][v];
                }
            }
        }

        int pesoTotal = 0;
        for (int p : pesoMinimo) pesoTotal += p;
        return pesoTotal;
    }

    public static void main(String[] args) {
        int[][] grafo = {
            {0, 4, 0, 0, 0, 2},
            {4, 0, 6, 0, 0, 3},
            {0, 6, 0, 5, 0, 1},
            {0, 0, 5, 0, 7, 8},
            {0, 0, 0, 7, 0, 9},
            {2, 3, 1, 8, 9, 0}
        };

        int peso = primMST(grafo, 0);
        assert peso == 18 : "MST debe pesar 18, pero dio " + peso;
        System.out.println("MST peso (inicio=0): " + peso);

        int peso2 = primMST(grafo, 3);
        assert peso2 == 18 : "El MST no depende del inicio, pero dio " + peso2;
        System.out.println("MST peso (inicio=3): " + peso2);

        int[][] triangulo = {
            {0, 5, 1},
            {5, 0, 3},
            {1, 3, 0}
        };
        int peso3 = primMST(triangulo, 0);
        assert peso3 == 4 : "MST triangulo debe pesar 4, pero dio " + peso3;
        System.out.println("Triangulo: " + peso3);

        System.out.println("OK");
    }
}
