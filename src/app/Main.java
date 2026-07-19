/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;

import data.GestorServicios;
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;
import utils.LectorArchivos;
import model.Reserva;

import data.GestorServicios;
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.Reserva;
import model.RutaGastronomica;
import model.ServicioTuristico;
import utils.LectorArchivos;

public class Main {

    public static void main(String[] args) {

        GestorServicios gestor = new GestorServicios();

        RutaGastronomica ruta = new RutaGastronomica(
                5,
                1,
                "Ruta de sabores",
                4,
                35000
        );

        PaseoLacustre paseo = new PaseoLacustre(
                "Lancha Austral",
                2,
                "Paseo por el lago",
                3,
                45000
        );

        ExcursionCultural excursion = new ExcursionCultural(
                "Carlos Perez",
                3,
                "Historia de Puerto Varas",
                2,
                28000
        );

        gestor.agregarServicio(ruta);
        gestor.agregarServicio(paseo);
        gestor.agregarServicio(excursion);

        System.out.println("SERVICIOS REGISTRADOS");
        gestor.mostrarServicios();

        System.out.println("\nBUSQUEDA POR NOMBRE");

        ServicioTuristico encontrado
                = gestor.buscarServicioPorNombre("Paseo por el lago");

        if (encontrado != null) {
            System.out.println("Servicio encontrado:");
            System.out.println(encontrado);
        } else {
            System.out.println("Servicio no encontrado.");
        }

        System.out.println("\nSERVICIOS HASTA $35000");
        gestor.filtrarServiciosPorPrecio(35000);

        System.out.println("\nTIPOS DE SERVICIO");
        gestor.mostrarTiposDeServicio();

        System.out.println("\nCARGA DESDE ARCHIVO");
        LectorArchivos.cargarServicios("servicios.txt", gestor);

        System.out.println("\nSERVICIOS DESPUES DE CARGAR EL ARCHIVO");
        gestor.mostrarServicios();

        System.out.println("\nRESERVA REGISTRADA");

        Reserva reserva = new Reserva(
                1,
                "Diego Herrera",
                paseo,
                2
        );

        System.out.println(reserva);
    }
}
