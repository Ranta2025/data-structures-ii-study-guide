/**
 * Ej05 — Prim para grafo DISPERSO (con lista de adyacencia + PriorityQueue) — SOLUCION
 */
import java.util.*;

public class Sol05_PrimDisperso {

    static class Arista {
        int destino, peso;
        Arista(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    public static int primMST(List<List<Arista>> grafo, int inicio) {
        int n = grafo.size();
        boolean[] enMST = new boolean[n];
        PriorityQueue<Arista> pq = new PriorityQueue<>((a, b) -> a.peso - b.peso);

        enMST[inicio] = true;
        for (Arista a : grafo.get(inicio))
            pq.offer(a);

        int pesoTotal = 0;
        int aristasAgregadas = 0;

        while (!pq.isEmpty() && aristasAgregadas < n - 1) {
            Arista a = pq.poll();
            if (enMST[a.destino]) continue;

            enMST[a.destino] = true;
            pesoTotal += a.peso;
            aristasAgregadas++;

            for (Arista sig : grafo.get(a.destino))
                if (!enMST[sig.destino])
                    pq.offer(sig);
        }

        if (aristasAgregadas != n - 1) return -1;
        return pesoTotal;
    }

    public static void main(String[] args) {
        int V = 6;
        List<List<Arista>> grafo = new ArrayList<>();
        for (int i = 0; i < V; i++) grafo.add(new ArrayList<>());

        grafo.get(0).add(new Arista(1, 1));
        grafo.get(1).add(new Arista(0, 1));
        grafo.get(0).add(new Arista(2, 2));
        grafo.get(2).add(new Arista(0, 2));
        grafo.get(1).add(new Arista(3, 3));
        grafo.get(3).add(new Arista(1, 3));
        grafo.get(2).add(new Arista(3, 4));
        grafo.get(3).add(new Arista(2, 4));
        grafo.get(2).add(new Arista(4, 5));
        grafo.get(4).add(new Arista(2, 5));
        grafo.get(4).add(new Arista(5, 6));
        grafo.get(5).add(new Arista(4, 6));

        int peso = primMST(grafo, 0);
        assert peso == 17 : "MST debe pesar 17, pero dio " + peso;
        System.out.println("MST peso (inicio=0): " + peso);

        int peso2 = primMST(grafo, 4);
        assert peso2 == 17 : "MST no depende del inicio, pero dio " + peso2;
        System.out.println("MST peso (inicio=4): " + peso2);

        List<List<Arista>> g2 = new ArrayList<>();
        g2.add(new ArrayList<>());
        g2.add(new ArrayList<>());
        g2.get(0).add(new Arista(1, 10));
        g2.get(1).add(new Arista(0, 10));

        int peso3 = primMST(g2, 0);
        assert peso3 == 10 : "MST de 2 vertices debe pesar 10, pero dio " + peso3;
        System.out.println("2 vertices: " + peso3);

        System.out.println("OK");
    }
}
