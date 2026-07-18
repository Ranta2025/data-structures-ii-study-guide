import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Ej05_ComparacionTiempos {

    private static final int MAX_NIVEL = 16;

    static class SkipList {
        private final NodoSkip cabeza;
        private final Random rand;

        private static class NodoSkip {
            Integer valor;
            NodoSkip[] siguiente;
            int altura;

            @SuppressWarnings("unchecked")
            NodoSkip(Integer valor, int altura) {
                this.valor = valor;
                this.altura = altura;
                this.siguiente = new NodoSkip[altura + 1];
            }
        }

        SkipList() {
            this.cabeza = new NodoSkip(null, MAX_NIVEL);
            this.rand = new Random();
        }

        private int elegirAltura() {
            int altura = 0;
            while (altura < MAX_NIVEL && rand.nextBoolean()) {
                altura++;
            }
            return altura;
        }

        void insertar(Integer valor) {
            int altura = elegirAltura();
            NodoSkip nuevo = new NodoSkip(valor, altura);
            NodoSkip actual = cabeza;
            @SuppressWarnings("unchecked")
            NodoSkip[] anterior = new NodoSkip[MAX_NIVEL + 1];

            for (int nivel = MAX_NIVEL; nivel >= 0; nivel--) {
                while (actual.siguiente[nivel] != null
                        && actual.siguiente[nivel].valor.compareTo(valor) < 0) {
                    actual = actual.siguiente[nivel];
                }
                anterior[nivel] = actual;
            }

            for (int nivel = 0; nivel <= altura; nivel++) {
                nuevo.siguiente[nivel] = anterior[nivel].siguiente[nivel];
                anterior[nivel].siguiente[nivel] = nuevo;
            }
        }

        boolean buscar(Integer valor) {
            NodoSkip actual = cabeza;
            for (int nivel = MAX_NIVEL; nivel >= 0; nivel--) {
                while (actual.siguiente[nivel] != null
                        && actual.siguiente[nivel].valor.compareTo(valor) < 0) {
                    actual = actual.siguiente[nivel];
                }
            }
            return actual.siguiente[0] != null
                    && actual.siguiente[0].valor.compareTo(valor) == 0;
        }

        boolean eliminar(Integer valor) {
            NodoSkip actual = cabeza;
            @SuppressWarnings("unchecked")
            NodoSkip[] anterior = new NodoSkip[MAX_NIVEL + 1];

            for (int nivel = MAX_NIVEL; nivel >= 0; nivel--) {
                while (actual.siguiente[nivel] != null
                        && actual.siguiente[nivel].valor.compareTo(valor) < 0) {
                    actual = actual.siguiente[nivel];
                }
                anterior[nivel] = actual;
            }

            actual = actual.siguiente[0];
            if (actual == null || actual.valor.compareTo(valor) != 0) {
                return false;
            }

            for (int nivel = 0; nivel <= MAX_NIVEL; nivel++) {
                if (anterior[nivel].siguiente[nivel] != actual) break;
                anterior[nivel].siguiente[nivel] = actual.siguiente[nivel];
            }
            return true;
        }
    }

    public static void main(String[] args) {
        Random rand = new Random(42);
        int N = 10000;
        int[] datos = new int[N];
        for (int i = 0; i < N; i++) {
            datos[i] = rand.nextInt(N * 10);
        }

        // ---- Skip List ----
        SkipList sl = new SkipList();
        long t1 = System.nanoTime();
        for (int d : datos) {
            sl.insertar(d);
        }
        long tInsertSL = System.nanoTime() - t1;

        // ---- ArrayList ----
        ArrayList<Integer> arrList = new ArrayList<>();
        t1 = System.nanoTime();
        for (int d : datos) {
            arrList.add(d);
        }
        Collections.sort(arrList);
        long tInsertAL = System.nanoTime() - t1;

        // ---- Búsqueda ----
        int busquedas = 1000;
        long tBuscarSL = 0;
        long tBuscarAL = 0;

        for (int i = 0; i < busquedas; i++) {
            int valor = rand.nextInt(N * 10);

            t1 = System.nanoTime();
            sl.buscar(valor);
            tBuscarSL += System.nanoTime() - t1;

            t1 = System.nanoTime();
            Collections.binarySearch(arrList, valor);
            tBuscarAL += System.nanoTime() - t1;
        }

        // ---- Eliminación ----
        int eliminaciones = 100;
        long tEliminarSL = 0;
        long tEliminarAL = 0;

        for (int i = 0; i < eliminaciones; i++) {
            int valor = rand.nextInt(N * 10);

            t1 = System.nanoTime();
            sl.eliminar(valor);
            tEliminarSL += System.nanoTime() - t1;

            t1 = System.nanoTime();
            arrList.remove(Integer.valueOf(valor));
            tEliminarAL += System.nanoTime() - t1;
        }

        System.out.println("Estructura | Inserción (" + N + ") | Búsqueda (" + busquedas + ") | Eliminación (" + eliminaciones + ")");
        System.out.println("-----------+---------------------+------------------------+----------------------");
        System.out.printf("Skip List  | %19d ns | %22d ns | %20d ns%n",
                tInsertSL, tBuscarSL, tEliminarSL);
        System.out.printf("ArrayList  | %19d ns | %22d ns | %20d ns%n",
                tInsertAL, tBuscarAL, tEliminarAL);

        System.out.println("\nNota: ArrayList usa add() + sort() para inserción y binarySearch() para búsqueda.");
    }
}
