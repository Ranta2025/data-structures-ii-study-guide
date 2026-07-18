import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Random;

public class Ej08_IteradorSkipList implements Iterable<Integer> {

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

    public Ej08_IteradorSkipList() {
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

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {
            private NodoSkip actual = cabeza.siguiente[0];

            @Override
            public boolean hasNext() {
                return actual != null;
            }

            @Override
            public Integer next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Integer valor = actual.valor;
                actual = actual.siguiente[0];
                return valor;
            }
        };
    }

    public static void main(String[] args) {
        Ej08_IteradorSkipList sl = new Ej08_IteradorSkipList();
        int[] datos = {30, 10, 50, 20, 40, 60, 15, 25};

        for (int d : datos) {
            sl.insertar(d);
        }

        System.out.println("Recorrido inorder (nivel 0):");
        for (int valor : sl) {
            System.out.print(valor + " ");
        }
        System.out.println();
    }
}
