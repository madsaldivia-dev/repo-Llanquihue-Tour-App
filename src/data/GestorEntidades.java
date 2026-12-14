package data;

import model.*;
import util.RutInvalidoException;

import java.util.ArrayList;
import java.util.List;

public class GestorEntidades {

    private final ArrayList<Registrable> registros = new ArrayList<>();

    public void agregar(Registrable entidad) {

        if (entidad == null) {
            throw new IllegalArgumentException("La entidad no puede ser nula");
        }
        registros.add(entidad);
    }

    public Guia agregarGuia (String nombre, String apellido, Direccion direccion, String rut, String email, String telefono, String idiomas, int aniosExperiencia,String especialidades)
            throws RutInvalidoException{

        if (nombre == null || nombre.isBlank()){

            throw new IllegalArgumentException("Nombre no puede estar vacio");
        }
        if (apellido == null || apellido.isBlank()){

            throw new IllegalArgumentException("Apellido no puede estar vacio");
        }
        if (direccion == null){
            throw new IllegalArgumentException("La direccion no puede ser nula");
        }

        if (direccion.getCalle() == null || direccion.getCalle().isBlank()) {

            throw new IllegalArgumentException("La calle no puede estar vacia");
        }

        if (direccion.getComuna() == null || direccion.getComuna().isBlank()) {

            throw new IllegalArgumentException("La comuna no puede estar vacia");
        }
        if (direccion.getNumero() <= 0) {

            throw new IllegalArgumentException("El numero de la direccion debe ser mayor a 0");
        }
        if (direccion.getRegion() == null || direccion.getRegion().isBlank()) {

            throw new IllegalArgumentException("La region no puede estar vacia");
        }

        if (rut == null || rut.isBlank()) {

            throw new IllegalArgumentException("Rut no puede estar vacio");
        }

        if (email == null || email.isBlank()) {

            throw new IllegalArgumentException("Email no puede estar vacio");
        }

        if (telefono == null || telefono.isBlank()) {

            throw new IllegalArgumentException("Telefono no puede estar vacio");
        }

        if (idiomas == null || idiomas.isBlank()) {

            throw new IllegalArgumentException("Idiomas no puede estar vacio");
        }

        if (aniosExperiencia < 0) {
            throw new IllegalArgumentException("Los años de experiencia no pueden ser numeros negativos");
        }
        if (especialidades == null || especialidades.isBlank()){

            throw new IllegalArgumentException("Especialidades no puede estar vacia");
        }

        Rut rutValidado = new Rut(rut);

        List<String> listaIdiomas = separarPorComas(idiomas);

        List <String> listaEspecialidades = separarPorComas(especialidades);

        return new Guia( nombre, apellido, direccion, rutValidado, email, telefono, listaIdiomas, aniosExperiencia, listaEspecialidades);
    }

    public Vehiculo agregarVehiculo (String patente, String marca, int capacidad){

        if (patente == null || patente.isBlank()){
            throw new IllegalArgumentException("La patente no puede estar vacia");
        }
        if (marca == null || marca.isBlank()){
            throw new IllegalArgumentException("La marca no puede estar vacia");
        }
        if (capacidad < 0){
            throw new IllegalArgumentException("La capacidad no puede ser de numeros negativos");
        }

        Vehiculo vehiculo = new Vehiculo(patente,marca, capacidad);

        agregar(vehiculo);

        return vehiculo;
    }



    /**
     * Convierte un texto separado por comas en una lista, ignorando espacios
     * y elementos vacíos. Ejemplo: "Español, Inglés" -> ["Español", "Inglés"].
     */
    private List<String> separarPorComas(String texto) {
        List<String> resultado = new ArrayList<>();
        if (texto == null) {
            return resultado;
        }
        for (String parte : texto.split(",")) {
            String limpio = parte.trim();
            if (!limpio.isEmpty()) {
                resultado.add(limpio);
            }
        }
        return resultado;
    }

    /**
     * Carga una entidad de cada tipo como datos de ejemplo,
     * útil para probar el recorrido de la colección y la GUI.
     */
    public void cargarDatosEjemplo() {

        try {
            Direccion direccion = new Direccion("Puerto Varas", "Av. Costanera", "Los Lagos", 100);

            agregar(new Guia("Ana", "Soto", direccion, new Rut("12345678-5"),
                    "ana@llanquihuetour.cl", "+56911111111",
                    List.of("Español", "Inglés"), 5, List.of("Trekking", "Volcanes")));

            agregar(new Proveedor("Luis", "Paz", direccion, new Rut("11111111-1"),
                    "luis@lagosa.cl", "+56922222222",
                    "Lago SA", "Paseos en lancha", "P001"));

            agregar(new ColaboradorExterno("Eva", "Ríos", direccion, new Rut("22222222-2"),
                    "eva@fotosur.cl", "+56933333333",
                    "FotoSur", "Fotografía", 45000.0));

            agregar(new Vehiculo("ABCD12", "Mercedes-Benz", 19));

        } catch (RutInvalidoException e) {
            // Los RUT de ejemplo son fijos y válidos: si falla, es un error de programación.
            throw new IllegalStateException("RUT de ejemplo inválido: " + e.getMessage(), e);
        }
    }

    public int total(){
        return registros.size();
    }

    public String obtenerResumenes(){

        if (registros.isEmpty()){
            return "No existen registros";
        }

        StringBuilder sb = new StringBuilder();

        for (Registrable registro: registros){

            sb.append(registro.mostrarResumen()).append("\n");
        }
        return sb.toString();
    }

    public String obtenerGuias() {

        if (registros.isEmpty()) {
            return "No existen registros";
        }
        StringBuilder sb = new StringBuilder();

        for (Registrable entidad : registros) {

            if (entidad instanceof Guia) {
                Guia guia = (Guia) entidad;
                String nivel = guia.getAniosExperiencia() >= 5 ? "guía senior" : "guía junior";
                sb.append("Guía %s %s: %s, habla %d idioma(s)".formatted(
                        guia.getNombre(), guia.getApellido(), nivel, guia.getIdiomas().size()));

                sb.append("\n");
            }

        }
        return sb.toString();
    }

    public String obtenerVehiculos() {
        if (registros.isEmpty()) {
            return "No existen registros";
        }

        StringBuilder sb = new StringBuilder();

        for (Registrable entidad : registros) {
            if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;

                String tipo = vehiculo.getCapacidad() >= 10
                        ? "vehículo de alta capacidad"
                        : "vehículo de baja capacidad";

                sb.append("Vehículo %s, marca %s: %s, capacidad de %d pasajeros".formatted(
                        vehiculo.getPatente(),
                        vehiculo.getMarca(),
                        tipo,
                        vehiculo.getCapacidad()));

                sb.append("\n");
            }
        }

        return sb.toString();
    }


    /**
          * Recorre la colección e identifica el tipo real de cada objeto con
     * instanceof. Con un downcasting seguro accede a métodos exclusivos
     * de cada clase y aplica lógica diferenciada.
     *
             * @return detalle específico de cada entidad según su tipo.
            */
    public String obtenerDetallePorTipo() {

        if (registros.isEmpty()) {
            return "No existen registros";
        }

        StringBuilder sb = new StringBuilder();

        for (Registrable entidad : registros) {

            if (entidad instanceof Guia) {
                Guia guia = (Guia) entidad;
                String nivel = guia.getAniosExperiencia() >= 5 ? "guía senior" : "guía junior";
                sb.append("Guía %s %s: %s, habla %d idioma(s)".formatted(
                        guia.getNombre(), guia.getApellido(), nivel, guia.getIdiomas().size()));

            } else if (entidad instanceof Proveedor) {
                Proveedor proveedor = (Proveedor) entidad;
                sb.append("Proveedor %s: ofrece \"%s\" (código %s)".formatted(
                        proveedor.getEmpresa(), proveedor.getTipoDeServicio(), proveedor.getCodigo()));

            } else if (entidad instanceof ColaboradorExterno) {
                ColaboradorExterno colaborador = (ColaboradorExterno) entidad;
                sb.append("Colaborador externo %s %s: se contrata a $%.0f por servicio".formatted(
                        colaborador.getNombre(), colaborador.getApellido(), colaborador.getTarifa()));

            } else if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                String tamanio = vehiculo.getCapacidad() >= 15 ? "bus" : "vehículo pequeño";
                sb.append("Vehículo %s: %s para %d pasajeros".formatted(
                        vehiculo.getPatente(), tamanio, vehiculo.getCapacidad()));

            } else {
                sb.append("Entidad sin tratamiento específico: ").append(entidad.mostrarResumen());
            }

            sb.append("\n");
        }

        return sb.toString();
    }

    /**
     * Cuenta cuántos registros hay de cada tipo usando instanceof.
     *
     * @return conteo por tipo de entidad.
     */
    public String contarPorTipo() {

        int guias = 0;
        int proveedores = 0;
        int colaboradores = 0;
        int vehiculos = 0;

        for (Registrable entidad : registros) {
            if (entidad instanceof Guia) {
                guias++;
            } else if (entidad instanceof Proveedor) {
                proveedores++;
            } else if (entidad instanceof ColaboradorExterno) {
                colaboradores++;
            } else if (entidad instanceof Vehiculo) {
                vehiculos++;
            }
        }

        return "Guías: %d | Proveedores: %d | Colaboradores externos: %d | Vehículos: %d".formatted(
                guias, proveedores, colaboradores, vehiculos);
    }

}
