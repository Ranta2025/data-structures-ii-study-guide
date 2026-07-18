/**
 * Ej09 - Detectar si una arista especifica pertenece a algun MST
 *
 * Dificultad: ⭐⭐⭐⭐
 *
 * Dado un grafo conexo con pesos y una arista especifica (u, v, peso),
 * determinar si esa arista pertenece a ALGUN MST del grafo.
 *
 * IMPORTANTE: No construir TODO el MST. Usa la propiedad del corte.
 *
 * Estrategia con el teorema del corte:
 *   1. Considera todas las aristas con peso < pesoArista
 *   2. Conecta los vertices usando SOLO esas aristas mas chicas (Union-Find)
 *   3. Si despues de eso, u y v estan en la misma componente ->
 *      la arista NO esta en ningun MST (hay camino de aristas mas chicas)
 *   4. Si u y v estan en componentes diferentes ->
 *      la arista SI pertenece a algun MST (cruza el corte)
 */
import java.util.*;

public class Ej09_AristaEnMST {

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

    // TODO: implementar perteneceAlgunMST
    public static boolean perteneceAlgunMST(List<Arista> aristas, int V,
                                            int u, int v, int peso) {
        return false; // placeholder
    }

    public static void main(String[] args) {
        // Grafo de prueba
        // 0 --5-- 1
        // |       |
        // 2       3
        // |       |
        // 2 --4-- 3
        //     |
        //     1
        //     |
        //     4
        int V = 5;
        List<Arista> aristas = new ArrayList<>(Arrays.asList(
            new Arista(0, 1, 5),
            new Arista(0, 2, 1),
            new Arista(1, 3, 3),
            new Arista(2, 3, 4),
            new Arista(2, 4, 1),
            new Arista(3, 4, 2)
        ));

        // (0-2)=1: peso minimo de todas -> debe estar en algun MST
        assert perteneceAlgunMST(aristas, V, 0, 2, 1) :
            "(0-2)=1 debe estar en algun MST (es la mas chica)";
        System.out.println("(0-2)=1: SI");

        // (3-4)=2: hay un camino de aristas mas chicas (2-4=1 y 2-3=4, no)
        // En realidad (2-4)=1 y (2-3)=4, (3-4)=2 vs (2-4)+(2-3) darian 1+4=5 > 2
        // Entonces (3-4)=2 SI deberia estar en algun MST
        assert perteneceAlgunMST(aristas, V, 3, 4, 2) :
            "(3-4)=2 debe estar en algun MST";
        System.out.println("(3-4)=2: SI");

        // (0-1)=5: es la mas pesada del ciclo 0-2-3-1-0
        // las otras del ciclo son 1, 4, 3 (todas < 5) -> NO esta
        boolean r1 = perteneceAlgunMST(aristas, V, 0, 1, 5);
        System.out.println("(0-1)=5: " + (r1 ? "SI" : "NO"));
        // (1-3)=3: analizar si pertenece
        boolean r2 = perteneceAlgunMST(aristas, V, 1, 3, 3);
        System.out.println("(1-3)=3: " + (r2 ? "SI" : "NO"));

        System.out.println("✓ Ej09: Arista en MST OK");
    }
}
