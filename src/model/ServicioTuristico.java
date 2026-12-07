package model;

import java.util.Date;

public class ServicioTuristico {

    private String nombre;
    private String duracion;
    private boolean incluyeSeguro;

    public void mostrarInformacion() {
        System.out.println(this);
    }

    public ServicioTuristico(String nombre, String duracion, boolean incluyeSeguro) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.incluyeSeguro = incluyeSeguro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public boolean isIncluyeSeguro() {
        return incluyeSeguro;
    }

    public void setIncluyeSeguro(boolean incluyeSeguro) {
        this.incluyeSeguro = incluyeSeguro;
    }

    @Override
    public String toString() {
        return """
    ======== SERVICIO TURÍSTICO ========
    Nombre                   : %s
    Duración en horas        : %s
    Incluye seguro           : %s
    """.formatted(
                nombre,
                duracion,
                incluyeSeguro ? "Sí" : "No"
        );
    }
}
