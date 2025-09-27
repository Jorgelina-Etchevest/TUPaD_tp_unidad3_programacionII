
public class Gallina {
  
    private int idGallina;
    private int edad;
    private int huevosPuestos;

    public int getIdGallina() {
        return idGallina;
    }

    public void setIdGallina(int idGallina) {
        this.idGallina = idGallina;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getHuevosPuestos() {
        return huevosPuestos;
    }

    public void setHuevosPuestos(int huevosPuestos) {
        this.huevosPuestos = huevosPuestos;
    }
    
    public void mostrarEstado(){
        System.out.println("El codigo de identificacion de la gallina:  " + idGallina);
        System.out.println("Edad de la gallina: " + edad);
        System.out.println("Cantidad de huevos puestos: " + huevosPuestos);
    }
    
    public void ponerHuevo(){
        huevosPuestos ++;
        System.out.println("El numero de huevos puestos se ha incrementado a: " + huevosPuestos);
    }
    
    public void envejecer(){
        edad ++;
        System.out.println("La gallina ha envejecido un anio, ahora posee: " + edad);
    }
}

    

