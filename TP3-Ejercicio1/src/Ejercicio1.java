
public class Ejercicio1 {

    public static void main(String[] args) {
        Estudiante alumno1 = new Estudiante();
        alumno1.setNombre("Jorgelina");
        alumno1.setApellido("Etchevest");
        alumno1.setCurso("Programacion");
        alumno1.setCalificacion(7);
        
        alumno1.mostrarInfo();
        alumno1.subirCalificacion(0.5);
        alumno1.bajarCalificacio(2.5);
        System.out.println("Informacion final: ");
        alumno1.mostrarInfo();
    }
    
}
