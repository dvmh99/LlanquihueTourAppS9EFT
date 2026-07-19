/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import interfaces.Registrable;
import java.util.ArrayList;
import java.util.List;
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

public class GestorServicios {

    // lista principal para guardar los servicios turisticos
    private ArrayList<ServicioTuristico> servicios;

    // lista polimorfica para trabajar con objetos registrables
    private List<Registrable> registros;

    public GestorServicios() {
        servicios = new ArrayList<>();
        registros = new ArrayList<>();
    }

    public void agregarServicio(ServicioTuristico servicio) {
        servicios.add(servicio);
        registros.add(servicio);
    }

    public void mostrarServicios() {
        for (ServicioTuristico servicio : servicios) {
            System.out.println(servicio);
        }
    }

    public void mostrarServicios(double precioMaximo) {
        for (ServicioTuristico servicio : servicios) {
            if (servicio.getPrecio() <= precioMaximo) {
                System.out.println(servicio);
            }
        }
    }

    public ServicioTuristico buscarServicioPorNombre(String nombre) {
        for (ServicioTuristico servicio : servicios) {
            if (servicio.getNombre().equalsIgnoreCase(nombre)) {
                return servicio;
            }
        }

        return null;
    }

    public void filtrarServiciosPorPrecio(double precioMaximo) {
        for (ServicioTuristico servicio : servicios) {
            if (servicio.getPrecio() <= precioMaximo) {
                System.out.println(servicio);
            }
        }
    }

    public void mostrarRegistros() {
        for (Registrable registro : registros) {
            registro.mostrarDatos();
        }
    }

    public void mostrarTiposDeServicio() {
        for (Registrable registro : registros) {

            if (registro instanceof RutaGastronomica) {
                System.out.println("Tipo: Ruta Gastronomica");
            } else if (registro instanceof PaseoLacustre) {
                System.out.println("Tipo: Paseo Lacustre");
            } else if (registro instanceof ExcursionCultural) {
                System.out.println("Tipo: Excursion Cultural");
            }

            registro.mostrarDatos();
        }
    }
}
