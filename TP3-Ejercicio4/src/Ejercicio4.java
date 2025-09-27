
public class Ejercicio4 {

    public static void main(String[] args) {
        
      Gallina gallina1 = new Gallina();
      Gallina gallina2 = new Gallina();
      
      gallina1.setIdGallina(125);
      gallina1.setEdad(5);
      gallina1.setHuevosPuestos(45);
      
      gallina2.setIdGallina(126);
      gallina2.setEdad(3);
      gallina2.setHuevosPuestos(50);
      
      System.out.println("Los datos para la gallina observada son: ");
      gallina1.mostrarEstado();
      gallina2.mostrarEstado();
      
      
      System.out.println("Poner un huevo: ");
      gallina1.ponerHuevo();
      gallina2.ponerHuevo();
      
      System.out.println("Envejecer un anio");
      gallina1.envejecer();
      gallina2.envejecer();
        
    }
    
}
