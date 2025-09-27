public class Mascota {
    private String nombre;
    private String especie;
    private int edad;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public void mostrarInfo(){
        System.out.println("El nombre de la mascota es: " + nombre);
        System.out.println("La especie es: " + especie);
        System.out.println(nombre + " posee " + edad + " anios");
    }
    
    public void cumplirAnios(){
        edad +=1;
        System.out.println(nombre + " ha cumplido un anio mas. Ahora tiene " + edad + " anios.");
    }
}
