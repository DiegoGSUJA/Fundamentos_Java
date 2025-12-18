/**
 * Ejemplos de variables y tipos de datos en Java
 */
public class TiposDatos {
    public static void main(String[] args) {
        // Tipos de datos primitivos
        
        // Enteros
        byte edad = 25;                    // 8 bits (-128 a 127)
        short año = 2024;                  // 16 bits
        int poblacion = 1000000;           // 32 bits
        long distancia = 9876543210L;      // 64 bits
        
        // Decimales
        float precio = 19.99f;             // 32 bits
        double pi = 3.14159265359;         // 64 bits
        
        // Caracteres y booleanos
        char letra = 'A';                  // 16 bits
        boolean esVerdadero = true;        // true o false
        
        // Strings (tipo de dato referenciado)
        String nombre = "Diego";
        
        // Imprimir los valores
        System.out.println("=== Tipos de Datos en Java ===");
        System.out.println("Edad (byte): " + edad);
        System.out.println("Año (short): " + año);
        System.out.println("Población (int): " + poblacion);
        System.out.println("Distancia (long): " + distancia);
        System.out.println("Precio (float): " + precio);
        System.out.println("PI (double): " + pi);
        System.out.println("Letra (char): " + letra);
        System.out.println("Es verdadero (boolean): " + esVerdadero);
        System.out.println("Nombre (String): " + nombre);
    }
}
