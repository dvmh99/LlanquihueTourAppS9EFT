/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import exceptions.DatoInvalidoException;
import interfaces.Registrable;

public class ServicioTuristico implements Registrable {

    // datos generales que comparten todos los servicios
    private int id;
    private String nombre;
    private int duracionHoras;
    private double precio;

    public ServicioTuristico(int id, String nombre,
            int duracionHoras, double precio) {

        this.id = id;
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;

        // se utiliza el setter para validar el precio ingresado
        try {
            setPrecio(precio);
        } catch (DatoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
            this.precio = 0;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) throws DatoInvalidoException {

        if (precio < 0) {
            throw new DatoInvalidoException(
                    "El precio no puede ser negativo."
            );
        }

        this.precio = precio;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Nombre: " + nombre
                + " | Duracion: " + duracionHoras + " horas"
                + " | Precio: $" + precio;
    }

    @Override
    public void registrar() {
        System.out.println("Servicio registrado: " + nombre);
    }

    @Override
    public void mostrarDatos() {
        System.out.println(toString());
    }
}
