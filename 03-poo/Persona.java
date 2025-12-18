/**
 * Clase que representa una Persona
 * Ejemplo básico de una clase en Java con atributos y métodos
 */
public class Persona {
    // Atributos (variables de instancia)
    private String nombre;
    private int edad;
    private String ciudad;
    
    // Constructor por defecto
    public Persona() {
        this.nombre = "Sin nombre";
        this.edad = 0;
        this.ciudad = "Sin ciudad";
    }
    
    // Constructor con parámetros
    public Persona(String nombre, int edad, String ciudad) {
        this.nombre = nombre;
        this.edad = edad;
        this.ciudad = ciudad;
    }
    
    // Métodos getter y setter
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public void setEdad(int edad) {
        if (edad >= 0) {
            this.edad = edad;
        }
    }
    
    public String getCiudad() {
        return ciudad;
    }
    
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    
    // Método para mostrar información
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Ciudad: " + ciudad);
    }
    
    // Método para verificar si es mayor de edad
    public boolean esMayorDeEdad() {
        return edad >= 18;
    }
    
    // Método principal para probar la clase
    public static void main(String[] args) {
        System.out.println("=== Ejemplo de Clase y Objetos ===\n");
        
        // Crear objeto usando constructor por defecto
        Persona persona1 = new Persona();
        System.out.println("Persona 1 (constructor por defecto):");
        persona1.mostrarInfo();
        
        System.out.println("\n" + persona1.getNombre() + " es mayor de edad: " + persona1.esMayorDeEdad());
        
        // Crear objeto usando constructor con parámetros
        Persona persona2 = new Persona("Diego", 25, "Madrid");
        System.out.println("\n\nPersona 2 (constructor con parámetros):");
        persona2.mostrarInfo();
        
        System.out.println("\n" + persona2.getNombre() + " es mayor de edad: " + persona2.esMayorDeEdad());
        
        // Modificar atributos usando setters
        System.out.println("\n\n=== Modificando Persona 1 ===");
        persona1.setNombre("Ana");
        persona1.setEdad(22);
        persona1.setCiudad("Barcelona");
        persona1.mostrarInfo();
    }
}
