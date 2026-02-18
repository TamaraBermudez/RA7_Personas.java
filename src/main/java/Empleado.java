/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tamar
 */
public class Empleado extends Persona{
    
    private int idEmpleado;
    private double sueldo;

    public Empleado(int idEmpleado, double sueldo, String nombre, char genero, int edad, String direccion, int idPersona, Vehiculo vehiculo) {
        super(nombre, genero, edad, direccion, idPersona, vehiculo);
        this.idEmpleado = idEmpleado;
        this.sueldo = sueldo;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return """
               EMPLEADO
               ID Empleado: """ + idEmpleado + " "
                + "Sueldo: " + sueldo + " "
                + "Nombre: " + nombre + " "
                + "Genero: " + genero + " "
                + "Edad: " + edad + " "
                + "Direccion: " + direccion + " "
                + "ID Persona: " + idPersona + " "
                + "Matricula: " + (vehiculo != null ? vehiculo.getMatricula() : "No tiene") + "\n";
    }
    
    
    
    
}
