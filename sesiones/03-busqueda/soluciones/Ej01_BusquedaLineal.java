public class Ej01_BusquedaLineal {

    public static <T> int buscar(T[] arreglo, T objetivo) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i].equals(objetivo)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String[] palabras = {"hola", "mundo", "java", "busqueda"};
        System.out.println(buscar(palabras, "java"));   // 2

        Integer[] numeros = {10, 20, 30, 40, 50};
        System.out.println(buscar(numeros, 30));         // 2
        System.out.println(buscar(numeros, 99));         // -1
    }
}
