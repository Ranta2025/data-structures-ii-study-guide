import java.util.Random;

public class Ej02_SkipListBusqueda {

    private static final int MAX_NIVEL = 8;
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

    public Ej02_SkipListBusqueda() {
        this.cabeza = new NodoSkip(null, MAX_NIVEL);
        this.rand = new Random(42);
    }

    private int elegirAltura() {
        int altura = 0;
        while (altura < MAX_NIVEL && rand.nextBoolean()) {
            altura++;
        }
        return altura;
    }

    public void insertar(Integer valor) {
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

    public Integer buscar(Integer valor) {
        NodoSkip actual = cabeza;

        for (int nivel = MAX_NIVEL; nivel >= 0; nivel--) {
            while (actual.siguiente[nivel] != null
                    && actual.siguiente[nivel].valor.compareTo(valor) < 0) {
                actual = actual.siguiente[nivel];
            }
        }

        if (actual.siguiente[0] != null
                && actual.siguiente[0].valor.compareTo(valor) == 0) {
            return actual.siguiente[0].valor;
        }
        return null;
    }

    public static void main(String[] args) {
        Ej02_SkipListBusqueda sl = new Ej02_SkipListBusqueda();
        int[] datos = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};

        for (int d : datos) {
            sl.insertar(d);
        }

        System.out.println("Buscar 50: " + sl.buscar(50));
        System.out.println("Buscar 25: " + sl.buscar(25));
        System.out.println("Buscar 10: " + sl.buscar(10));
        System.out.println("Buscar 99: " + sl.buscar(99));
    }
}
