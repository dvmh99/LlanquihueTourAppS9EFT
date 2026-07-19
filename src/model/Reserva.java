/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Reserva {

    private int idReserva;
    private String nombreCliente;

    // una reserva contiene un servicio turistico
    private ServicioTuristico servicio;

    private int cantidadPersonas;

    public Reserva(int idReserva, String nombreCliente,
            ServicioTuristico servicio, int cantidadPersonas) {

        this.idReserva = idReserva;
        this.nombreCliente = nombreCliente;
        this.servicio = servicio;
        this.cantidadPersonas = cantidadPersonas;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public ServicioTuristico getServicio() {
        return servicio;
    }

    public void setServicio(ServicioTuristico servicio) {
        this.servicio = servicio;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }

    // calcula el precio del servicio por la cantidad de personas
    public double calcularTotal() {
        return servicio.getPrecio() * cantidadPersonas;
    }

    @Override
    public String toString() {
        return "Reserva: " + idReserva
                + " | Cliente: " + nombreCliente
                + " | Servicio: " + servicio.getNombre()
                + " | Personas: " + cantidadPersonas
                + " | Total: $" + calcularTotal();
    }
}
