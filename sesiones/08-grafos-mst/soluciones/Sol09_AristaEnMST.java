/**
 * Ej09 — Detectar si una arista especifica pertenece a algun MST — SOLUCION
 *
 * Estrategia: usar el teorema del corte.
 * 1. Conectar con Union-Find todas las aristas con peso < pesoArista
 * 2. Si u y v quedan en la misma componente -> NO pertenece a ningun MST
 *    (porque hay camino de aristas mas chicas entre ellos)
 * 3. Si u y v estan en diferentes componentes -> SI pertenece a algun MST
 *    (es la arista mas chica que cruza ese corte)
 */
import java.util.*;

public class Sol09_AristaEnMST {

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

    public static boolean perteneceAlgunMST(List<Arista> aristas, int V,
                                            int u, int v, int peso) {
        UnionFind uf = new UnionFind(V);

        for (Arista a : aristas) {
            if (a.peso < peso) {
                uf.union(a.origen, a.destino);
            }
        }

        return uf.find(u) != uf.find(v);
    }

    public static void main(String[] args) {
        int V = 5;
        List<Arista> aristas = new ArrayList<>(Arrays.asList(
            new Arista(0, 1, 5),
            new Arista(0, 2, 1),
            new Arista(1, 3, 3),
            new Arista(2, 3, 4),
            new Arista(2, 4, 1),
            new Arista(3, 4, 2)
        ));

        assert perteneceAlgunMST(aristas, V, 0, 2, 1) :
            "(0-2)=1 debe estar en algun MST";
        System.out.println("(0-2)=1: SI");

        assert perteneceAlgunMST(aristas, V, 3, 4, 2) :
            "(3-4)=2 debe estar en algun MST";
        System.out.println("(3-4)=2: SI");

        boolean r1 = perteneceAlgunMST(aristas, V, 0, 1, 5);
        System.out.println("(0-1)=5: " + (r1 ? "SI" : "NO"));

        boolean r2 = perteneceAlgunMST(aristas, V, 1, 3, 3);
        System.out.println("(1-3)=3: " + (r2 ? "SI" : "NO"));

        System.out.println("OK");
    }
}
