/**
 * Ej07 — Second-Best MST — SOLUCION
 */
import java.util.*;

public class Sol07_SecondBestMST {

    static class Arista implements Comparable<Arista> {
        int origen, destino, peso;
        Arista(int origen, int destino, int peso) {
            this.origen = origen;
            this.destino = destino;
            this.peso = peso;
        }
        @Override
        public int compareTo(Arista otra) {
            return Integer.compare(this.peso, otra.peso);
        }
    }

    static class UnionFind {
        int[] padre, rango;
        UnionFind(int n) {
            padre = new int[n];
            rango = new int[n];
            for (int i = 0; i < n; i++) padre[i] = i;
        }
        int find(int x) {
            if (padre[x] != x) padre[x] = find(padre[x]);
            return padre[x];
        }
        void union(int a, int b) {
            int raizA = find(a), raizB = find(b);
            if (raizA == raizB) return;
            if (rango[raizA] < rango[raizB]) padre[raizA] = raizB;
            else if (rango[raizA] > rango[raizB]) padre[raizB] = raizA;
            else { padre[raizB] = raizA; rango[raizA]++; }
        }
    }

    public static int kruskalConProhibida(List<Arista> aristas, int V, Arista prohibida) {
        Collections.sort(aristas);
        UnionFind uf = new UnionFind(V);
        int pesoTotal = 0;
        int aristasAgregadas = 0;

        for (Arista a : aristas) {
            if (prohibida != null &&
                a.origen == prohibida.origen &&
                a.destino == prohibida.destino &&
                a.peso == prohibida.peso) continue;

            if (uf.find(a.origen) != uf.find(a.destino)) {
                uf.union(a.origen, a.destino);
                pesoTotal += a.peso;
                aristasAgregadas++;
                if (aristasAgregadas == V - 1) break;
            }
        }

        if (aristasAgregadas != V - 1) return -1;
        return pesoTotal;
    }

    public static List<Arista> encontrarMST(List<Arista> aristas, int V) {
        Collections.sort(aristas);
        UnionFind uf = new UnionFind(V);
        List<Arista> mst = new ArrayList<>();

        for (Arista a : aristas) {
            if (uf.find(a.origen) != uf.find(a.destino)) {
                mst.add(a);
                uf.union(a.origen, a.destino);
                if (mst.size() == V - 1) break;
            }
        }
        return mst;
    }

    public static int secondBestMST(List<Arista> aristas, int V) {
        if (V <= 2) return -1;

        List<Arista> mst = encontrarMST(aristas, V);
        if (mst.size() != V - 1) return -1;

        int pesoMST = 0;
        for (Arista a : mst) pesoMST += a.peso;

        int mejorSecond = Integer.MAX_VALUE;
        for (Arista prohibida : mst) {
            int peso = kruskalConProhibida(aristas, V, prohibida);
            if (peso >= pesoMST && peso < mejorSecond) {
                mejorSecond = peso;
            }
        }

        return mejorSecond == Integer.MAX_VALUE ? -1 : mejorSecond;
    }

    public static void main(String[] args) {
        List<Arista> aristas1 = new ArrayList<>(Arrays.asList(
            new Arista(0, 1, 1),
            new Arista(0, 2, 2),
            new Arista(1, 2, 3)
        ));
        int sb1 = secondBestMST(aristas1, 3);
        assert sb1 == 4 : "Second-best debe ser 4, pero dio " + sb1;
        System.out.println("Second-best (triangulo unico): " + sb1);

        List<Arista> aristas2 = new ArrayList<>(Arrays.asList(
            new Arista(0, 1, 1),
            new Arista(0, 2, 1),
            new Arista(1, 2, 1)
        ));
        int sb2 = secondBestMST(aristas2, 3);
        assert sb2 == 2 : "Second-best debe ser 2 (hay multiples MSTs con el mismo peso), pero dio " + sb2;
        System.out.println("Second-best (multiples MSTs): " + sb2);

        List<Arista> aristas3 = new ArrayList<>(Arrays.asList(
            new Arista(0, 1, 1), new Arista(0, 2, 2),
            new Arista(1, 3, 2), new Arista(2, 3, 3),
            new Arista(2, 4, 1), new Arista(3, 4, 3)
        ));
        int sb3 = secondBestMST(aristas3, 5);
        System.out.println("Second-best (grafo 5 vertices): " + sb3);
        assert sb3 == 7 || sb3 == 6 : "Second-best debe ser 6 o 7, pero dio " + sb3;

        System.out.println("OK");
    }
}
