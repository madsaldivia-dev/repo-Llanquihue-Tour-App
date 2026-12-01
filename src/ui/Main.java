package ui;

import data.GestorDatos;
import data.GestorDatos2;
import model.*;

import java.util.ArrayList;

/**
 * Clase principal del programa.
 * Se encarga de cargar los tours desde un archivo de texto
 * y mostrarlos por pantalla.
 */
public class Main {

    /**
     * Método principal del programa.
     * Punto de entrada de la aplicación.
     *
     * @param args argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {

        // Muestra todos los tours cargados desde el archivo.
       cargarRegistros();

    }

    private static void cargarRegistros(){
        
        GestorDatos2 gestor = new GestorDatos2("resources/Guia.txt", "resources/Proveedor.txt", "resources/Parada.txt", "resources/Tour2.txt");
//
//        obtenerGuias(gestor.getGuias());
//        obtenerProovedor(gestor.getProveedores());
//        obtenerParada(gestor.getParadas());
        obtenerTours2(gestor.getTours());
    }

    private static void obtenerGuias( ArrayList<Guia> guias ){

        
        if (!guias.isEmpty()) {

            System.out.println("=== TODOS LOS GUIAS ===");

            // Recorre la lista completa de guias y muestra
            // la información de cada uno utilizando el método toString().
            for (Guia guia : guias) {
                System.out.println(guia);
            }
        } else {
            System.out.println("No existen guias registrados");
        }
    }

    private static void obtenerProovedor(ArrayList<Proveedor> proveedores){

        if (!proveedores.isEmpty()) {

            System.out.println("=== TODOS LOS PROVEEDORES ===");

            // Recorre la lista completa de proveedores y muestra
            // la información de cada uno utilizando el método toString().
            for (Proveedor proveedor : proveedores) {
                System.out.println(proveedor);
            }
        } else {
            System.out.println("No existen proveedores registrados");
        }

    }


    private static void obtenerParada(ArrayList<Parada> paradas){

        if (!paradas.isEmpty()){

            System.out.println("=== TODOS LAS PARADAS ===");

            // Recorre la lista completa de paradas y muestra
            // la información de cada uno utilizando el método toString().
            for (Parada parada : paradas) {
                System.out.println(parada);
            }
        } else {
            System.out.println("No existen paradas registradas");
        }

    }


    /**
     * Obtiene y muestra todos los tours registrados.
     */
    private static void obtenerTours2(ArrayList <Tour2> tours) {

        if (!tours.isEmpty()){

            System.out.println("=== TODOS LOS TOURS ===");

            // Recorre la lista completa de paradas y muestra
            // la información de cada uno utilizando el método toString().
            int contador = 0;

            for (Tour2 tour : tours) {

                contador ++;

                System.out.println("Tour numero:"+ contador);


                System.out.println(tour);


            }
        } else {
            System.out.println("No existen tours registrados");
        }
    }

    private static void filtrarToursPorRango() {
        GestorDatos gestor = new GestorDatos("resources/Tours.txt");
        int precioMinimo = 10000;
        int precioMaximo = 20000;

        ArrayList<Tour> toursFiltrados = gestor.buscarToursPorRangoPrecio(precioMinimo, precioMaximo);


        if ((!toursFiltrados.isEmpty())) {

            System.out.println("=== TOURS ENTRE $" + precioMinimo + " Y $" + precioMaximo + " ===");
            for (Tour tour : toursFiltrados) {
                System.out.println(tour);
            }

        } else {
            System.out.println("No se encontraron tours en ese rango de precio.");
        }

    }
}


