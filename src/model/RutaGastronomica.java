/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class RutaGastronomica extends ServicioTuristico {
    
    private int numeroDeParadas;

    public RutaGastronomica(int numeroDeParadas, int id, String nombre, int duracionHoras, double precio) {
        super(id, nombre, duracionHoras, precio);
        this.numeroDeParadas = numeroDeParadas;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Numero de paradas: " + numeroDeParadas;
    }
    
    
}
