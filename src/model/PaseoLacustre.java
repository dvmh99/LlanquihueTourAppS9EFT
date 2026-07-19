/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class PaseoLacustre extends ServicioTuristico {
    
    private String embarcacion;

    public PaseoLacustre(String embarcacion, int id, String nombre, int duracionHoras, double precio) {
        super(id, nombre, duracionHoras, precio);
        this.embarcacion = embarcacion;
    }

    public String getEmbarcacion() {
        return embarcacion;
    }

    public void setEmbarcacion(String embarcacion) {
        this.embarcacion = embarcacion;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Embarcacion: " + embarcacion;
    }
    
}
