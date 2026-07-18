// Implementar Skip List completa con insertar, buscar y eliminar.
// Pista: tanto insertar como eliminar necesitan el array de "anteriores".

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
        // TODO: completar
    }

    public Integer buscar(Integer valor) {
        // TODO: completar
        return null;
    }

    public boolean eliminar(Integer valor) {
        // TODO: completar
        return false;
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

        System.out.println("Tamaño: " + sl.tamanio()); // 5
        System.out.println("Buscar 20: " + sl.buscar(20)); // 20
        System.out.println("Buscar 99: " + sl.buscar(99)); // null

        System.out.println("Eliminar 20: " + sl.eliminar(20)); // true
        System.out.println("Buscar 20: " + sl.buscar(20)); // null
        System.out.println("Tamaño: " + sl.tamanio()); // 4

        System.out.println("Eliminar 99: " + sl.eliminar(99)); // false
    }
}
