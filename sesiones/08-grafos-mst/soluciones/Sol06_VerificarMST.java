/**
 * Ej06 — Verificar que un conjunto de aristas forma un MST valido — SOLUCION
 */
import java.util.*;

public class Sol06_VerificarMST {

    static class Arista {
        int origen, destino, peso;
        Arista(int origen, int destino, int peso) {
            this.origen = origen;
            this.destino = destino;
            this.peso = peso;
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

    public static boolean verificarMST(List<List<Arista>> grafo,
                                        List<Arista> candidatas,
                                        int V) {
        if (candidatas.size() != V - 1) return false;

        Set<String> aristasEnGrafo = new HashSet<>();
        for (List<Arista> lista : grafo) {
            for (Arista a : lista) {
                String clave = Math.min(a.origen, a.destino) + "-" +
                               Math.max(a.origen, a.destino);
                aristasEnGrafo.add(clave);
            }
        }

        UnionFind uf = new UnionFind(V);
        for (Arista a : candidatas) {
            String clave = Math.min(a.origen, a.destino) + "-" +
                           Math.max(a.origen, a.destino);
            if (!aristasEnGrafo.contains(clave)) return false;
            if (uf.find(a.origen) == uf.find(a.destino)) return false;
            uf.union(a.origen, a.destino);
        }

        return true;
    }

    public static List<List<Arista>> construirGrafo(int V, List<Arista> aristas) {
        List<List<Arista>> grafo = new ArrayList<>();
        for (int i = 0; i < V; i++) grafo.add(new ArrayList<>());
        for (Arista a : aristas) {
            grafo.get(a.origen).add(new Arista(a.origen, a.destino, a.peso));
            grafo.get(a.destino).add(new Arista(a.destino, a.origen, a.peso));
        }
        return grafo;
    }

    public static void main(String[] args) {
        int V = 6;
        List<Arista> todas = new ArrayList<>(Arrays.asList(
            new Arista(0, 1, 4), new Arista(0, 5, 2),
            new Arista(1, 2, 6), new Arista(1, 5, 3),
            new Arista(2, 3, 5), new Arista(2, 5, 1),
            new Arista(3, 4, 7), new Arista(3, 5, 8),
            new Arista(4, 5, 9)
        ));
        List<List<Arista>> grafo = construirGrafo(V, todas);

        List<Arista> buenMST = new ArrayList<>(Arrays.asList(
            new Arista(2, 5, 1), new Arista(0, 5, 2),
            new Arista(1, 5, 3), new Arista(2, 3, 5),
            new Arista(3, 4, 7)
        ));
        assert verificarMST(grafo, buenMST, V) : "Este conjunto debe ser un MST valido";
        System.out.println("Buen MST: OK");

        List<Arista> ciclo = new ArrayList<>(Arrays.asList(
            new Arista(2, 5, 1), new Arista(0, 5, 2),
            new Arista(1, 5, 3), new Arista(0, 1, 4),
            new Arista(3, 5, 5), new Arista(3, 4, 7)
        ));
        assert !verificarMST(grafo, ciclo, V) : "6 aristas para V=6 debe ser invalido";
        System.out.println("Demasiadas aristas: OK");

        List<Arista> conCiclo = new ArrayList<>(Arrays.asList(
            new Arista(2, 5, 1), new Arista(0, 5, 2),
            new Arista(1, 5, 3), new Arista(0, 1, 4),
            new Arista(3, 5, 8)
        ));
        assert !verificarMST(grafo, conCiclo, V) : "Con ciclo debe ser invalido";
        System.out.println("Con ciclo: OK");

        List<Arista> disconexo = new ArrayList<>(Arrays.asList(
            new Arista(2, 5, 1), new Arista(0, 5, 2),
            new Arista(1, 5, 3), new Arista(0, 1, 4)
        ));
        assert !verificarMST(grafo, disconexo, V) : "Disconexo debe ser invalido";
        System.out.println("Disconexo: OK");

        System.out.println("OK");
    }
}
