/**
 * Ejemplos de manejo de excepciones en Java
 * Try-catch, finally, throw, throws
 */
public class EjemploExcepciones {
    
    public static void main(String[] args) {
        System.out.println("=== Manejo de Excepciones en Java ===\n");
        
        // Ejemplo 1: Try-Catch básico
        System.out.println("--- Ejemplo 1: División por cero ---");
        try {
            int resultado = dividir(10, 0);
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero");
            System.out.println("Mensaje de excepción: " + e.getMessage());
        }
        
        // Ejemplo 2: Try-Catch con múltiples excepciones
        System.out.println("\n--- Ejemplo 2: Array fuera de límites ---");
        try {
            int[] numeros = {1, 2, 3, 4, 5};
            System.out.println("Elemento en índice 10: " + numeros[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Índice fuera de los límites del array");
        } catch (Exception e) {
            System.out.println("Error general: " + e.getMessage());
        }
        
        // Ejemplo 3: Try-Catch-Finally
        System.out.println("\n--- Ejemplo 3: Try-Catch-Finally ---");
        try {
            int resultado = dividir(10, 2);
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error en la operación");
        } finally {
            System.out.println("El bloque finally siempre se ejecuta");
        }
        
        // Ejemplo 4: Lanzar excepciones con throw
        System.out.println("\n--- Ejemplo 4: Validación de edad ---");
        try {
            validarEdad(15);
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try {
            validarEdad(20);
            System.out.println("Edad válida");
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Ejemplo 5: Conversión de String a número
        System.out.println("\n--- Ejemplo 5: Conversión de String ---");
        convertirNumero("123");
        convertirNumero("abc");
    }
    
    // Método que puede lanzar una excepción
    public static int dividir(int a, int b) {
        return a / b;  // Puede lanzar ArithmeticException si b es 0
    }
    
    // Método con throws (declara que puede lanzar una excepción)
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 18) {
            throw new EdadInvalidaException("Debes ser mayor de 18 años");
        }
    }
    
    // Método con manejo de NumberFormatException
    public static void convertirNumero(String texto) {
        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Número convertido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: '" + texto + "' no es un número válido");
        }
    }
}

// Excepción personalizada
class EdadInvalidaException extends Exception {
    public EdadInvalidaException(String mensaje) {
        super(mensaje);
    }
}
