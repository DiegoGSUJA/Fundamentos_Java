/**
 * Ejemplo de Herencia en Java
 * Clase base: Vehiculo
 * Clases derivadas: Coche, Motocicleta
 */

// Clase base (padre/superclase)
class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int año;
    
    public Vehiculo(String marca, String modelo, int año) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
    }
    
    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + año);
    }
    
    public void arrancar() {
        System.out.println("El vehículo está arrancando...");
    }
}

// Clase derivada (hija/subclase)
class Coche extends Vehiculo {
    private int numPuertas;
    
    public Coche(String marca, String modelo, int año, int numPuertas) {
        super(marca, modelo, año);  // Llamar al constructor de la clase padre
        this.numPuertas = numPuertas;
    }
    
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();  // Llamar al método de la clase padre
        System.out.println("Número de puertas: " + numPuertas);
        System.out.println("Tipo: Coche");
    }
    
    @Override
    public void arrancar() {
        System.out.println("El coche está arrancando con el motor...");
    }
    
    public void abrirMaletero() {
        System.out.println("Abriendo el maletero del coche");
    }
}

// Otra clase derivada
class Motocicleta extends Vehiculo {
    private String tipo;  // deportiva, touring, etc.
    
    public Motocicleta(String marca, String modelo, int año, String tipo) {
        super(marca, modelo, año);
        this.tipo = tipo;
    }
    
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo: " + tipo);
        System.out.println("Tipo: Motocicleta");
    }
    
    @Override
    public void arrancar() {
        System.out.println("La motocicleta está arrancando... ¡Vroom!");
    }
    
    public void hacerCaballito() {
        System.out.println("Haciendo un caballito!");
    }
}

// Clase principal para demostrar la herencia
public class EjemploHerencia {
    public static void main(String[] args) {
        System.out.println("=== Ejemplo de Herencia ===\n");
        
        // Crear un coche
        System.out.println("--- Coche ---");
        Coche miCoche = new Coche("Toyota", "Corolla", 2023, 4);
        miCoche.mostrarInfo();
        miCoche.arrancar();
        miCoche.abrirMaletero();
        
        // Crear una motocicleta
        System.out.println("\n--- Motocicleta ---");
        Motocicleta miMoto = new Motocicleta("Yamaha", "R1", 2023, "Deportiva");
        miMoto.mostrarInfo();
        miMoto.arrancar();
        miMoto.hacerCaballito();
        
        // Polimorfismo: una referencia de tipo padre puede apuntar a un objeto hijo
        System.out.println("\n--- Polimorfismo ---");
        Vehiculo vehiculo1 = new Coche("Honda", "Civic", 2022, 4);
        Vehiculo vehiculo2 = new Motocicleta("Kawasaki", "Ninja", 2022, "Deportiva");
        
        vehiculo1.arrancar();  // Llama al método de Coche
        vehiculo2.arrancar();  // Llama al método de Motocicleta
    }
}
