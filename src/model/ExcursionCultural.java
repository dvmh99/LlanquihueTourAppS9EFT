/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class ExcursionCultural extends ServicioTuristico {
    
    private String guiaResponsable;

    public ExcursionCultural(String guiaResponsable, int id, String nombre, int duracionHoras, double precio) {
        super(id, nombre, duracionHoras, precio);
        this.guiaResponsable = guiaResponsable;
    }

    public String getGuiaResponsable() {
        return guiaResponsable;
    }

    public void setGuiaResponsable(String guiaResponsable) {
        this.guiaResponsable = guiaResponsable;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Guia Responsable: " + guiaResponsable;
    }
    

}
