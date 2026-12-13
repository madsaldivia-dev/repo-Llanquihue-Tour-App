package model;

public class ColaboradorExterno extends Persona{

    private String empresa;
    private String especialidad;
    private Double tarifa;


    public ColaboradorExterno(String nombre, String apellido, Direccion direccion, Rut rut, String email, String telefono, String empresa, String especialidad, Double tarifa) {
        super(nombre, apellido, direccion, rut, email, telefono);
        this.empresa = empresa;
        this.especialidad = especialidad;
        this.tarifa = tarifa;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public Double getTarifa() {
        return tarifa;
    }

    public void setTarifa(Double tarifa) {
        this.tarifa = tarifa;

        if (tarifa < 0) {
            throw new IllegalArgumentException("La tarifa no puede ser negativa");
        }
        this.tarifa = tarifa;
    }

    /**
     * Resumen del colaborador externo con su especialidad y tarifa.
     *
     * @return resumen del colaborador.
     */
    @Override
    public String mostrarResumen() {
        return "[COLABORADOR EXTERNO] %s %s | Empresa: %s | Especialidad: %s | Tarifa: $%.0f".formatted(
                getNombre(),
                getApellido(),
                empresa,
                especialidad,
                tarifa
        );
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}
