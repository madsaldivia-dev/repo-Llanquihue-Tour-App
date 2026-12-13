package data;

import model.*;

import java.util.ArrayList;

public class GestorEntidades {

    private final ArrayList<Registrable> registros = new ArrayList<>();

    public void agregar(Registrable entidad) {

        if (entidad == null) {
            throw new IllegalArgumentException("La entidad no puede ser nula");
        }
        registros.add(entidad);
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
