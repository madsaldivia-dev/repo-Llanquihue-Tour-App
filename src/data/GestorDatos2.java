package data;

import model.*;
import util.RutInvalidoException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GestorDatos2 {

    public ArrayList<Guia> guias = new ArrayList<>();
    private ArrayList<Proveedor> proveedores = new ArrayList<>();
    private ArrayList<Parada> paradas = new ArrayList<>();
    private ArrayList<Tour2> tours = new ArrayList<>();
    GestorEntidades gestorEntidades = new GestorEntidades();

    public ArrayList<Guia> getGuias() {
        return guias;
    }

    public ArrayList<Proveedor> getProveedores() {
        return proveedores;
    }

    public ArrayList<Parada> getParadas() {
        return paradas;
    }

    public ArrayList<Tour2> getTours() {
        return tours;
    }

    public GestorDatos2(String rutaGuias, String rutaProovedor, String rutaParada, String rutaTour) {

        guias = obtenerGuias(rutaGuias);
        proveedores = cargarProveedores(rutaProovedor);
        paradas = cargarParadas(rutaParada);
        tours = cargarTours(rutaTour);


    }

    private ArrayList<Guia> obtenerGuias(String archivo) {

        ArrayList<Guia> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                try {

                    Direccion direccion = new Direccion(
                            datos[5],                  // comuna
                            datos[3],                  // calle
                            datos[6],                  // region
                            Integer.parseInt(datos[4]) // numero
                    );

                    Rut rut = new Rut(datos[0]);

                    List<String> idiomas =
                            Arrays.asList(datos[9].split(","));

                    List<String> especialidades =
                            Arrays.asList(datos[11].split(","));

                    Guia guia = new Guia(
                            datos[1],                     // nombre
                            datos[2],                     // apellido
                            direccion,
                            rut,
                            datos[7],                     // email
                            datos[8],                     // telefono
                            idiomas,
                            Integer.parseInt(datos[10]),  // años experiencia
                            especialidades
                    );

                    lista.add(guia);

                } catch (RutInvalidoException e) {
                    System.out.println("RUT inválido: " + datos[0]);
                }
            }

        } catch (IOException e) {
            System.out.println("Error leyendo archivo: " + e.getMessage());
        }
        return lista;
    }

    private ArrayList<Proveedor> cargarProveedores(String rutaProveedor) {

        ArrayList<Proveedor> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaProveedor))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                try {

                    Direccion direccion = new Direccion(
                            datos[6],                 // comuna
                            datos[4],                 // calle
                            datos[7],                 // region
                            Integer.parseInt(datos[5]) // numero
                    );

                    Rut rut = new Rut(datos[1]);

                    Proveedor proveedor = new Proveedor(
                            datos[2],      // nombre
                            datos[3],      // apellido
                            direccion,
                            rut,
                            datos[8],      // email
                            datos[9],      // telefono
                            datos[10],     // empresa
                            datos[11],     // tipo de servicio
                            datos[0]       // codigo
                    );

                    lista.add(proveedor);

                } catch (RutInvalidoException e) {
                    System.out.println("RUT inválido: " + datos[1]);
                }
            }

        } catch (IOException e) {
            System.out.println("Error leyendo archivo: " + e.getMessage());
        }

        return lista;
    }

    private ArrayList<Parada> cargarParadas(String rutaParada) {

        ArrayList<Parada> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaParada))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");


                Parada paradas = new Parada(

                        datos[1], // lugar
                        datos[2], // hora estimada
                        datos[3], // descripcion
                        datos[0]  // codigo
                );

                lista.add(paradas);
            }

        } catch (IOException e) {
            System.out.println("Error leyendo archivo: " + e.getMessage());

        }
        return lista;
    }

    private Guia buscarGuiaPorRut(String rut) {
        for (Guia guia : guias) {
            if (guia.getRut().toString().equals(rut)) {
                return guia;
            }
        }
        return null;
    }

    private Proveedor buscarProveedorPorCodigo(String codigo) {
        for (Proveedor proveedor : proveedores) {
            if (proveedor.getCodigo().equals(codigo)) {
                return proveedor;
            }
        }
        return null;
    }

    private Parada buscarParadaPorCodigo(String codigo) {
        for (Parada parada : paradas) {
            if (parada.getCodigo().equals(codigo)) {
                return parada;
            }
        }
        return null;
    }

    private ArrayList<Tour2> cargarTours(String rutaTour) {

        ArrayList<Tour2> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaTour))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                String codigo = datos[0];
                String nombre = datos[1];
                String descripcion = datos[2];
                Double precio = Double.parseDouble(datos[3]);

                Guia guia = buscarGuiaPorRut(datos[4]);

                Proveedor proveedor = buscarProveedorPorCodigo(datos[5]);

                List<Parada> itinerario = new ArrayList<>();

                String[] codigosParadas = datos[6].split(",");

                for (String codigoParada : codigosParadas) {

                    Parada parada = buscarParadaPorCodigo(codigoParada);

                    if (parada != null) {
                        itinerario.add(parada);
                    }
                }

                Tour2 tour = new Tour2(
                        codigo,
                        nombre,
                        descripcion,
                        precio,
                        guia,
                        proveedor,
                        itinerario
                );

                lista.add(tour);
            }

        } catch (IOException e) {
            System.out.println("Error leyendo tours: " + e.getMessage());
        }

        return lista;
    }


}
