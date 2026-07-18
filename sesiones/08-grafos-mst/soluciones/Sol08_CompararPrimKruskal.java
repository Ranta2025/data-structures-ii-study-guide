/**
 * Ej08 — Comparar Prim vs Kruskal — SOLUCION
 */
import java.util.*;

public class Sol08_CompararPrimKruskal {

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

    public static int primMatriz(int[][] grafo, int inicio) {
        int n = grafo.length;
        boolean[] enMST = new boolean[n];
        int[] pesoMinimo = new int[n];
        Arrays.fill(pesoMinimo, Integer.MAX_VALUE);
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
                if (!enMST[v] && grafo[u][v] != 0 && grafo[u][v] < pesoMinimo[v])
                    pesoMinimo[v] = grafo[u][v];
            }
        }
        int total = 0;
        for (int p : pesoMinimo) total += p;
        return total;
    }

    public static int kruskal(List<Arista> aristas, int V) {
        Collections.sort(aristas);
        UnionFind uf = new UnionFind(V);
        int pesoTotal = 0;
        int aristasAgregadas = 0;

        for (Arista a : aristas) {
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

    public static int[][] generarDenso(int V) {
        Random rand = new Random(42);
        int[][] grafo = new int[V][V];
        for (int i = 0; i < V; i++) {
            for (int j = i + 1; j < V; j++) {
                int peso = rand.nextInt(100) + 1;
                grafo[i][j] = peso;
                grafo[j][i] = peso;
            }
        }
        return grafo;
    }

    public static List<Arista> generarDisperso(int V) {
        Random rand = new Random(42);
        List<Arista> aristas = new ArrayList<>();
        for (int i = 1; i < V; i++) {
            int padre = rand.nextInt(i);
            aristas.add(new Arista(padre, i, rand.nextInt(100) + 1));
        }
        int extras = V;
        for (int i = 0; i < extras; i++) {
            int u = rand.nextInt(V);
            int v = rand.nextInt(V);
            if (u != v) {
                boolean existe = false;
                for (Arista a : aristas) {
                    if ((a.origen == u && a.destino == v) ||
                        (a.origen == v && a.destino == u)) {
                        existe = true;
                        break;
                    }
                }
                if (!existe)
                    aristas.add(new Arista(u, v, rand.nextInt(100) + 1));
            }
        }
        return aristas;
    }

    public static List<Arista> matrizALista(int[][] grafo) {
        int n = grafo.length;
        List<Arista> aristas = new ArrayList<>();
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if (grafo[i][j] != 0)
                    aristas.add(new Arista(i, j, grafo[i][j]));
        return aristas;
    }

    public static void main(String[] args) {
        System.out.println("Comparando Prim vs Kruskal...");
        System.out.println("V\tTipo\tPrim(ms)\tKruskal(ms)");

        int[] tamanos = {50, 100, 200};

        for (int V : tamanos) {
            int[][] denso = generarDenso(V);
            List<Arista> densoList = matrizALista(denso);

            long t1 = System.currentTimeMillis();
            int p1 = primMatriz(denso, 0);
            long t2 = System.currentTimeMillis();
            int k1 = kruskal(densoList, V);
            long t3 = System.currentTimeMillis();

            System.out.println(V + "\tDenso\t" + (t2 - t1) + "\t\t" + (t3 - t2));
            assert p1 == k1 : "Los MST deben tener el mismo peso";

            List<Arista> dispersoList = generarDisperso(V);
            int[][] dispersoMat = new int[V][V];
            for (Arista a : dispersoList) {
                dispersoMat[a.origen][a.destino] = a.peso;
                dispersoMat[a.destino][a.origen] = a.peso;
            }

            t1 = System.currentTimeMillis();
            int p2 = primMatriz(dispersoMat, 0);
            t2 = System.currentTimeMillis();
            int k2 = kruskal(dispersoList, V);
            t3 = System.currentTimeMillis();

            System.out.println(V + "\tDisperso\t" + (t2 - t1) + "\t\t" + (t3 - t2));
            if (p2 != -1) {
                assert p2 == k2 : "Los MST deben tener el mismo peso";
            }
        }

        System.out.println("(Analiza los resultados: cuando gana cada uno?)");
        System.out.println("OK");
    }
}
