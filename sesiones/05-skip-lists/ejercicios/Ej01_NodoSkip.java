// Implementar la clase NodoSkip con altura variable.
// Cada nodo tiene un valor y un array de punteros "siguiente" de tamaño altura+1.
// Pista: usá @SuppressWarnings("unchecked") para el array genérico.

public class Ej01_NodoSkip {

    static class NodoSkip<T> {
        T valor;
        NodoSkip<T>[] siguiente;
        int altura;

        // TODO: completar constructor
        NodoSkip(T valor, int altura) {
        }
    }

    public static void main(String[] args) {
        NodoSkip<Integer> nodo = new NodoSkip<>(42, 3);
        System.out.println("Valor: " + nodo.valor);
        System.out.println("Altura: " + nodo.altura);
        System.out.println("Largo siguiente: " + nodo.siguiente.length);
    }
}
