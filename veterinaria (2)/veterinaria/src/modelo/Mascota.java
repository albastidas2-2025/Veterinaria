package modelo;

public class Mascota {
    private String nombre;
    private String especie;
    private String raza;
    private int    edad;
    private String cedulaDueno;

    public Mascota(String nombre, String especie, String raza, int edad, String cedulaDueno) {
        this.nombre      = nombre;
        this.especie     = especie;
        this.raza        = raza;
        this.edad        = edad;
        this.cedulaDueno = cedulaDueno;
    }

    public String getNombre(){
        return nombre;}
    public String getEspecie() {
        return especie; }
    public String getRaza() {
        return raza; }
    public int    getEdad() {
        return edad; }
    public String getCedulaDueno() {
        return cedulaDueno; }


    public void setNombre(String nombre) {
        this.nombre= nombre;
    }
    public void setEspecie(String especie) {
        this.especie=especie;
    }
    public void setRaza(String raza) {
        this.raza=raza; }
    public void setEdad(int Edad) {
        this.edad=edad;
    }
    public void setCedulaDueno(String CedulaDueno) {
        this.cedulaDueno=CedulaDueno;
    }
    @Override
    public String toString() {
        return "Mascota: " + nombre + " | Especie: " + especie +
               " | Raza: " + raza + " | Edad: " + edad + " años" +
               " | Cédula dueño: " + cedulaDueno;
    }
}
