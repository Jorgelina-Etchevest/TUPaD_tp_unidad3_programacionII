

public class Ejercicio3 {

    public static void main(String[] args) {
        
        Libro libro = new Libro();
        libro.setTitulo("Recetas de Petrona");
        libro.setAutor("Petrona");
        libro.setAnioPublicacion(1980);        
        libro.mostrarInfo();
        
        System.out.println("Cambio de anio: ");
        libro.setAnioPublicacion(2010);
        
        System.out.println("cambio de anio: ");
        libro.setAnioPublicacion(1880);
             
        
    }
    
}
