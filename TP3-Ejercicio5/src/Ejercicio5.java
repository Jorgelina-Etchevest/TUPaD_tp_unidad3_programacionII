
public class Ejercicio5 {

    public static void main(String[] args) {
        NaveEspacial miNave = new NaveEspacial();
        miNave.setNombre("Apolo");
        miNave.setCombustible(60);
        
        miNave.mostrarEstado();
        
        System.out.println("Comienza conteo de despegue: 3, 2, 1...");
        miNave.despegar();
        
        System.out.println("La nave avanza consumiendo una unidad de combustible por kilometro");
        miNave.avanzar(45);
        
        System.out.println("Recarga de combustible, como maximo 100 unidades");
        miNave.recargarCombustible(100);
      
    }
    
}
