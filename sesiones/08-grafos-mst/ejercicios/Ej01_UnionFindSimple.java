/**
 * Ej01 — Union-Find Simple (sin optimizaciones)
 *
 * Dificultad: ⭐⭐
 *
 * Implementá una clase UnionFindSimple que maneje conjuntos disjuntos
 * SIN path compression ni union by rank.
 *
 * Operaciones:
 *   - UnionFindSimple(int n): inicializa n elementos, cada uno en su propio conjunto
 *   - find(int x): devuelve el representante del conjunto de x
 *   - union(int a, int b): une los conjuntos de a y b
 *   - mismosConjunto(int a, int b): true si a y b están en el mismo conjunto
 *
 * La implementación debe ser con arreglo de padres (no usar ArrayList ni colecciones).
 */
public class Ej01_UnionFindSimple {

    static class UnionFindSimple {
        int[] padre;

        // TODO: completar constructor
        public UnionFindSimple(int n) {
            // Inicializar padre[i] = i para todo i
        }

        // TODO: implementar find (sin path compression)
        public int find(int x) {
            return -1; // placeholder
        }

        // TODO: implementar union (sin union by rank)
        public void union(int a, int b) {
            // Encontrar raíces y asignar una debajo de la otra
        }

        public boolean mismosConjunto(int a, int b) {
            return find(a) == find(b);
        }
    }

    public static void main(String[] args) {
        UnionFindSimple uf = new UnionFindSimple(7);

        // Casos básicos
        assert uf.find(0) == 0 : "Cada elemento debe ser su propia raíz";
        assert uf.find(3) == 3 : "Cada elemento debe ser su propia raíz";
        assert !uf.mismosConjunto(0, 3) : "Inicialmente deben estar separados";

        // Union básico
        uf.union(0, 1);
        assert uf.mismosConjunto(0, 1) : "0 y 1 deben estar unidos";

        uf.union(2, 3);
        assert uf.mismosConjunto(2, 3) : "2 y 3 deben estar unidos";
        assert !uf.mismosConjunto(0, 2) : "Los grupos deben estar separados";

        // Unir grupos
        uf.union(1, 2);
        assert uf.mismosConjunto(0, 2) : "0 y 2 deben estar en el mismo conjunto ahora";
        assert uf.mismosConjunto(0, 3) : "0 y 3 deben estar en el mismo conjunto ahora";
        assert uf.mismosConjunto(1, 3) : "1 y 3 deben estar en el mismo conjunto ahora";

        // Elemento solitario
        assert !uf.mismosConjunto(4, 0) : "4 debe estar solo";
        assert !uf.mismosConjunto(5, 6) : "5 y 6 deben estar separados";

        // Union de elementos ya unidos (no debe romperse)
        uf.union(0, 1);
        assert uf.mismosConjunto(0, 1) : "Deben seguir unidos después de union redundante";

        System.out.println("✓ Ej01: Union-Find simple OK");
    }
}
