/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Beans/Bean.java to edit this template
 */

import java.time.LocalDate;

/**
 *
 * @author tamar
 */
public class Cliente extends Persona {
    
    
    private int idCliente;
    private LocalDate fechaRegistro;
    private boolean vip;

    public Cliente(int idCliente, LocalDate fechaRegistro, boolean vip, String nombre, char genero, int edad, String direccion, int idPersona, Vehiculo vehiculo) {
        super(nombre, genero, edad, direccion, idPersona, vehiculo);
        this.idCliente = idCliente;
        this.fechaRegistro = fechaRegistro;
        this.vip = vip;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    @Override
    public String toString() {
        return """
               CLIENTE
               ID Cliente: """ + idCliente + "\n"
                + "Fecha Registro: " + fechaRegistro + "\n"
                + "Es VIP: " + (vip ? "Sí" : "No") + "\n"
                + "Genero: " + genero + "\n"
                + "Edad: " + edad + "\n"
                + "Direccion: " + direccion + "\n"
                + "ID Persona: " + idPersona + "\n"
                + "Matricula: " + (vehiculo != null ? vehiculo.getMatricula() : "No tiene") + "\n";
    }
    
}
