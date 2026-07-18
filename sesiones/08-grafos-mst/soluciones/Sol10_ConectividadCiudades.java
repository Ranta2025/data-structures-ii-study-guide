/**
 * Ej10 — Problema de conectividad de ciudades — SOLUCION
 *
 * Aplicacion directa de MST: conectar todas las ciudades al menor costo posible.
 */
import java.util.*;

public class Sol10_ConectividadCiudades {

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

    public static int conectarCiudades(int[][] costos) {
        int n = costos.length;
        if (n == 0) return 0;

        List<Arista> aristas = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (costos[i][j] > 0) {
                    aristas.add(new Arista(i, j, costos[i][j]));
                }
            }
        }

        Collections.sort(aristas);
        UnionFind uf = new UnionFind(n);
        int pesoTotal = 0;
        int aristasAgregadas = 0;

        for (Arista a : aristas) {
            if (uf.find(a.origen) != uf.find(a.destino)) {
                uf.union(a.origen, a.destino);
                pesoTotal += a.peso;
                aristasAgregadas++;
                if (aristasAgregadas == n - 1) break;
            }
        }

        if (aristasAgregadas != n - 1) return -1;
        return pesoTotal;
    }

    public static void main(String[] args) {
        int[][] costos = {
            {0, 10, 5, 0, 0},
            {10, 0, 8, 3, 0},
            {5, 8, 0, 4, 12},
            {0, 3, 4, 0, 6},
            {0, 0, 12, 6, 0}
        };
        int total = conectarCiudades(costos);
        assert total == 18 : "Costo minimo debe ser 18, pero dio " + total;
        System.out.println("Costo total (5 ciudades): $" + total);

        int[][] incompleta = {
            {0, 5, 0},
            {5, 0, 0},
            {0, 0, 0}
        };
        int total2 = conectarCiudades(incompleta);
        assert total2 == -1 : "Red incompleta debe devolver -1, pero dio " + total2;
        System.out.println("Red incompleta: " + total2 + " (correcto)");

        int[][] dos = {
            {0, 7},
            {7, 0}
        };
        int total3 = conectarCiudades(dos);
        assert total3 == 7 : "2 ciudades deben costar 7, pero dio " + total3;
        System.out.println("2 ciudades: $" + total3);

        int[][] triangulo = {
            {0, 10, 20},
            {10, 0, 5},
            {20, 5, 0}
        };
        int total4 = conectarCiudades(triangulo);
        assert total4 == 15 : "Triangulo debe costar 10+5=15, pero dio " + total4;
        System.out.println("Triangulo: $" + total4);

        int[][] red = {
            {0, 0, 7, 0, 0, 3},
            {0, 0, 0, 5, 0, 2},
            {7, 0, 0, 0, 4, 0},
            {0, 5, 0, 0, 6, 1},
            {0, 0, 4, 6, 0, 0},
            {3, 2, 0, 1, 0, 0}
        };
        int total5 = conectarCiudades(red);
        System.out.println("Red 6 ciudades: $" + total5);

        System.out.println("OK");
    }
}
