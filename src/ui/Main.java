package ui;

import data.GestorDatos2;
import data.GestorEntidades;
import data.GestorServicios;
import model.*;
import util.RutInvalidoException;

import java.util.ArrayList;
import java.util.List;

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
//       cargarRegistros();

       GestorEntidades gestorEntidades = new GestorEntidades();
       gestorEntidades.cargarDatosEjemplo();
 //       mostrarResumenes();
//        GestorEntidades registrosEntidades = new GestorEntidades();
//        cargarEntidadesEjemplo(registrosEntidades);
//        System.out.println("=== RESUMEN DE ENTIDADES (polimorfismo) ===");
//        System.out.print(registrosEntidades.obtenerResumenes());
//
//        System.out.println("\n=== DETALLE POR TIPO (instanceof) ===");
//        System.out.print(registrosEntidades.obtenerDetallePorTipo());
//
//        System.out.println("\n=== CONTEO POR TIPO ===");
//        System.out.println(registrosEntidades.contarPorTipo());

        try {
            Direccion dir = new Direccion("Puerto Montt", "Av. Angelmó", "Los Lagos", 250);

            Guia nuevo = gestorEntidades.agregarGuia("Pedro", "Núñez",
                     dir,"15.123.456-7",
                    "pedro@llanquihuetour.cl", "+56944444444",
                    "Español, Francés", 3, "Gastronomía");

            System.out.println("Guía creado: " + nuevo.mostrarResumen());
            System.out.println("Guías: " + gestorEntidades.obtenerGuias());

        } catch (RutInvalidoException e) {
            System.out.println("RUT inválido: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        }

        try {
            Vehiculo nuevo = gestorEntidades.agregarVehiculo(
                    "ABCD12",
                    "Mercedes-Benz",
                    15
            );

            if (nuevo != null) {
                System.out.println("Vehículo creado: " + nuevo.mostrarResumen());
            } else {
                System.out.println("No se pudo crear el vehículo.");
            }
            System.out.println("Vehículos registrados: "
                    + gestorEntidades.obtenerVehiculos());

        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        }

    }



    private static void cargarRegistros(){


        GestorDatos2 gestor = new GestorDatos2("resources/Guia.txt", "resources/Proveedor.txt", "resources/Parada.txt", "resources/Tour2.txt");

        obtenerGuias(gestor.getGuias());
        obtenerProovedor(gestor.getProveedores());
        obtenerParada(gestor.getParadas());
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

    /**
     * Demo temporal del Paso 2: crea una entidad de cada tipo
     * y ejecuta mostrarResumen() a través de la interfaz Registrable.
     */
    private static void mostrarResumenes() {

        try {
            Direccion direccion = new Direccion("Puerto Varas", "Av. Costanera", "Los Lagos", 100);

            ArrayList<Registrable> entidades = new ArrayList<>();

            entidades.add(new Guia("Ana", "Soto", direccion, new Rut("12345678-5"),
                    "ana@llanquihuetour.cl", "+56911111111",
                    List.of("Español", "Inglés"), 5, List.of("Trekking", "Volcanes")));

            entidades.add(new Proveedor("Luis", "Paz", direccion, new Rut("11111111-1"),
                    "luis@lagosa.cl", "+56922222222",
                    "Lago SA", "Paseos en lancha", "P001"));

            entidades.add(new ColaboradorExterno("Eva", "Ríos", direccion, new Rut("22222222-2"),
                    "eva@fotosur.cl", "+56933333333",
                    "FotoSur", "Fotografía", 45000.0));

            entidades.add(new Vehiculo("ABCD12", "Mercedes-Benz", 19));

            System.out.println("=== RESUMEN DE ENTIDADES (Registrable) ===");
            for (Registrable entidad : entidades) {
                System.out.println(entidad.mostrarResumen());
            }

        } catch (RutInvalidoException e) {
            System.out.println("Error al crear entidades: " + e.getMessage());
        }
    }

    /**
     * Carga en el gestor una entidad de cada tipo como datos de ejemplo.
     *
     * @param entidades gestor donde se agregan las entidades.
     */
    private static void cargarEntidadesEjemplo(GestorEntidades entidades) {

        try {
            Direccion direccion = new Direccion("Puerto Varas", "Av. Costanera", "Los Lagos", 100);

            entidades.agregar(new Guia("Ana", "Soto", direccion, new Rut("12345678-5"),
                    "ana@llanquihuetour.cl", "+56911111111",
                    List.of("Español", "Inglés"), 5, List.of("Trekking", "Volcanes")));

            entidades.agregar(new Proveedor("Luis", "Paz", direccion, new Rut("11111111-1"),
                    "luis@lagosa.cl", "+56922222222",
                    "Lago SA", "Paseos en lancha", "P001"));

            entidades.agregar(new ColaboradorExterno("Eva", "Ríos", direccion, new Rut("22222222-2"),
                    "eva@fotosur.cl", "+56933333333",
                    "FotoSur", "Fotografía", 45000.0));

            entidades.agregar(new Vehiculo("ABCD12", "Mercedes-Benz", 19));

        } catch (RutInvalidoException e) {
            System.out.println("Error al crear entidades: " + e.getMessage());
        }
    }





}


