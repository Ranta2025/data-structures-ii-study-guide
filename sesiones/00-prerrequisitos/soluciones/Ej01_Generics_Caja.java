/**
 * Caja Genérica (⭐)
 * 
 * Implementá una clase genérica Caja<T> que pueda guardar un valor
 * de cualquier tipo. Incluí métodos para guardar, obtener y verificar
 * si está vacía. Después usala con String, Integer y Double.
 */
public class Ej01_Generics_Caja {
    // Clase genérica: <T> es el parámetro de tipo
    // T es cualquier tipo de referencia (NO primitivos como int, double)
    static class Caja<T> {
        private T contenido;
        
        // Guarda un valor. Si ya había uno, lo reemplaza.
        public void guardar(T valor) {
            this.contenido = valor;
        }
        
        // Devuelve el valor guardado, o null si nunca se guardó nada.
        public T obtener() {
            return contenido;
        }
        
        // ¿Está vacía? true si contenido es null
        public boolean estaVacia() {
            return contenido == null;
        }
    }
    
    public static void main(String[] args) {
        // Prueba 1: Caja<String>
        Caja<String> cajaString = new Caja<>();
        cajaString.guardar("Hola mundo");
        System.out.println("String: " + cajaString.obtener() + " (esperado: Hola mundo)");
        System.out.println("¿Vacía?: " + cajaString.estaVacia() + " (esperado: false)");
        
        // Prueba 2: Caja<Integer>
        Caja<Integer> cajaInt = new Caja<>();
        cajaInt.guardar(42);
        System.out.println("Integer: " + cajaInt.obtener() + " (esperado: 42)");
        
        // Prueba 3: Caja<Double>
        Caja<Double> cajaDouble = new Caja<>();
        cajaDouble.guardar(3.1416);
        System.out.println("Double: " + cajaDouble.obtener() + " (esperado: 3.1416)");
        
        // Prueba 4: Caja vacía
        Caja<String> vacia = new Caja<>();
        System.out.println("Vacía inicial: " + vacia.estaVacia() + " (esperado: true)");
        vacia.guardar("algo");
        System.out.println("Vacía después de guardar: " + vacia.estaVacia() + " (esperado: false)");
        
        // Prueba 5: Sobrescribir valor
        Caja<Integer> caja = new Caja<>();
        caja.guardar(10);
        caja.guardar(20);
        System.out.println("Sobrescrito: " + caja.obtener() + " (esperado: 20)");
    }
}
