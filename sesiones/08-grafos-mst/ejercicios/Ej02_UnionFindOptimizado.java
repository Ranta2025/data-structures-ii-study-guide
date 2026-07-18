/**
 * Ej02 — Union-Find CON Path Compression y Union by Rank
 *
 * Dificultad: ⭐⭐⭐
 *
 * Implementá una clase UnionFindOptimizado con path compression en find()
 * y union by rank en union().
 *
 * Requisitos:
 *   - path COMPRESSION: durante find, aplanar el árbol
 *   - union by RANK: colgar el árbol de menor rango debajo del de mayor rango
 *   - Si los rangos son iguales, el rango del nuevo padre aumenta en 1
 *
 * Pista: el rango representa una cota superior de la altura del árbol.
 */
public class Ej02_UnionFindOptimizado {

    static class UnionFindOptimizado {
        int[] padre;
        int[] rango;

        // TODO: completar constructor
        public UnionFindOptimizado(int n) {
            // Inicializar padre[i] = i y rango[i] = 0
        }

        // TODO: implementar find con path compression
        public int find(int x) {
            return -1; // placeholder
        }

        // TODO: implementar union con union by rank
        public void union(int a, int b) {
            // Encontrar raíces, comparar rangos, unir apropiadamente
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

        // Funcionamiento básico
        assert uf.find(0) == 0;
        assert uf.find(9) == 9;

        uf.union(0, 1);
        uf.union(2, 3);
        assert uf.mismosConjunto(0, 1);
        assert uf.mismosConjunto(2, 3);

        // Los grupos se unen correctamente
        uf.union(1, 2);
        assert uf.mismosConjunto(0, 3);
        assert uf.mismosConjunto(1, 2);

        // Path compression: find debe aplanar
        uf.union(3, 4); // 4 ahora está en el grupo grande
        uf.union(4, 5);
        uf.union(5, 6);
        uf.union(6, 7);
        uf.union(7, 8);
        uf.union(8, 9);

        // Todos deben estar en el mismo conjunto
        for (int i = 0; i < 10; i++)
            assert uf.mismosConjunto(0, i);

        // Verificar que path compression funciona:
        // Después de varios find, los nodos deben apuntar cerca de la raíz
        int raiz = uf.find(0);
        for (int i = 1; i < 10; i++) {
            // find ya debería devolver la raíz directamente
            assert uf.find(i) == raiz;
        }

        // Verificar que union by rank se usa (el rango debe ser chico)
        System.out.println("Rango final de la raíz: " + uf.getRango((int) raiz));
        assert uf.getRango((int) raiz) <= 4 : "Con union by rank, la altura debe ser ≤ log₂(n) ≈ 4 para 10 elementos";

        System.out.println("✓ Ej02: Union-Find optimizado OK");
    }
}
