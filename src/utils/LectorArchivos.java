/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import data.GestorServicios;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

public class LectorArchivos {

    // lee el archivo y convierte cada linea en un objeto
    public static void cargarServicios(String rutaArchivo,
            GestorServicios gestor) {

        try (BufferedReader lector
                = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                // los datos del archivo estan separados por punto y coma
                String[] datos = linea.split(";");
                String tipo = datos[0];

                if (tipo.equalsIgnoreCase("RUTA")) {

                    int numeroDeParadas = Integer.parseInt(datos[1]);
                    int id = Integer.parseInt(datos[2]);
                    String nombre = datos[3];
                    int duracionHoras = Integer.parseInt(datos[4]);
                    double precio = Double.parseDouble(datos[5]);

                    RutaGastronomica ruta = new RutaGastronomica(
                            numeroDeParadas,
                            id,
                            nombre,
                            duracionHoras,
                            precio
                    );

                    gestor.agregarServicio(ruta);

                } else if (tipo.equalsIgnoreCase("PASEO")) {

                    String embarcacion = datos[1];
                    int id = Integer.parseInt(datos[2]);
                    String nombre = datos[3];
                    int duracionHoras = Integer.parseInt(datos[4]);
                    double precio = Double.parseDouble(datos[5]);

                    PaseoLacustre paseo = new PaseoLacustre(
                            embarcacion,
                            id,
                            nombre,
                            duracionHoras,
                            precio
                    );

                    gestor.agregarServicio(paseo);

                } else if (tipo.equalsIgnoreCase("EXCURSION")) {

                    String guiaResponsable = datos[1];
                    int id = Integer.parseInt(datos[2]);
                    String nombre = datos[3];
                    int duracionHoras = Integer.parseInt(datos[4]);
                    double precio = Double.parseDouble(datos[5]);

                    ExcursionCultural excursion = new ExcursionCultural(
                            guiaResponsable,
                            id,
                            nombre,
                            duracionHoras,
                            precio
                    );

                    gestor.agregarServicio(excursion);
                }
            }

            System.out.println("Servicios cargados desde archivo.");

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: "
                    + e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Error en los datos numericos: "
                    + e.getMessage());
        }
    }
}
