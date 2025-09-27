
public class Ejercicio2 {

    
    public static void main(String[] args) {
        
        Mascota mascota1 = new Mascota();
        mascota1.setNombre("Yuyi");
        mascota1.setEspecie("Perro chico");
        mascota1.setEdad(10);
        
        mascota1.mostrarInfo();
        
        System.out.println("Cumplir Anios: ");        
        mascota1.cumplirAnios();
        
    }
    
}
