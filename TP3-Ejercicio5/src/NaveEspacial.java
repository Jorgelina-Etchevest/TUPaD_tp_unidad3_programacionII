
public class NaveEspacial {
    private String nombre;
    private int combustible;
    private static final int MAXIMO_COMBUSTIBLE = 100; 

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCombustible() {
        return combustible;
    }

    public void setCombustible(int combustible) {
        this.combustible = combustible;
    }
    
    public void mostrarEstado(){
        System.out.println("El nombre de la Nave Espacial es: " + nombre);
        System.out.println("Las unidades de combustible: " + combustible);
    }
    
    public void despegar(){
        if(combustible >= 10){
            combustible -= 10;
            System.out.println("La nave ha despegado!");
            System.out.println("Combustible restante: " + combustible);
        }else{
            System.out.println("La nave no tiene suficiente combustible para despegar!");
        }
    }
    
    public void avanzar(double distancia){
         if(combustible >= distancia){
            combustible -= distancia;
            System.out.println("La nave avanzo "+ distancia + " kilometros.");
            System.out.println("Combustible restante: " + combustible);
        }else{
            System.out.println("La nave no tiene suficiente combustible para avanzar!");
        }
    }
    
    public void recargarCombustible (double cantidad){
        if(cantidad <= 0){
            System.out.println("No puede agregar cantidades negativas");
        } else if((combustible + cantidad) <= MAXIMO_COMBUSTIBLE){
            combustible += cantidad;
            System.out.println("La nueva cantidad de combustible es: " + combustible);            
        }else{
            System.out.println("Ha sobrepasado el maximo!");
        }
        
    }
    
    
}
