/**
 * Ej02 — Union-Find CON Path Compression y Union by Rank — SOLUCION
 */
public class Sol02_UnionFindOptimizado {

    static class UnionFindOptimizado {
        int[] padre;
        int[] rango;

        public UnionFindOptimizado(int n) {
            padre = new int[n];
            rango = new int[n];
            for (int i = 0; i < n; i++) padre[i] = i;
        }

        public int find(int x) {
            if (padre[x] != x)
                padre[x] = find(padre[x]);
            return padre[x];
        }

        public void union(int a, int b) {
            int raizA = find(a), raizB = find(b);
            if (raizA == raizB) return;
            if (rango[raizA] < rango[raizB])
                padre[raizA] = raizB;
            else if (rango[raizA] > rango[raizB])
                padre[raizB] = raizA;
            else {
                padre[raizB] = raizA;
                rango[raizA]++;
            }
        }

        public boolean mismosConjunto(int a, int b) {
            return find(a) == find(b);
        }

        public int getRango(int x) {
            return rango[x];
        }
    }

    public static void main(String[] args) {
        UnionFindOptimizado uf = new UnionFindOptimizado(10);

        assert uf.find(0) == 0;
        assert uf.find(9) == 9;

        uf.union(0, 1);
        uf.union(2, 3);
        assert uf.mismosConjunto(0, 1);
        assert uf.mismosConjunto(2, 3);

        uf.union(1, 2);
        assert uf.mismosConjunto(0, 3);
        assert uf.mismosConjunto(1, 2);

        uf.union(3, 4);
        uf.union(4, 5);
        uf.union(5, 6);
        uf.union(6, 7);
        uf.union(7, 8);
        uf.union(8, 9);

        for (int i = 0; i < 10; i++)
            assert uf.mismosConjunto(0, i);

        int raiz = uf.find(0);
        for (int i = 1; i < 10; i++) {
            assert uf.find(i) == raiz;
        }

        System.out.println("Rango final de la raiz: " + uf.getRango((int) raiz));
        assert uf.getRango((int) raiz) <= 4 :
            "Con union by rank, la altura debe ser <= log2(n) ~ 4 para 10 elementos";

        System.out.println("OK");
    }
}
