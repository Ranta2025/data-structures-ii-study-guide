// Implementar una Skip List con operación de BÚSQUEDA solamente.
// No hace falta insertar ni eliminar todavía.
// Pista: necesitás un método insertar() básico para poblar la estructura,
// pero el foco está en buscar(). Usá Integer como tipo base.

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
        this.rand = new Random(42); // seed fija para resultados reproducibles
    }

    private int elegirAltura() {
        int altura = 0;
        while (altura < MAX_NIVEL && rand.nextBoolean()) {
            altura++;
        }
        return altura;
    }

    public void insertar(Integer valor) {
        // TODO: implementar inserción básica (igual que en la teoría)
    }

    public Integer buscar(Integer valor) {
        // TODO: implementar búsqueda multinivel
        return null;
    }

    public static void main(String[] args) {
        Ej02_SkipListBusqueda sl = new Ej02_SkipListBusqueda();
        int[] datos = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};

        for (int d : datos) {
            sl.insertar(d);
        }

        System.out.println("Buscar 50: " + sl.buscar(50)); // 50
        System.out.println("Buscar 25: " + sl.buscar(25)); // null
        System.out.println("Buscar 10: " + sl.buscar(10)); // 10
        System.out.println("Buscar 99: " + sl.buscar(99)); // null
    }
}
