
public class Estudiante {
    private String nombre;
    private String apellido;
    private String curso;
    private double calificacion;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        if(calificacion < 0){
            this.calificacion = 0;
        }else if(calificacion > 10){
            this.calificacion = 10;            
        }else{
            this.calificacion = calificacion;
        }
        }
   
    
    public void mostrarInfo(){
        System.out.println("El nombre del estudiante es: " + nombre + ". Su apellido es: " + apellido);
        System.out.println("Curso: " + curso);
        System.out.println("Calificacion: " + calificacion);           
    }
    
    public void subirCalificacion(double puntos){
        if((calificacion + puntos)<=10 ){
            calificacion += puntos;
            System.out.println("La nueva calificacion es: " + calificacion);
        }else{
            System.out.println("Error.");            
        }
    }
    
    public void bajarCalificacio(double puntos){
        if((calificacion + puntos) >= 0){
        calificacion -= puntos;
            System.out.println("La nueva calificacion es: " + calificacion);
        }else{
            System.out.println("Error.");
        }    
    }
        
    }
