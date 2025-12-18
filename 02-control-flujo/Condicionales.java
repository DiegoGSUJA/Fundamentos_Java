/**
 * Ejemplos de estructuras condicionales en Java
 */
public class Condicionales {
    public static void main(String[] args) {
        // Ejemplo de if-else
        int edad = 18;
        
        System.out.println("=== Ejemplo if-else ===");
        if (edad >= 18) {
            System.out.println("Eres mayor de edad");
        } else {
            System.out.println("Eres menor de edad");
        }
        
        // Ejemplo de if-else if-else
        int nota = 85;
        
        System.out.println("\n=== Ejemplo if-else if-else ===");
        if (nota >= 90) {
            System.out.println("Calificación: Excelente");
        } else if (nota >= 80) {
            System.out.println("Calificación: Muy bueno");
        } else if (nota >= 70) {
            System.out.println("Calificación: Bueno");
        } else if (nota >= 60) {
            System.out.println("Calificación: Aprobado");
        } else {
            System.out.println("Calificación: Reprobado");
        }
        
        // Ejemplo de switch
        int diaSemana = 3;
        
        System.out.println("\n=== Ejemplo switch ===");
        switch (diaSemana) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Día no válido");
        }
        
        // Operador ternario
        System.out.println("\n=== Operador Ternario ===");
        int numero = 10;
        String resultado = (numero % 2 == 0) ? "Par" : "Impar";
        System.out.println("El número " + numero + " es " + resultado);
    }
}
