/**
 * Ej03 — Kruskal basico — SOLUCION
 */
import java.util.*;

public class Sol03_Kruskal {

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

    public static int kruskal(List<Arista> aristas, int V) {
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

        if (mst.size() != V - 1) return -1;

        int pesoTotal = 0;
        for (Arista a : mst) pesoTotal += a.peso;
        return pesoTotal;
    }

    public static void main(String[] args) {
        List<Arista> aristas = new ArrayList<>();
        aristas.add(new Arista(0, 1, 1));
        aristas.add(new Arista(0, 2, 2));
        aristas.add(new Arista(1, 3, 2));
        aristas.add(new Arista(2, 3, 3));
        aristas.add(new Arista(2, 4, 1));
        aristas.add(new Arista(3, 4, 3));

        int peso = kruskal(aristas, 5);
        assert peso == 6 : "MST debe pesar 6, pero dio " + peso;
        System.out.println("MST peso: " + peso);

        List<Arista> triangulo = new ArrayList<>();
        triangulo.add(new Arista(0, 1, 5));
        triangulo.add(new Arista(1, 2, 3));
        triangulo.add(new Arista(0, 2, 1));

        peso = kruskal(triangulo, 3);
        assert peso == 4 : "MST debe pesar 1+3=4, pero dio " + peso;
        System.out.println("Triangulo MST peso: " + peso);

        List<Arista> disconexo = new ArrayList<>();
        disconexo.add(new Arista(0, 1, 1));
        disconexo.add(new Arista(2, 3, 2));
        peso = kruskal(disconexo, 4);
        assert peso == -1 : "Grafo disconexo debe devolver -1, pero dio " + peso;
        System.out.println("Disconexo: " + peso + " (correcto)");

        System.out.println("OK");
    }
}
