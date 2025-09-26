/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayalumno;

/**
 *
 * @author 66047656
 */
public class Alumno implements Comparable<Alumno> {
    private String nombre;
    private String apellido;
    private String ci;
    private int edad;

    public Alumno(String nombre, String apellido, String ci, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.ci = ci;
        this.edad = edad;
    }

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

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    
    public int compareTo(Alumno a){
        return this.getApellido().compareTo(a.getApellido());
    }
   
    
   
    @Override
    public String toString() {
        return "Alumno{" + "nombre=" + nombre + ", apellido=" + apellido + ", ci=" + ci + ", edad=" + edad + '}';
    }
    
    

}
