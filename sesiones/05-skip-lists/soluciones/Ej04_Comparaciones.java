import java.util.Random;

public class Ej04_Comparaciones {

    private static final int MAX_NIVEL = 16;
    private final NodoSkip cabeza;
    private final Random rand;
    private int comparaciones;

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

    public Ej04_Comparaciones() {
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

    public Integer buscarConConteo(Integer valor) {
        comparaciones = 0;
        NodoSkip actual = cabeza;

        for (int nivel = MAX_NIVEL; nivel >= 0; nivel--) {
            while (actual.siguiente[nivel] != null) {
                comparaciones++;
                if (actual.siguiente[nivel].valor.compareTo(valor) < 0) {
                    actual = actual.siguiente[nivel];
                } else {
                    break;
                }
            }
        }

        if (actual.siguiente[0] != null) {
            comparaciones++;
            if (actual.siguiente[0].valor.compareTo(valor) == 0) {
                return actual.siguiente[0].valor;
            }
        }
        return null;
    }

    public int getComparaciones() {
        return comparaciones;
    }

    public void resetComparaciones() {
        comparaciones = 0;
    }

    public static void main(String[] args) {
        Ej04_Comparaciones sl = new Ej04_Comparaciones();
        int[] tamanios = {100, 1000, 10000, 100000};

        for (int n : tamanios) {
            for (int i = 0; i < n; i++) {
                sl.insertar(i);
            }

            Random r = new Random(123);
            long totalComp = 0;
            int muestras = 10;

            for (int m = 0; m < muestras; m++) {
                int valor = r.nextInt(n);
                sl.buscarConConteo(valor);
                totalComp += sl.getComparaciones();
            }

            double promedio = (double) totalComp / muestras;
            double log2n = Math.log(n) / Math.log(2);

            System.out.printf("n=%-6d  comparaciones promedio=%.2f  log2(n)=%.2f  ratio=%.2f%n",
                    n, promedio, log2n, promedio / log2n);
        }
    }
}
