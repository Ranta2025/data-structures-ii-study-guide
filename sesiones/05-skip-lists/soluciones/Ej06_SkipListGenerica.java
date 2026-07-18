import java.util.Random;

public class Ej06_SkipListGenerica<T extends Comparable<T>> {

    private static final int MAX_NIVEL = 16;
    private final NodoSkip<T> cabeza;
    private final Random rand;
    private int tamanio;

    private static class NodoSkip<T> {
        T valor;
        NodoSkip<T>[] siguiente;
        int altura;

        @SuppressWarnings("unchecked")
        NodoSkip(T valor, int altura) {
            this.valor = valor;
            this.altura = altura;
            this.siguiente = new NodoSkip[altura + 1];
        }
    }

    public Ej06_SkipListGenerica() {
        this.cabeza = new NodoSkip<>(null, MAX_NIVEL);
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

    public void insertar(T valor) {
        int altura = elegirAltura();
        NodoSkip<T> nuevo = new NodoSkip<>(valor, altura);
        NodoSkip<T> actual = cabeza;
        @SuppressWarnings("unchecked")
        NodoSkip<T>[] anterior = new NodoSkip[MAX_NIVEL + 1];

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

    public T buscar(T valor) {
        NodoSkip<T> actual = cabeza;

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

    public boolean eliminar(T valor) {
        NodoSkip<T> actual = cabeza;
        @SuppressWarnings("unchecked")
        NodoSkip<T>[] anterior = new NodoSkip[MAX_NIVEL + 1];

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
        Ej06_SkipListGenerica<Integer> slInt = new Ej06_SkipListGenerica<>();
        slInt.insertar(10);
        slInt.insertar(5);
        slInt.insertar(20);
        System.out.println("Integer 10: " + slInt.buscar(10));
        System.out.println("Integer 99: " + slInt.buscar(99));

        Ej06_SkipListGenerica<String> slStr = new Ej06_SkipListGenerica<>();
        slStr.insertar("hola");
        slStr.insertar("mundo");
        slStr.insertar("java");
        System.out.println("String 'java': " + slStr.buscar("java"));
        System.out.println("String 'foo': " + slStr.buscar("foo"));

        Ej06_SkipListGenerica<Double> slDbl = new Ej06_SkipListGenerica<>();
        slDbl.insertar(3.14);
        slDbl.insertar(2.71);
        System.out.println("Double 3.14: " + slDbl.buscar(3.14));
    }
}
