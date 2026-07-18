/**
 * Ej01 — Union-Find Simple (sin optimizaciones) — SOLUCION
 */
public class Sol01_UnionFindSimple {

    static class UnionFindSimple {
        int[] padre;

        public UnionFindSimple(int n) {
            padre = new int[n];
            for (int i = 0; i < n; i++) padre[i] = i;
        }

        public int find(int x) {
            while (padre[x] != x)
                x = padre[x];
            return x;
        }

        public void union(int a, int b) {
            int raizA = find(a);
            int raizB = find(b);
            if (raizA != raizB)
                padre[raizB] = raizA;
        }

        public boolean mismosConjunto(int a, int b) {
            return find(a) == find(b);
        }
    }

    public static void main(String[] args) {
        UnionFindSimple uf = new UnionFindSimple(7);

        assert uf.find(0) == 0 : "Cada elemento debe ser su propia raiz";
        assert uf.find(3) == 3 : "Cada elemento debe ser su propia raiz";
        assert !uf.mismosConjunto(0, 3) : "Inicialmente deben estar separados";

        uf.union(0, 1);
        assert uf.mismosConjunto(0, 1) : "0 y 1 deben estar unidos";

        uf.union(2, 3);
        assert uf.mismosConjunto(2, 3) : "2 y 3 deben estar unidos";
        assert !uf.mismosConjunto(0, 2) : "Los grupos deben estar separados";

        uf.union(1, 2);
        assert uf.mismosConjunto(0, 2) : "0 y 2 deben estar en el mismo conjunto ahora";
        assert uf.mismosConjunto(0, 3) : "0 y 3 deben estar en el mismo conjunto ahora";
        assert uf.mismosConjunto(1, 3) : "1 y 3 deben estar en el mismo conjunto ahora";

        assert !uf.mismosConjunto(4, 0) : "4 debe estar solo";
        assert !uf.mismosConjunto(5, 6) : "5 y 6 deben estar separados";

        uf.union(0, 1);
        assert uf.mismosConjunto(0, 1) : "Deben seguir unidos despues de union redundante";

        System.out.println("OK");
    }
}
