import java.util.Random;

public class Ej03_SkipListCompleta {

    private static final int MAX_NIVEL = 12;
    private final NodoSkip cabeza;
    private final Random rand;
    private int tamanio;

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

    public Ej03_SkipListCompleta() {
        this.cabeza = new NodoSkip(null, MAX_NIVEL);
        this.rand = new Random();
        this.tamanio = 0;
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
        tamanio++;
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

    public boolean eliminar(Integer valor) {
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

        tamanio--;
        return true;
    }

    public int tamanio() {
        return tamanio;
    }

    public static void main(String[] args) {
        Ej03_SkipListCompleta sl = new Ej03_SkipListCompleta();

        sl.insertar(30);
        sl.insertar(10);
        sl.insertar(50);
        sl.insertar(20);
        sl.insertar(40);

        System.out.println("Tamaño: " + sl.tamanio());
        System.out.println("Buscar 20: " + sl.buscar(20));
        System.out.println("Buscar 99: " + sl.buscar(99));

        System.out.println("Eliminar 20: " + sl.eliminar(20));
        System.out.println("Buscar 20: " + sl.buscar(20));
        System.out.println("Tamaño: " + sl.tamanio());

        System.out.println("Eliminar 99: " + sl.eliminar(99));
    }
}
